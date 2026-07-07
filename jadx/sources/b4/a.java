package b4;

import java.io.IOException;
import java.util.Objects;
import x3.t;
import x3.v;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1631a = new a();

    @Override // x3.t
    public y a(t.a aVar) throws IOException {
        c4.f fVar = (c4.f) aVar;
        e eVar = fVar.f1742b;
        Objects.requireNonNull(eVar);
        synchronized (eVar) {
            if (!eVar.f1664q) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!eVar.f1663p)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!eVar.o)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        d dVar = eVar.f1660k;
        s.d.x(dVar);
        v vVar = eVar.f1667u;
        s.d.z(vVar, "client");
        try {
            c cVar = new c(eVar, eVar.g, dVar, dVar.a(fVar.g, fVar.f1746h, fVar.f1747i, 0, vVar.f4401k, !s.d.q(fVar.f1745f.c, "GET")).k(vVar, fVar));
            eVar.f1662n = cVar;
            eVar.f1666s = cVar;
            synchronized (eVar) {
                eVar.o = true;
                eVar.f1663p = true;
            }
            if (eVar.f1665r) {
                throw new IOException("Canceled");
            }
            return c4.f.a(fVar, 0, cVar, null, 0, 0, 0, 61).b(fVar.f1745f);
        } catch (l e5) {
            dVar.c(e5.f1693f);
            throw e5;
        } catch (IOException e6) {
            dVar.c(e6);
            throw new l(e6);
        }
    }
}
