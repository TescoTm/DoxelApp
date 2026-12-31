package org.telegram.ui;

import android.content.Context;
import android.text.InputType;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DoxelConfig;
import org.telegram.messenger.DoxelGeminiClient;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;
import java.util.Locale;

public class DoxelSettingsActivity extends UniversalFragment {

    private static final int ID_CHANNEL = 1;
    private static final int ID_HIDE_PHONE = 2;
    private static final int ID_SHOW_COUNTRY = 3;
    private static final int ID_SHOW_ID_DC = 4;
    private static final int ID_PERF_CLASS = 5;
    private static final int ID_HEAP_INFO = 6;
    private static final int ID_HEAP_CLEANUP = 7;
    private static final int ID_LOW_MEM_WARNING = 8;
    private static final int ID_POWER_BLUR = 9;
    private static final int ID_MAX_VIDEO_QUALITY = 10;
    private static final int ID_DISABLE_TAIL = 11;
    private static final int ID_SHOW_SECONDS = 12;
    private static final int ID_HIDE_KBD_SCROLL = 13;
    private static final int ID_DISABLE_SWIPE_REPLY = 14;
    private static final int ID_DISABLE_NEXT_CHANNEL = 15;
    private static final int ID_CONFIRM_CALLS = 16;
    private static final int ID_ROTATE_AVATAR_MUSIC = 17;
    private static final int ID_CUSTOM_INPUT_HINT = 18;
    private static final int ID_HIDE_SEND_AS = 19;
    private static final int ID_BUBBLE_RADIUS = 20;
    private static final int ID_PROFILE_FULL_COLOR = 21;
    private static final int ID_ADD_ACCOUNT = 22;
    private static final int ID_GEMINI_KEY = 23;
    private static final int ID_GEMINI_MODEL = 24;
    private static final int ID_GEMINI_FETCH_MODELS = 25;
    private static final int ID_GEMINI_PROMPT = 26;
    private static final int ID_GEMINI_TEMP = 27;
    private static final int ID_AUDIO_SOURCE = 28;
    private static final int ID_SUGGESTIONS_FIX = 29;
    private static final int ID_REPLACE_PUNCT = 30;

    private static boolean isFa() {
        return LocaleController.isRTL;
    }

    private static String tr(String fa, String en) {
        return isFa() ? fa : en;
    }

    @Override
    protected boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public View createView(Context context) {
        setHasOwnBackground(true);
        fragmentView = super.createView(context);
        listView.setSections();
        listView.setSectionsDrawBackground(true);
        return fragmentView;
    }

    @Override
    protected RecyclerListView getListViewForSimpleGlass() {
        return listView;
    }

    @Override
    public boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    protected CharSequence getTitle() {
        return tr("تنظیمات Doxel", "Doxel Settings");
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        items.add(UItem.asHeader(tr("منبع و کانال رسمی", "Official Source & Channel")));
        items.add(UItem.asButton(
                ID_CHANNEL,
                R.drawable.msg_channel,
                tr("کانال رسمی DoxelGram", "DoxelGram Channel"),
                "@" + DoxelConfig.CHANNEL_USERNAME
        ));
        items.add(UItem.asShadow(tr("اخبار آپدیت‌ها و نسخه‌های رسمی Doxel", "Updates & releases on @" + DoxelConfig.CHANNEL_USERNAME)));

        items.add(UItem.asHeader(tr("پروفایل، تم گیفت و حساب‌ها", "Profile, Gift Theme & Accounts")));
        items.add(UItem.asCheck(ID_PROFILE_FULL_COLOR, tr("تم کامل پروفایل با رنگ/گیفت کاربر", "Full-screen profile tint by user color/gift"))
                .setChecked(DoxelConfig.profileFullColor));
        items.add(UItem.asCheck(ID_HIDE_PHONE, tr("مخفی‌سازی شماره تلفن (اسپویلر)", "Hide phone number (spoiler)"))
                .setChecked(DoxelConfig.hidePhoneNumber));
        items.add(UItem.asCheck(ID_SHOW_COUNTRY, tr("نمایش کشور و پرچم کنار شماره", "Show phone country & flag"))
                .setChecked(DoxelConfig.showPhoneCountry));
        items.add(UItem.asCheck(ID_SHOW_ID_DC, tr("نمایش آیدی عددی و سرور (ID & DC)", "Show ID & DC in profile"))
                .setChecked(DoxelConfig.showProfileIdDc));
        items.add(UItem.asButton(
                ID_ADD_ACCOUNT,
                R.drawable.msg_addbot,
                tr("افزودن حساب کاربری", "Add Account"),
                UserConfig.getActivatedAccountsCount() + " / " + UserConfig.MAX_ACCOUNT_COUNT
        ));
        items.add(UItem.asShadow(tr("تا ۲۰ حساب کاربری فعال‌سازی و مدیریت می‌شوند. کل صفحه پروفایل کاربران با رنگ گیفت/پروفایلشان ست می‌شود.", "Up to 20 accounts supported. Profiles adopt each user's gift/profile theme.")));

        items.add(UItem.asHeader(tr("هوش مصنوعی و مدل‌ها (Gemini AI)", "AI & Models (Gemini AI)")));
        items.add(UItem.asButton(
                ID_GEMINI_KEY,
                tr("کلید API جمینی", "Gemini API Key"),
                TextUtils.isEmpty(DoxelConfig.geminiApiKey) ? tr("تنظیم نشده", "Not set") : "••••••••" + DoxelConfig.geminiApiKey.substring(Math.max(0, DoxelConfig.geminiApiKey.length() - 4))
        ));
        items.add(UItem.asButton(
                ID_GEMINI_MODEL,
                tr("مدل فعال هوش مصنوعی", "Active AI Model"),
                DoxelConfig.geminiModelName
        ));
        items.add(UItem.asButton(
                ID_GEMINI_FETCH_MODELS,
                R.drawable.msg_bot,
                tr("دریافت لیست مدل‌های زنده از API", "Fetch live Gemini models")
        ));
        items.add(UItem.asButton(
                ID_GEMINI_PROMPT,
                tr("دستور سیستم (System Prompt)", "System Prompt"),
                TextUtils.isEmpty(DoxelConfig.geminiSystemPrompt) ? tr("پیش‌فرض", "Default") : DoxelConfig.geminiSystemPrompt
        ));
        items.add(UItem.asButton(
                ID_GEMINI_TEMP,
                tr("دمای خلاقیت مدل (Temperature)", "Model Temperature"),
                String.format(Locale.US, "%.1f", DoxelConfig.geminiTemperature / 10f)
        ));
        items.add(UItem.asShadow(tr("با تنظیم کلید API، گزینه‌های «پرسش از جمینی» و «خلاصه‌سازی با جمینی» در منوی پیام‌های چت فعال می‌شوند.", "When API key is set, Ask Gemini and Summarize options appear in message menus.")));

        items.add(UItem.asHeader(tr("عملکرد، حافظه و آزمایشی (Experimental)", "Performance, Memory & Experimental")));
        items.add(UItem.asButton(
                ID_PERF_CLASS,
                tr("کلاس عملکرد سخت‌افزار", "Force performance class"),
                SharedConfig.performanceClassName(SharedConfig.getDevicePerformanceClass())
        ));
        items.add(UItem.asButton(
                ID_HEAP_INFO,
                tr("مصرف حافظه رم (Heap Info)", "Heap info"),
                DoxelConfig.getHeapSummary()
        ));
        items.add(UItem.asButton(
                ID_HEAP_CLEANUP,
                R.drawable.msg_clear,
                tr("پاکسازی فوری حافظه (Cleanup heap)", "Cleanup heap")
        ));
        items.add(UItem.asCheck(ID_LOW_MEM_WARNING, tr("بهینه‌سازی هشدار کمبود رم", "Low Memory Warning"))
                .setChecked(DoxelConfig.lowMemoryWarning));
        items.add(UItem.asButton(
                ID_POWER_BLUR,
                R.drawable.settings_power,
                tr("تنظیمات Blur، Liquid Glass و انیمیشن‌ها", "Blur, Liquid Glass & Animations")
        ));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader(tr("شخصی‌سازی چت، کیبورد و صدا", "Chats, Keyboard & Media")));
        items.add(UItem.asButton(
                ID_AUDIO_SOURCE,
                tr("منبع صدای میکروفون (Audio Source)", "Microphone Audio Source"),
                DoxelConfig.getAudioSourceLabel()
        ));
        items.add(UItem.asCheck(ID_SUGGESTIONS_FIX, tr("تثبیت پیشنهادات کیبورد (EditTextSuggestionsFix)", "EditTextSuggestionsFix"))
                .setChecked(DoxelConfig.editTextSuggestionsFix));
        items.add(UItem.asCheck(ID_REPLACE_PUNCT, tr("تبدیل خودکار -- به خط تیره (Replace punctuation)", "Replace punctuation marks (-- -> —)"))
                .setChecked(DoxelConfig.replacePunctuationMarks));
        items.add(UItem.asCheck(ID_ROTATE_AVATAR_MUSIC, tr("حرکت آواتار کانال هنگام پخش آهنگ", "Animate avatar when music plays"))
                .setChecked(DoxelConfig.rotateAvatarOnMusic));
        items.add(UItem.asButton(
                ID_CUSTOM_INPUT_HINT,
                tr("متن کادر تایپ پیام", "Message input placeholder"),
                TextUtils.isEmpty(DoxelConfig.customInputHint) ? tr("پیش‌فرض", "Default") : DoxelConfig.customInputHint
        ));
        items.add(UItem.asCheck(ID_HIDE_SEND_AS, tr("مخفی کردن دکمه ارسال با نام کانال", "Hide Send-as-Channel button"))
                .setChecked(DoxelConfig.hideSendAsChannel));
        items.add(UItem.asButton(
                ID_BUBBLE_RADIUS,
                tr("گردی گوشه حباب پیام‌ها", "Message bubble radius"),
                SharedConfig.bubbleRadius + "dp"
        ));
        items.add(UItem.asCheck(ID_MAX_VIDEO_QUALITY, tr("ارسال ویدیوها با حداکثر کیفیت", "Send videos at max quality"))
                .setChecked(DoxelConfig.sendMaxVideoQuality));
        items.add(UItem.asCheck(ID_DISABLE_TAIL, tr("حذف دنباله حباب پیام‌ها", "Disable message bubble tail"))
                .setChecked(DoxelConfig.disableMessageTail));
        items.add(UItem.asCheck(ID_SHOW_SECONDS, tr("نمایش ثانیه کنار ساعت پیام‌ها", "Show seconds in timestamps"))
                .setChecked(DoxelConfig.showMessageSeconds));
        items.add(UItem.asCheck(ID_HIDE_KBD_SCROLL, tr("بستن کیبورد هنگام اسکرول چت", "Hide keyboard on scroll"))
                .setChecked(DoxelConfig.hideKeyboardOnScroll));
        items.add(UItem.asCheck(ID_DISABLE_SWIPE_REPLY, tr("لغو ریپلای با کشیدن پیام", "Disable swipe to reply"))
                .setChecked(DoxelConfig.disableSwipeToReply));
        items.add(UItem.asCheck(ID_DISABLE_NEXT_CHANNEL, tr("لغو رفتن به کانال بعدی با کشیدن", "Disable swipe to next channel"))
                .setChecked(DoxelConfig.disableNextChannel));
        items.add(UItem.asCheck(ID_CONFIRM_CALLS, tr("تایید قبل از برقراری تماس", "Confirm calls"))
                .setChecked(DoxelConfig.confirmCalls));
        items.add(UItem.asShadow("DoxelApp • @" + DoxelConfig.CHANNEL_USERNAME));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        switch (item.id) {
            case ID_CHANNEL:
                Browser.openUrl(getContext(), DoxelConfig.CHANNEL_URL);
                return;
            case ID_PROFILE_FULL_COLOR:
                DoxelConfig.setBoolean("profileFullColor", !DoxelConfig.profileFullColor);
                break;
            case ID_HIDE_PHONE:
                DoxelConfig.setBoolean("hidePhoneNumber", !DoxelConfig.hidePhoneNumber);
                break;
            case ID_SHOW_COUNTRY:
                DoxelConfig.setBoolean("showPhoneCountry", !DoxelConfig.showPhoneCountry);
                break;
            case ID_SHOW_ID_DC:
                DoxelConfig.setBoolean("showProfileIdDc", !DoxelConfig.showProfileIdDc);
                break;
            case ID_ADD_ACCOUNT:
                openAddAccount();
                return;
            case ID_GEMINI_KEY:
                showTextConfigDialog(tr("کلید API جمینی", "Gemini API Key"), DoxelConfig.geminiApiKey, "AIza...", val -> DoxelConfig.setString("geminiApiKey", val), true);
                return;
            case ID_GEMINI_MODEL:
                showPresetModelsDialog();
                return;
            case ID_GEMINI_FETCH_MODELS:
                fetchAndShowLiveModels();
                return;
            case ID_GEMINI_PROMPT:
                showTextConfigDialog(tr("پرامپت سیستم AI", "Gemini System Prompt"), DoxelConfig.geminiSystemPrompt, tr("دستور پیش‌فرض برای مدل...", "System instruction..."), val -> DoxelConfig.setString("geminiSystemPrompt", val), false);
                return;
            case ID_GEMINI_TEMP:
                showTemperatureDialog();
                return;
            case ID_PERF_CLASS:
                showPerformanceClassDialog();
                return;
            case ID_HEAP_INFO:
                showHeapDetailsDialog();
                return;
            case ID_HEAP_CLEANUP:
                DoxelConfig.cleanupHeap();
                listView.adapter.update(true);
                BulletinFactory.of(this).createSimpleBulletin(R.raw.done, tr("حافظه رم پاکسازی شد", "Heap cleaned up")).show();
                return;
            case ID_LOW_MEM_WARNING:
                DoxelConfig.setBoolean("lowMemoryWarning", !DoxelConfig.lowMemoryWarning);
                break;
            case ID_POWER_BLUR:
                presentFragment(new LiteModeSettingsActivity());
                return;
            case ID_AUDIO_SOURCE:
                showAudioSourceDialog();
                return;
            case ID_SUGGESTIONS_FIX:
                DoxelConfig.setBoolean("editTextSuggestionsFix", !DoxelConfig.editTextSuggestionsFix);
                break;
            case ID_REPLACE_PUNCT:
                DoxelConfig.setBoolean("replacePunctuationMarks", !DoxelConfig.replacePunctuationMarks);
                break;
            case ID_MAX_VIDEO_QUALITY:
                DoxelConfig.setBoolean("sendMaxVideoQuality", !DoxelConfig.sendMaxVideoQuality);
                break;
            case ID_DISABLE_TAIL:
                DoxelConfig.setBoolean("disableMessageTail", !DoxelConfig.disableMessageTail);
                break;
            case ID_SHOW_SECONDS:
                DoxelConfig.setBoolean("showMessageSeconds", !DoxelConfig.showMessageSeconds);
                break;
            case ID_HIDE_KBD_SCROLL:
                DoxelConfig.setBoolean("hideKeyboardOnScroll", !DoxelConfig.hideKeyboardOnScroll);
                break;
            case ID_DISABLE_SWIPE_REPLY:
                DoxelConfig.setBoolean("disableSwipeToReply", !DoxelConfig.disableSwipeToReply);
                break;
            case ID_DISABLE_NEXT_CHANNEL:
                DoxelConfig.setBoolean("disableNextChannel", !DoxelConfig.disableNextChannel);
                break;
            case ID_CONFIRM_CALLS:
                DoxelConfig.setBoolean("confirmCalls", !DoxelConfig.confirmCalls);
                break;
            case ID_ROTATE_AVATAR_MUSIC:
                DoxelConfig.setBoolean("rotateAvatarOnMusic", !DoxelConfig.rotateAvatarOnMusic);
                break;
            case ID_CUSTOM_INPUT_HINT:
                showCustomInputHintDialog();
                return;
            case ID_HIDE_SEND_AS:
                DoxelConfig.setBoolean("hideSendAsChannel", !DoxelConfig.hideSendAsChannel);
                break;
            case ID_BUBBLE_RADIUS:
                showBubbleRadiusDialog();
                return;
            default:
                return;
        }
        if (listView != null && listView.adapter != null) {
            listView.adapter.update(true);
        }
    }

    @Override
    protected boolean onLongClick(UItem item, View view, int position, float x, float y) {
        return false;
    }

    private void openAddAccount() {
        for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
            if (!UserConfig.getInstance(a).isClientActivated()) {
                presentFragment(new LoginActivity(a));
                return;
            }
        }
        BulletinFactory.of(this).createSimpleBulletin(R.raw.info, tr("ظرفیت ۲۰ حساب تکمیل است.", "All 20 account slots are in use.")).show();
    }

    private void showHeapDetailsDialog() {
        if (getParentActivity() == null) return;
        listView.adapter.update(true);
        new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle("Heap Info")
                .setMessage(DoxelConfig.getHeapDetails())
                .setPositiveButton(tr("پاکسازی رم", "Cleanup"), (d, w) -> {
                    DoxelConfig.cleanupHeap();
                    listView.adapter.update(true);
                })
                .setNegativeButton(LocaleController.getString(R.string.Close), null)
                .show();
    }

    private void showPresetModelsDialog() {
        if (getParentActivity() == null) return;
        int n = DoxelGeminiClient.PRESET_MODELS.length;
        CharSequence[] items = new CharSequence[n + 1];
        for (int i = 0; i < n; i++) {
            items[i] = DoxelGeminiClient.PRESET_MODELS[i];
        }
        items[n] = tr("وارد کردن نام مدل دلخواه...", "Enter custom model name...");
        new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle(tr("انتخاب مدل هوش مصنوعی", "Select AI Model"))
                .setItems(items, (d, which) -> {
                    if (which == n) {
                        showTextConfigDialog(tr("نام مدل دلخواه", "Custom Model Name"), DoxelConfig.geminiModelName, "gemini-2.5-flash", val -> DoxelConfig.setString("geminiModelName", val), false);
                    } else {
                        DoxelConfig.setString("geminiModelName", DoxelGeminiClient.PRESET_MODELS[which]);
                        if (listView != null && listView.adapter != null) listView.adapter.update(true);
                    }
                })
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .show();
    }

    private void fetchAndShowLiveModels() {
        if (getParentActivity() == null) return;
        if (TextUtils.isEmpty(DoxelConfig.geminiApiKey)) {
            BulletinFactory.of(this).createSimpleBulletin(R.raw.error, tr("ابتدا کلید API جمینی را وارد کنید.", "Set Gemini API Key first.")).show();
            return;
        }
        AlertDialog progress = new AlertDialog(getParentActivity(), AlertDialog.ALERT_TYPE_SPINNER, getResourceProvider());
        progress.show();
        DoxelGeminiClient.fetchModels(DoxelConfig.geminiApiKey, (models, err) -> {
            try {
                progress.dismiss();
            } catch (Throwable ignore) {
            }
            if (getParentActivity() == null) return;
            CharSequence[] arr = models.toArray(new CharSequence[0]);
            new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                    .setTitle(err == null ? tr("مدل‌های در دسترس", "Available Models") : tr("مدل‌ها (حالت آفلاین)", "Models (Fallback)"))
                    .setItems(arr, (d, which) -> {
                        DoxelConfig.setString("geminiModelName", models.get(which));
                        if (listView != null && listView.adapter != null) listView.adapter.update(true);
                    })
                    .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                    .show();
        });
    }

    private void showTemperatureDialog() {
        if (getParentActivity() == null) return;
        CharSequence[] items = new CharSequence[10];
        for (int i = 0; i < 10; i++) {
            items[i] = String.format(Locale.US, "%.1f", (i + 1) / 10f);
        }
        new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle(tr("دمای پاسخ‌گویی مدل", "Model Temperature"))
                .setItems(items, (d, which) -> {
                    DoxelConfig.setInt("geminiTemperature", which + 1);
                    if (listView != null && listView.adapter != null) listView.adapter.update(true);
                })
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .show();
    }

    private void showAudioSourceDialog() {
        if (getParentActivity() == null) return;
        final String[] labels = new String[]{
                "DEFAULT",
                "CAMCORDER",
                "MIC",
                "VOICE_COMMUNICATION",
                "VOICE_RECOGNITION",
                "UNPROCESSED",
                "VOICE_PERFORMANCE"
        };
        new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle(tr("منبع صدای میکروفون", "Microphone Audio Source"))
                .setItems(labels, (d, which) -> {
                    DoxelConfig.setInt("audioSource", which);
                    if (listView != null && listView.adapter != null) listView.adapter.update(true);
                })
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .show();
    }

    private interface TextConsumer {
        void accept(String value);
    }

    private void showTextConfigDialog(String title, String initial, String hint, TextConsumer onSave, boolean singleLine) {
        if (getParentActivity() == null) return;
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity(), getResourceProvider());
        builder.setTitle(title);
        FrameLayout container = new FrameLayout(getParentActivity());
        EditTextBoldCursor editText = new EditTextBoldCursor(getParentActivity());
        editText.setTextSize(16);
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, getResourceProvider()));
        editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint, getResourceProvider()));
        editText.setLineColors(Theme.getColor(Theme.key_dialogInputField, getResourceProvider()), Theme.getColor(Theme.key_dialogInputFieldActivated, getResourceProvider()), Theme.getColor(Theme.key_text_RedBold, getResourceProvider()));
        editText.setHint(hint);
        editText.setSingleLine(singleLine);
        editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        editText.setText(initial != null ? initial : "");
        if (!TextUtils.isEmpty(initial)) {
            editText.setSelection(initial.length());
        }
        container.addView(editText, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 24, 8, 24, 8));
        builder.setView(container);
        builder.setPositiveButton(LocaleController.getString(R.string.OK), (d, w) -> {
            onSave.accept(editText.getText() != null ? editText.getText().toString() : "");
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNeutralButton(tr("پاک کردن", "Clear"), (d, w) -> {
            onSave.accept("");
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showPerformanceClassDialog() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity(), getResourceProvider());
        builder.setTitle(tr("کلاس عملکرد سخت‌افزار", "Force performance class"));
        int currentClass = SharedConfig.getDevicePerformanceClass();
        int trueClass = SharedConfig.measureDevicePerformanceClass();
        builder.setItems(new CharSequence[]{
                AndroidUtilities.replaceTags((currentClass == SharedConfig.PERFORMANCE_CLASS_HIGH ? "**HIGH**" : "HIGH") + (trueClass == SharedConfig.PERFORMANCE_CLASS_HIGH ? " (measured)" : "")),
                AndroidUtilities.replaceTags((currentClass == SharedConfig.PERFORMANCE_CLASS_AVERAGE ? "**AVERAGE**" : "AVERAGE") + (trueClass == SharedConfig.PERFORMANCE_CLASS_AVERAGE ? " (measured)" : "")),
                AndroidUtilities.replaceTags((currentClass == SharedConfig.PERFORMANCE_CLASS_LOW ? "**LOW**" : "LOW") + (trueClass == SharedConfig.PERFORMANCE_CLASS_LOW ? " (measured)" : ""))
        }, (dialog, which) -> {
            int newClass = 2 - which;
            SharedConfig.overrideDevicePerformanceClass(newClass);
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showCustomInputHintDialog() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity(), getResourceProvider());
        builder.setTitle(tr("متن دلخواه کادر تایپ", "Custom input placeholder"));
        FrameLayout container = new FrameLayout(getParentActivity());
        EditTextBoldCursor editText = new EditTextBoldCursor(getParentActivity());
        editText.setTextSize(16);
        editText.setTextColor(Theme.getColor(Theme.key_dialogTextBlack, getResourceProvider()));
        editText.setHintTextColor(Theme.getColor(Theme.key_dialogTextHint, getResourceProvider()));
        editText.setLineColors(Theme.getColor(Theme.key_dialogInputField, getResourceProvider()), Theme.getColor(Theme.key_dialogInputFieldActivated, getResourceProvider()), Theme.getColor(Theme.key_text_RedBold, getResourceProvider()));
        editText.setHint(tr("مثلاً: Doxel یا پیام...", "e.g. Doxel or Message..."));
        editText.setSingleLine(true);
        editText.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        editText.setText(DoxelConfig.customInputHint);
        if (!TextUtils.isEmpty(DoxelConfig.customInputHint)) {
            editText.setSelection(DoxelConfig.customInputHint.length());
        }
        container.addView(editText, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, 0, 24, 8, 24, 8));
        builder.setView(container);
        builder.setPositiveButton(LocaleController.getString(R.string.OK), (d, w) -> {
            DoxelConfig.setCustomInputHint(editText.getText() != null ? editText.getText().toString() : "");
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNeutralButton(tr("پیش‌فرض", "Reset"), (d, w) -> {
            DoxelConfig.setCustomInputHint("");
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private void showBubbleRadiusDialog() {
        if (getParentActivity() == null) {
            return;
        }
        final int[] values = new int[]{6, 12, 17, 22};
        final CharSequence[] labels = new CharSequence[]{
                tr("کم (6dp)", "Compact (6dp)"),
                tr("متوسط (12dp)", "Medium (12dp)"),
                tr("پیش‌فرض (17dp)", "Default (17dp)"),
                tr("بسیار گرد (22dp)", "Rounded (22dp)")
        };
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity(), getResourceProvider());
        builder.setTitle(tr("گردی گوشه حباب پیام‌ها", "Message bubble radius"));
        builder.setItems(labels, (d, which) -> {
            SharedConfig.bubbleRadius = values[which];
            SharedConfig.saveConfig();
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }
}
