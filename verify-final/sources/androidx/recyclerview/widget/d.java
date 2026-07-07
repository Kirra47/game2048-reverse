package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1384f;
    public final /* synthetic */ k g;

    public d(k kVar, ArrayList arrayList) {
        this.g = kVar;
        this.f1384f = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (k.a aVar : this.f1384f) {
            k kVar = this.g;
            Objects.requireNonNull(kVar);
            RecyclerView.z zVar = aVar.f1413a;
            View view = zVar == null ? null : zVar.f1310a;
            RecyclerView.z zVar2 = aVar.f1414b;
            View view2 = zVar2 != null ? zVar2.f1310a : null;
            if (view != null) {
                ViewPropertyAnimator duration = view.animate().setDuration(kVar.f1246f);
                kVar.f1412r.add(aVar.f1413a);
                duration.translationX(aVar.f1416e - aVar.c);
                duration.translationY(aVar.f1417f - aVar.f1415d);
                duration.alpha(0.0f).setListener(new i(kVar, aVar, duration, view)).start();
            }
            if (view2 != null) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                kVar.f1412r.add(aVar.f1414b);
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(kVar.f1246f).alpha(1.0f).setListener(new j(kVar, aVar, viewPropertyAnimatorAnimate, view2)).start();
            }
        }
        this.f1384f.clear();
        this.g.f1409n.remove(this.f1384f);
    }
}
