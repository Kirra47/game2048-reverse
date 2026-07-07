package c4;

import java.util.List;
import x3.t;
import x3.x;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public final class f implements t.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b4.e f1756b;
    public final List<t> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b4.c f1758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f1759f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1761i;

    /* JADX WARN: Multi-variable type inference failed */
    public f(b4.e eVar, List<? extends t> list, int i3, b4.c cVar, x xVar, int i5, int i6, int i7) {
        s.d.z(eVar, "call");
        s.d.z(list, "interceptors");
        s.d.z(xVar, "request");
        this.f1756b = eVar;
        this.c = list;
        this.f1757d = i3;
        this.f1758e = cVar;
        this.f1759f = xVar;
        this.g = i5;
        this.f1760h = i6;
        this.f1761i = i7;
    }

    public static f a(f fVar, int i3, b4.c cVar, x xVar, int i5, int i6, int i7, int i8) {
        int i9 = (i8 & 1) != 0 ? fVar.f1757d : i3;
        b4.c cVar2 = (i8 & 2) != 0 ? fVar.f1758e : cVar;
        x xVar2 = (i8 & 4) != 0 ? fVar.f1759f : xVar;
        int i10 = (i8 & 8) != 0 ? fVar.g : i5;
        int i11 = (i8 & 16) != 0 ? fVar.f1760h : i6;
        int i12 = (i8 & 32) != 0 ? fVar.f1761i : i7;
        s.d.z(xVar2, "request");
        return new f(fVar.f1756b, fVar.c, i9, cVar2, xVar2, i10, i11, i12);
    }

    public y b(x xVar) {
        s.d.z(xVar, "request");
        if (!(this.f1757d < this.c.size())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f1755a++;
        b4.c cVar = this.f1758e;
        if (cVar != null) {
            if (!cVar.f1652e.b(xVar.f4452b)) {
                StringBuilder sbL = androidx.activity.result.a.l("network interceptor ");
                sbL.append(this.c.get(this.f1757d - 1));
                sbL.append(" must retain the same host and port");
                throw new IllegalStateException(sbL.toString().toString());
            }
            if (!(this.f1755a == 1)) {
                StringBuilder sbL2 = androidx.activity.result.a.l("network interceptor ");
                sbL2.append(this.c.get(this.f1757d - 1));
                sbL2.append(" must call proceed() exactly once");
                throw new IllegalStateException(sbL2.toString().toString());
            }
        }
        f fVarA = a(this, this.f1757d + 1, null, xVar, 0, 0, 0, 58);
        t tVar = this.c.get(this.f1757d);
        y yVarA = tVar.a(fVarA);
        if (yVarA == null) {
            throw new NullPointerException("interceptor " + tVar + " returned null");
        }
        if (this.f1758e != null) {
            if (!(this.f1757d + 1 >= this.c.size() || fVarA.f1755a == 1)) {
                throw new IllegalStateException(("network interceptor " + tVar + " must call proceed() exactly once").toString());
            }
        }
        if (yVarA.l != null) {
            return yVarA;
        }
        throw new IllegalStateException(("interceptor " + tVar + " returned a response with no body").toString());
    }
}
