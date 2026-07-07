package j4;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class m implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3274f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f3275h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Inflater f3276i;

    public m(g gVar, Inflater inflater) {
        this.f3275h = gVar;
        this.f3276i = inflater;
    }

    @Override // j4.y
    public z c() {
        return this.f3275h.c();
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.g) {
            return;
        }
        this.f3276i.end();
        this.g = true;
        this.f3275h.close();
    }

    @Override // j4.y
    public long g(e eVar, long j3) throws IOException {
        long j5;
        s.d.z(eVar, "sink");
        do {
            if (!(j3 >= 0)) {
                throw new IllegalArgumentException(androidx.activity.result.a.g("byteCount < 0: ", j3).toString());
            }
            if (!(!this.g)) {
                throw new IllegalStateException("closed".toString());
            }
            if (j3 == 0) {
                j5 = 0;
            } else {
                try {
                    t tVarH = eVar.H(1);
                    int iMin = (int) Math.min(j3, 8192 - tVarH.c);
                    if (this.f3276i.needsInput() && !this.f3275h.r()) {
                        t tVar = this.f3275h.b().f3262f;
                        s.d.x(tVar);
                        int i3 = tVar.c;
                        int i5 = tVar.f3287b;
                        int i6 = i3 - i5;
                        this.f3274f = i6;
                        this.f3276i.setInput(tVar.f3286a, i5, i6);
                    }
                    int iInflate = this.f3276i.inflate(tVarH.f3286a, tVarH.c, iMin);
                    int i7 = this.f3274f;
                    if (i7 != 0) {
                        int remaining = i7 - this.f3276i.getRemaining();
                        this.f3274f -= remaining;
                        this.f3275h.a(remaining);
                    }
                    if (iInflate > 0) {
                        tVarH.c += iInflate;
                        j5 = iInflate;
                        eVar.g += j5;
                    } else {
                        if (tVarH.f3287b == tVarH.c) {
                            eVar.f3262f = tVarH.a();
                            u.b(tVarH);
                        }
                        j5 = 0;
                    }
                } catch (DataFormatException e5) {
                    throw new IOException(e5);
                }
            }
            if (j5 > 0) {
                return j5;
            }
            if (this.f3276i.finished() || this.f3276i.needsDictionary()) {
                return -1L;
            }
        } while (!this.f3275h.r());
        throw new EOFException("source exhausted prematurely");
    }
}
