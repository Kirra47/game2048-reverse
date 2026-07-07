package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.g<RecyclerView.z, a> f1379a = new n.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n.d<RecyclerView.z> f1380b = new n.d<>();

    public static class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static f0.c<a> f1381d = new p.e(20, 1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.i.c f1383b;
        public RecyclerView.i.c c;

        public static a a() {
            a aVar = (a) ((p.e) f1381d).b();
            return aVar == null ? new a() : aVar;
        }

        public static void b(a aVar) {
            aVar.f1382a = 0;
            aVar.f1383b = null;
            aVar.c = null;
            ((p.e) f1381d).a(aVar);
        }
    }

    public interface b {
    }

    public void a(RecyclerView.z zVar) {
        a orDefault = this.f1379a.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1379a.put(zVar, orDefault);
        }
        orDefault.f1382a |= 1;
    }

    public void b(RecyclerView.z zVar, RecyclerView.i.c cVar) {
        a orDefault = this.f1379a.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1379a.put(zVar, orDefault);
        }
        orDefault.c = cVar;
        orDefault.f1382a |= 8;
    }

    public void c(RecyclerView.z zVar, RecyclerView.i.c cVar) {
        a orDefault = this.f1379a.getOrDefault(zVar, null);
        if (orDefault == null) {
            orDefault = a.a();
            this.f1379a.put(zVar, orDefault);
        }
        orDefault.f1383b = cVar;
        orDefault.f1382a |= 4;
    }

    public boolean d(RecyclerView.z zVar) {
        a orDefault = this.f1379a.getOrDefault(zVar, null);
        return (orDefault == null || (orDefault.f1382a & 1) == 0) ? false : true;
    }

    public final RecyclerView.i.c e(RecyclerView.z zVar, int i3) {
        a aVarL;
        RecyclerView.i.c cVar;
        int iE = this.f1379a.e(zVar);
        if (iE >= 0 && (aVarL = this.f1379a.l(iE)) != null) {
            int i5 = aVarL.f1382a;
            if ((i5 & i3) != 0) {
                int i6 = (~i3) & i5;
                aVarL.f1382a = i6;
                if (i3 == 4) {
                    cVar = aVarL.f1383b;
                } else {
                    if (i3 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    cVar = aVarL.c;
                }
                if ((i6 & 12) == 0) {
                    this.f1379a.j(iE);
                    a.b(aVarL);
                }
                return cVar;
            }
        }
        return null;
    }

    public void f(RecyclerView.z zVar) {
        a orDefault = this.f1379a.getOrDefault(zVar, null);
        if (orDefault == null) {
            return;
        }
        orDefault.f1382a &= -2;
    }

    public void g(RecyclerView.z zVar) {
        int iH = this.f1380b.h() - 1;
        while (true) {
            if (iH < 0) {
                break;
            }
            if (zVar == this.f1380b.i(iH)) {
                n.d<RecyclerView.z> dVar = this.f1380b;
                Object[] objArr = dVar.f3445h;
                Object obj = objArr[iH];
                Object obj2 = n.d.f3443j;
                if (obj != obj2) {
                    objArr[iH] = obj2;
                    dVar.f3444f = true;
                }
            } else {
                iH--;
            }
        }
        a aVarRemove = this.f1379a.remove(zVar);
        if (aVarRemove != null) {
            a.b(aVarRemove);
        }
    }
}
