package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1378f;
    public final /* synthetic */ k g;

    public c(k kVar, ArrayList arrayList) {
        this.g = kVar;
        this.f1378f = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (k.b bVar : this.f1378f) {
            k kVar = this.g;
            RecyclerView.z zVar = bVar.f1418a;
            int i3 = bVar.f1419b;
            int i5 = bVar.c;
            int i6 = bVar.f1420d;
            int i7 = bVar.f1421e;
            Objects.requireNonNull(kVar);
            View view = zVar.f1310a;
            int i8 = i6 - i3;
            int i9 = i7 - i5;
            if (i8 != 0) {
                view.animate().translationX(0.0f);
            }
            if (i9 != 0) {
                view.animate().translationY(0.0f);
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.f1410p.add(zVar);
            viewPropertyAnimatorAnimate.setDuration(kVar.f1245e).setListener(new h(kVar, zVar, i8, view, i9, viewPropertyAnimatorAnimate)).start();
        }
        this.f1378f.clear();
        this.g.f1408m.remove(this.f1378f);
    }
}
