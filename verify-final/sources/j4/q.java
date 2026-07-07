package j4;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class q implements w {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final OutputStream f3281f;
    public final z g;

    public q(OutputStream outputStream, z zVar) {
        this.f3281f = outputStream;
        this.g = zVar;
    }

    @Override // j4.w
    public z c() {
        return this.g;
    }

    @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f3281f.close();
    }

    @Override // j4.w, java.io.Flushable
    public void flush() throws IOException {
        this.f3281f.flush();
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("sink(");
        sbL.append(this.f3281f);
        sbL.append(')');
        return sbL.toString();
    }

    @Override // j4.w
    public void w(e eVar, long j3) throws IOException {
        s.d.z(eVar, "source");
        v2.e.n(eVar.g, 0L, j3);
        while (j3 > 0) {
            this.g.f();
            t tVar = eVar.f3262f;
            s.d.x(tVar);
            int iMin = (int) Math.min(j3, tVar.c - tVar.f3287b);
            this.f3281f.write(tVar.f3286a, tVar.f3287b, iMin);
            int i3 = tVar.f3287b + iMin;
            tVar.f3287b = i3;
            long j5 = iMin;
            j3 -= j5;
            eVar.g -= j5;
            if (i3 == tVar.c) {
                eVar.f3262f = tVar.a();
                u.b(tVar);
            }
        }
    }
}
