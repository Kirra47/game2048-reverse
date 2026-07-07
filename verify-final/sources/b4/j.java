package b4;

import b4.e;
import f4.h;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import x3.b0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a4.c f1702b;
    public final a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ConcurrentLinkedQueue<i> f1703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1704e;

    public static final class a extends a4.a {
        public a(String str) {
            super(str, true);
        }

        @Override // a4.a
        public long a() {
            j jVar = j.this;
            long jNanoTime = System.nanoTime();
            i iVar = null;
            long j3 = Long.MIN_VALUE;
            int i3 = 0;
            int i5 = 0;
            for (i iVar2 : jVar.f1703d) {
                s.d.y(iVar2, "connection");
                synchronized (iVar2) {
                    if (jVar.b(iVar2, jNanoTime) > 0) {
                        i5++;
                    } else {
                        i3++;
                        long j5 = jNanoTime - iVar2.f1699p;
                        if (j5 > j3) {
                            iVar = iVar2;
                            j3 = j5;
                        }
                    }
                }
            }
            long j6 = jVar.f1701a;
            if (j3 < j6 && i3 <= jVar.f1704e) {
                if (i3 > 0) {
                    return j6 - j3;
                }
                if (i5 > 0) {
                    return j6;
                }
                return -1L;
            }
            s.d.x(iVar);
            synchronized (iVar) {
                if (!(!iVar.o.isEmpty()) && iVar.f1699p + j3 == jNanoTime) {
                    iVar.f1694i = true;
                    jVar.f1703d.remove(iVar);
                    Socket socket = iVar.c;
                    s.d.x(socket);
                    y3.c.e(socket);
                    if (!jVar.f1703d.isEmpty()) {
                        return 0L;
                    }
                    jVar.f1702b.a();
                    return 0L;
                }
                return 0L;
            }
        }
    }

    public j(a4.d dVar, int i3, long j3, TimeUnit timeUnit) {
        s.d.z(dVar, "taskRunner");
        this.f1704e = i3;
        this.f1701a = timeUnit.toNanos(j3);
        this.f1702b = dVar.f();
        this.c = new a(y3.c.g + " ConnectionPool");
        this.f1703d = new ConcurrentLinkedQueue<>();
        if (!(j3 > 0)) {
            throw new IllegalArgumentException(androidx.activity.result.a.g("keepAliveDuration <= 0: ", j3).toString());
        }
    }

    public final boolean a(x3.a aVar, e eVar, List<b0> list, boolean z4) {
        s.d.z(aVar, "address");
        s.d.z(eVar, "call");
        for (i iVar : this.f1703d) {
            s.d.y(iVar, "connection");
            synchronized (iVar) {
                if (z4) {
                    if (!iVar.j()) {
                    }
                }
                if (iVar.h(aVar, list)) {
                    eVar.b(iVar);
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(i iVar, long j3) {
        byte[] bArr = y3.c.f4568a;
        List<Reference<e>> list = iVar.o;
        int i3 = 0;
        while (i3 < list.size()) {
            Reference<e> reference = list.get(i3);
            if (reference.get() != null) {
                i3++;
            } else {
                StringBuilder sbL = androidx.activity.result.a.l("A connection to ");
                sbL.append(iVar.f1700q.f4323a.f4314a);
                sbL.append(" was leaked. ");
                sbL.append("Did you forget to close a response body?");
                String string = sbL.toString();
                h.a aVar = f4.h.c;
                f4.h.f2919a.k(string, ((e.b) reference).f1685a);
                list.remove(i3);
                iVar.f1694i = true;
                if (list.isEmpty()) {
                    iVar.f1699p = j3 - this.f1701a;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
