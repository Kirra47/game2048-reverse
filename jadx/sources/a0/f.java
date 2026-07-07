package a0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Drawable.ConstantState f12b;
    public ColorStateList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f13d;

    public f(f fVar) {
        this.c = null;
        this.f13d = d.l;
        if (fVar != null) {
            this.f11a = fVar.f11a;
            this.f12b = fVar.f12b;
            this.c = fVar.c;
            this.f13d = fVar.f13d;
        }
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i3 = this.f11a;
        Drawable.ConstantState constantState = this.f12b;
        return i3 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return new e(this, null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new e(this, resources);
    }
}
