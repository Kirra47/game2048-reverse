package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class s0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1083f;
    public final /* synthetic */ Map g;

    public s0(r0 r0Var, ArrayList arrayList, Map map) {
        this.f1083f = arrayList;
        this.g = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        int size = this.f1083f.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) this.f1083f.get(i3);
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                Iterator it = this.g.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (transitionName.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                view.setTransitionName(str);
            }
        }
    }
}
