package j4;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public final class m implements y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3260f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f3261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Inflater f3262i;

    public m(g gVar, Inflater inflater) {
        this.f3261h = gVar;
        this.f3262i = inflater;
    }

    @Override // j4.y
    public z c() {
        return this.f3261h.c();
    }

    @Override // j4.y, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.g) {
            return;
        }
        this.f3262i.end();
        this.g = true;
        this.f3261h.close();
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
                    if (this.f3262i.needsInput() && !this.f3261h.r()) {
                        t tVar = this.f3261h.b().f3248f;
                        s.d.x(tVar);
                        int i3 = tVar.c;
                        int i5 = tVar.f3273b;
                        int i6 = i3 - i5;
                        this.f3260f = i6;
                        this.f3262i.setInput(tVar.f3272a, i5, i6);
                    }
                    int iInflate = this.f3262i.inflate(tVarH.f3272a, tVarH.c, iMin);
                    int i7 = this.f3260f;
                    if (i7 != 0) {
                        int remaining = i7 - this.f3262i.getRemaining();
                        this.f3260f -= remaining;
                        this.f3261h.a(remaining);
                    }
                    if (iInflate > 0) {
                        tVarH.c += iInflate;
                        j5 = iInflate;
                        eVar.g += j5;
                    } else {
                        if (tVarH.f3273b == tVarH.c) {
                            eVar.f3248f = tVarH.a();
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
            if (this.f3262i.finished() || this.f3262i.needsDictionary()) {
                return -1L;
            }
        } while (!this.f3261h.r());
        throw new EOFException("source exhausted prematurely");
    }
}
