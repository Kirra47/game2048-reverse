package f;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.StateSet;
import f.b;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class d extends b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f2842s;
    public boolean t;

    public static class a extends b.c {
        public int[][] J;

        public a(a aVar, d dVar, Resources resources) {
            super(aVar, dVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[this.g.length][];
            }
        }

        @Override // f.b.c
        public void e() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[][] iArr3 = this.J;
                iArr2[length] = iArr3[length] != null ? (int[]) iArr3[length].clone() : null;
            }
            this.J = iArr2;
        }

        public int g(int[] iArr) {
            int[][] iArr2 = this.J;
            int i3 = this.f2826h;
            for (int i5 = 0; i5 < i3; i5++) {
                if (StateSet.stateSetMatches(iArr2[i5], iArr)) {
                    return i5;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new d(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new d(this, resources);
        }
    }

    public d(a aVar) {
    }

    public d(a aVar, Resources resources) {
        e(new a(aVar, this, resources));
        onStateChange(getState());
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // f.b
    public void e(b.c cVar) {
        this.f2810f = cVar;
        int i3 = this.l;
        if (i3 >= 0) {
            Drawable drawableD = cVar.d(i3);
            this.f2811h = drawableD;
            if (drawableD != null) {
                c(drawableD);
            }
        }
        this.f2812i = null;
        if (cVar instanceof a) {
            this.f2842s = (a) cVar;
        }
    }

    @Override // f.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a b() {
        return new a(this.f2842s, this, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.t) {
            super.mutate();
            this.f2842s.e();
            this.t = true;
        }
        return this;
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iG = this.f2842s.g(iArr);
        if (iG < 0) {
            iG = this.f2842s.g(StateSet.WILD_CARD);
        }
        return d(iG) || zOnStateChange;
    }
}
