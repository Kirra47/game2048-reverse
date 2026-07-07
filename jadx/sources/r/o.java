package r;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f3774f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3776b;
    public int c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<q.d> f3775a = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<a> f3777d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3778e = -1;

    public class a {
        public a(o oVar, q.d dVar, p.d dVar2, int i3) {
            new WeakReference(dVar);
            dVar2.o(dVar.D);
            dVar2.o(dVar.E);
            dVar2.o(dVar.F);
            dVar2.o(dVar.G);
            dVar2.o(dVar.H);
        }
    }

    public o(int i3) {
        this.f3776b = -1;
        this.c = 0;
        int i5 = f3774f;
        f3774f = i5 + 1;
        this.f3776b = i5;
        this.c = i3;
    }

    public boolean a(q.d dVar) {
        if (this.f3775a.contains(dVar)) {
            return false;
        }
        this.f3775a.add(dVar);
        return true;
    }

    public void b(ArrayList<o> arrayList) {
        int size = this.f3775a.size();
        if (this.f3778e != -1 && size > 0) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                o oVar = arrayList.get(i3);
                if (this.f3778e == oVar.f3776b) {
                    d(this.c, oVar);
                }
            }
        }
        if (size == 0) {
            arrayList.remove(this);
        }
    }

    public int c(p.d dVar, int i3) {
        int iO;
        q.c cVar;
        if (this.f3775a.size() == 0) {
            return 0;
        }
        ArrayList<q.d> arrayList = this.f3775a;
        q.e eVar = (q.e) arrayList.get(0).P;
        dVar.u();
        eVar.d(dVar, false);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            arrayList.get(i5).d(dVar, false);
        }
        if (i3 == 0 && eVar.f3642t0 > 0) {
            v2.e.e(eVar, dVar, arrayList, 0);
        }
        if (i3 == 1 && eVar.f3643u0 > 0) {
            v2.e.e(eVar, dVar, arrayList, 1);
        }
        try {
            dVar.q();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
        this.f3777d = new ArrayList<>();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            this.f3777d.add(new a(this, arrayList.get(i6), dVar, i3));
        }
        if (i3 == 0) {
            iO = dVar.o(eVar.D);
            cVar = eVar.F;
        } else {
            iO = dVar.o(eVar.E);
            cVar = eVar.G;
        }
        int iO2 = dVar.o(cVar);
        dVar.u();
        return iO2 - iO;
    }

    public void d(int i3, o oVar) {
        for (q.d dVar : this.f3775a) {
            oVar.a(dVar);
            if (i3 == 0) {
                dVar.f3623j0 = oVar.f3776b;
            } else {
                dVar.f3625k0 = oVar.f3776b;
            }
        }
        this.f3778e = oVar.f3776b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i3 = this.c;
        sb.append(i3 == 0 ? "Horizontal" : i3 == 1 ? "Vertical" : i3 == 2 ? "Both" : "Unknown");
        sb.append(" [");
        sb.append(this.f3776b);
        sb.append("] <");
        String string = sb.toString();
        for (q.d dVar : this.f3775a) {
            StringBuilder sbA = p.g.a(string, " ");
            sbA.append(dVar.f3612d0);
            string = sbA.toString();
        }
        return androidx.activity.result.a.i(string, " >");
    }
}
