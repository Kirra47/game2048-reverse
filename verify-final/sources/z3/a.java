package z3;

import b4.c;
import c4.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import s.d;
import v2.e;
import w3.g;
import w3.j;
import x3.a0;
import x3.q;
import x3.r;
import x3.t;
import x3.w;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class a implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0097a f4632a = new C0097a(null);

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    public static final class C0097a {
        public C0097a(e eVar) {
        }

        public static final y a(C0097a c0097a, y yVar) {
            if ((yVar != null ? yVar.l : null) == null) {
                return yVar;
            }
            Objects.requireNonNull(yVar);
            x xVar = yVar.f4460f;
            w wVar = yVar.g;
            int i3 = yVar.f4462i;
            String str = yVar.f4461h;
            q qVar = yVar.f4463j;
            r.a aVarC = yVar.f4464k.c();
            y yVar2 = yVar.f4465m;
            y yVar3 = yVar.f4466n;
            y yVar4 = yVar.o;
            long j3 = yVar.f4467p;
            long j5 = yVar.f4468q;
            c cVar = yVar.f4469r;
            if (!(i3 >= 0)) {
                throw new IllegalStateException(androidx.activity.result.a.f("code < 0: ", i3).toString());
            }
            if (xVar == null) {
                throw new IllegalStateException("request == null".toString());
            }
            if (wVar == null) {
                throw new IllegalStateException("protocol == null".toString());
            }
            if (str != null) {
                return new y(xVar, wVar, str, i3, qVar, aVarC.b(), null, yVar2, yVar3, yVar4, j3, j5, cVar);
            }
            throw new IllegalStateException("message == null".toString());
        }

        public final boolean b(String str) {
            return g.o0("Content-Length", str, true) || g.o0("Content-Encoding", str, true) || g.o0("Content-Type", str, true);
        }

        public final boolean c(String str) {
            return (g.o0("Connection", str, true) || g.o0("Keep-Alive", str, true) || g.o0("Proxy-Authenticate", str, true) || g.o0("Proxy-Authorization", str, true) || g.o0("TE", str, true) || g.o0("Trailers", str, true) || g.o0("Transfer-Encoding", str, true) || g.o0("Upgrade", str, true)) ? false : true;
        }
    }

    @Override // x3.t
    public y a(t.a aVar) {
        r rVar;
        f fVar = (f) aVar;
        b4.e eVar = fVar.f1756b;
        System.currentTimeMillis();
        x xVar = fVar.f1759f;
        d.z(xVar, "request");
        b bVar = new b(xVar, null);
        if (xVar.a().f4333j) {
            bVar = new b(null, null);
        }
        x xVar2 = bVar.f4633a;
        y yVar = bVar.f4634b;
        boolean z4 = eVar instanceof b4.e;
        if (xVar2 == null && yVar == null) {
            y.a aVar2 = new y.a();
            aVar2.g(fVar.f1759f);
            aVar2.f(w.HTTP_1_1);
            aVar2.c = 504;
            aVar2.e("Unsatisfiable Request (only-if-cached)");
            aVar2.g = y3.c.c;
            aVar2.f4478k = -1L;
            aVar2.l = System.currentTimeMillis();
            y yVarA = aVar2.a();
            d.z(eVar, "call");
            return yVarA;
        }
        if (xVar2 == null) {
            d.x(yVar);
            y.a aVar3 = new y.a(yVar);
            aVar3.b(C0097a.a(f4632a, yVar));
            y yVarA2 = aVar3.a();
            d.z(eVar, "call");
            return yVarA2;
        }
        if (yVar != null) {
            d.z(eVar, "call");
        }
        y yVarB = ((f) aVar).b(xVar2);
        if (yVar != null) {
            if (yVarB.f4462i == 304) {
                y.a aVar4 = new y.a(yVar);
                C0097a c0097a = f4632a;
                r rVar2 = yVar.f4464k;
                r rVar3 = yVarB.f4464k;
                ArrayList arrayList = new ArrayList(20);
                int size = rVar2.size();
                int i3 = 0;
                while (i3 < size) {
                    String strB = rVar2.b(i3);
                    String strD = rVar2.d(i3);
                    if (g.o0("Warning", strB, true)) {
                        rVar = rVar2;
                        if (g.v0(strD, "1", false, 2)) {
                        }
                        i3++;
                        rVar2 = rVar;
                    } else {
                        rVar = rVar2;
                    }
                    if (c0097a.b(strB) || !c0097a.c(strB) || rVar3.a(strB) == null) {
                        d.z(strB, "name");
                        d.z(strD, "value");
                        arrayList.add(strB);
                        arrayList.add(j.K0(strD).toString());
                    }
                    i3++;
                    rVar2 = rVar;
                }
                int size2 = rVar3.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    String strB2 = rVar3.b(i5);
                    if (!c0097a.b(strB2) && c0097a.c(strB2)) {
                        String strD2 = rVar3.d(i5);
                        d.z(strB2, "name");
                        d.z(strD2, "value");
                        arrayList.add(strB2);
                        arrayList.add(j.K0(strD2).toString());
                    }
                }
                Object[] array = arrayList.toArray(new String[0]);
                Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T>");
                r.a aVar5 = new r.a();
                List<String> list = aVar5.f4391a;
                d.z(list, "$this$addAll");
                list.addAll(n3.d.g0((String[]) array));
                aVar4.f4474f = aVar5;
                aVar4.f4478k = yVarB.f4467p;
                aVar4.l = yVarB.f4468q;
                C0097a c0097a2 = f4632a;
                aVar4.b(C0097a.a(c0097a2, yVar));
                y yVarA3 = C0097a.a(c0097a2, yVarB);
                aVar4.c("networkResponse", yVarA3);
                aVar4.f4475h = yVarA3;
                aVar4.a();
                a0 a0Var = yVarB.l;
                d.x(a0Var);
                a0Var.close();
                d.x(null);
                throw null;
            }
            a0 a0Var2 = yVar.l;
            if (a0Var2 != null) {
                y3.c.d(a0Var2);
            }
        }
        y.a aVar6 = new y.a(yVarB);
        C0097a c0097a3 = f4632a;
        aVar6.b(C0097a.a(c0097a3, yVar));
        y yVarA4 = C0097a.a(c0097a3, yVarB);
        aVar6.c("networkResponse", yVarA4);
        aVar6.f4475h = yVarA4;
        return aVar6.a();
    }
}
