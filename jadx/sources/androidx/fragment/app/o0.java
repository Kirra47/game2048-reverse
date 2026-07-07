package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.p0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class o0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f1039f;
    public final /* synthetic */ n.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f1040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p0.b f1041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f1043k;
    public final /* synthetic */ m l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f1044m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f1045n;
    public final /* synthetic */ ArrayList o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1046p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Rect f1047q;

    public o0(r0 r0Var, n.a aVar, Object obj, p0.b bVar, ArrayList arrayList, View view, m mVar, m mVar2, boolean z4, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f1039f = r0Var;
        this.g = aVar;
        this.f1040h = obj;
        this.f1041i = bVar;
        this.f1042j = arrayList;
        this.f1043k = view;
        this.l = mVar;
        this.f1044m = mVar2;
        this.f1045n = z4;
        this.o = arrayList2;
        this.f1046p = obj2;
        this.f1047q = rect;
    }

    @Override // java.lang.Runnable
    public void run() {
        n.a<String, View> aVarE = p0.e(this.f1039f, this.g, this.f1040h, this.f1041i);
        if (aVarE != null) {
            this.f1042j.addAll(aVarE.values());
            this.f1042j.add(this.f1043k);
        }
        p0.c(this.l, this.f1044m, this.f1045n, aVarE, false);
        Object obj = this.f1040h;
        if (obj != null) {
            this.f1039f.x(obj, this.o, this.f1042j);
            View viewK = p0.k(aVarE, this.f1041i, this.f1046p, this.f1045n);
            if (viewK != null) {
                this.f1039f.j(viewK, this.f1047q);
            }
        }
    }
}
