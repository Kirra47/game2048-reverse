package j4;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f3247f;
    public final /* synthetic */ y g;

    public d(b bVar, y yVar) {
        this.f3247f = bVar;
        this.g = yVar;
    }

    @Override // j4.y
    public z c() {
        return this.f3247f;
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        b bVar = this.f3247f;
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

    @Override // j4.y
    public long g(e eVar, long j3) throws IOException {
        s.d.z(eVar, "sink");
        b bVar = this.f3247f;
        bVar.h();
        try {
            long jG = this.g.g(eVar, j3);
            if (bVar.i()) {
                throw bVar.j(null);
            }
            return jG;
        } catch (IOException e5) {
            if (bVar.i()) {
                throw bVar.j(e5);
            }
            throw e5;
        } finally {
            bVar.i();
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("AsyncTimeout.source(");
        sbL.append(this.g);
        sbL.append(')');
        return sbL.toString();
    }
}
