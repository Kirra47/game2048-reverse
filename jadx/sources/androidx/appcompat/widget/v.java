package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.SeekBar;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class v extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SeekBar f609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f611f;
    public PorterDuff.Mode g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f612h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f613i;

    public v(SeekBar seekBar) {
        super(seekBar);
        this.f611f = null;
        this.g = null;
        this.f612h = false;
        this.f613i = false;
        this.f609d = seekBar;
    }

    @Override // androidx.appcompat.widget.q
    public void a(AttributeSet attributeSet, int i3) {
        super.a(attributeSet, i3);
        Context context = this.f609d.getContext();
        int[] iArr = v2.e.l;
        z0 z0VarQ = z0.q(context, attributeSet, iArr, i3, 0);
        SeekBar seekBar = this.f609d;
        g0.o.s(seekBar, seekBar.getContext(), iArr, attributeSet, z0VarQ.f650b, i3, 0);
        Drawable drawableH = z0VarQ.h(0);
        if (drawableH != null) {
            this.f609d.setThumb(drawableH);
        }
        Drawable drawableG = z0VarQ.g(1);
        Drawable drawable = this.f610e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f610e = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(this.f609d);
            SeekBar seekBar2 = this.f609d;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            a0.a.c(drawableG, seekBar2.getLayoutDirection());
            if (drawableG.isStateful()) {
                drawableG.setState(this.f609d.getDrawableState());
            }
            c();
        }
        this.f609d.invalidate();
        if (z0VarQ.o(3)) {
            this.g = g0.c(z0VarQ.j(3, -1), this.g);
            this.f613i = true;
        }
        if (z0VarQ.o(2)) {
            this.f611f = z0VarQ.c(2);
            this.f612h = true;
        }
        z0VarQ.f650b.recycle();
        c();
    }

    public final void c() {
        Drawable drawable = this.f610e;
        if (drawable != null) {
            if (this.f612h || this.f613i) {
                Drawable drawableG = a0.a.g(drawable.mutate());
                this.f610e = drawableG;
                if (this.f612h) {
                    drawableG.setTintList(this.f611f);
                }
                if (this.f613i) {
                    this.f610e.setTintMode(this.g);
                }
                if (this.f610e.isStateful()) {
                    this.f610e.setState(this.f609d.getDrawableState());
                }
            }
        }
    }

    public void d(Canvas canvas) {
        if (this.f610e != null) {
            int max = this.f609d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f610e.getIntrinsicWidth();
                int intrinsicHeight = this.f610e.getIntrinsicHeight();
                int i3 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i5 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f610e.setBounds(-i3, -i5, i3, i5);
                float width = ((this.f609d.getWidth() - this.f609d.getPaddingLeft()) - this.f609d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f609d.getPaddingLeft(), this.f609d.getHeight() / 2);
                for (int i6 = 0; i6 <= max; i6++) {
                    this.f610e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
