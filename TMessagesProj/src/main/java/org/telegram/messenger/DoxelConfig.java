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

    public static boolean hidePhoneNumber = true;
    public static boolean showPhoneCountry = true;
    public static boolean showProfileIdDc = true;
    public static boolean sendMaxVideoQuality = true;
    public static boolean videoMessageShapesEnabled = true;
    public static boolean showMessageSeconds;
    public static boolean disableMessageTail;
    public static boolean hideKeyboardOnScroll;
    public static boolean disableSwipeToReply;
    public static boolean disableNextChannel;
    public static boolean confirmCalls;
    public static boolean lowMemoryWarning;
    public static boolean rotateAvatarOnMusic = true;
    public static boolean hideSendAsChannel;
    public static boolean profileFullColor = true;
    public static boolean editTextSuggestionsFix = true;
    public static boolean replacePunctuationMarks;
    public static boolean oldTimeStyle;
    public static int audioSource;
    public static String customInputHint = "";
    public static String geminiApiKey = "";
    public static String geminiModelName = "gemini-2.5-flash";
    public static String geminiSystemPrompt = "";
    public static int geminiTemperature = 7;

    // General
    public static boolean silenceNonContacts;
    public static boolean defaultNotificationIcon;
    public static boolean residentNotification;
    public static boolean ignoreMentions;
    public static boolean hideStories;
    public static boolean archiveStories;
    public static boolean systemFonts;
    public static int tabletMode; // 0 = Auto, 1 = On, 2 = Off
    public static int downloadSpeedBoost; // 0 = Off, 1 = Normal, 2 = Extreme
    public static boolean uploadSpeedBoost;
    public static boolean slowNetworkMode;
    public static boolean musicVolumeBoostEnabled = true;
    public static int musicVolumeGainPercent = 100;

    // Appearance
    public static boolean centerTitle;
    public static boolean hideSearchBarInChats;
    public static boolean snowflakes;
    public static boolean oneUiSwitch;
    public static boolean disableDividers;
    public static boolean iosSections = true;
    public static int glareEffects; // 0 = Default, 1 = Subtle, 2 = Disabled
    public static String customHeaderTitle = "DoxelGram";
    public static int headerTitleStyle; // 0 = Bold Clean, 1 = Accent Pill, 2 = Monospace Tech, 3 = Serif Classic, 4 = Telegram Logo
    public static boolean loadAllDialogs = true;

    // Folders
    public static boolean hideAllChatsTab;
    public static boolean hideFolderCounter;
    public static boolean includeMutedInCounters;
    public static int folderTabStyle; // 0 = Default, 1 = Pill, 2 = Minimal, 3 = Compact
    public static boolean folderAddStroke;
    public static boolean folderNameAsTitle;
    public static boolean showFoldersAtBottom;

    // Bottom Tabs Organizer
    public static final String DEFAULT_BOTTOM_TABS_ORDER = "news,chats,contacts,settings,calls,profile";
    public static boolean showBottomTabs = true;
    public static boolean showBottomTabsTitles = true;
    public static boolean alwaysSearchInChats;
    public static boolean tabShowNews = true;
    public static boolean tabShowChats = true;
    public static boolean tabShowContacts = true;
    public static boolean tabShowSettings = true;
    public static boolean tabShowCalls = true;
    public static boolean tabShowProfile = true;
    public static boolean bottomTabsCustomVisibility;
    public static String bottomTabsOrder = DEFAULT_BOTTOM_TABS_ORDER;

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
        videoMessageShapesEnabled = prefs.getBoolean("videoMessageShapesEnabled", true);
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

        silenceNonContacts = prefs.getBoolean("silenceNonContacts", false);
        defaultNotificationIcon = prefs.getBoolean("defaultNotificationIcon", false);
        residentNotification = prefs.getBoolean("residentNotification", false);
        ignoreMentions = prefs.getBoolean("ignoreMentions", false);
        hideStories = prefs.getBoolean("hideStories", false);
        archiveStories = prefs.getBoolean("archiveStories", false);
        systemFonts = prefs.getBoolean("systemFonts", false);
        tabletMode = prefs.getInt("tabletMode", 0);
        downloadSpeedBoost = prefs.getInt("downloadSpeedBoost", 0);
        uploadSpeedBoost = prefs.getBoolean("uploadSpeedBoost", false);
        slowNetworkMode = prefs.getBoolean("slowNetworkMode", false);
        musicVolumeBoostEnabled = prefs.getBoolean("musicVolumeBoostEnabled", true);

        centerTitle = prefs.getBoolean("centerTitle", false);
        hideSearchBarInChats = prefs.getBoolean("hideSearchBarInChats", false);
        snowflakes = prefs.getBoolean("snowflakes", false);
        oneUiSwitch = prefs.getBoolean("oneUiSwitch", false);
        disableDividers = prefs.getBoolean("disableDividers", false);
        iosSections = prefs.getBoolean("iosSections", true);
        glareEffects = prefs.getInt("glareEffects", 0);
        customHeaderTitle = prefs.getString("customHeaderTitle", "DoxelGram");
        headerTitleStyle = prefs.getInt("headerTitleStyle", 0);
        loadAllDialogs = prefs.getBoolean("loadAllDialogs", true);

        hideAllChatsTab = prefs.getBoolean("hideAllChatsTab", false);
        hideFolderCounter = prefs.getBoolean("hideFolderCounter", false);
        includeMutedInCounters = prefs.getBoolean("includeMutedInCounters", false);
        folderTabStyle = prefs.getInt("folderTabStyle", 0);
        folderAddStroke = prefs.getBoolean("folderAddStroke", false);
        folderNameAsTitle = prefs.getBoolean("folderNameAsTitle", false);
        showFoldersAtBottom = prefs.getBoolean("showFoldersAtBottom", false);

        showBottomTabs = prefs.getBoolean("showBottomTabs", true);
        showBottomTabsTitles = prefs.getBoolean("showBottomTabsTitles", true);
        alwaysSearchInChats = prefs.getBoolean("alwaysSearchInChats", false);
        tabShowNews = prefs.getBoolean("tabShowNews", true);
        tabShowChats = prefs.getBoolean("tabShowChats", true);
        tabShowContacts = prefs.getBoolean("tabShowContacts", true);
        tabShowSettings = prefs.getBoolean("tabShowSettings", true);
        tabShowCalls = prefs.getBoolean("tabShowCalls", true);
        tabShowProfile = prefs.getBoolean("tabShowProfile", true);
        bottomTabsCustomVisibility = prefs.getBoolean("bottomTabsCustomVisibility", false);
        bottomTabsOrder = prefs.getString("bottomTabsOrder", DEFAULT_BOTTOM_TABS_ORDER);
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
            case "videoMessageShapesEnabled":
                videoMessageShapesEnabled = value;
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
            case "silenceNonContacts":
                silenceNonContacts = value;
                break;
            case "defaultNotificationIcon":
                defaultNotificationIcon = value;
                break;
            case "residentNotification":
                residentNotification = value;
                try {
                    MessagesController.getMainSettings(UserConfig.selectedAccount).edit().putBoolean("keepAliveService", value).apply();
                    ApplicationLoader.startPushService();
                } catch (Throwable ignore) {
                }
                break;
            case "ignoreMentions":
                ignoreMentions = value;
                break;
            case "hideStories":
                hideStories = value;
                break;
            case "archiveStories":
                archiveStories = value;
                break;
            case "systemFonts":
                systemFonts = value;
                break;
            case "uploadSpeedBoost":
                uploadSpeedBoost = value;
                break;
            case "slowNetworkMode":
                slowNetworkMode = value;
                break;
            case "centerTitle":
                centerTitle = value;
                break;
            case "hideSearchBarInChats":
                hideSearchBarInChats = value;
                break;
            case "snowflakes":
                snowflakes = value;
                break;
            case "oneUiSwitch":
                oneUiSwitch = value;
                break;
            case "disableDividers":
                disableDividers = value;
                break;
            case "iosSections":
                iosSections = value;
                break;
            case "hideAllChatsTab":
                hideAllChatsTab = value;
                break;
            case "hideFolderCounter":
                hideFolderCounter = value;
                break;
            case "includeMutedInCounters":
                includeMutedInCounters = value;
                break;
            case "folderAddStroke":
                folderAddStroke = value;
                break;
            case "folderNameAsTitle":
                folderNameAsTitle = value;
                break;
            case "showFoldersAtBottom":
                showFoldersAtBottom = value;
                break;
            case "showBottomTabs":
                showBottomTabs = value;
                break;
            case "showBottomTabsTitles":
                showBottomTabsTitles = value;
                break;
            case "alwaysSearchInChats":
                alwaysSearchInChats = value;
                break;
            case "tabShowNews":
                tabShowNews = value;
                break;
            case "tabShowChats":
                tabShowChats = value;
                break;
            case "tabShowContacts":
                tabShowContacts = value;
                break;
            case "tabShowSettings":
                tabShowSettings = value;
                break;
            case "tabShowCalls":
                tabShowCalls = value;
                break;
            case "tabShowProfile":
                tabShowProfile = value;
                break;
            case "loadAllDialogs":
                loadAllDialogs = value;
                break;
            case "bottomTabsCustomVisibility":
                bottomTabsCustomVisibility = value;
                break;
            case "musicVolumeBoostEnabled":
                musicVolumeBoostEnabled = value;
                if (!value) {
                    musicVolumeGainPercent = 100;
                }
                break;
        }
    }

    public static void setInt(String key, int value) {
        getPrefs().edit().putInt(key, value).apply();
        if ("audioSource".equals(key)) {
            audioSource = value;
        } else if ("geminiTemperature".equals(key)) {
            geminiTemperature = Math.max(1, Math.min(10, value));
        } else if ("tabletMode".equals(key)) {
            tabletMode = Math.max(0, Math.min(2, value));
            try {
                AndroidUtilities.resetTabletFlag();
            } catch (Throwable ignore) {
            }
        } else if ("downloadSpeedBoost".equals(key)) {
            downloadSpeedBoost = Math.max(0, Math.min(2, value));
        } else if ("glareEffects".equals(key)) {
            glareEffects = Math.max(0, Math.min(2, value));
        } else if ("folderTabStyle".equals(key)) {
            folderTabStyle = Math.max(0, Math.min(3, value));
        } else if ("headerTitleStyle".equals(key)) {
            headerTitleStyle = Math.max(0, Math.min(4, value));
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
        } else if ("customHeaderTitle".equals(key)) {
            customHeaderTitle = v;
        } else if ("bottomTabsOrder".equals(key)) {
            bottomTabsOrder = TextUtils.isEmpty(v) ? DEFAULT_BOTTOM_TABS_ORDER : v;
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

    public static String getTabletModeLabel(boolean fa) {
        switch (tabletMode) {
            case 1: return fa ? "فعال (همیشه)" : "On";
            case 2: return fa ? "غیرفعال" : "Off";
            default: return fa ? "خودکار" : "Auto";
        }
    }

    public static String getDownloadBoostLabel(boolean fa) {
        switch (downloadSpeedBoost) {
            case 1: return fa ? "سریع" : "Fast";
            case 2: return fa ? "حداکثری (Extreme)" : "Extreme";
            default: return fa ? "خاموش" : "Off";
        }
    }

    public static String getFolderTabStyleLabel(boolean fa) {
        switch (folderTabStyle) {
            case 1: return fa ? "کپسولی (Rounded Pill)" : "Rounded Pill";
            case 2: return fa ? "ساده (Minimal)" : "Minimal";
            case 3: return fa ? "فشرده (Compact)" : "Compact";
            default: return fa ? "پیش‌فرض (متن و شمارنده)" : "Default";
        }
    }

    public static String getGlareEffectsLabel(boolean fa) {
        switch (glareEffects) {
            case 1: return fa ? "ملایم" : "Subtle";
            case 2: return fa ? "خاموش" : "Disabled";
            default: return fa ? "پیش‌فرض" : "Default";
        }
    }

    public static String getHeaderTitleStyleLabel(boolean fa) {
        switch (headerTitleStyle) {
            case 1: return fa ? "رنگی مدرن (Accent Bold)" : "Accent Bold";
            case 2: return fa ? "تایپ فنی (Monospace)" : "Monospace";
            case 3: return fa ? "کلاسیک (Serif)" : "Classic Serif";
            case 4: return fa ? "لوگوی تلگرام" : "Telegram Logo";
            default: return fa ? "بولد مدرن (Doxel Clean)" : "Doxel Bold";
        }
    }

    public static List<String> getBottomTabsOrderList() {
        String[] defaults = DEFAULT_BOTTOM_TABS_ORDER.split(",");
        ArrayList<String> out = new ArrayList<>();
        if (!TextUtils.isEmpty(bottomTabsOrder)) {
            for (String raw : bottomTabsOrder.split(",")) {
                String k = raw.trim().toLowerCase(Locale.US);
                for (String def : defaults) {
                    if (def.equals(k) && !out.contains(k)) {
                        out.add(k);
                    }
                }
            }
        }
        for (String def : defaults) {
            if (!out.contains(def)) {
                out.add(def);
            }
        }
        return out;
    }

    public static void setBottomTabsOrderList(List<String> order) {
        if (order == null || order.isEmpty()) {
            setString("bottomTabsOrder", DEFAULT_BOTTOM_TABS_ORDER);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String item : order) {
            if (!TextUtils.isEmpty(item)) {
                if (sb.length() > 0) sb.append(",");
                sb.append(item.trim().toLowerCase(Locale.US));
            }
        }
        setString("bottomTabsOrder", sb.toString());
    }

    public static boolean isBottomTabVisible(String key) {
        if ("news".equals(key)) return tabShowNews;
        if ("chats".equals(key)) return tabShowChats;
        if ("contacts".equals(key)) return tabShowContacts;
        if ("settings".equals(key)) return tabShowSettings;
        if ("calls".equals(key)) return tabShowCalls;
        if ("profile".equals(key)) return tabShowProfile;
        return true;
    }

    public static boolean isBottomTabEffectiveVisible(String key, boolean newsTabShown, boolean callsTabShown) {
        if (!bottomTabsCustomVisibility) {
            if ("news".equals(key)) return newsTabShown && tabShowNews;
            if ("contacts".equals(key)) return !newsTabShown && tabShowContacts;
            if ("settings".equals(key)) return !callsTabShown && tabShowSettings;
            if ("calls".equals(key)) return callsTabShown && tabShowCalls;
        }
        return isBottomTabVisible(key);
    }

    public static void ensureCustomTabsVisibilityInitialized(boolean newsTabShown, boolean callsTabShown) {
        if (!bottomTabsCustomVisibility) {
            setBoolean("tabShowNews", newsTabShown && tabShowNews);
            setBoolean("tabShowContacts", !newsTabShown && tabShowContacts);
            setBoolean("tabShowSettings", !callsTabShown && tabShowSettings);
            setBoolean("tabShowCalls", callsTabShown && tabShowCalls);
            setBoolean("bottomTabsCustomVisibility", true);
        }
    }

    public static void setBottomTabVisible(String key, boolean visible) {
        if ("news".equals(key)) setBoolean("tabShowNews", visible);
        else if ("chats".equals(key)) setBoolean("tabShowChats", visible);
        else if ("contacts".equals(key)) setBoolean("tabShowContacts", visible);
        else if ("settings".equals(key)) setBoolean("tabShowSettings", visible);
        else if ("calls".equals(key)) setBoolean("tabShowCalls", visible);
        else if ("profile".equals(key)) setBoolean("tabShowProfile", visible);
    }

    public static int getVideoMessageShape() {
        return Math.max(0, Math.min(3, MessagesController.getGlobalMainSettings().getInt("vm_last_shape", 0)));
    }

    public static void setVideoMessageShape(int shape) {
        int clamped = Math.max(0, Math.min(3, shape));
        MessagesController.getGlobalMainSettings().edit().putInt("vm_last_shape", clamped).apply();
    }

    public static String getVideoMessageShapeLabel(boolean fa) {
        switch (getVideoMessageShape()) {
            case 1: return fa ? "قلب (Heart)" : "Heart";
            case 2: return fa ? "شش‌ضلعی (Hexagon)" : "Hexagon";
            case 3: return fa ? "مربع گرد (Squircle)" : "Squircle";
            default: return fa ? "دایره (Circle)" : "Circle";
        }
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
