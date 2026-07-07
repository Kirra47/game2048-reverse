package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1385f;
    public final /* synthetic */ k g;

    public e(k kVar, ArrayList arrayList) {
        this.g = kVar;
        this.f1385f = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (RecyclerView.z zVar : this.f1385f) {
            k kVar = this.g;
            Objects.requireNonNull(kVar);
            View view = zVar.f1310a;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            kVar.o.add(zVar);
            viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(kVar.c).setListener(new g(kVar, zVar, view, viewPropertyAnimatorAnimate)).start();
        }
        this.f1385f.clear();
        this.g.l.remove(this.f1385f);
    }
}
