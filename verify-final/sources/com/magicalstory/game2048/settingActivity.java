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
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import b3.t;
import b3.u;
import com.tencent.mmkv.MMKV;
import d.h;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public class settingActivity extends h {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f2285u = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c3.a f2286s;
    public int t = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [b3.u, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r5v1, types: [b3.u, java.lang.Runnable] */
    public void click(View view) {
        int i3 = this.t + 1;
        this.t = i3;
        if (i3 > 3) {
            this.t = -10000;
            ((HealthSignInStarAnimView) this.f2286s.f1745d).setRunning(true);
            ((HealthSignInStarAnimView) this.f2286s.f1745d).d();
            ((HealthSignInStarAnimView) this.f2286s.f1745d).setVisibility(0);
            this.f2286s.c.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f2286s.c, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(1000L);
            MMKV.b().c("win", true);
            new Handler().postDelayed(new u(this, 0), 1000L);
            objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            objectAnimatorOfFloat.start();
            new Handler().postDelayed(new u(this, 1), 3000L);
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
                                            this.f2286s = new c3.a(constraintLayout, textView, healthSignInStarAnimView, imageView, r8, r9, r10, textView2, textView3, toolbar);
                                            setContentView(constraintLayout);
                                            ((Switch) this.f2286s.f1746e).setChecked(MMKV.b().a("music", true));
                                            ((Switch) this.f2286s.g).setChecked(MMKV.b().a("vibrator", true));
                                            ((Switch) this.f2286s.f1747f).setChecked(MMKV.b().a("music_kit", false));
                                            ((Switch) this.f2286s.f1747f).setOnCheckedChangeListener(t.f1635b);
                                            ((Switch) this.f2286s.f1746e).setOnCheckedChangeListener(t.c);
                                            ((Switch) this.f2286s.g).setOnCheckedChangeListener(t.f1636d);
                                            Typeface.createFromAsset(getResources().getAssets(), "ClearSans-Bold.ttf");
                                            HealthSignInStarAnimView healthSignInStarAnimView2 = (HealthSignInStarAnimView) this.f2286s.f1745d;
                                            healthSignInStarAnimView2.b();
                                            healthSignInStarAnimView2.c();
                                            healthSignInStarAnimView2.d();
                                            if (MMKV.b().a("win", false)) {
                                                this.f2286s.c.setVisibility(0);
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
