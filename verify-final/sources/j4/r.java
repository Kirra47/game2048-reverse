package j4;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class r implements f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f3282f = new e();
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final w f3283h;

    public r(w wVar) {
        this.f3283h = wVar;
    }

    @Override // j4.f
    public e b() {
        return this.f3282f;
    }

    @Override // j4.w
    public z c() {
        return this.f3283h.c();
    }

    @Override // j4.w, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.g) {
            return;
        }
        Throwable th = null;
        try {
            e eVar = this.f3282f;
            long j3 = eVar.g;
            if (j3 > 0) {
                this.f3283h.w(eVar, j3);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.f3283h.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.g = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // j4.f
    public f d(byte[] bArr) {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.J(bArr);
        y();
        return this;
    }

    @Override // j4.f
    public f e(long j3) {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.e(j3);
        return y();
    }

    @Override // j4.f, j4.w, java.io.Flushable
    public void flush() {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f3282f;
        long j3 = eVar.g;
        if (j3 > 0) {
            this.f3283h.w(eVar, j3);
        }
        this.f3283h.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.g;
    }

    @Override // j4.f
    public f j(int i3) {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.P(i3);
        y();
        return this;
    }

    @Override // j4.f
    public f l(int i3) {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.O(i3);
        y();
        return this;
    }

    @Override // j4.f
    public f n(h hVar) {
        s.d.z(hVar, "byteString");
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.I(hVar);
        y();
        return this;
    }

    @Override // j4.f
    public f q(String str) {
        s.d.z(str, "string");
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.Q(str);
        y();
        return this;
    }

    @Override // j4.f
    public f s(int i3) {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.M(i3);
        y();
        return this;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("buffer(");
        sbL.append(this.f3283h);
        sbL.append(')');
        return sbL.toString();
    }

    @Override // j4.w
    public void w(e eVar, long j3) {
        s.d.z(eVar, "source");
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        this.f3282f.w(eVar, j3);
        y();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        s.d.z(byteBuffer, "source");
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        int iWrite = this.f3282f.write(byteBuffer);
        y();
        return iWrite;
    }

    public f y() {
        if (!(!this.g)) {
            throw new IllegalStateException("closed".toString());
        }
        e eVar = this.f3282f;
        long j3 = eVar.g;
        if (j3 == 0) {
            j3 = 0;
        } else {
            t tVar = eVar.f3262f;
            s.d.x(tVar);
            t tVar2 = tVar.g;
            s.d.x(tVar2);
            int i3 = tVar2.c;
            if (i3 < 8192 && tVar2.f3289e) {
                j3 -= (long) (i3 - tVar2.f3287b);
            }
        }
        if (j3 > 0) {
            this.f3283h.w(this.f3282f, j3);
        }
        return this;
    }
}
