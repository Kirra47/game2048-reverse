package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class t extends o {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ u f1475q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(u uVar, Context context) {
        super(context);
        this.f1475q = uVar;
    }

    @Override // androidx.recyclerview.widget.o, androidx.recyclerview.widget.RecyclerView.v
    public void c(View view, RecyclerView.w wVar, RecyclerView.v.a aVar) {
        u uVar = this.f1475q;
        int[] iArrA = uVar.a(uVar.f1364a.getLayoutManager(), view);
        int i3 = iArrA[0];
        int i5 = iArrA[1];
        int iCeil = (int) Math.ceil(((double) g(Math.max(Math.abs(i3), Math.abs(i5)))) / 0.3356d);
        if (iCeil > 0) {
            aVar.b(i3, i5, iCeil, this.f1467j);
        }
    }

    @Override // androidx.recyclerview.widget.o
    public float f(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // androidx.recyclerview.widget.o
    public int g(int i3) {
        return Math.min(100, super.g(i3));
    }
}
