package f2;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import com.google.android.material.button.MaterialButton;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.WeakHashMap;
import v2.e;
import v2.f;
import v2.i;
import v2.m;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MaterialButton f2869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i f2870b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2872e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2873f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2874h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuff.Mode f2875i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f2876j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f2877k;
    public ColorStateList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f2878m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2879n = false;
    public boolean o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f2880p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2881q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LayerDrawable f2882r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f2883s;

    public a(MaterialButton materialButton, i iVar) {
        this.f2869a = materialButton;
        this.f2870b = iVar;
    }

    public m a() {
        LayerDrawable layerDrawable = this.f2882r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 1) {
            return null;
        }
        return (m) (this.f2882r.getNumberOfLayers() > 2 ? this.f2882r.getDrawable(2) : this.f2882r.getDrawable(1));
    }

    public f b() {
        return c(false);
    }

    public final f c(boolean z4) {
        LayerDrawable layerDrawable = this.f2882r;
        if (layerDrawable == null || layerDrawable.getNumberOfLayers() <= 0) {
            return null;
        }
        return (f) ((LayerDrawable) ((InsetDrawable) this.f2882r.getDrawable(0)).getDrawable()).getDrawable(!z4 ? 1 : 0);
    }

    public final f d() {
        return c(true);
    }

    public void e(i iVar) {
        this.f2870b = iVar;
        if (b() != null) {
            f fVarB = b();
            fVarB.f4114f.f4131a = iVar;
            fVarB.invalidateSelf();
        }
        if (d() != null) {
            f fVarD = d();
            fVarD.f4114f.f4131a = iVar;
            fVarD.invalidateSelf();
        }
        if (a() != null) {
            a().setShapeAppearanceModel(iVar);
        }
    }

    public final void f(int i3, int i5) {
        MaterialButton materialButton = this.f2869a;
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        int paddingStart = materialButton.getPaddingStart();
        int paddingTop = this.f2869a.getPaddingTop();
        int paddingEnd = this.f2869a.getPaddingEnd();
        int paddingBottom = this.f2869a.getPaddingBottom();
        int i6 = this.f2872e;
        int i7 = this.f2873f;
        this.f2873f = i5;
        this.f2872e = i3;
        if (!this.o) {
            g();
        }
        this.f2869a.setPaddingRelative(paddingStart, (paddingTop + i3) - i6, paddingEnd, (paddingBottom + i5) - i7);
    }

    public final void g() {
        MaterialButton materialButton = this.f2869a;
        f fVar = new f(this.f2870b);
        fVar.n(this.f2869a.getContext());
        fVar.setTintList(this.f2876j);
        PorterDuff.Mode mode = this.f2875i;
        if (mode != null) {
            fVar.setTintMode(mode);
        }
        fVar.s(this.f2874h, this.f2877k);
        f fVar2 = new f(this.f2870b);
        fVar2.setTint(0);
        fVar2.r(this.f2874h, this.f2879n ? e.A(this.f2869a, R.attr.colorSurface) : 0);
        f fVar3 = new f(this.f2870b);
        this.f2878m = fVar3;
        fVar3.setTint(-1);
        RippleDrawable rippleDrawable = new RippleDrawable(t2.a.b(this.l), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{fVar2, fVar}), this.c, this.f2872e, this.f2871d, this.f2873f), this.f2878m);
        this.f2882r = rippleDrawable;
        materialButton.setInternalBackground(rippleDrawable);
        f fVarB = b();
        if (fVarB != null) {
            fVarB.o(this.f2883s);
        }
    }

    public final void h() {
        f fVarB = b();
        f fVarD = d();
        if (fVarB != null) {
            fVarB.s(this.f2874h, this.f2877k);
            if (fVarD != null) {
                fVarD.r(this.f2874h, this.f2879n ? e.A(this.f2869a, R.attr.colorSurface) : 0);
            }
        }
    }
}
