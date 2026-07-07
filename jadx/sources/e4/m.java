package e4;

import e4.o;
import j4.y;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import x3.v;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class m implements c4.d {
    public static final List<String> g = y3.c.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List<String> f2736h = y3.c.l("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile o f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f2738b;
    public volatile boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b4.i f2739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c4.f f2740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f2741f;

    public m(v vVar, b4.i iVar, c4.f fVar, f fVar2) {
        this.f2739d = iVar;
        this.f2740e = fVar;
        this.f2741f = fVar2;
        List<w> list = vVar.f4409w;
        w wVar = w.H2_PRIOR_KNOWLEDGE;
        this.f2738b = list.contains(wVar) ? wVar : w.HTTP_2;
    }

    @Override // c4.d
    public y a(x3.y yVar) {
        o oVar = this.f2737a;
        s.d.x(oVar);
        return oVar.g;
    }

    @Override // c4.d
    public long b(x3.y yVar) {
        if (c4.e.a(yVar)) {
            return y3.c.k(yVar);
        }
        return 0L;
    }

    @Override // c4.d
    public void c(x xVar) throws IOException {
        int i3;
        o oVar;
        boolean z4;
        if (this.f2737a != null) {
            return;
        }
        boolean z5 = xVar.f4440e != null;
        x3.r rVar = xVar.f4439d;
        ArrayList arrayList = new ArrayList(rVar.size() + 4);
        arrayList.add(new c(c.f2661f, xVar.c));
        j4.h hVar = c.g;
        x3.s sVar = xVar.f4438b;
        s.d.z(sVar, "url");
        String strB = sVar.b();
        String strD = sVar.d();
        if (strD != null) {
            strB = strB + '?' + strD;
        }
        arrayList.add(new c(hVar, strB));
        String strA = xVar.f4439d.a("Host");
        if (strA != null) {
            arrayList.add(new c(c.f2663i, strA));
        }
        arrayList.add(new c(c.f2662h, xVar.f4438b.f4381b));
        int size = rVar.size();
        for (int i5 = 0; i5 < size; i5++) {
            String strB2 = rVar.b(i5);
            Locale locale = Locale.US;
            s.d.y(locale, "Locale.US");
            Objects.requireNonNull(strB2, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = strB2.toLowerCase(locale);
            s.d.y(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            if (!g.contains(lowerCase) || (s.d.q(lowerCase, "te") && s.d.q(rVar.d(i5), "trailers"))) {
                arrayList.add(new c(lowerCase, rVar.d(i5)));
            }
        }
        f fVar = this.f2741f;
        Objects.requireNonNull(fVar);
        boolean z6 = !z5;
        synchronized (fVar.E) {
            synchronized (fVar) {
                if (fVar.f2689k > 1073741823) {
                    fVar.C(b.REFUSED_STREAM);
                }
                if (fVar.l) {
                    throw new a();
                }
                i3 = fVar.f2689k;
                fVar.f2689k = i3 + 2;
                oVar = new o(i3, fVar, z6, false, null);
                z4 = !z5 || fVar.B >= fVar.C || oVar.c >= oVar.f2754d;
                if (oVar.i()) {
                    fVar.f2686h.put(Integer.valueOf(i3), oVar);
                }
            }
            fVar.E.C(z6, i3, arrayList);
        }
        if (z4) {
            fVar.E.flush();
        }
        this.f2737a = oVar;
        if (this.c) {
            o oVar2 = this.f2737a;
            s.d.x(oVar2);
            oVar2.e(b.CANCEL);
            throw new IOException("Canceled");
        }
        o oVar3 = this.f2737a;
        s.d.x(oVar3);
        o.c cVar = oVar3.f2758i;
        long j3 = this.f2740e.f1746h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        cVar.g(j3, timeUnit);
        o oVar4 = this.f2737a;
        s.d.x(oVar4);
        oVar4.f2759j.g(this.f2740e.f1747i, timeUnit);
    }

    @Override // c4.d
    public void cancel() {
        this.c = true;
        o oVar = this.f2737a;
        if (oVar != null) {
            oVar.e(b.CANCEL);
        }
    }

    @Override // c4.d
    public void d() throws SocketTimeoutException {
        o oVar = this.f2737a;
        s.d.x(oVar);
        ((o.a) oVar.g()).close();
    }

    @Override // c4.d
    public j4.w e(x xVar, long j3) {
        o oVar = this.f2737a;
        s.d.x(oVar);
        return oVar.g();
    }

    @Override // c4.d
    public void f() {
        this.f2741f.E.flush();
    }

    @Override // c4.d
    public y.a g(boolean z4) throws IOException {
        x3.r rVar;
        o oVar = this.f2737a;
        s.d.x(oVar);
        synchronized (oVar) {
            oVar.f2758i.h();
            while (oVar.f2755e.isEmpty() && oVar.f2760k == null) {
                try {
                    oVar.l();
                } catch (Throwable th) {
                    oVar.f2758i.l();
                    throw th;
                }
            }
            oVar.f2758i.l();
            if (!(!oVar.f2755e.isEmpty())) {
                IOException iOException = oVar.l;
                if (iOException != null) {
                    throw iOException;
                }
                b bVar = oVar.f2760k;
                s.d.x(bVar);
                throw new t(bVar);
            }
            x3.r rVarRemoveFirst = oVar.f2755e.removeFirst();
            s.d.y(rVarRemoveFirst, "headersQueue.removeFirst()");
            rVar = rVarRemoveFirst;
        }
        w wVar = this.f2738b;
        s.d.z(wVar, "protocol");
        ArrayList arrayList = new ArrayList(20);
        int size = rVar.size();
        c4.i iVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            String strB = rVar.b(i3);
            String strD = rVar.d(i3);
            if (s.d.q(strB, ":status")) {
                iVarA = c4.i.a("HTTP/1.1 " + strD);
            } else if (!f2736h.contains(strB)) {
                s.d.z(strB, "name");
                s.d.z(strD, "value");
                arrayList.add(strB);
                arrayList.add(w3.j.K0(strD).toString());
            }
        }
        if (iVarA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        y.a aVar = new y.a();
        aVar.f(wVar);
        aVar.c = iVarA.f1752b;
        aVar.e(iVarA.c);
        Object[] array = arrayList.toArray(new String[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
        aVar.d(new x3.r((String[]) array, null));
        if (z4 && aVar.c == 100) {
            return null;
        }
        return aVar;
    }

    @Override // c4.d
    public b4.i h() {
        return this.f2739d;
    }
}
