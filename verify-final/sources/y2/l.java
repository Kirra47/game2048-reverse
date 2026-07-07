package y2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.magicalstory.game2048.R;
import g0.q;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextInputLayout f4542b;
    public LinearLayout c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public FrameLayout f4544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Animator f4545f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f4548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4549k;
    public TextView l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f4550m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4551n;
    public ColorStateList o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f4552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f4553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public TextView f4554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4555s;
    public ColorStateList t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Typeface f4556u;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f4557a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ TextView f4558b;
        public final /* synthetic */ int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ TextView f4559d;

        public a(int i3, TextView textView, int i5, TextView textView2) {
            this.f4557a = i3;
            this.f4558b = textView;
            this.c = i5;
            this.f4559d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            TextView textView;
            l lVar = l.this;
            lVar.f4546h = this.f4557a;
            lVar.f4545f = null;
            TextView textView2 = this.f4558b;
            if (textView2 != null) {
                textView2.setVisibility(4);
                if (this.c == 1 && (textView = l.this.l) != null) {
                    textView.setText((CharSequence) null);
                }
            }
            TextView textView3 = this.f4559d;
            if (textView3 != null) {
                textView3.setTranslationY(0.0f);
                this.f4559d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f4559d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public l(TextInputLayout textInputLayout) {
        this.f4541a = textInputLayout.getContext();
        this.f4542b = textInputLayout;
        this.g = r0.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
    }

    public void a(TextView textView, int i3) {
        if (this.c == null && this.f4544e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f4541a);
            this.c = linearLayout;
            linearLayout.setOrientation(0);
            this.f4542b.addView(this.c, -1, -2);
            this.f4544e = new FrameLayout(this.f4541a);
            this.c.addView(this.f4544e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f4542b.getEditText() != null) {
                b();
            }
        }
        if (i3 == 0 || i3 == 1) {
            this.f4544e.setVisibility(0);
            this.f4544e.addView(textView);
        } else {
            this.c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.c.setVisibility(0);
        this.f4543d++;
    }

    public void b() {
        if ((this.c == null || this.f4542b.getEditText() == null) ? false : true) {
            EditText editText = this.f4542b.getEditText();
            boolean zD = s2.c.d(this.f4541a);
            LinearLayout linearLayout = this.c;
            WeakHashMap<View, q> weakHashMap = g0.o.f2945a;
            linearLayout.setPaddingRelative(h(zD, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingStart()), h(zD, R.dimen.material_helper_text_font_1_3_padding_top, this.f4541a.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top)), h(zD, R.dimen.material_helper_text_font_1_3_padding_horizontal, editText.getPaddingEnd()), 0);
        }
    }

    public void c() {
        Animator animator = this.f4545f;
        if (animator != null) {
            animator.cancel();
        }
    }

    public final void d(List<Animator> list, boolean z4, TextView textView, int i3, int i5, int i6) {
        if (textView == null || !z4) {
            return;
        }
        if (i3 == i6 || i3 == i5) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, i6 == i3 ? 1.0f : 0.0f);
            objectAnimatorOfFloat.setDuration(167L);
            objectAnimatorOfFloat.setInterpolator(a2.a.f38a);
            list.add(objectAnimatorOfFloat);
            if (i6 == i3) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.g, 0.0f);
                objectAnimatorOfFloat2.setDuration(217L);
                objectAnimatorOfFloat2.setInterpolator(a2.a.f40d);
                list.add(objectAnimatorOfFloat2);
            }
        }
    }

    public boolean e() {
        return (this.f4547i != 1 || this.l == null || TextUtils.isEmpty(this.f4548j)) ? false : true;
    }

    public final TextView f(int i3) {
        if (i3 == 1) {
            return this.l;
        }
        if (i3 != 2) {
            return null;
        }
        return this.f4554r;
    }

    public int g() {
        TextView textView = this.l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final int h(boolean z4, int i3, int i5) {
        return z4 ? this.f4541a.getResources().getDimensionPixelSize(i3) : i5;
    }

    public void i() {
        this.f4548j = null;
        c();
        if (this.f4546h == 1) {
            this.f4547i = (!this.f4553q || TextUtils.isEmpty(this.f4552p)) ? 0 : 2;
        }
        l(this.f4546h, this.f4547i, k(this.l, null));
    }

    public void j(TextView textView, int i3) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.c;
        if (linearLayout == null) {
            return;
        }
        if (!(i3 == 0 || i3 == 1) || (frameLayout = this.f4544e) == null) {
            linearLayout.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i5 = this.f4543d - 1;
        this.f4543d = i5;
        LinearLayout linearLayout2 = this.c;
        if (i5 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean k(TextView textView, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f4542b;
        WeakHashMap<View, q> weakHashMap = g0.o.f2945a;
        return textInputLayout.isLaidOut() && this.f4542b.isEnabled() && !(this.f4547i == this.f4546h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    public final void l(int i3, int i5, boolean z4) {
        TextView textViewF;
        TextView textViewF2;
        if (i3 == i5) {
            return;
        }
        if (z4) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f4545f = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f4553q, this.f4554r, 2, i3, i5);
            d(arrayList, this.f4549k, this.l, 1, i3, i5);
            s.d.Y(animatorSet, arrayList);
            animatorSet.addListener(new a(i5, f(i3), i3, f(i5)));
            animatorSet.start();
        } else if (i3 != i5) {
            if (i5 != 0 && (textViewF2 = f(i5)) != null) {
                textViewF2.setVisibility(0);
                textViewF2.setAlpha(1.0f);
            }
            if (i3 != 0 && (textViewF = f(i3)) != null) {
                textViewF.setVisibility(4);
                if (i3 == 1) {
                    textViewF.setText((CharSequence) null);
                }
            }
            this.f4546h = i5;
        }
        this.f4542b.w();
        this.f4542b.y(z4, false);
        this.f4542b.F();
    }
}
