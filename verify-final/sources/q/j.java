package q;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j extends d {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ArrayList<d> f3669l0 = new ArrayList<>();

    @Override // q.d
    public void B() {
        this.f3669l0.clear();
        super.B();
    }

    @Override // q.d
    public void D(p.c cVar) {
        super.D(cVar);
        int size = this.f3669l0.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.f3669l0.get(i3).D(cVar);
        }
    }

    public void P() {
        ArrayList<d> arrayList = this.f3669l0;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = this.f3669l0.get(i3);
            if (dVar instanceof j) {
                ((j) dVar).P();
            }
        }
    }
}
