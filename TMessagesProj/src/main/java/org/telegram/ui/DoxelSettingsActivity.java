package org.telegram.ui;

import android.content.Context;
import android.view.View;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DoxelConfig;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.messenger.SharedConfig;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.UItem;
import org.telegram.ui.Components.UniversalAdapter;
import org.telegram.ui.Components.UniversalFragment;

import java.util.ArrayList;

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

        items.add(UItem.asHeader(tr("پروفایل و حریم خصوصی", "Profile & Privacy")));
        items.add(UItem.asCheck(ID_HIDE_PHONE, tr("مخفی‌سازی شماره تلفن (اسپویلر)", "Hide phone number (spoiler)"))
                .setChecked(DoxelConfig.hidePhoneNumber));
        items.add(UItem.asCheck(ID_SHOW_COUNTRY, tr("نمایش کشور و پرچم کنار شماره", "Show phone country & flag"))
                .setChecked(DoxelConfig.showPhoneCountry));
        items.add(UItem.asCheck(ID_SHOW_ID_DC, tr("نمایش آیدی عددی و سرور (ID & DC)", "Show ID & DC in profile"))
                .setChecked(DoxelConfig.showProfileIdDc));
        items.add(UItem.asShadow(tr("شماره در پروفایل و تنظیمات به‌صورت نقطه‌های اسپویلر مخفی می‌شود.", "Phone numbers appear masked with spoiler dots until copied.")));

        items.add(UItem.asHeader(tr("عملکرد و حافظه (Performance)", "Performance & Memory")));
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

        items.add(UItem.asHeader(tr("شخصی‌سازی چت و رسانه", "Chats & Media")));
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
            case ID_HIDE_PHONE:
                DoxelConfig.setBoolean("hidePhoneNumber", !DoxelConfig.hidePhoneNumber);
                break;
            case ID_SHOW_COUNTRY:
                DoxelConfig.setBoolean("showPhoneCountry", !DoxelConfig.showPhoneCountry);
                break;
            case ID_SHOW_ID_DC:
                DoxelConfig.setBoolean("showProfileIdDc", !DoxelConfig.showProfileIdDc);
                break;
            case ID_PERF_CLASS:
                showPerformanceClassDialog();
                return;
            case ID_HEAP_INFO:
                listView.adapter.update(true);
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
}
