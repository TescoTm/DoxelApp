package org.telegram.messenger;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaRecorder;
import android.os.Build;
import android.text.TextUtils;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.*;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class DoxelConfig {

    public static final String CHANNEL_USERNAME = "DoxelGram";
    public static final String CHANNEL_URL = "https://t.me/DoxelGram";

    private static final String PREFS_NAME = "doxelconfig";
    private static final char[] SPOILER_CHARS = new char[]{'⠌', '⡢', '⢑', '⠨', '⠥', '⠮', '⡑'};

    public static boolean hidePhoneNumber;
    public static boolean showPhoneCountry;
    public static boolean showProfileIdDc;
    public static boolean sendMaxVideoQuality;
    public static boolean showMessageSeconds;
    public static boolean disableMessageTail;
    public static boolean hideKeyboardOnScroll;
    public static boolean disableSwipeToReply;
    public static boolean disableNextChannel;
    public static boolean confirmCalls;
    public static boolean lowMemoryWarning;
    public static boolean rotateAvatarOnMusic;
    public static boolean hideSendAsChannel;
    public static boolean profileFullColor;
    public static boolean editTextSuggestionsFix;
    public static boolean replacePunctuationMarks;
    public static boolean oldTimeStyle;
    public static int audioSource;
    public static String customInputHint;
    public static String geminiApiKey;
    public static String geminiModelName;
    public static String geminiSystemPrompt;
    public static int geminiTemperature;

    private static boolean loaded;
    private static List<String[]> countryEntries;

    static {
        load();
    }

    private static SharedPreferences getPrefs() {
        return ApplicationLoader.applicationContext.getSharedPreferences(PREFS_NAME, Activity.MODE_PRIVATE);
    }

    public static synchronized void load() {
        if (loaded || ApplicationLoader.applicationContext == null) {
            return;
        }
        SharedPreferences prefs = getPrefs();
        hidePhoneNumber = prefs.getBoolean("hidePhoneNumber", true);
        showPhoneCountry = prefs.getBoolean("showPhoneCountry", true);
        showProfileIdDc = prefs.getBoolean("showProfileIdDc", true);
        sendMaxVideoQuality = prefs.getBoolean("sendMaxVideoQuality", true);
        showMessageSeconds = prefs.getBoolean("showMessageSeconds", false);
        disableMessageTail = prefs.getBoolean("disableMessageTail", false);
        hideKeyboardOnScroll = prefs.getBoolean("hideKeyboardOnScroll", false);
        disableSwipeToReply = prefs.getBoolean("disableSwipeToReply", false);
        disableNextChannel = prefs.getBoolean("disableNextChannel", false);
        confirmCalls = prefs.getBoolean("confirmCalls", false);
        lowMemoryWarning = prefs.getBoolean("lowMemoryWarning", false);
        rotateAvatarOnMusic = prefs.getBoolean("rotateAvatarOnMusic", true);
        hideSendAsChannel = prefs.getBoolean("hideSendAsChannel", false);
        profileFullColor = prefs.getBoolean("profileFullColor", true);
        editTextSuggestionsFix = prefs.getBoolean("editTextSuggestionsFix", true);
        replacePunctuationMarks = prefs.getBoolean("replacePunctuationMarks", false);
        oldTimeStyle = prefs.getBoolean("oldTimeStyle", false);
        audioSource = prefs.getInt("audioSource", 0);
        customInputHint = prefs.getString("customInputHint", "");
        geminiApiKey = prefs.getString("geminiApiKey", "");
        geminiModelName = prefs.getString("geminiModelName", "gemini-2.5-flash");
        geminiSystemPrompt = prefs.getString("geminiSystemPrompt", "");
        geminiTemperature = prefs.getInt("geminiTemperature", 7);
        loaded = true;
    }

    public static void setBoolean(String key, boolean value) {
        getPrefs().edit().putBoolean(key, value).apply();
        switch (key) {
            case "hidePhoneNumber":
                hidePhoneNumber = value;
                break;
            case "showPhoneCountry":
                showPhoneCountry = value;
                break;
            case "showProfileIdDc":
                showProfileIdDc = value;
                break;
            case "sendMaxVideoQuality":
                sendMaxVideoQuality = value;
                break;
            case "showMessageSeconds":
                showMessageSeconds = value;
                break;
            case "disableMessageTail":
                disableMessageTail = value;
                break;
            case "hideKeyboardOnScroll":
                hideKeyboardOnScroll = value;
                break;
            case "disableSwipeToReply":
                disableSwipeToReply = value;
                break;
            case "disableNextChannel":
                disableNextChannel = value;
                break;
            case "confirmCalls":
                confirmCalls = value;
                break;
            case "lowMemoryWarning":
                lowMemoryWarning = value;
                break;
            case "rotateAvatarOnMusic":
                rotateAvatarOnMusic = value;
                break;
            case "hideSendAsChannel":
                hideSendAsChannel = value;
                break;
            case "profileFullColor":
                profileFullColor = value;
                break;
            case "editTextSuggestionsFix":
                editTextSuggestionsFix = value;
                break;
            case "replacePunctuationMarks":
                replacePunctuationMarks = value;
                break;
            case "oldTimeStyle":
                oldTimeStyle = value;
                break;
        }
    }

    public static void setInt(String key, int value) {
        getPrefs().edit().putInt(key, value).apply();
        if ("audioSource".equals(key)) {
            audioSource = value;
        } else if ("geminiTemperature".equals(key)) {
            geminiTemperature = Math.max(1, Math.min(10, value));
        }
    }

    public static void setString(String key, String value) {
        String v = value != null ? value.trim() : "";
        getPrefs().edit().putString(key, v).apply();
        if ("geminiApiKey".equals(key)) {
            geminiApiKey = v;
        } else if ("geminiModelName".equals(key)) {
            geminiModelName = TextUtils.isEmpty(v) ? "gemini-2.5-flash" : v;
        } else if ("geminiSystemPrompt".equals(key)) {
            geminiSystemPrompt = v;
        }
    }

    public static int getAudioSource() {
        switch (audioSource) {
            case 1:
                return MediaRecorder.AudioSource.CAMCORDER;
            case 2:
                return MediaRecorder.AudioSource.MIC;
            case 3:
                return MediaRecorder.AudioSource.VOICE_COMMUNICATION;
            case 4:
                return MediaRecorder.AudioSource.VOICE_RECOGNITION;
            case 5:
                return Build.VERSION.SDK_INT >= Build.VERSION_CODES.N ? MediaRecorder.AudioSource.UNPROCESSED : MediaRecorder.AudioSource.DEFAULT;
            case 6:
                return Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q ? MediaRecorder.AudioSource.VOICE_PERFORMANCE : MediaRecorder.AudioSource.DEFAULT;
            default:
                return MediaRecorder.AudioSource.DEFAULT;
        }
    }

    public static String getAudioSourceLabel() {
        switch (audioSource) {
            case 1: return "CAMCORDER";
            case 2: return "MIC";
            case 3: return "VOICE_COMMUNICATION";
            case 4: return "VOICE_RECOGNITION";
            case 5: return "UNPROCESSED";
            case 6: return "VOICE_PERFORMANCE";
            default: return "DEFAULT";
        }
    }

    public static CharSequence applyPunctuationIfEnabled(CharSequence text) {
        if (!replacePunctuationMarks || TextUtils.isEmpty(text)) {
            return text;
        }
        String s = text.toString();
        if (!s.contains("--")) {
            return text;
        }
        return s.replace("---", "—").replace("--", "—");
    }

    public static void setCustomInputHint(String hint) {
        customInputHint = hint != null ? hint.trim() : "";
        getPrefs().edit().putString("customInputHint", customInputHint).apply();
    }

    public static String maskPhoneWithSpoilers(String originalText) {
        if (TextUtils.isEmpty(originalText)) {
            return originalText;
        }
        StringBuilder sb = new StringBuilder(originalText.length());
        for (int i = 0; i < originalText.length(); i++) {
            sb.append(SPOILER_CHARS[i % SPOILER_CHARS.length]);
        }
        return sb.toString();
    }

    private static synchronized List<String[]> getCountryEntries() {
        if (countryEntries != null) {
            return countryEntries;
        }
        ArrayList<String[]> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(ApplicationLoader.applicationContext.getAssets().open("countries.txt"))
        )) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length >= 3) {
                    list.add(parts);
                }
            }
        } catch (Throwable e) {
            FileLog.e(e);
        }
        countryEntries = list;
        return countryEntries;
    }

    private static String findCountryCodeByPhone(String phone) {
        if (TextUtils.isEmpty(phone)) {
            return null;
        }
        StringBuilder digits = new StringBuilder();
        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (Character.isDigit(c)) {
                digits.append(c);
            }
        }
        String d = digits.toString();
        if (d.isEmpty()) {
            return null;
        }
        List<String[]> entries = getCountryEntries();
        int bestLen = -1;
        String bestIso = null;
        String preferred = null;
        for (String[] row : entries) {
            String prefix = row[0];
            if (d.startsWith(prefix)) {
                if (prefix.length() > bestLen) {
                    bestLen = prefix.length();
                    bestIso = row[1];
                    String national = d.substring(prefix.length());
                    if ("7".equals(prefix)) {
                        preferred = (!national.isEmpty() && (national.charAt(0) == '6' || national.charAt(0) == '7')) ? "KZ" : "RU";
                    } else if ("1".equals(prefix)) {
                        preferred = "US";
                    } else if ("599".equals(prefix)) {
                        preferred = national.startsWith("9") ? "CW" : "BQ";
                    } else {
                        preferred = null;
                    }
                } else if (prefix.length() == bestLen && preferred != null && preferred.equals(row[1])) {
                    bestIso = row[1];
                }
            }
        }
        return bestIso;
    }

    public static CharSequence getCountrySuffix(int currentAccount, long userId, String phoneNumber, boolean isUnknown) {
        if (!showPhoneCountry || isUnknown) {
            return "";
        }
        try {
            String regCountry = null;
            if (userId != 0) {
                TLGen_PeerSettings ps = MessagesController.getInstance(currentAccount).getPeerSettings(userId);
                if (ps != null && !TextUtils.isEmpty(ps.phone_country)) {
                    regCountry = ps.phone_country;
                }
            }
            if (TextUtils.isEmpty(regCountry)) {
                regCountry = findCountryCodeByPhone(phoneNumber);
            }
            if (!TextUtils.isEmpty(regCountry)) {
                CharSequence countryWithFlag = LocaleController.getCountryWithFlag(regCountry, 12, R.string.Fragment);
                if (!TextUtils.isEmpty(countryWithFlag)) {
                    return TextUtils.concat(" • ", countryWithFlag);
                }
            }
        } catch (Throwable e) {
            FileLog.e(e);
        }
        return "";
    }

    public static int resolveDcId(int currentAccount, TLGen_User user, TLGen_UserFull userInfo, TLGen_Chat chat, TLGen_ChatFull chatInfo) {
        if (chat != null && chat.photo != null && chat.photo.dc_id > 0) {
            return chat.photo.dc_id;
        }
        if (chatInfo != null && chatInfo.chat_photo != null && chatInfo.chat_photo.dc_id > 0) {
            return chatInfo.chat_photo.dc_id;
        }
        if (user != null && user.photo != null && user.photo.dc_id > 0) {
            return user.photo.dc_id;
        }
        if (userInfo != null) {
            if (userInfo.profile_photo != null && userInfo.profile_photo.dc_id > 0) {
                return userInfo.profile_photo.dc_id;
            }
            if (userInfo.personal_photo != null && userInfo.personal_photo.dc_id > 0) {
                return userInfo.personal_photo.dc_id;
            }
            if (userInfo.fallback_photo != null && userInfo.fallback_photo.dc_id > 0) {
                return userInfo.fallback_photo.dc_id;
            }
        }
        if (user != null && user.id == UserConfig.getInstance(currentAccount).getClientUserId()) {
            return ConnectionsManager.getInstance(currentAccount).getCurrentDatacenterId();
        }
        return 0;
    }

    public static String getDcLocationLabel(int dcId) {
        switch (dcId) {
            case 1:
            case 3:
                return "DC " + dcId + " (Miami, US)";
            case 2:
            case 4:
                return "DC " + dcId + " (Amsterdam, NL)";
            case 5:
                return "DC 5 (Singapore, SG)";
            default:
                return dcId > 0 ? ("DC " + dcId) : "DC Unknown";
        }
    }

    public static String getHeapSummary() {
        Runtime rt = Runtime.getRuntime();
        long maxBytes = rt.maxMemory();
        long usedBytes = rt.totalMemory() - rt.freeMemory();
        long maxMb = Math.max(1L, maxBytes / (1024L * 1024L));
        long usedMb = Math.max(0L, usedBytes / (1024L * 1024L));
        double pct = Math.min(100.0, (usedBytes * 100.0) / Math.max(1L, maxBytes));
        return String.format(Locale.US, "%d / %d MB (%.1f%%)", usedMb, maxMb, pct);
    }

    public static String getHeapDetails() {
        Runtime rt = Runtime.getRuntime();
        long maxMb = Math.max(1L, rt.maxMemory() / (1024L * 1024L));
        long usedMb = Math.max(0L, (rt.totalMemory() - rt.freeMemory()) / (1024L * 1024L));
        double pct = Math.min(100.0, ((rt.totalMemory() - rt.freeMemory()) * 100.0) / Math.max(1L, rt.maxMemory()));
        return String.format(Locale.US, "Max heap available: %d MB\nUsed heap: %d MB\nUsed heap (%%): %.1f%%", maxMb, usedMb, pct);
    }

    public static void cleanupHeap() {
        try {
            System.gc();
            System.runFinalization();
            System.gc();
        } catch (Throwable ignore) {
        }
    }
}
