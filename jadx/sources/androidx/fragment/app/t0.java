package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1090f;
    public final /* synthetic */ Map g;

    public t0(r0 r0Var, ArrayList arrayList, Map map) {
        this.f1090f = arrayList;
        this.g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        int size = this.f1090f.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) this.f1090f.get(i3);
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            view.setTransitionName((String) this.g.get(view.getTransitionName()));
        }
    }
}
