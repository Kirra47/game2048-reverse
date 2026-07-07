package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.appcompat.widget.x;

/* JADX INFO: loaded from: classes.dex */
public class w extends j0 {
    public final /* synthetic */ x.d o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ x f614p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(x xVar, View view, x.d dVar) {
        super(view);
        this.f614p = xVar;
        this.o = dVar;
    }

    @Override // androidx.appcompat.widget.j0
    public i.f b() {
        return this.o;
    }

    @Override // androidx.appcompat.widget.j0
    @SuppressLint({"SyntheticAccessor"})
    public boolean c() {
        if (this.f614p.getInternalPopup().c()) {
            return true;
        }
        this.f614p.b();
        return true;
    }
}
