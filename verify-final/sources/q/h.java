package q;

import java.util.ArrayList;
import r.o;

/* JADX INFO: loaded from: classes.dex */
public class h extends d implements g {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public d[] f3667l0 = new d[4];

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f3668m0 = 0;

    public void P(ArrayList<o> arrayList, int i3, o oVar) {
        for (int i5 = 0; i5 < this.f3668m0; i5++) {
            oVar.a(this.f3667l0[i5]);
        }
        for (int i6 = 0; i6 < this.f3668m0; i6++) {
            r.i.a(this.f3667l0[i6], i3, arrayList, oVar);
        }
    }

    @Override // q.g
    public void a(e eVar) {
    }
}
