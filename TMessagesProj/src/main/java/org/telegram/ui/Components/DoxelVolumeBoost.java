package org.telegram.ui.Components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DoxelConfig;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.Theme;

import java.lang.ref.WeakReference;

/**
 * Handles hardware volume keys during music playback to boost output from 100% up to 200%
 * using LoudnessEnhancer on MediaController's audio player, with a live floating HUD pill.
 */
public final class DoxelVolumeBoost {

    private static final int STEP_PERCENT = 10;
    private static boolean consumedVolumeUp;
    private static boolean consumedVolumeDown;
    private static WeakReference<HudView> hudRef;
    private static WeakReference<ViewGroup> hudParentRef;

    private static final Runnable HIDE_HUD_RUNNABLE = () -> {
        HudView hud = hudRef != null ? hudRef.get() : null;
        if (hud != null) {
            hud.animate().alpha(0f).translationY(-AndroidUtilities.dp(8)).setDuration(180).withEndAction(() -> {
                if (hud.getAlpha() == 0f && hud.getParent() instanceof ViewGroup) {
                    ((ViewGroup) hud.getParent()).removeView(hud);
                }
            }).start();
        }
    };

    private DoxelVolumeBoost() {
    }

    public static boolean handleKeyEvent(Context context, KeyEvent event, View anchorRoot) {
        if (event == null || context == null) {
            return false;
        }
        int keyCode = event.getKeyCode();
        if (keyCode != KeyEvent.KEYCODE_VOLUME_UP && keyCode != KeyEvent.KEYCODE_VOLUME_DOWN) {
            return false;
        }

        if (event.getAction() == KeyEvent.ACTION_UP) {
            if (keyCode == KeyEvent.KEYCODE_VOLUME_UP && consumedVolumeUp) {
                consumedVolumeUp = false;
                return true;
            }
            if (keyCode == KeyEvent.KEYCODE_VOLUME_DOWN && consumedVolumeDown) {
                consumedVolumeDown = false;
                return true;
            }
            return false;
        }

        if (event.getAction() != KeyEvent.ACTION_DOWN) {
            return false;
        }
        if (VoIPService.getSharedInstance() != null || !MediaController.getInstance().hasMusicPlayerForBoost()) {
            consumedVolumeUp = false;
            consumedVolumeDown = false;
            return false;
        }

        AudioManager am = (AudioManager) context.getSystemService(Context.AUDIO_SERVICE);
        if (am == null) {
            return false;
        }
        int maxVol = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
        int curVol = am.getStreamVolume(AudioManager.STREAM_MUSIC);
        int currentBoost = Math.max(100, Math.min(200, DoxelConfig.musicVolumeGainPercent));

        if (keyCode == KeyEvent.KEYCODE_VOLUME_UP) {
            if (curVol < maxVol) {
                if (currentBoost > 100) {
                    DoxelConfig.musicVolumeGainPercent = 100;
                    MediaController.getInstance().applyMusicVolumeBoost();
                }
                am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_RAISE, AudioManager.FLAG_SHOW_UI);
                consumedVolumeUp = true;
                return true;
            }
            int next = Math.min(200, currentBoost + STEP_PERCENT);
            DoxelConfig.musicVolumeGainPercent = next;
            MediaController.getInstance().applyMusicVolumeBoost();
            showHud(context, anchorRoot, next);
            consumedVolumeUp = true;
            return true;
        } else {
            if (currentBoost > 100) {
                if (curVol < maxVol) {
                    DoxelConfig.musicVolumeGainPercent = 100;
                    MediaController.getInstance().applyMusicVolumeBoost();
                    am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI);
                    consumedVolumeDown = true;
                    return true;
                }
                int next = Math.max(100, currentBoost - STEP_PERCENT);
                DoxelConfig.musicVolumeGainPercent = next;
                MediaController.getInstance().applyMusicVolumeBoost();
                showHud(context, anchorRoot, next);
                consumedVolumeDown = true;
                return true;
            }
            am.adjustStreamVolume(AudioManager.STREAM_MUSIC, AudioManager.ADJUST_LOWER, AudioManager.FLAG_SHOW_UI);
            consumedVolumeDown = true;
            return true;
        }
    }

    public static void showHud(Context context, View anchorRoot, int percent) {
        if (context == null || !(anchorRoot instanceof ViewGroup)) {
            return;
        }
        ViewGroup parent = (ViewGroup) anchorRoot;
        AndroidUtilities.cancelRunOnUIThread(HIDE_HUD_RUNNABLE);

        HudView hud = hudRef != null ? hudRef.get() : null;
        ViewGroup oldParent = hudParentRef != null ? hudParentRef.get() : null;
        if (hud == null || oldParent != parent) {
            if (hud != null && hud.getParent() instanceof ViewGroup) {
                ((ViewGroup) hud.getParent()).removeView(hud);
            }
            hud = new HudView(context);
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    Gravity.TOP | Gravity.CENTER_HORIZONTAL
            );
            lp.topMargin = AndroidUtilities.statusBarHeight + AndroidUtilities.dp(14);
            parent.addView(hud, lp);
            hudRef = new WeakReference<>(hud);
            hudParentRef = new WeakReference<>(parent);
        }

        hud.updatePercent(percent);
        hud.bringToFront();
        hud.animate().cancel();
        if (hud.getAlpha() < 0.99f) {
            hud.setTranslationY(-AndroidUtilities.dp(8));
            hud.animate().alpha(1f).translationY(0f).setDuration(150).start();
        }
        AndroidUtilities.runOnUIThread(HIDE_HUD_RUNNABLE, 1600);
    }

    private static final class HudView extends LinearLayout {
        private final TextView titleView;
        private final BarView barView;

        HudView(Context context) {
            super(context);
            setOrientation(VERTICAL);
            setGravity(Gravity.CENTER_HORIZONTAL);
            int padH = AndroidUtilities.dp(16);
            int padV = AndroidUtilities.dp(10);
            setPadding(padH, padV, padH, padV);
            setAlpha(0f);

            boolean dark = Theme.isCurrentThemeDark();
            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(AndroidUtilities.dp(18));
            bg.setColor(dark ? 0xEB1E242D : 0xF2FFFFFF);
            bg.setStroke(AndroidUtilities.dp(1), dark ? 0x33FFFFFF : 0x1A000000);
            setBackground(bg);
            setElevation(AndroidUtilities.dp(8));

            LinearLayout row = new LinearLayout(context);
            row.setOrientation(HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);

            row.addView(new SpeakerIconView(context), LayoutHelper.createLinear(18, 18, Gravity.CENTER_VERTICAL, 0, 0, 8, 0));

            titleView = new TextView(context);
            titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 13.5f);
            titleView.setTypeface(AndroidUtilities.bold());
            titleView.setTextColor(dark ? Color.WHITE : 0xFF14181F);
            row.addView(titleView, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));
            addView(row, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT));

            barView = new BarView(context);
            addView(barView, LayoutHelper.createLinear(168, 6, Gravity.CENTER_HORIZONTAL, 0, 7, 0, 1));
        }

        void updatePercent(int percent) {
            LocaleController.LocaleInfo info = LocaleController.getInstance().getCurrentLocaleInfo();
            boolean fa = info != null && "fa".equalsIgnoreCase(info.getLangCode());
            if (fa) {
                titleView.setText("صدای موزیک • " + percent + "٪" + (percent > 100 ? " (تقویت)" : ""));
            } else {
                titleView.setText("Music Volume • " + percent + "%" + (percent > 100 ? " (Boost)" : ""));
            }
            barView.setPercent(percent);
        }
    }

    private static final class SpeakerIconView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();
        private final RectF arcRect = new RectF();

        SpeakerIconView(Context context) {
            super(context);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            int color = Theme.isCurrentThemeDark() ? 0xFFFF9F43 : 0xFFFF7F11;
            int w = getWidth();
            int h = getHeight();
            paint.setColor(color);
            paint.setStyle(Paint.Style.FILL);
            path.reset();
            path.moveTo(w * 0.12f, h * 0.36f);
            path.lineTo(w * 0.32f, h * 0.36f);
            path.lineTo(w * 0.56f, h * 0.16f);
            path.lineTo(w * 0.56f, h * 0.84f);
            path.lineTo(w * 0.32f, h * 0.64f);
            path.lineTo(w * 0.12f, h * 0.64f);
            path.close();
            canvas.drawPath(path, paint);

            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(AndroidUtilities.dp(1.6f));
            paint.setStrokeCap(Paint.Cap.ROUND);
            arcRect.set(w * 0.52f, h * 0.28f, w * 0.78f, h * 0.72f);
            canvas.drawArc(arcRect, -45f, 90f, false, paint);
            arcRect.set(w * 0.50f, h * 0.16f, w * 0.92f, h * 0.84f);
            canvas.drawArc(arcRect, -50f, 100f, false, paint);
        }
    }

    private static final class BarView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF rect = new RectF();
        private int percent = 100;

        BarView(Context context) {
            super(context);
        }

        void setPercent(int percent) {
            this.percent = Math.max(0, Math.min(200, percent));
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float w = getWidth();
            float h = getHeight();
            float r = h / 2f;
            boolean dark = Theme.isCurrentThemeDark();
            paint.setColor(dark ? 0x33FFFFFF : 0x1E000000);
            rect.set(0f, 0f, w, h);
            canvas.drawRoundRect(rect, r, r, paint);

            float normalW = w * 0.5f;
            paint.setColor(0xFF3390EC);
            float baseFrac = Math.min(1f, percent / 100f);
            rect.set(0f, 0f, normalW * baseFrac, h);
            canvas.drawRoundRect(rect, r, r, paint);

            if (percent > 100) {
                float boostFrac = (percent - 100) / 100f;
                paint.setColor(percent >= 170 ? 0xFFFF5E3A : 0xFFFF9F43);
                rect.set(normalW * 0.92f, 0f, normalW + normalW * boostFrac, h);
                canvas.drawRoundRect(rect, r, r, paint);
            }
        }
    }
}
