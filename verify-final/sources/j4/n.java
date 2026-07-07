package j4;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class n implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InputStream f3277f;
    public final z g;

    public n(InputStream inputStream, z zVar) {
        this.f3277f = inputStream;
        this.g = zVar;
    }

    @Override // j4.y
    public z c() {
        return this.g;
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3277f.close();
    }

    @Override // j4.y
    public long g(e eVar, long j3) throws IOException {
        s.d.z(eVar, "sink");
        if (j3 == 0) {
            return 0L;
        }
        if (!(j3 >= 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
        }
        try {
            this.g.f();
            t tVarH = eVar.H(1);
            int i3 = this.f3277f.read(tVarH.f3286a, tVarH.c, (int) Math.min(j3, 8192 - tVarH.c));
            if (i3 != -1) {
                tVarH.c += i3;
                long j5 = i3;
                eVar.g += j5;
                return j5;
            }
            if (tVarH.f3287b != tVarH.c) {
                return -1L;
            }
            eVar.f3262f = tVarH.a();
            u.b(tVarH);
            return -1L;
        } catch (AssertionError e5) {
            if (s.d.N(e5)) {
                throw new IOException(e5);
            }
            throw e5;
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("source(");
        sbL.append(this.f3277f);
        sbL.append(')');
        return sbL.toString();
    }
}
