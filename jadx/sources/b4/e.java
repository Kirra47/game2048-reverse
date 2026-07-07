package b4;

import com.magicalstory.game2048.b;
import f4.h;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import x3.o;
import x3.v;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class e implements x3.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f1656f;
    public final o g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f1657h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f1658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f1659j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f1660k;
    public i l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1661m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public b4.c f1662n;
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1663p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1664q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f1665r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile b4.c f1666s;
    public volatile i t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final v f1667u;
    public final x v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f1668w;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public volatile AtomicInteger f1669f = new AtomicInteger(0);
        public final x3.e g;

        public a(x3.e eVar) {
            this.g = eVar;
        }

        public final String a() {
            return e.this.v.f4438b.f4383e;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar;
            StringBuilder sbL = androidx.activity.result.a.l("OkHttp ");
            sbL.append(e.this.v.f4438b.f());
            String string = sbL.toString();
            Thread threadCurrentThread = Thread.currentThread();
            s.d.y(threadCurrentThread, "currentThread");
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(string);
            try {
                e.this.f1657h.h();
                boolean z4 = false;
                try {
                    try {
                        y yVarF = e.this.f();
                        try {
                            ((b.C0026b) this.g).f2256a.b(e.this, yVarF);
                            eVar = e.this;
                        } catch (IOException e5) {
                            e = e5;
                            z4 = true;
                            if (z4) {
                                h.a aVar = f4.h.c;
                                f4.h.f2905a.i("Callback failure for " + e.a(e.this), 4, e);
                            } else {
                                ((b.C0026b) this.g).f2256a.a(e.this, e);
                            }
                            eVar = e.this;
                        } catch (Throwable th) {
                            th = th;
                            z4 = true;
                            e.this.d();
                            if (!z4) {
                                IOException iOException = new IOException("canceled due to " + th);
                                v2.e.d(iOException, th);
                                ((b.C0026b) this.g).f2256a.a(e.this, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        e.this.f1667u.f4397f.a(this);
                        throw th2;
                    }
                } catch (IOException e6) {
                    e = e6;
                } catch (Throwable th3) {
                    th = th3;
                }
                eVar.f1667u.f4397f.a(this);
            } finally {
                threadCurrentThread.setName(name);
            }
        }
    }

    public static final class b extends WeakReference<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f1671a;

        public b(e eVar, Object obj) {
            super(eVar);
            this.f1671a = obj;
        }
    }

    public static final class c extends j4.b {
        public c() {
        }

        @Override // j4.b
        public void k() {
            e.this.d();
        }
    }

    public e(v vVar, x xVar, boolean z4) {
        s.d.z(vVar, "client");
        s.d.z(xVar, "originalRequest");
        this.f1667u = vVar;
        this.v = xVar;
        this.f1668w = z4;
        this.f1656f = (j) vVar.g.g;
        this.g = vVar.f4400j.a(this);
        c cVar = new c();
        cVar.g(0, TimeUnit.MILLISECONDS);
        this.f1657h = cVar;
        this.f1658i = new AtomicBoolean();
        this.f1664q = true;
    }

    public static final String a(e eVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(eVar.f1665r ? "canceled " : "");
        sb.append(eVar.f1668w ? "web socket" : "call");
        sb.append(" to ");
        sb.append(eVar.v.f4438b.f());
        return sb.toString();
    }

    public final void b(i iVar) {
        byte[] bArr = y3.c.f4554a;
        if (!(this.l == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.l = iVar;
        iVar.o.add(new b(this, this.f1659j));
    }

    public final <E extends IOException> E c(E e5) {
        E interruptedIOException;
        o oVar;
        Socket socketI;
        byte[] bArr = y3.c.f4554a;
        i iVar = this.l;
        if (iVar != null) {
            synchronized (iVar) {
                socketI = i();
            }
            if (this.l == null) {
                if (socketI != null) {
                    y3.c.e(socketI);
                }
                Objects.requireNonNull(this.g);
            } else {
                if (!(socketI == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        if (!this.f1661m && this.f1657h.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (e5 != null) {
                interruptedIOException.initCause(e5);
            }
        } else {
            interruptedIOException = e5;
        }
        if (e5 != null) {
            oVar = this.g;
            s.d.x(interruptedIOException);
        } else {
            oVar = this.g;
        }
        Objects.requireNonNull(oVar);
        return interruptedIOException;
    }

    public Object clone() {
        return new e(this.f1667u, this.v, this.f1668w);
    }

    public void d() {
        Socket socket;
        if (this.f1665r) {
            return;
        }
        this.f1665r = true;
        b4.c cVar = this.f1666s;
        if (cVar != null) {
            cVar.f1639f.cancel();
        }
        i iVar = this.t;
        if (iVar != null && (socket = iVar.f1675b) != null) {
            y3.c.e(socket);
        }
        Objects.requireNonNull(this.g);
    }

    public final void e(boolean z4) {
        b4.c cVar;
        synchronized (this) {
            if (!this.f1664q) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z4 && (cVar = this.f1666s) != null) {
            cVar.f1639f.cancel();
            cVar.c.g(cVar, true, true, null);
        }
        this.f1662n = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final y f() throws Throwable {
        ArrayList arrayList = new ArrayList();
        n3.f.n0(arrayList, this.f1667u.f4398h);
        arrayList.add(new c4.h(this.f1667u));
        arrayList.add(new c4.a(this.f1667u.o));
        Objects.requireNonNull(this.f1667u);
        arrayList.add(new z3.a());
        arrayList.add(b4.a.f1631a);
        if (!this.f1668w) {
            n3.f.n0(arrayList, this.f1667u.f4399i);
        }
        arrayList.add(new c4.b(this.f1668w));
        x xVar = this.v;
        v vVar = this.f1667u;
        c4.f fVar = new c4.f(this, arrayList, 0, null, xVar, vVar.A, vVar.B, vVar.C);
        boolean z4 = false;
        try {
            y yVarB = fVar.b(this.v);
            if (this.f1665r) {
                y3.c.d(yVarB);
                throw new IOException("Canceled");
            }
            h(null);
            return yVarB;
        } catch (IOException e5) {
            try {
                IOException iOExceptionH = h(e5);
                if (iOExceptionH == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionH;
            } catch (Throwable th) {
                th = th;
                z4 = true;
                if (!z4) {
                    h(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z4) {
            }
            throw th;
        }
    }

    public final <E extends IOException> E g(b4.c cVar, boolean z4, boolean z5, E e5) {
        boolean z6;
        boolean z7;
        if (!s.d.q(cVar, this.f1666s)) {
            return e5;
        }
        synchronized (this) {
            z6 = false;
            if (z4) {
                try {
                    if (!this.o) {
                        if (z5 || !this.f1663p) {
                            z7 = false;
                        }
                    }
                    if (z4) {
                        this.o = false;
                    }
                    if (z5) {
                        this.f1663p = false;
                    }
                    boolean z8 = this.o;
                    boolean z9 = (z8 || this.f1663p) ? false : true;
                    if (!z8 && !this.f1663p) {
                        if (!this.f1664q) {
                            z6 = true;
                        }
                    }
                    z7 = z6;
                    z6 = z9;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z5) {
                }
                z7 = false;
            }
        }
        if (z6) {
            this.f1666s = null;
            i iVar = this.l;
            if (iVar != null) {
                synchronized (iVar) {
                    iVar.l++;
                }
            }
        }
        return z7 ? (E) c(e5) : e5;
    }

    public final IOException h(IOException iOException) {
        boolean z4;
        synchronized (this) {
            z4 = false;
            if (this.f1664q) {
                this.f1664q = false;
                if (!this.o) {
                    if (!this.f1663p) {
                        z4 = true;
                    }
                }
            }
        }
        return z4 ? c(iOException) : iOException;
    }

    public final Socket i() {
        i iVar = this.l;
        s.d.x(iVar);
        byte[] bArr = y3.c.f4554a;
        List<Reference<e>> list = iVar.o;
        Iterator<Reference<e>> it = list.iterator();
        boolean z4 = false;
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                i3 = -1;
                break;
            }
            if (s.d.q(it.next().get(), this)) {
                break;
            }
            i3++;
        }
        if (!(i3 != -1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        list.remove(i3);
        this.l = null;
        if (list.isEmpty()) {
            iVar.f1685p = System.nanoTime();
            j jVar = this.f1656f;
            Objects.requireNonNull(jVar);
            byte[] bArr2 = y3.c.f4554a;
            if (iVar.f1680i || jVar.f1690e == 0) {
                iVar.f1680i = true;
                jVar.f1689d.remove(iVar);
                if (jVar.f1689d.isEmpty()) {
                    jVar.f1688b.a();
                }
                z4 = true;
            } else {
                jVar.f1688b.c(jVar.c, 0L);
            }
            if (z4) {
                Socket socket = iVar.c;
                s.d.x(socket);
                return socket;
            }
        }
        return null;
    }
}
