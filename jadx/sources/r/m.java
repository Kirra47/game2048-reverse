package r;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class m {
    public static int c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f3771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList<p> f3772b = new ArrayList<>();

    public m(p pVar, int i3) {
        this.f3771a = null;
        c++;
        this.f3771a = pVar;
    }

    public final long a(f fVar, long j3) {
        p pVar = fVar.f3761d;
        if (pVar instanceof k) {
            return j3;
        }
        int size = fVar.f3767k.size();
        long jMin = j3;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = fVar.f3767k.get(i3);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f3761d != pVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f3763f) + j3));
                }
            }
        }
        if (fVar != pVar.f3785i) {
            return jMin;
        }
        long j5 = j3 - pVar.j();
        return Math.min(Math.min(jMin, a(pVar.f3784h, j5)), j5 - ((long) pVar.f3784h.f3763f));
    }

    public final long b(f fVar, long j3) {
        p pVar = fVar.f3761d;
        if (pVar instanceof k) {
            return j3;
        }
        int size = fVar.f3767k.size();
        long jMax = j3;
        for (int i3 = 0; i3 < size; i3++) {
            d dVar = fVar.f3767k.get(i3);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f3761d != pVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f3763f) + j3));
                }
            }
        }
        if (fVar != pVar.f3784h) {
            return jMax;
        }
        long j5 = j3 + pVar.j();
        return Math.max(Math.max(jMax, b(pVar.f3785i, j5)), j5 - ((long) pVar.f3785i.f3763f));
    }
}
