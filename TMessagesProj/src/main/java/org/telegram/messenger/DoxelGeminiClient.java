package org.telegram.messenger;

import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.ScrollView;
import android.widget.TextView;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * Lightweight Gemini REST client and modal UI helper using standard Android HTTP APIs + Gson.
 */
public class DoxelGeminiClient {

    public static final String[] PRESET_MODELS = new String[]{
            "gemini-2.5-flash",
            "gemini-2.5-pro",
            "gemini-2.0-flash",
            "gemini-1.5-flash",
            "gemini-1.5-pro"
    };

    public static void fetchModels(String apiKey, Utilities.Callback2<ArrayList<String>, String> callback) {
        Utilities.globalQueue.postRunnable(() -> {
            ArrayList<String> models = new ArrayList<>();
            String err = null;
            HttpURLConnection conn = null;
            try {
                String urlStr = "https://generativelanguage.googleapis.com/v1beta/models?key=" + URLEncoder.encode(apiKey, "UTF-8");
                conn = (HttpURLConnection) new URL(urlStr).openConnection();
                conn.setRequestMethod("GET");
                conn.setConnectTimeout(12000);
                conn.setReadTimeout(15000);
                int code = conn.getResponseCode();
                String body = readStream(code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream());
                if (code >= 200 && code < 300) {
                    JsonObject obj = JsonParser.parseString(body).getAsJsonObject();
                    JsonArray arr = obj.getAsJsonArray("models");
                    if (arr != null) {
                        for (JsonElement el : arr) {
                            JsonObject m = el.getAsJsonObject();
                            String name = m.has("name") ? m.get("name").getAsString() : "";
                            if (name.startsWith("models/")) {
                                name = name.substring("models/".length());
                            }
                            boolean supportsGenerate = false;
                            if (m.has("supportedGenerationMethods") && m.get("supportedGenerationMethods").isJsonArray()) {
                                for (JsonElement gm : m.getAsJsonArray("supportedGenerationMethods")) {
                                    if ("generateContent".equals(gm.getAsString())) {
                                        supportsGenerate = true;
                                        break;
                                    }
                                }
                            }
                            if (supportsGenerate && !TextUtils.isEmpty(name)) {
                                models.add(name);
                            }
                        }
                    }
                } else {
                    err = "HTTP " + code + ": " + body;
                }
            } catch (Throwable e) {
                err = e.getMessage();
            } finally {
                if (conn != null) conn.disconnect();
            }
            if (models.isEmpty()) {
                models.addAll(Arrays.asList(PRESET_MODELS));
            }
            final ArrayList<String> finalModels = models;
            final String finalErr = err;
            AndroidUtilities.runOnUIThread(() -> {
                if (callback != null) {
                    callback.run(finalModels, finalErr);
                }
            });
        });
    }

    public static void askMessage(BaseFragment fragment, CharSequence messageText, boolean summarize) {
        if (fragment == null || fragment.getParentActivity() == null) {
            return;
        }
        String text = messageText != null ? messageText.toString().trim() : "";
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if (TextUtils.isEmpty(DoxelConfig.geminiApiKey)) {
            BulletinFactory.of(fragment).createSimpleBulletin(
                    R.raw.error,
                    LocaleController.isRTL ? "ابتدا کلید API جمینی را در تنظیمات Doxel وارد کنید." : "Set Gemini API Key in Doxel Settings first."
            ).show();
            return;
        }

        final AtomicBoolean cancelled = new AtomicBoolean(false);
        AlertDialog progress = new AlertDialog(fragment.getParentActivity(), AlertDialog.ALERT_TYPE_SPINNER, fragment.getResourceProvider());
        progress.setOnDismissListener(d -> cancelled.set(true));
        progress.show();

        final String promptText = summarize
                ? ("لطفاً این پیام را کوتاه و دقیق خلاصه کن (به زبان خود پیام):\n\n" + text)
                : text;
        final String model = TextUtils.isEmpty(DoxelConfig.geminiModelName) ? "gemini-2.5-flash" : DoxelConfig.geminiModelName;
        final String apiKey = DoxelConfig.geminiApiKey;
        final String sysPrompt = DoxelConfig.geminiSystemPrompt;
        final float temp = Math.max(0.1f, Math.min(1.0f, DoxelConfig.geminiTemperature / 10f));

        Utilities.globalQueue.postRunnable(() -> {
            String replyText = null;
            String errorText = null;
            HttpURLConnection conn = null;
            try {
                String urlStr = "https://generativelanguage.googleapis.com/v1beta/models/"
                        + URLEncoder.encode(model, "UTF-8")
                        + ":generateContent?key="
                        + URLEncoder.encode(apiKey, "UTF-8");
                conn = (HttpURLConnection) new URL(urlStr).openConnection();
                conn.setRequestMethod("POST");
                conn.setConnectTimeout(15000);
                conn.setReadTimeout(35000);
                conn.setDoOutput(true);
                conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

                JsonObject root = new JsonObject();
                JsonArray contents = new JsonArray();
                JsonObject userMsg = new JsonObject();
                userMsg.addProperty("role", "user");
                JsonArray parts = new JsonArray();
                JsonObject part = new JsonObject();
                part.addProperty("text", promptText);
                parts.add(part);
                userMsg.add("parts", parts);
                contents.add(userMsg);
                root.add("contents", contents);

                if (!TextUtils.isEmpty(sysPrompt)) {
                    JsonObject sys = new JsonObject();
                    JsonArray sparts = new JsonArray();
                    JsonObject spart = new JsonObject();
                    spart.addProperty("text", sysPrompt);
                    sparts.add(spart);
                    sys.add("parts", sparts);
                    root.add("systemInstruction", sys);
                }
                JsonObject genCfg = new JsonObject();
                genCfg.addProperty("temperature", temp);
                root.add("generationConfig", genCfg);

                byte[] payload = root.toString().getBytes(StandardCharsets.UTF_8);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(payload);
                }

                int code = conn.getResponseCode();
                String body = readStream(code >= 200 && code < 300 ? conn.getInputStream() : conn.getErrorStream());
                if (code >= 200 && code < 300) {
                    JsonObject obj = JsonParser.parseString(body).getAsJsonObject();
                    JsonArray candidates = obj.getAsJsonArray("candidates");
                    if (candidates != null && candidates.size() > 0) {
                        JsonObject cand = candidates.get(0).getAsJsonObject();
                        JsonObject content = cand.getAsJsonObject("content");
                        JsonArray cParts = content != null ? content.getAsJsonArray("parts") : null;
                        if (cParts != null && cParts.size() > 0) {
                            StringBuilder sb = new StringBuilder();
                            for (JsonElement pEl : cParts) {
                                JsonObject pObj = pEl.getAsJsonObject();
                                if (pObj.has("text")) {
                                    if (sb.length() > 0) sb.append("\n");
                                    sb.append(pObj.get("text").getAsString());
                                }
                            }
                            replyText = sb.toString().trim();
                        }
                    }
                    if (TextUtils.isEmpty(replyText)) {
                        errorText = "Empty Gemini response";
                    }
                } else {
                    errorText = "HTTP " + code + ": " + body;
                }
            } catch (Throwable e) {
                errorText = e.getMessage();
            } finally {
                if (conn != null) conn.disconnect();
            }

            final String out = replyText != null ? replyText : ("Error: " + errorText);
            AndroidUtilities.runOnUIThread(() -> {
                if (cancelled.get()) {
                    return;
                }
                try {
                    progress.dismiss();
                } catch (Throwable ignore) {
                }
                if (fragment.getParentActivity() == null) {
                    return;
                }
                AlertDialog.Builder builder = new AlertDialog.Builder(fragment.getParentActivity(), fragment.getResourceProvider());
                builder.setTitle("Gemini (" + model + ")");
                ScrollView scroll = new ScrollView(fragment.getParentActivity());
                TextView tv = new TextView(fragment.getParentActivity());
                tv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
                tv.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, fragment.getResourceProvider()));
                tv.setTextIsSelectable(true);
                tv.setPadding(AndroidUtilities.dp(24), AndroidUtilities.dp(12), AndroidUtilities.dp(24), AndroidUtilities.dp(12));
                tv.setText(out);
                scroll.addView(tv);
                builder.setView(scroll);
                builder.setPositiveButton(LocaleController.getString(R.string.Copy), (d, w) -> {
                    AndroidUtilities.addToClipboard(out);
                    BulletinFactory.of(fragment).createCopyBulletin(LocaleController.getString(R.string.TextCopied)).show();
                });
                builder.setNegativeButton(LocaleController.getString(R.string.Close), null);
                fragment.showDialog(builder.create());
            });
        });
    }

    private static String readStream(InputStream is) {
        if (is == null) return "";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line).append('\n');
            }
            return sb.toString();
        } catch (Throwable e) {
            return "";
        }
    }
}
