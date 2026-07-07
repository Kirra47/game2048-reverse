package t0;

import android.view.View;
import android.view.ViewGroup;
import com.magicalstory.game2048.R;
import java.util.ArrayList;
import t0.g;

/* JADX INFO: loaded from: classes.dex */
public class v extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f3935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f3936b;
    public final /* synthetic */ View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f3937d;

    public v(w wVar, ViewGroup viewGroup, View view, View view2) {
        this.f3937d = wVar;
        this.f3935a = viewGroup;
        this.f3936b = view;
        this.c = view2;
    }

    @Override // t0.j, t0.g.d
    public void a(g gVar) {
        this.f3935a.getOverlay().remove(this.f3936b);
    }

    @Override // t0.g.d
    public void b(g gVar) {
        this.c.setTag(R.id.save_overlay_view, null);
        this.f3935a.getOverlay().remove(this.f3936b);
        gVar.v(this);
    }

    @Override // t0.j, t0.g.d
    public void c(g gVar) {
        if (this.f3936b.getParent() == null) {
            this.f3935a.getOverlay().add(this.f3936b);
            return;
        }
        w wVar = this.f3937d;
        int size = wVar.f3908r.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else {
                wVar.f3908r.get(size).cancel();
            }
        }
        ArrayList<g.d> arrayList = wVar.v;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) wVar.v.clone();
        int size2 = arrayList2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            ((g.d) arrayList2.get(i3)).d(wVar);
        }
    }
}
