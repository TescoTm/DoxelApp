package org.telegram.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.graphics.ColorUtils;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DoxelConfig;
import org.telegram.messenger.DoxelGeminiClient;
import org.telegram.messenger.LiteMode;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessagesController;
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
import java.util.List;
import java.util.Locale;

public class DoxelSettingsActivity extends UniversalFragment {

    public static final int SECTION_HOME = 0;
    public static final int SECTION_GENERAL = 1;
    public static final int SECTION_APPEARANCE = 2;
    public static final int SECTION_FOLDERS = 3;
    public static final int SECTION_BOTTOM_TABS = 4;
    public static final int SECTION_PROFILE = 5;
    public static final int SECTION_CHATS = 6;
    public static final int SECTION_AI_EXP = 7;

    private static final int ID_CHANNEL = 1;
    private static final int ID_NAV_GENERAL = 2;
    private static final int ID_NAV_APPEARANCE = 3;
    private static final int ID_NAV_FOLDERS = 4;
    private static final int ID_NAV_BOTTOM_TABS = 5;
    private static final int ID_NAV_PROFILE = 6;
    private static final int ID_NAV_CHATS = 7;
    private static final int ID_NAV_AI_EXP = 8;

    // Profile & Accounts
    private static final int ID_PROFILE_FULL_COLOR = 20;
    private static final int ID_HIDE_PHONE = 21;
    private static final int ID_SHOW_COUNTRY = 22;
    private static final int ID_SHOW_ID_DC = 23;
    private static final int ID_ADD_ACCOUNT = 24;

    // General
    private static final int ID_SILENCE_NON_CONTACTS = 30;
    private static final int ID_DEFAULT_NOTIF_ICON = 31;
    private static final int ID_RESIDENT_NOTIF = 32;
    private static final int ID_IGNORE_MENTIONS = 33;
    private static final int ID_HIDE_STORIES = 34;
    private static final int ID_ARCHIVE_STORIES = 35;
    private static final int ID_SYSTEM_EMOJI = 36;
    private static final int ID_SYSTEM_FONTS = 37;
    private static final int ID_TABLET_MODE = 38;
    private static final int ID_DOWNLOAD_BOOST = 39;
    private static final int ID_UPLOAD_BOOST = 40;
    private static final int ID_SLOW_NETWORK = 41;
    private static final int ID_LOAD_ALL_DIALOGS = 42;
    private static final int ID_MUSIC_VOLUME_BOOST = 43;
    private static final int ID_MUSIC_VOLUME_LEVEL = 44;

    // Appearance
    private static final int ID_CENTER_TITLE = 50;
    private static final int ID_HIDE_SEARCH_BAR = 51;
    private static final int ID_SNOWFLAKES = 52;
    private static final int ID_ONEUI_SWITCH = 53;
    private static final int ID_DISABLE_DIVIDERS = 54;
    private static final int ID_IOS_SECTIONS = 55;
    private static final int ID_GLARE_EFFECTS = 56;
    private static final int ID_APP_ICON_LINK = 57;
    private static final int ID_CUSTOM_HEADER_TITLE = 58;
    private static final int ID_HEADER_TITLE_STYLE = 59;

    // Folders
    private static final int ID_HIDE_ALL_CHATS = 60;
    private static final int ID_HIDE_FOLDER_COUNTER = 61;
    private static final int ID_INCLUDE_MUTED_COUNTERS = 62;
    private static final int ID_FOLDER_TAB_STYLE = 63;
    private static final int ID_FOLDER_ADD_STROKE = 64;
    private static final int ID_FOLDER_NAME_TITLE = 65;
    private static final int ID_FOLDERS_AT_BOTTOM = 66;
    private static final int ID_CHAT_FOLDERS_SETUP = 67;

    // Bottom tabs organizer
    private static final int ID_SHOW_BOTTOM_TABS = 70;
    private static final int ID_SHOW_TABS_TITLES = 71;
    private static final int ID_ALWAYS_SEARCH_CHATS = 72;
    private static final int ID_TAB_NEWS = 73;
    private static final int ID_TAB_CHATS = 74;
    private static final int ID_TAB_CONTACTS = 75;
    private static final int ID_TAB_SETTINGS = 76;
    private static final int ID_TAB_CALLS = 77;
    private static final int ID_TAB_PROFILE = 78;
    private static final int ID_BOTTOM_TABS_RESET = 79;

    // Chats, Keyboard & Media
    private static final int ID_AUDIO_SOURCE = 80;
    private static final int ID_SUGGESTIONS_FIX = 81;
    private static final int ID_REPLACE_PUNCT = 82;
    private static final int ID_ROTATE_AVATAR_MUSIC = 83;
    private static final int ID_CUSTOM_INPUT_HINT = 84;
    private static final int ID_HIDE_SEND_AS = 85;
    private static final int ID_BUBBLE_RADIUS = 86;
    private static final int ID_MAX_VIDEO_QUALITY = 87;
    private static final int ID_DISABLE_TAIL = 88;
    private static final int ID_SHOW_SECONDS = 89;
    private static final int ID_HIDE_KBD_SCROLL = 90;
    private static final int ID_DISABLE_SWIPE_REPLY = 91;
    private static final int ID_DISABLE_NEXT_CHANNEL = 92;
    private static final int ID_CONFIRM_CALLS = 93;
    private static final int ID_VIDEO_MSG_SHAPES = 94;
    private static final int ID_VIDEO_MSG_DEFAULT_SHAPE = 95;

    // AI & Experimental
    private static final int ID_GEMINI_KEY = 100;
    private static final int ID_GEMINI_MODEL = 101;
    private static final int ID_GEMINI_FETCH_MODELS = 102;
    private static final int ID_GEMINI_PROMPT = 103;
    private static final int ID_GEMINI_TEMP = 104;
    private static final int ID_PERF_CLASS = 105;
    private static final int ID_HEAP_INFO = 106;
    private static final int ID_HEAP_CLEANUP = 107;
    private static final int ID_LOW_MEM_WARNING = 108;
    private static final int ID_POWER_BLUR = 109;

    private final int section;

    public DoxelSettingsActivity() {
        this(SECTION_HOME);
    }

    public DoxelSettingsActivity(int section) {
        this.section = section;
    }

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
        if (DoxelConfig.iosSections) {
            listView.setSections();
            listView.setSectionsDrawBackground(true);
        }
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
        switch (section) {
            case SECTION_GENERAL: return tr("تنظیمات عمومی", "General");
            case SECTION_APPEARANCE: return tr("ظاهر و رابط کاربری", "Appearance");
            case SECTION_FOLDERS: return tr("پوشه‌ها و تب‌ها", "Folders");
            case SECTION_BOTTOM_TABS: return tr("مدیریت تب‌های پایین", "Bottom tabs organizer");
            case SECTION_PROFILE: return tr("پروفایل و حساب‌ها", "Profile & Accounts");
            case SECTION_CHATS: return tr("چت‌ها، کیبورد و صدا", "Chats & Media");
            case SECTION_AI_EXP: return tr("هوش مصنوعی و عملکرد", "AI & Experimental");
            default: return tr("تنظیمات Doxel", "Doxel Settings");
        }
    }

    @Override
    protected void fillItems(ArrayList<UItem> items, UniversalAdapter adapter) {
        switch (section) {
            case SECTION_GENERAL:
                fillGeneral(items);
                break;
            case SECTION_APPEARANCE:
                fillAppearance(items);
                break;
            case SECTION_FOLDERS:
                fillFolders(items);
                break;
            case SECTION_BOTTOM_TABS:
                fillBottomTabs(items);
                break;
            case SECTION_PROFILE:
                fillProfile(items);
                break;
            case SECTION_CHATS:
                fillChats(items);
                break;
            case SECTION_AI_EXP:
                fillAiExperimental(items);
                break;
            default:
                fillHome(items);
                break;
        }
    }

    private void fillHome(ArrayList<UItem> items) {
        if (getContext() != null) {
            items.add(UItem.asCustom(createDoxelHeroBanner(getContext())));
        }
        items.add(UItem.asHeader(tr("دسته‌بندی تنظیمات Doxel", "Doxel Customization")));
        items.add(UItem.asButton(ID_NAV_GENERAL, R.drawable.msg_settings, tr("عمومی و همگام‌سازی (General)", "General"), tr("اعلان، استوری، لود کامل چت‌ها", "Notifications, Stories, Full Chat Sync")));
        items.add(UItem.asButton(ID_NAV_APPEARANCE, R.drawable.msg_theme, tr("ظاهر، اسم و تایپ (Appearance)", "Appearance"), tr("اسم هدر، فونت، شیشه، برف", "Header name, Style, Glare, Switches")));
        items.add(UItem.asButton(ID_NAV_FOLDERS, R.drawable.msg_folders, tr("پوشه‌ها (Folders)", "Folders"), tr("شمارنده، استایل، نمایش در پایین", "Position, Style, Counters")));
        items.add(UItem.asButton(ID_NAV_BOTTOM_TABS, R.drawable.msg_folders_private, tr("تب‌های پایین (جابجایی و نمایش)", "Bottom tabs organizer"), tr("کشیدن برای جابجایی، فعال/غیرفعال", "Drag to reorder & toggles")));
        items.add(UItem.asButton(ID_NAV_PROFILE, R.drawable.msg_addbot, tr("پروفایل و ۲۰ حساب کاربری", "Profile & 20 Accounts"), UserConfig.getActivatedAccountsCount() + " / " + UserConfig.MAX_ACCOUNT_COUNT));
        items.add(UItem.asButton(ID_NAV_CHATS, R.drawable.msg_stories_archive, tr("چت‌ها، کیبورد و صدا", "Chats, Keyboard & Media")));
        items.add(UItem.asButton(ID_PERF_CLASS, R.drawable.settings_power, tr("پرفورمنس و گرافیک (Performance)", "Performance Mode"), SharedConfig.performanceClassName(SharedConfig.getDevicePerformanceClass())));
        items.add(UItem.asButton(ID_NAV_AI_EXP, R.drawable.msg_bot, tr("هوش مصنوعی و حافظه (AI & Experimental)", "AI & Experimental"), DoxelConfig.geminiModelName));
        items.add(UItem.asShadow(tr("تمام امکانات شخصی‌سازی، عملکرد High/Medium/Low و هوش مصنوعی در بخش‌های مجزا برای دسترسی سریع‌تر دسته‌بندی شده‌اند.", "All customization, High/Medium/Low performance, bottom tabs and AI controls.")));

        items.add(UItem.asHeader(tr("منبع و کانال رسمی", "Official Source")));
        items.add(UItem.asButton(ID_CHANNEL, R.drawable.msg_channel, tr("کانال رسمی DoxelGram", "DoxelGram Channel"), "@" + DoxelConfig.CHANNEL_USERNAME));
        items.add(UItem.asShadow("DoxelApp • @" + DoxelConfig.CHANNEL_USERNAME));
    }

    private void fillGeneral(ArrayList<UItem> items) {
        items.add(UItem.asHeader(tr("همگام‌سازی و لود کامل چت‌ها (Chat Sync)", "Chat Sync")));
        items.add(UItem.asCheck(ID_LOAD_ALL_DIALOGS, tr("لود کامل تمام پیوی‌ها و چت‌ها (Load All PVs)", "Load all dialogs & private chats"))
                .setChecked(DoxelConfig.loadAllDialogs));
        items.add(UItem.asShadow(tr("بدون توقف روی ۱۰۰ یا ۴۰۰ چت اول، تمام پیوی‌ها و پیام‌های نخوانده به‌صورت تدریجی از سرور لود می‌شوند.", "Progressively syncs all dialogs and unread private chats beyond the 400-chat cap.")));

        items.add(UItem.asHeader(tr("اعلان‌ها (Notifications)", "Notifications")));
        items.add(UItem.asCheck(ID_SILENCE_NON_CONTACTS, tr("بی‌صدا کردن غیرمخاطبین (Silence non-contacts)", "Silence non-contacts"))
                .setChecked(DoxelConfig.silenceNonContacts));
        items.add(UItem.asCheck(ID_DEFAULT_NOTIF_ICON, tr("آیکون اعلان پیش‌فرض تلگرام", "Default notification icon (Telegram)"))
                .setChecked(DoxelConfig.defaultNotificationIcon));
        items.add(UItem.asCheck(ID_RESIDENT_NOTIF, tr("نمایش اعلان دائمی (Keep-Alive Service)", "Show a resident notification"))
                .setChecked(DoxelConfig.residentNotification));
        items.add(UItem.asCheck(ID_IGNORE_MENTIONS, tr("نادیده گرفتن منشن‌ها (Ignore Mentions)", "Ignore Mentions"))
                .setChecked(DoxelConfig.ignoreMentions));
        items.add(UItem.asShadow(tr("هنگام فعال بودن Keep-Alive، سرویس اعلان برای اتصال پایدارتر در پس‌زمینه باز می‌ماند.", "Keep-Alive maintains a minimal foreground service notification for background reliability.")));

        items.add(UItem.asHeader(tr("استوری‌ها (Stories)", "Stories")));
        items.add(UItem.asCheck(ID_HIDE_STORIES, tr("مخفی کردن استوری‌ها (Hide Stories locally)", "Hide Stories (locally)"))
                .setChecked(DoxelConfig.hideStories));
        items.add(UItem.asCheck(ID_ARCHIVE_STORIES, tr("آرشیو خودکار استوری‌ها (Archive stories)", "Archive stories"))
                .setChecked(DoxelConfig.archiveStories));
        items.add(UItem.asShadow(tr("با مخفی کردن استوری‌ها، ردیف استوری از لیست چت‌ها و پروفایل‌ها حذف می‌شود.", "Stories will disappear from your chats list and profiles.")));

        items.add(UItem.asHeader(tr("عملکرد و نمایش (Performance & UI)", "Performance & UI")));
        items.add(UItem.asButton(ID_PERF_CLASS, R.drawable.settings_power, tr("سطح عملکرد (Low / Average / High)", "Performance class"), SharedConfig.performanceClassName(SharedConfig.getDevicePerformanceClass())));
        items.add(UItem.asButton(ID_POWER_BLUR, R.drawable.msg_theme, tr("تنظیمات Blur، شیشه‌ای و مصرف باتری", "Power Saving & Liquid Glass")));
        items.add(UItem.asCheck(ID_SYSTEM_EMOJI, tr("استفاده از ایموجی سیستم (System emoji)", "System emoji"))
                .setChecked(SharedConfig.useSystemEmoji));
        items.add(UItem.asCheck(ID_SYSTEM_FONTS, tr("استفاده از فونت سیستم (System fonts)", "System fonts"))
                .setChecked(DoxelConfig.systemFonts));
        items.add(UItem.asButton(ID_TABLET_MODE, tr("حالت تبلت (Tablet mode)", "Tablet mode"), DoxelConfig.getTabletModeLabel(isFa())));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader(tr("صدا و موزیک (Audio & Music)", "Audio & Music")));
        items.add(UItem.asCheck(ID_MUSIC_VOLUME_BOOST, tr("تقویت صدای موزیک تا ۲۰۰٪ با کلید ولوم", "Music volume boost up to 200% via volume keys"))
                .setChecked(DoxelConfig.musicVolumeBoostEnabled));
        items.add(UItem.asButton(ID_MUSIC_VOLUME_LEVEL, tr("سطح تقویت صدای فعلی موزیک", "Current music volume boost"), DoxelConfig.musicVolumeGainPercent + "%"));
        items.add(UItem.asShadow(tr("وقتی صدای گوشی روی ۱۰۰٪ است و آهنگ پخش می‌شود، با فشردن کلید ولوم بالا صدا تا ۲۰۰٪ تقویت می‌شود و با ولوم پایین برمی‌گردد.", "When phone media volume is at 100%, pressing Volume Up boosts music up to 200% and Volume Down lowers it back.")));

        items.add(UItem.asHeader(tr("شبکه و سرعت انتقال (Network)", "Network")));
        items.add(UItem.asButton(ID_DOWNLOAD_BOOST, tr("افزایش سرعت دانلود (Download speed boost)", "Download speed boost"), DoxelConfig.getDownloadBoostLabel(isFa())));
        items.add(UItem.asCheck(ID_UPLOAD_BOOST, tr("افزایش سرعت آپلود (Upload speed boost)", "Upload speed boost"))
                .setChecked(DoxelConfig.uploadSpeedBoost));
        items.add(UItem.asCheck(ID_SLOW_NETWORK, tr("حالت اینترنت ضعیف (Slow network mode)", "Slow network mode"))
                .setChecked(DoxelConfig.slowNetworkMode));
        items.add(UItem.asShadow(tr("افزایش درخواست‌های هم‌زمان دانلود/آپلود به سرورهای تلگرام.", "Tunes concurrent chunk count and request concurrency for file transfers.")));
    }

    private void fillAppearance(ArrayList<UItem> items) {
        if (getContext() != null) {
            items.add(UItem.asCustom(createAppearancePreviewCard(getContext())));
        }
        items.add(UItem.asHeader(tr("برند، اسم و تایپ هدر (Name & Typography)", "Header Name & Style")));
        items.add(UItem.asButton(ID_CUSTOM_HEADER_TITLE, tr("اسم هدر صفحه چت‌ها", "Header custom name"),
                TextUtils.isEmpty(DoxelConfig.customHeaderTitle) ? "DoxelGram" : DoxelConfig.customHeaderTitle));
        items.add(UItem.asButton(ID_HEADER_TITLE_STYLE, tr("استایل و فونت اسم هدر", "Header typography style"),
                DoxelConfig.getHeaderTitleStyleLabel(isFa())));
        items.add(UItem.asCheck(ID_CENTER_TITLE, tr("وسط‌چین کردن عنوان هدر (Center title)", "Center title"))
                .setChecked(DoxelConfig.centerTitle));
        items.add(UItem.asCheck(ID_HIDE_SEARCH_BAR, tr("مخفی کردن نوار جستجو در لیست چت‌ها", "Hide search bar in chats"))
                .setChecked(DoxelConfig.hideSearchBarInChats));
        items.add(UItem.asCheck(ID_SNOWFLAKES, tr("بارش برف در هدر و پس‌زمینه چت (Snowflakes)", "Snowflakes"))
                .setChecked(DoxelConfig.snowflakes));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader(tr("ظاهر، شیشه و پرفورمنس (Visual & Glass)", "Appearance & Performance")));
        items.add(UItem.asButton(ID_GLARE_EFFECTS, tr("جلوه شیشه‌ای / نور (Glare effects)", "Glare effects"), DoxelConfig.getGlareEffectsLabel(isFa())));
        items.add(UItem.asButton(ID_PERF_CLASS, R.drawable.settings_power, tr("سطح پرفورمنس و گرافیک (High / Low)", "Performance tier"),
                SharedConfig.performanceClassName(SharedConfig.getDevicePerformanceClass())));
        items.add(UItem.asButton(ID_POWER_BLUR, tr("Blur، Liquid Glass و انیمیشن‌ها", "Blur, Liquid Glass & Animations")));
        items.add(UItem.asCheck(ID_ONEUI_SWITCH, tr("استایل سوییچ Samsung OneUI", "OneUI Switch Style"))
                .setChecked(DoxelConfig.oneUiSwitch));
        items.add(UItem.asCheck(ID_DISABLE_DIVIDERS, tr("حذف خطوط جداکننده لیست‌ها (Disable dividers)", "Disable dividers"))
                .setChecked(DoxelConfig.disableDividers));
        items.add(UItem.asCheck(ID_IOS_SECTIONS, tr("باکس‌های گرد سبک iOS (iOS-styled sections)", "iOS-styled sections"))
                .setChecked(DoxelConfig.iosSections));
        items.add(UItem.asButton(ID_APP_ICON_LINK, R.drawable.msg_theme, tr("تغییر تم و آیکون اپ", "App Theme & Icon")));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader(tr("زیربخش‌های ظاهری (Miscellaneous)", "Miscellaneous")));
        items.add(UItem.asButton(ID_NAV_PROFILE, R.drawable.msg_addbot, tr("پروفایل (Profile)", "Profile"), tr("رنگ گیفت، آیدی/DC، شماره", "Gift tint, ID/DC, hidden phone")));
        items.add(UItem.asButton(ID_NAV_FOLDERS, R.drawable.msg_folders, tr("پوشه‌ها (Folders)", "Folders"), tr("نمایش در پایین، استایل، شمارنده", "Bottom position, style, counters")));
        items.add(UItem.asButton(ID_NAV_BOTTOM_TABS, R.drawable.msg_folders_private, tr("تب‌های پایین (Bottom tabs organizer)", "Bottom tabs organizer"), tr("جابجایی با کشیدن و فعال/غیرفعال", "Drag to reorder & toggles")));
        items.add(UItem.asShadow(null));
    }

    private void fillFolders(ArrayList<UItem> items) {
        items.add(UItem.asHeader(tr("شخصی‌سازی تب پوشه‌ها", "Folder Tabs")));
        items.add(UItem.asCheck(ID_HIDE_ALL_CHATS, tr("مخفی کردن تب «همه چت‌ها»", "Hide \"All chats\" tab"))
                .setChecked(DoxelConfig.hideAllChatsTab));
        items.add(UItem.asCheck(ID_HIDE_FOLDER_COUNTER, tr("مخفی کردن شمارنده پیام‌ها روی تب‌ها", "Hide counter in tabs"))
                .setChecked(DoxelConfig.hideFolderCounter));
        items.add(UItem.asCheck(ID_INCLUDE_MUTED_COUNTERS, tr("شمارش چت‌های بی‌صدا در شمارنده تب‌ها", "Include muted chats in counters"))
                .setChecked(DoxelConfig.includeMutedInCounters));
        items.add(UItem.asButton(ID_FOLDER_TAB_STYLE, tr("استایل تب پوشه‌ها (Tab style)", "Tab style"), DoxelConfig.getFolderTabStyleLabel(isFa())));
        items.add(UItem.asCheck(ID_FOLDER_ADD_STROKE, tr("افزودن حاشیه دور تب‌ها (Add stroke)", "Add stroke"))
                .setChecked(DoxelConfig.folderAddStroke));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader(tr("موقعیت و عنوان (Layout)", "Layout")));
        items.add(UItem.asCheck(ID_FOLDER_NAME_TITLE, tr("نمایش نام پوشه به جای عنوان Doxel", "Folder name instead of \"Doxel\""))
                .setChecked(DoxelConfig.folderNameAsTitle));
        items.add(UItem.asCheck(ID_FOLDERS_AT_BOTTOM, tr("نمایش پوشه‌ها در پایین صفحه", "Show folders at the bottom"))
                .setChecked(DoxelConfig.showFoldersAtBottom));
        items.add(UItem.asShadow(tr("این قابلیت بدون محدودیت یا قفل نسخه PRO برای تمام کاربران باز است.", "Unlocked for everyone without PRO restrictions.")));

        items.add(UItem.asHeader(tr("مدیریت تلگرام", "Telegram")));
        items.add(UItem.asButton(ID_CHAT_FOLDERS_SETUP, R.drawable.msg_folders, tr("مدیریت پوشه‌های چت (Chat Folders)", "Chat Folders"), tr("مرتب‌سازی چت‌ها در پوشه‌ها", "Sort chats into folders")));
        items.add(UItem.asShadow(null));
    }

    private void fillBottomTabs(ArrayList<UItem> items) {
        boolean newsAllowed = MessagesController.getInstance(currentAccount).newsFeedAllowed();
        boolean callsShown = MessagesController.getInstance(currentAccount).callsTabShown();

        items.add(UItem.asHeader(tr("نوار تب‌های پایین صفحه (Tabs)", "Tabs")));
        items.add(UItem.asCheck(ID_SHOW_BOTTOM_TABS, tr("نمایش تب‌های پایین (Show tabs)", "Show tabs"))
                .setChecked(DoxelConfig.showBottomTabs));
        items.add(UItem.asShadow(tr("دابل‌تپ روی تب Chats پیام‌های ذخیره‌شده (Saved Messages) را باز می‌کند و دابل‌تپ روی Profile حساب کاربری را سوئیچ می‌کند.", "Double-tap Chats to open Saved Messages. Double-tap Profile (or Settings) to switch accounts.")));

        items.add(UItem.asHeader(tr("چیدمان تعاملی (Appearance & Order)", "Interactive Organizer")));
        if (getContext() != null) {
            items.add(UItem.asCustom(createBottomTabsOrganizerPreview(getContext(), newsAllowed, callsShown)));
        }
        items.add(UItem.asCheck(ID_SHOW_TABS_TITLES, tr("نمایش نام تب‌ها زیر آیکون (Show tabs titles)", "Show tabs titles"))
                .setChecked(DoxelConfig.showBottomTabsTitles));
        items.add(UItem.asShadow(tr("برای فعال یا غیرفعال کردن روی آیکون تب ضربه بزنید؛ برای جابجا کردن جای تب، انگشت را روی آن نگه دارید و به چپ یا راست بکشید.", "Tap to enable/disable, hold and drag left/right to reorder.")));

        items.add(UItem.asHeader(tr("تب‌های قابل نمایش (Tab Visibility)", "Visible Tabs")));
        items.add(UItem.asCheck(ID_TAB_NEWS, tr("نمایش تب اخبار (News)", "Show News tab"))
                .setChecked(DoxelConfig.isBottomTabEffectiveVisible("news", newsAllowed, callsShown)));
        items.add(UItem.asCheck(ID_TAB_CHATS, tr("نمایش تب چت‌ها (Chats)", "Show Chats tab"))
                .setChecked(DoxelConfig.isBottomTabEffectiveVisible("chats", newsAllowed, callsShown)));
        items.add(UItem.asCheck(ID_TAB_CONTACTS, tr("نمایش تب مخاطبین (Contacts)", "Show Contacts tab"))
                .setChecked(DoxelConfig.isBottomTabEffectiveVisible("contacts", newsAllowed, callsShown)));
        items.add(UItem.asCheck(ID_TAB_SETTINGS, tr("نمایش تب تنظیمات (Settings)", "Show Settings tab"))
                .setChecked(DoxelConfig.isBottomTabEffectiveVisible("settings", newsAllowed, callsShown)));
        items.add(UItem.asCheck(ID_TAB_CALLS, tr("نمایش تب تماس‌ها (Calls)", "Show Calls tab"))
                .setChecked(DoxelConfig.isBottomTabEffectiveVisible("calls", newsAllowed, callsShown)));
        items.add(UItem.asCheck(ID_TAB_PROFILE, tr("نمایش تب پروفایل (Profile)", "Show Profile tab"))
                .setChecked(DoxelConfig.isBottomTabEffectiveVisible("profile", newsAllowed, callsShown)));
        items.add(UItem.asButton(ID_BOTTOM_TABS_RESET, R.drawable.msg_reset, tr("بازنشانی ترتیب پیش‌فرض تب‌ها", "Reset default tab order")));
        items.add(UItem.asShadow(null));

        items.add(UItem.asHeader(tr("عملکرد جستجو (Actions)", "Actions")));
        items.add(UItem.asCheck(ID_ALWAYS_SEARCH_CHATS, tr("جستجو همیشه در چت‌ها باز شود", "Always search in chats"))
                .setChecked(DoxelConfig.alwaysSearchInChats));
        items.add(UItem.asShadow(null));
    }

    private void fillProfile(ArrayList<UItem> items) {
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
                tr("افزودن حساب کاربری (Add Account)", "Add Account"),
                UserConfig.getActivatedAccountsCount() + " / " + UserConfig.MAX_ACCOUNT_COUNT
        ));
        items.add(UItem.asShadow(tr("تا ۲۰ حساب کاربری پشتیبانی می‌شوند و صفحه پروفایل کل رنگ تم/گیفت کاربر را می‌گیرد.", "Up to 20 accounts supported. Profiles adopt each user's gift/profile theme.")));
    }

    private void fillChats(ArrayList<UItem> items) {
        items.add(UItem.asHeader(tr("شخصی‌سازی چت، کیبورد و صدا", "Chats, Keyboard & Media")));
        items.add(UItem.asButton(ID_AUDIO_SOURCE, tr("منبع صدای میکروفون (Audio Source)", "Microphone Audio Source"), DoxelConfig.getAudioSourceLabel()));
        items.add(UItem.asCheck(ID_SUGGESTIONS_FIX, tr("تثبیت پیشنهادات کیبورد (EditTextSuggestionsFix)", "EditTextSuggestionsFix"))
                .setChecked(DoxelConfig.editTextSuggestionsFix));
        items.add(UItem.asCheck(ID_REPLACE_PUNCT, tr("تبدیل خودکار -- به خط تیره (Replace punctuation)", "Replace punctuation marks (-- -> —)"))
                .setChecked(DoxelConfig.replacePunctuationMarks));
        items.add(UItem.asCheck(ID_ROTATE_AVATAR_MUSIC, tr("حرکت آواتار کانال هنگام پخش آهنگ", "Animate avatar when music plays"))
                .setChecked(DoxelConfig.rotateAvatarOnMusic));
        items.add(UItem.asButton(ID_CUSTOM_INPUT_HINT, tr("متن کادر تایپ پیام", "Message input placeholder"),
                TextUtils.isEmpty(DoxelConfig.customInputHint) ? tr("پیش‌فرض", "Default") : DoxelConfig.customInputHint));
        items.add(UItem.asCheck(ID_HIDE_SEND_AS, tr("مخفی کردن دکمه ارسال با نام کانال", "Hide Send-as-Channel button"))
                .setChecked(DoxelConfig.hideSendAsChannel));
        items.add(UItem.asButton(ID_BUBBLE_RADIUS, tr("گردی گوشه حباب پیام‌ها", "Message bubble radius"), SharedConfig.bubbleRadius + "dp"));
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
        items.add(UItem.asCheck(ID_VIDEO_MSG_SHAPES, tr("اشکال ویدیومسیج و دوربین دوتایی (۴ مدل)", "Video message shapes & dual camera (4 shapes)"))
                .setChecked(DoxelConfig.videoMessageShapesEnabled));
        items.add(UItem.asButton(ID_VIDEO_MSG_DEFAULT_SHAPE, tr("شکل پیش‌فرض ویدیومسیج", "Default video message shape"), DoxelConfig.getVideoMessageShapeLabel(isFa())));
        items.add(UItem.asShadow(tr("با فعال بودن این گزینه، حین ضبط ویدیومسیج می‌توانید بین دایره، قلب، شش‌ضلعی و مربع گرد انتخاب کنید.", "When enabled, choose Circle, Heart, Hexagon, or Squircle while recording video messages.")));
    }

    private void fillAiExperimental(ArrayList<UItem> items) {
        items.add(UItem.asHeader(tr("هوش مصنوعی و مدل‌ها (Gemini AI)", "AI & Models (Gemini AI)")));
        items.add(UItem.asButton(ID_GEMINI_KEY, tr("کلید API جمینی", "Gemini API Key"),
                TextUtils.isEmpty(DoxelConfig.geminiApiKey) ? tr("تنظیم نشده", "Not set") : "••••••••" + DoxelConfig.geminiApiKey.substring(Math.max(0, DoxelConfig.geminiApiKey.length() - 4))));
        items.add(UItem.asButton(ID_GEMINI_MODEL, tr("مدل فعال هوش مصنوعی", "Active AI Model"), DoxelConfig.geminiModelName));
        items.add(UItem.asButton(ID_GEMINI_FETCH_MODELS, R.drawable.msg_bot, tr("دریافت لیست مدل‌های زنده از API", "Fetch live Gemini models")));
        items.add(UItem.asButton(ID_GEMINI_PROMPT, tr("دستور سیستم (System Prompt)", "System Prompt"),
                TextUtils.isEmpty(DoxelConfig.geminiSystemPrompt) ? tr("پیش‌فرض", "Default") : DoxelConfig.geminiSystemPrompt));
        items.add(UItem.asButton(ID_GEMINI_TEMP, tr("دمای خلاقیت مدل (Temperature)", "Model Temperature"),
                String.format(Locale.US, "%.1f", DoxelConfig.geminiTemperature / 10f)));
        items.add(UItem.asShadow(tr("با تنظیم کلید API، گزینه‌های «پرسش از جمینی» و «خلاصه‌سازی با جمینی» در منوی پیام‌های چت فعال می‌شوند.", "When API key is set, Ask Gemini and Summarize options appear in message menus.")));

        items.add(UItem.asHeader(tr("عملکرد، حافظه و آزمایشی (Experimental)", "Performance, Memory & Experimental")));
        items.add(UItem.asButton(ID_PERF_CLASS, tr("کلاس عملکرد سخت‌افزار", "Force performance class"),
                SharedConfig.performanceClassName(SharedConfig.getDevicePerformanceClass())));
        items.add(UItem.asButton(ID_HEAP_INFO, tr("مصرف حافظه رم (Heap Info)", "Heap info"), DoxelConfig.getHeapSummary()));
        items.add(UItem.asButton(ID_HEAP_CLEANUP, R.drawable.msg_clear, tr("پاکسازی فوری حافظه (Cleanup heap)", "Cleanup heap")));
        items.add(UItem.asCheck(ID_LOW_MEM_WARNING, tr("بهینه‌سازی هشدار کمبود رم", "Low Memory Warning"))
                .setChecked(DoxelConfig.lowMemoryWarning));
        items.add(UItem.asButton(ID_POWER_BLUR, R.drawable.settings_power, tr("تنظیمات Blur، Liquid Glass و انیمیشن‌ها", "Blur, Liquid Glass & Animations")));
        items.add(UItem.asShadow(null));
    }

    @Override
    protected void onClick(UItem item, View view, int position, float x, float y) {
        switch (item.id) {
            case ID_CHANNEL:
                Browser.openUrl(getContext(), DoxelConfig.CHANNEL_URL);
                return;
            case ID_NAV_GENERAL:
                presentFragment(new DoxelSettingsActivity(SECTION_GENERAL));
                return;
            case ID_NAV_APPEARANCE:
                presentFragment(new DoxelSettingsActivity(SECTION_APPEARANCE));
                return;
            case ID_NAV_FOLDERS:
                presentFragment(new DoxelSettingsActivity(SECTION_FOLDERS));
                return;
            case ID_NAV_BOTTOM_TABS:
                presentFragment(new DoxelSettingsActivity(SECTION_BOTTOM_TABS));
                return;
            case ID_NAV_PROFILE:
                presentFragment(new DoxelSettingsActivity(SECTION_PROFILE));
                return;
            case ID_NAV_CHATS:
                presentFragment(new DoxelSettingsActivity(SECTION_CHATS));
                return;
            case ID_NAV_AI_EXP:
                presentFragment(new DoxelSettingsActivity(SECTION_AI_EXP));
                return;

            // Profile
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

            // General
            case ID_LOAD_ALL_DIALOGS:
                DoxelConfig.setBoolean("loadAllDialogs", !DoxelConfig.loadAllDialogs);
                if (DoxelConfig.loadAllDialogs) {
                    BulletinFactory.of(this).createSimpleBulletin(R.raw.done, tr("در بازگشت به چت‌ها، تمام پیوی‌ها به‌صورت خودکار لود می‌شوند.", "All private chats will sync progressively.")).show();
                }
                break;
            case ID_SILENCE_NON_CONTACTS:
                DoxelConfig.setBoolean("silenceNonContacts", !DoxelConfig.silenceNonContacts);
                break;
            case ID_DEFAULT_NOTIF_ICON:
                DoxelConfig.setBoolean("defaultNotificationIcon", !DoxelConfig.defaultNotificationIcon);
                break;
            case ID_RESIDENT_NOTIF:
                DoxelConfig.setBoolean("residentNotification", !DoxelConfig.residentNotification);
                break;
            case ID_IGNORE_MENTIONS:
                DoxelConfig.setBoolean("ignoreMentions", !DoxelConfig.ignoreMentions);
                break;
            case ID_HIDE_STORIES:
                DoxelConfig.setBoolean("hideStories", !DoxelConfig.hideStories);
                break;
            case ID_ARCHIVE_STORIES:
                DoxelConfig.setBoolean("archiveStories", !DoxelConfig.archiveStories);
                break;
            case ID_SYSTEM_EMOJI:
                SharedConfig.toggleUseSystemEmoji();
                break;
            case ID_SYSTEM_FONTS:
                DoxelConfig.setBoolean("systemFonts", !DoxelConfig.systemFonts);
                BulletinFactory.of(this).createSimpleBulletin(R.raw.info, tr("برای اعمال کامل فونت، برنامه را یک بار ببندید و باز کنید.", "Restart app to apply font across all screens.")).show();
                break;
            case ID_TABLET_MODE:
                showIntChoiceDialog(tr("حالت تبلت (Tablet mode)", "Tablet mode"), new String[]{
                        tr("خودکار (Auto)", "Auto"),
                        tr("همیشه فعال (On)", "On"),
                        tr("غیرفعال (Off)", "Off")
                }, which -> DoxelConfig.setInt("tabletMode", which));
                return;
            case ID_DOWNLOAD_BOOST:
                showIntChoiceDialog(tr("افزایش سرعت دانلود", "Download speed boost"), new String[]{
                        tr("خاموش (Off)", "Off"),
                        tr("سریع (Normal)", "Fast"),
                        tr("حداکثری (Extreme)", "Extreme")
                }, which -> DoxelConfig.setInt("downloadSpeedBoost", which));
                return;
            case ID_MUSIC_VOLUME_BOOST:
                DoxelConfig.setBoolean("musicVolumeBoostEnabled", !DoxelConfig.musicVolumeBoostEnabled);
                org.telegram.messenger.MediaController.getInstance().applyMusicVolumeBoost();
                break;
            case ID_MUSIC_VOLUME_LEVEL:
                showIntChoiceDialog(tr("سطح تقویت صدای موزیک", "Music volume boost"), new String[]{
                        "100% (" + tr("عادی", "Normal") + ")",
                        "120%",
                        "140%",
                        "160%",
                        "180%",
                        "200% (" + tr("حداکثر", "Max") + ")"
                }, which -> {
                    DoxelConfig.musicVolumeBoostEnabled = true;
                    DoxelConfig.setBoolean("musicVolumeBoostEnabled", true);
                    DoxelConfig.musicVolumeGainPercent = 100 + which * 20;
                    org.telegram.messenger.MediaController.getInstance().applyMusicVolumeBoost();
                });
                return;
            case ID_UPLOAD_BOOST:
                DoxelConfig.setBoolean("uploadSpeedBoost", !DoxelConfig.uploadSpeedBoost);
                break;
            case ID_SLOW_NETWORK:
                DoxelConfig.setBoolean("slowNetworkMode", !DoxelConfig.slowNetworkMode);
                break;

            // Appearance
            case ID_CUSTOM_HEADER_TITLE:
                showTextConfigDialog(
                        tr("اسم هدر صفحه چت‌ها", "Header custom name"),
                        DoxelConfig.customHeaderTitle,
                        "DoxelGram",
                        val -> DoxelConfig.setString("customHeaderTitle", TextUtils.isEmpty(val) ? "DoxelGram" : val),
                        true
                );
                return;
            case ID_HEADER_TITLE_STYLE:
                showIntChoiceDialog(tr("استایل و فونت اسم هدر", "Header typography style"), new String[]{
                        tr("بولد مدرن (Doxel Bold)", "Doxel Bold"),
                        tr("رنگی مدرن (Accent Bold)", "Accent Bold"),
                        tr("تایپ فنی (Monospace)", "Monospace"),
                        tr("کلاسیک (Serif)", "Classic Serif"),
                        tr("لوگوی تلگرام (Logo)", "Telegram Logo")
                }, which -> DoxelConfig.setInt("headerTitleStyle", which));
                return;
            case ID_CENTER_TITLE:
                DoxelConfig.setBoolean("centerTitle", !DoxelConfig.centerTitle);
                if (simpleActionBar != null) {
                    simpleActionBar.requestLayout();
                }
                break;
            case ID_HIDE_SEARCH_BAR:
                DoxelConfig.setBoolean("hideSearchBarInChats", !DoxelConfig.hideSearchBarInChats);
                break;
            case ID_SNOWFLAKES:
                DoxelConfig.setBoolean("snowflakes", !DoxelConfig.snowflakes);
                if (simpleActionBar != null) simpleActionBar.invalidate();
                if (contentView != null) contentView.invalidate();
                break;
            case ID_ONEUI_SWITCH:
                DoxelConfig.setBoolean("oneUiSwitch", !DoxelConfig.oneUiSwitch);
                break;
            case ID_DISABLE_DIVIDERS:
                DoxelConfig.setBoolean("disableDividers", !DoxelConfig.disableDividers);
                Theme.applyCommonTheme();
                break;
            case ID_IOS_SECTIONS:
                DoxelConfig.setBoolean("iosSections", !DoxelConfig.iosSections);
                BulletinFactory.of(this).createSimpleBulletin(R.raw.info, tr("در باز کردن مجدد صفحه اعمال می‌شود.", "Applies on reopen.")).show();
                break;
            case ID_GLARE_EFFECTS:
                showIntChoiceDialog(tr("جلوه شیشه‌ای (Glare effects)", "Glare effects"), new String[]{
                        tr("پیش‌فرض (Default)", "Default"),
                        tr("ملایم (Subtle)", "Subtle"),
                        tr("خاموش (Disabled)", "Disabled")
                }, which -> DoxelConfig.setInt("glareEffects", which));
                return;
            case ID_APP_ICON_LINK:
                presentFragment(new ThemeActivity(ThemeActivity.THEME_TYPE_BASIC));
                return;

            // Folders
            case ID_HIDE_ALL_CHATS:
                DoxelConfig.setBoolean("hideAllChatsTab", !DoxelConfig.hideAllChatsTab);
                break;
            case ID_HIDE_FOLDER_COUNTER:
                DoxelConfig.setBoolean("hideFolderCounter", !DoxelConfig.hideFolderCounter);
                break;
            case ID_INCLUDE_MUTED_COUNTERS:
                DoxelConfig.setBoolean("includeMutedInCounters", !DoxelConfig.includeMutedInCounters);
                break;
            case ID_FOLDER_TAB_STYLE:
                showIntChoiceDialog(tr("استایل تب پوشه‌ها", "Folder Tab Style"), new String[]{
                        tr("پیش‌فرض (Default)", "Default"),
                        tr("کپسولی (Rounded Pill)", "Rounded Pill"),
                        tr("ساده (Minimal)", "Minimal"),
                        tr("فشرده (Compact)", "Compact")
                }, which -> DoxelConfig.setInt("folderTabStyle", which));
                return;
            case ID_FOLDER_ADD_STROKE:
                DoxelConfig.setBoolean("folderAddStroke", !DoxelConfig.folderAddStroke);
                break;
            case ID_FOLDER_NAME_TITLE:
                DoxelConfig.setBoolean("folderNameAsTitle", !DoxelConfig.folderNameAsTitle);
                break;
            case ID_FOLDERS_AT_BOTTOM:
                DoxelConfig.setBoolean("showFoldersAtBottom", !DoxelConfig.showFoldersAtBottom);
                break;
            case ID_CHAT_FOLDERS_SETUP:
                presentFragment(new FiltersSetupActivity());
                return;

            // Bottom Tabs
            case ID_SHOW_BOTTOM_TABS:
                DoxelConfig.setBoolean("showBottomTabs", !DoxelConfig.showBottomTabs);
                break;
            case ID_SHOW_TABS_TITLES:
                DoxelConfig.setBoolean("showBottomTabsTitles", !DoxelConfig.showBottomTabsTitles);
                break;
            case ID_ALWAYS_SEARCH_CHATS:
                DoxelConfig.setBoolean("alwaysSearchInChats", !DoxelConfig.alwaysSearchInChats);
                break;
            case ID_TAB_NEWS:
                toggleBottomTab("news");
                break;
            case ID_TAB_CHATS:
                toggleBottomTab("chats");
                break;
            case ID_TAB_CONTACTS:
                toggleBottomTab("contacts");
                break;
            case ID_TAB_SETTINGS:
                toggleBottomTab("settings");
                break;
            case ID_TAB_CALLS:
                toggleBottomTab("calls");
                break;
            case ID_TAB_PROFILE:
                toggleBottomTab("profile");
                break;
            case ID_BOTTOM_TABS_RESET:
                DoxelConfig.setString("bottomTabsOrder", DoxelConfig.DEFAULT_BOTTOM_TABS_ORDER);
                DoxelConfig.setBoolean("bottomTabsCustomVisibility", false);
                DoxelConfig.setBoolean("tabShowNews", true);
                DoxelConfig.setBoolean("tabShowChats", true);
                DoxelConfig.setBoolean("tabShowContacts", true);
                DoxelConfig.setBoolean("tabShowSettings", true);
                DoxelConfig.setBoolean("tabShowCalls", true);
                DoxelConfig.setBoolean("tabShowProfile", true);
                BulletinFactory.of(this).createSimpleBulletin(R.raw.done, tr("ترتیب و نمایش تب‌ها به حالت پیش‌فرض برگشت.", "Bottom tabs reset to default.")).show();
                break;

            // AI & Experimental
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

            // Chats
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
            case ID_VIDEO_MSG_SHAPES:
                DoxelConfig.setBoolean("videoMessageShapesEnabled", !DoxelConfig.videoMessageShapesEnabled);
                break;
            case ID_VIDEO_MSG_DEFAULT_SHAPE:
                showIntChoiceDialog(tr("شکل پیش‌فرض ویدیومسیج", "Default Video Message Shape"), new String[]{
                        tr("دایره (Circle)", "Circle"),
                        tr("قلب (Heart)", "Heart"),
                        tr("شش‌ضلعی (Hexagon)", "Hexagon"),
                        tr("مربع گرد (Squircle)", "Squircle")
                }, DoxelConfig::setVideoMessageShape);
                return;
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

    private interface IntConsumer {
        void accept(int value);
    }

    private void showIntChoiceDialog(String title, String[] labels, IntConsumer onSelect) {
        if (getParentActivity() == null) return;
        new AlertDialog.Builder(getParentActivity(), getResourceProvider())
                .setTitle(title)
                .setItems(labels, (d, which) -> {
                    onSelect.accept(which);
                    if (listView != null && listView.adapter != null) {
                        listView.adapter.update(true);
                    }
                })
                .setNegativeButton(LocaleController.getString(R.string.Cancel), null)
                .show();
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

    private void toggleBottomTab(String key) {
        boolean newsAllowed = MessagesController.getInstance(currentAccount).newsFeedAllowed();
        boolean callsShown = MessagesController.getInstance(currentAccount).callsTabShown();
        DoxelConfig.ensureCustomTabsVisibilityInitialized(newsAllowed, callsShown);
        boolean next = !DoxelConfig.isBottomTabVisible(key);
        if (!next && "chats".equals(key)) {
            int visibleCount = 0;
            for (String k : DoxelConfig.getBottomTabsOrderList()) {
                if (DoxelConfig.isBottomTabVisible(k)) visibleCount++;
            }
            if (visibleCount <= 1) {
                BulletinFactory.of(this).createSimpleBulletin(R.raw.info, tr("حداقل یک تب باید فعال بماند.", "At least one tab must remain visible.")).show();
                return;
            }
        }
        DoxelConfig.setBottomTabVisible(key, next);
    }

    private void showPerformanceClassDialog() {
        if (getParentActivity() == null) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getParentActivity(), getResourceProvider());
        builder.setTitle(tr("سطح پرفورمنس و گرافیک", "Performance Class"));
        int currentClass = SharedConfig.getDevicePerformanceClass();
        int trueClass = SharedConfig.measureDevicePerformanceClass();
        builder.setItems(new CharSequence[]{
                AndroidUtilities.replaceTags((currentClass == SharedConfig.PERFORMANCE_CLASS_HIGH ? "**HIGH**" : "HIGH") + (trueClass == SharedConfig.PERFORMANCE_CLASS_HIGH ? " (measured)" : "")),
                AndroidUtilities.replaceTags((currentClass == SharedConfig.PERFORMANCE_CLASS_AVERAGE ? "**AVERAGE**" : "AVERAGE") + (trueClass == SharedConfig.PERFORMANCE_CLASS_AVERAGE ? " (measured)" : "")),
                AndroidUtilities.replaceTags((currentClass == SharedConfig.PERFORMANCE_CLASS_LOW ? "**LOW**" : "LOW") + (trueClass == SharedConfig.PERFORMANCE_CLASS_LOW ? " (measured)" : "")),
                tr("تنظیمات Power Saving / Liquid Glass", "Open Power Saving & Liquid Glass")
        }, (dialog, which) -> {
            if (which == 3) {
                presentFragment(new LiteModeSettingsActivity());
                return;
            }
            int newClass = 2 - which;
            SharedConfig.overrideDevicePerformanceClass(newClass);
            int preset = newClass == SharedConfig.PERFORMANCE_CLASS_HIGH ? LiteMode.PRESET_HIGH
                    : (newClass == SharedConfig.PERFORMANCE_CLASS_AVERAGE ? LiteMode.PRESET_MEDIUM : LiteMode.PRESET_LOW);
            MessagesController.getGlobalMainSettings().edit().putInt("lite_mode6", preset).apply();
            LiteMode.loadPreference();
            if (listView != null && listView.adapter != null) {
                listView.adapter.update(true);
            }
            BulletinFactory.of(this).createSimpleBulletin(R.raw.done, tr("پرفورمنس روی " + SharedConfig.performanceClassName(newClass) + " تنظیم شد", "Performance set to " + SharedConfig.performanceClassName(newClass))).show();
        });
        builder.setNegativeButton(LocaleController.getString(R.string.Cancel), null);
        showDialog(builder.create());
    }

    private View createDoxelHeroBanner(Context context) {
        FrameLayout wrapper = new FrameLayout(context);
        wrapper.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(10), AndroidUtilities.dp(16), AndroidUtilities.dp(4));

        int accent = Theme.getColor(Theme.key_featuredStickers_addButton, getResourceProvider());
        int surface = Theme.getColor(Theme.key_windowBackgroundWhite, getResourceProvider());
        int textPrimary = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, getResourceProvider());
        int textSecondary = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, getResourceProvider());

        LinearLayout card = new LinearLayout(context);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(14), AndroidUtilities.dp(16), AndroidUtilities.dp(14));
        GradientDrawable bg = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        ColorUtils.blendARGB(surface, accent, 0.18f),
                        ColorUtils.blendARGB(surface, accent, 0.06f)
                }
        );
        bg.setCornerRadius(AndroidUtilities.dp(18));
        bg.setStroke(AndroidUtilities.dp(1), ColorUtils.setAlphaComponent(accent, 90));
        card.setBackground(bg);

        LinearLayout topRow = new LinearLayout(context);
        topRow.setOrientation(LinearLayout.HORIZONTAL);
        topRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView titleTv = new TextView(context);
        titleTv.setText("DoxelGram");
        titleTv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 19);
        titleTv.setTypeface(AndroidUtilities.bold());
        titleTv.setTextColor(textPrimary);
        topRow.addView(titleTv, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f));

        TextView perfBadge = new TextView(context);
        perfBadge.setText(SharedConfig.performanceClassName(SharedConfig.getDevicePerformanceClass()));
        perfBadge.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 11);
        perfBadge.setTypeface(AndroidUtilities.bold());
        perfBadge.setTextColor(accent);
        perfBadge.setPadding(AndroidUtilities.dp(10), AndroidUtilities.dp(4), AndroidUtilities.dp(10), AndroidUtilities.dp(4));
        GradientDrawable badgeBg = new GradientDrawable();
        badgeBg.setColor(ColorUtils.setAlphaComponent(accent, 32));
        badgeBg.setCornerRadius(AndroidUtilities.dp(12));
        badgeBg.setStroke(AndroidUtilities.dp(1), ColorUtils.setAlphaComponent(accent, 90));
        perfBadge.setBackground(badgeBg);
        perfBadge.setOnClickListener(v -> showPerformanceClassDialog());
        topRow.addView(perfBadge, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));
        card.addView(topRow, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        TextView subTv = new TextView(context);
        subTv.setText(String.format(Locale.US, "%s • %d/%d %s • %s",
                TextUtils.isEmpty(DoxelConfig.customHeaderTitle) ? "DoxelGram" : DoxelConfig.customHeaderTitle,
                UserConfig.getActivatedAccountsCount(),
                UserConfig.MAX_ACCOUNT_COUNT,
                tr("حساب", "Accounts"),
                DoxelConfig.geminiModelName));
        subTv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13);
        subTv.setTextColor(textSecondary);
        subTv.setPadding(0, AndroidUtilities.dp(6), 0, 0);
        card.addView(subTv, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        wrapper.addView(card, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        return wrapper;
    }

    private View createAppearancePreviewCard(Context context) {
        FrameLayout wrapper = new FrameLayout(context);
        wrapper.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(8), AndroidUtilities.dp(16), AndroidUtilities.dp(8));

        int accent = Theme.getColor(Theme.key_featuredStickers_addButton, getResourceProvider());
        int surface = Theme.getColor(Theme.key_windowBackgroundWhite, getResourceProvider());
        int textPrimary = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, getResourceProvider());
        int textSecondary = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, getResourceProvider());

        LinearLayout container = new LinearLayout(context);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(AndroidUtilities.dp(14), AndroidUtilities.dp(12), AndroidUtilities.dp(14), AndroidUtilities.dp(12));
        GradientDrawable containerBg = new GradientDrawable();
        containerBg.setColor(ColorUtils.blendARGB(surface, accent, 0.08f));
        containerBg.setCornerRadius(AndroidUtilities.dp(18));
        if (DoxelConfig.glareEffects != 2) {
            int strokeAlpha = DoxelConfig.glareEffects == 1 ? 45 : 95;
            containerBg.setStroke(AndroidUtilities.dp(1), ColorUtils.setAlphaComponent(0xFFFFFFFF, strokeAlpha));
        }
        container.setBackground(containerBg);

        // Header bar preview pill
        LinearLayout headerPill = new LinearLayout(context);
        headerPill.setOrientation(LinearLayout.HORIZONTAL);
        headerPill.setGravity(Gravity.CENTER_VERTICAL);
        headerPill.setPadding(AndroidUtilities.dp(14), AndroidUtilities.dp(9), AndroidUtilities.dp(14), AndroidUtilities.dp(9));
        GradientDrawable pillBg = new GradientDrawable();
        pillBg.setColor(ColorUtils.setAlphaComponent(surface, 220));
        pillBg.setCornerRadius(AndroidUtilities.dp(22));
        if (DoxelConfig.glareEffects != 2) {
            pillBg.setStroke(AndroidUtilities.dp(1), ColorUtils.setAlphaComponent(accent, DoxelConfig.glareEffects == 1 ? 50 : 110));
        }
        headerPill.setBackground(pillBg);

        TextView previewTitle = new TextView(context);
        String hdrName = DoxelConfig.headerTitleStyle == 4
                ? "Telegram"
                : (TextUtils.isEmpty(DoxelConfig.customHeaderTitle) ? "DoxelGram" : DoxelConfig.customHeaderTitle);
        previewTitle.setText(hdrName + (DoxelConfig.snowflakes ? " ❄" : ""));
        previewTitle.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 15);
        previewTitle.setTextColor(DoxelConfig.headerTitleStyle == 1 ? accent : textPrimary);
        if (DoxelConfig.headerTitleStyle == 2) {
            previewTitle.setTypeface(Typeface.create(Typeface.MONOSPACE, Typeface.BOLD));
        } else if (DoxelConfig.headerTitleStyle == 3) {
            previewTitle.setTypeface(Typeface.create(Typeface.SERIF, Typeface.BOLD));
        } else {
            previewTitle.setTypeface(AndroidUtilities.bold());
        }
        previewTitle.setGravity(DoxelConfig.centerTitle ? Gravity.CENTER : Gravity.START);
        headerPill.addView(previewTitle, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f));

        TextView styleChip = new TextView(context);
        styleChip.setText(DoxelConfig.getGlareEffectsLabel(isFa()));
        styleChip.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 11);
        styleChip.setTextColor(textSecondary);
        headerPill.addView(styleChip, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));
        container.addView(headerPill, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));

        // Sample message input pill
        LinearLayout inputPill = new LinearLayout(context);
        inputPill.setOrientation(LinearLayout.HORIZONTAL);
        inputPill.setGravity(Gravity.CENTER_VERTICAL);
        inputPill.setPadding(AndroidUtilities.dp(12), AndroidUtilities.dp(8), AndroidUtilities.dp(12), AndroidUtilities.dp(8));
        GradientDrawable inputBg = new GradientDrawable();
        inputBg.setColor(ColorUtils.setAlphaComponent(surface, 200));
        inputBg.setCornerRadius(AndroidUtilities.dp(Math.max(8, SharedConfig.bubbleRadius)));
        if (DoxelConfig.glareEffects != 2) {
            inputBg.setStroke(AndroidUtilities.dp(1), ColorUtils.setAlphaComponent(0xFFFFFFFF, DoxelConfig.glareEffects == 1 ? 35 : 75));
        }
        inputPill.setBackground(inputBg);

        ImageView attachIcon = new ImageView(context);
        attachIcon.setImageResource(R.drawable.msg_input_attach2);
        attachIcon.setColorFilter(textSecondary);
        inputPill.addView(attachIcon, LayoutHelper.createLinear(20, 20, Gravity.CENTER_VERTICAL, 0, 0, 8, 0));

        TextView hintTv = new TextView(context);
        hintTv.setText(TextUtils.isEmpty(DoxelConfig.customInputHint) ? LocaleController.getString(R.string.Message) : DoxelConfig.customInputHint);
        hintTv.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 14);
        hintTv.setTextColor(textSecondary);
        inputPill.addView(hintTv, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f));

        ImageView micIcon = new ImageView(context);
        micIcon.setImageResource(R.drawable.msg_voicechat);
        micIcon.setColorFilter(accent);
        inputPill.addView(micIcon, LayoutHelper.createLinear(20, 20, Gravity.CENTER_VERTICAL, 8, 0, 0, 0));

        LinearLayout.LayoutParams inputLp = LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT);
        inputLp.topMargin = AndroidUtilities.dp(8);
        container.addView(inputPill, inputLp);

        wrapper.addView(container, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        return wrapper;
    }

    private View createBottomTabsOrganizerPreview(Context context, boolean newsAllowed, boolean callsShown) {
        FrameLayout wrapper = new FrameLayout(context);
        wrapper.setPadding(AndroidUtilities.dp(16), AndroidUtilities.dp(10), AndroidUtilities.dp(16), AndroidUtilities.dp(6));

        int accent = Theme.getColor(Theme.key_featuredStickers_addButton, getResourceProvider());
        int surface = Theme.getColor(Theme.key_windowBackgroundWhite, getResourceProvider());
        int textPrimary = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, getResourceProvider());
        int textSecondary = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText, getResourceProvider());

        LinearLayout bar = new LinearLayout(context);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(AndroidUtilities.dp(6), AndroidUtilities.dp(6), AndroidUtilities.dp(6), AndroidUtilities.dp(6));
        GradientDrawable barBg = new GradientDrawable();
        barBg.setColor(ColorUtils.blendARGB(surface, accent, 0.08f));
        barBg.setCornerRadius(AndroidUtilities.dp(28));
        barBg.setStroke(AndroidUtilities.dp(1), ColorUtils.setAlphaComponent(accent, 70));
        bar.setBackground(barBg);

        final List<String> order = new ArrayList<>(DoxelConfig.getBottomTabsOrderList());
        final Runnable[] renderBar = new Runnable[1];
        final int[] draggingIdx = new int[]{-1};

        renderBar[0] = () -> {
            bar.removeAllViews();
            for (int idx = 0; idx < order.size(); idx++) {
                final int slotIndex = idx;
                final String key = order.get(idx);
                final boolean visible = DoxelConfig.isBottomTabEffectiveVisible(key, newsAllowed, callsShown);

                LinearLayout itemView = new LinearLayout(context);
                itemView.setOrientation(LinearLayout.VERTICAL);
                itemView.setGravity(Gravity.CENTER);
                itemView.setPadding(AndroidUtilities.dp(4), AndroidUtilities.dp(6), AndroidUtilities.dp(4), AndroidUtilities.dp(6));
                if (visible) {
                    GradientDrawable itemBg = new GradientDrawable();
                    itemBg.setColor(ColorUtils.setAlphaComponent(accent, slotIndex == draggingIdx[0] ? 55 : 22));
                    itemBg.setCornerRadius(AndroidUtilities.dp(18));
                    itemView.setBackground(itemBg);
                }
                itemView.setAlpha(visible ? 1f : 0.35f);
                if (slotIndex == draggingIdx[0]) {
                    itemView.setScaleX(1.08f);
                    itemView.setScaleY(1.08f);
                }

                ImageView iconView = new ImageView(context);
                iconView.setImageResource(bottomTabIconRes(key));
                iconView.setColorFilter(visible ? (slotIndex == draggingIdx[0] ? accent : textPrimary) : textSecondary);
                itemView.addView(iconView, LayoutHelper.createLinear(22, 22));

                if (DoxelConfig.showBottomTabsTitles) {
                    TextView labelView = new TextView(context);
                    labelView.setText(bottomTabShortLabel(key));
                    labelView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 10);
                    labelView.setSingleLine(true);
                    labelView.setEllipsize(TextUtils.TruncateAt.END);
                    labelView.setGravity(Gravity.CENTER);
                    labelView.setTextColor(visible ? textPrimary : textSecondary);
                    itemView.addView(labelView, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, 0, 2, 0, 0));
                }

                bar.addView(itemView, LayoutHelper.createLinear(0, LayoutHelper.WRAP_CONTENT, 1f));
            }

            ImageView searchBadge = new ImageView(context);
            searchBadge.setImageResource(R.drawable.msg_search);
            searchBadge.setColorFilter(textPrimary);
            searchBadge.setPadding(AndroidUtilities.dp(8), AndroidUtilities.dp(8), AndroidUtilities.dp(8), AndroidUtilities.dp(8));
            GradientDrawable searchBg = new GradientDrawable();
            searchBg.setColor(ColorUtils.setAlphaComponent(surface, 190));
            searchBg.setShape(GradientDrawable.OVAL);
            searchBadge.setBackground(searchBg);
            bar.addView(searchBadge, LayoutHelper.createLinear(36, 36, Gravity.CENTER_VERTICAL, 4, 0, 2, 0));
        };

        bar.setOnTouchListener(new View.OnTouchListener() {
            private float downX;
            private float downY;
            private int downIdx = -1;
            private boolean dragActive;
            private Runnable longPressTask;

            private int findTabSlotAt(float x) {
                for (int i = 0; i < order.size() && i < bar.getChildCount(); i++) {
                    View child = bar.getChildAt(i);
                    if (x >= child.getLeft() && x <= child.getRight()) {
                        return i;
                    }
                }
                if (order.isEmpty() || bar.getChildCount() < order.size()) {
                    return -1;
                }
                if (x < bar.getChildAt(0).getLeft()) return 0;
                View lastTab = bar.getChildAt(order.size() - 1);
                if (x > lastTab.getRight() && x <= lastTab.getRight() + AndroidUtilities.dp(12)) {
                    return order.size() - 1;
                }
                return -1;
            }

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                switch (event.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        downX = event.getX();
                        downY = event.getY();
                        downIdx = findTabSlotAt(downX);
                        dragActive = false;
                        if (downIdx >= 0) {
                            longPressTask = () -> {
                                dragActive = true;
                                draggingIdx[0] = downIdx;
                                if (bar.getParent() != null) {
                                    bar.getParent().requestDisallowInterceptTouchEvent(true);
                                }
                                bar.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                                renderBar[0].run();
                            };
                            bar.postDelayed(longPressTask, 240);
                            return true;
                        }
                        return false;
                    case MotionEvent.ACTION_MOVE:
                        if (dragActive && draggingIdx[0] >= 0) {
                            int targetIdx = findTabSlotAt(event.getX());
                            if (targetIdx >= 0 && targetIdx != draggingIdx[0]) {
                                int cur = draggingIdx[0];
                                String moved = order.remove(cur);
                                order.add(targetIdx, moved);
                                draggingIdx[0] = targetIdx;
                                DoxelConfig.setBottomTabsOrderList(order);
                                bar.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                                renderBar[0].run();
                            }
                            return true;
                        } else if ((Math.abs(event.getX() - downX) > AndroidUtilities.dp(12) || Math.abs(event.getY() - downY) > AndroidUtilities.dp(12)) && longPressTask != null) {
                            bar.removeCallbacks(longPressTask);
                        }
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        if (longPressTask != null) {
                            bar.removeCallbacks(longPressTask);
                        }
                        if (dragActive) {
                            dragActive = false;
                            draggingIdx[0] = -1;
                            if (bar.getParent() != null) {
                                bar.getParent().requestDisallowInterceptTouchEvent(false);
                            }
                            DoxelConfig.setBottomTabsOrderList(order);
                            renderBar[0].run();
                        } else if (event.getActionMasked() == MotionEvent.ACTION_UP && downIdx >= 0 && downIdx < order.size()
                                && Math.abs(event.getX() - downX) <= AndroidUtilities.dp(12)
                                && Math.abs(event.getY() - downY) <= AndroidUtilities.dp(12)) {
                            toggleBottomTab(order.get(downIdx));
                            renderBar[0].run();
                            if (listView != null && listView.adapter != null) {
                                listView.adapter.update(true);
                            }
                        }
                        return true;
                }
                return false;
            }
        });

        renderBar[0].run();
        wrapper.addView(bar, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
        return wrapper;
    }

    private static int bottomTabIconRes(String key) {
        if ("news".equals(key)) return R.drawable.msg_channel;
        if ("chats".equals(key)) return R.drawable.msg_discussion;
        if ("contacts".equals(key)) return R.drawable.msg_contacts;
        if ("settings".equals(key)) return R.drawable.msg_settings;
        if ("calls".equals(key)) return R.drawable.msg_calls;
        return R.drawable.msg_addbot;
    }

    private static String bottomTabShortLabel(String key) {
        if ("news".equals(key)) return "News";
        if ("chats".equals(key)) return "Chats";
        if ("contacts".equals(key)) return "Contacts";
        if ("settings".equals(key)) return "Settings";
        if ("calls".equals(key)) return "Calls";
        return "Profile";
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
