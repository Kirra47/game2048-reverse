package com.magicalstory.game2048;

import android.animation.ObjectAnimator;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import b3.t;
import com.magicalstory.game2048.HealthSignInStarAnimView;
import com.magicalstory.game2048.settingActivity;
import com.tencent.mmkv.MMKV;
import d.h;
import java.util.Objects;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public class settingActivity extends h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f2271u = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c3.a f2272s;
    public int t = 0;

    public void click(View view) {
        final int i3 = 1;
        int i5 = this.t + 1;
        this.t = i5;
        if (i5 > 3) {
            this.t = -10000;
            ((HealthSignInStarAnimView) this.f2272s.f1731d).setRunning(true);
            ((HealthSignInStarAnimView) this.f2272s.f1731d).d();
            final int i6 = 0;
            ((HealthSignInStarAnimView) this.f2272s.f1731d).setVisibility(0);
            this.f2272s.c.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f2272s.c, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            MMKV.b().c("win", true);
            new Handler().postDelayed(new Runnable(this) { // from class: b3.u
                public final /* synthetic */ settingActivity g;

                {
                    this.g = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i6) {
                        case 0:
                            settingActivity settingactivity = this.g;
                            int i7 = settingActivity.f2271u;
                            Objects.requireNonNull(settingactivity);
                            Toast.makeText(settingactivity, "你发现了个彩蛋🎉🎉🎉", 0).show();
                            break;
                        default:
                            ((HealthSignInStarAnimView) this.g.f2272s.f1731d).setRunning(false);
                            break;
                    }
                }
            }, 1000L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.start();
            new Handler().postDelayed(new Runnable(this) { // from class: b3.u
                public final /* synthetic */ settingActivity g;

                {
                    this.g = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i3) {
                        case 0:
                            settingActivity settingactivity = this.g;
                            int i7 = settingActivity.f2271u;
                            Objects.requireNonNull(settingactivity);
                            Toast.makeText(settingactivity, "你发现了个彩蛋🎉🎉🎉", 0).show();
                            break;
                        default:
                            ((HealthSignInStarAnimView) this.g.f2272s.f1731d).setRunning(false);
                            break;
                    }
                }
            }, 3000L);
        }
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, w.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_setting, (ViewGroup) null, false);
        int i3 = R.id.copyright;
        TextView textView = (TextView) d.I(viewInflate, R.id.copyright);
        if (textView != null) {
            i3 = R.id.done_view;
            HealthSignInStarAnimView healthSignInStarAnimView = (HealthSignInStarAnimView) d.I(viewInflate, R.id.done_view);
            if (healthSignInStarAnimView != null) {
                i3 = R.id.imageView;
                ImageView imageView = (ImageView) d.I(viewInflate, R.id.imageView);
                if (imageView != null) {
                    i3 = R.id.switch_music;
                    Switch r8 = (Switch) d.I(viewInflate, R.id.switch_music);
                    if (r8 != null) {
                        i3 = R.id.switch_music_kit;
                        Switch r9 = (Switch) d.I(viewInflate, R.id.switch_music_kit);
                        if (r9 != null) {
                            i3 = R.id.switch_vibrator;
                            Switch r10 = (Switch) d.I(viewInflate, R.id.switch_vibrator);
                            if (r10 != null) {
                                i3 = R.id.title;
                                TextView textView2 = (TextView) d.I(viewInflate, R.id.title);
                                if (textView2 != null) {
                                    i3 = R.id.title2;
                                    TextView textView3 = (TextView) d.I(viewInflate, R.id.title2);
                                    if (textView3 != null) {
                                        i3 = R.id.toolBar;
                                        Toolbar toolbar = (Toolbar) d.I(viewInflate, R.id.toolBar);
                                        if (toolbar != null) {
                                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                                            this.f2272s = new c3.a(constraintLayout, textView, healthSignInStarAnimView, imageView, r8, r9, r10, textView2, textView3, toolbar);
                                            setContentView(constraintLayout);
                                            ((Switch) this.f2272s.f1732e).setChecked(MMKV.b().a("music", true));
                                            ((Switch) this.f2272s.g).setChecked(MMKV.b().a("vibrator", true));
                                            ((Switch) this.f2272s.f1733f).setChecked(MMKV.b().a("music_kit", false));
                                            ((Switch) this.f2272s.f1733f).setOnCheckedChangeListener(t.f1627b);
                                            ((Switch) this.f2272s.f1732e).setOnCheckedChangeListener(t.c);
                                            ((Switch) this.f2272s.g).setOnCheckedChangeListener(t.f1628d);
                                            Typeface.createFromAsset(getResources().getAssets(), "ClearSans-Bold.ttf");
                                            HealthSignInStarAnimView healthSignInStarAnimView2 = (HealthSignInStarAnimView) this.f2272s.f1731d;
                                            healthSignInStarAnimView2.b();
                                            healthSignInStarAnimView2.c();
                                            healthSignInStarAnimView2.d();
                                            if (MMKV.b().a("win", false)) {
                                                this.f2272s.c.setVisibility(0);
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
