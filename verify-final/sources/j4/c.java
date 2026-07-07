package j4;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f3260f;
    public final /* synthetic */ w g;

    public c(b bVar, w wVar) {
        this.f3260f = bVar;
        this.g = wVar;
    }

    @Override // j4.w
    public z c() {
        return this.f3260f;
    }

    @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.f3260f;
        bVar.h();
        try {
            this.g.close();
            if (bVar.i()) {
                throw bVar.j(null);
            }
        } catch (IOException e5) {
            if (!bVar.i()) {
                throw e5;
            }
            throw bVar.j(e5);
        } finally {
            bVar.i();
        }
    }

    @Override // j4.w, java.io.Flushable
    public void flush() throws IOException {
        b bVar = this.f3260f;
        bVar.h();
        try {
            this.g.flush();
            if (bVar.i()) {
                throw bVar.j(null);
            }
        } catch (IOException e5) {
            if (!bVar.i()) {
                throw e5;
            }
            throw bVar.j(e5);
        } finally {
            bVar.i();
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("AsyncTimeout.sink(");
        sbL.append(this.g);
        sbL.append(')');
        return sbL.toString();
    }

    @Override // j4.w
    public void w(e eVar, long j3) throws IOException {
        s.d.z(eVar, "source");
        v2.e.n(eVar.g, 0L, j3);
        while (true) {
            long j5 = 0;
            if (j3 <= 0) {
                return;
            }
            t tVar = eVar.f3262f;
            while (true) {
                s.d.x(tVar);
                if (j5 >= 65536) {
                    break;
                }
                j5 += (long) (tVar.c - tVar.f3287b);
                if (j5 >= j3) {
                    j5 = j3;
                    break;
                }
                tVar = tVar.f3290f;
            }
            b bVar = this.f3260f;
            bVar.h();
            try {
                this.g.w(eVar, j5);
                if (bVar.i()) {
                    throw bVar.j(null);
                }
                j3 -= j5;
            } catch (IOException e5) {
                if (!bVar.i()) {
                    throw e5;
                }
                throw bVar.j(e5);
            } finally {
                bVar.i();
            }
        }
    }
}
