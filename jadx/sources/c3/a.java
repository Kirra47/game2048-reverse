package c3;

import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Switch;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.magicalstory.game2048.HealthSignInStarAnimView;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1729a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConstraintLayout f1730b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f1733f;
    public final Object g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f1734h;

    public a(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3, ProgressBar progressBar, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, ViewPager viewPager) {
        this.f1730b = constraintLayout;
        this.c = textView;
        this.f1732e = imageView2;
        this.f1733f = imageView3;
        this.g = progressBar;
        this.f1731d = constraintLayout2;
        this.f1734h = viewPager;
    }

    public a(ConstraintLayout constraintLayout, TextView textView, HealthSignInStarAnimView healthSignInStarAnimView, ImageView imageView, Switch r5, Switch r6, Switch r7, TextView textView2, TextView textView3, Toolbar toolbar) {
        this.f1730b = constraintLayout;
        this.c = textView;
        this.f1731d = healthSignInStarAnimView;
        this.f1732e = r5;
        this.f1733f = r6;
        this.g = r7;
        this.f1734h = toolbar;
    }
}
