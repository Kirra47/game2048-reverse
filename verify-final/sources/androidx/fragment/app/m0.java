package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class m0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f1026f;
    public final /* synthetic */ r0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f1027h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ m f1028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1030k;
    public final /* synthetic */ ArrayList l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Object f1031m;

    public m0(Object obj, r0 r0Var, View view, m mVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f1026f = obj;
        this.g = r0Var;
        this.f1027h = view;
        this.f1028i = mVar;
        this.f1029j = arrayList;
        this.f1030k = arrayList2;
        this.l = arrayList3;
        this.f1031m = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj = this.f1026f;
        if (obj != null) {
            this.g.o(obj, this.f1027h);
            this.f1030k.addAll(p0.h(this.g, this.f1026f, this.f1028i, this.f1029j, this.f1027h));
        }
        if (this.l != null) {
            if (this.f1031m != null) {
                ArrayList<View> arrayList = new ArrayList<>();
                arrayList.add(this.f1027h);
                this.g.p(this.f1031m, this.l, arrayList);
            }
            this.l.clear();
            this.l.add(this.f1027h);
        }
    }
}
