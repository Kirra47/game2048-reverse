package t0;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import t0.g;

/* JADX INFO: loaded from: classes.dex */
public class l extends g {
    public int E;
    public ArrayList<g> C = new ArrayList<>();
    public boolean D = true;
    public boolean F = false;
    public int G = 0;

    public class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g f3926a;

        public a(l lVar, g gVar) {
            this.f3926a = gVar;
        }

        @Override // t0.g.d
        public void b(g gVar) {
            this.f3926a.y();
            gVar.v(this);
        }
    }

    public static class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f3927a;

        public b(l lVar) {
            this.f3927a = lVar;
        }

        @Override // t0.g.d
        public void b(g gVar) {
            l lVar = this.f3927a;
            int i3 = lVar.E - 1;
            lVar.E = i3;
            if (i3 == 0) {
                lVar.F = false;
                lVar.m();
            }
            gVar.v(this);
        }

        @Override // t0.j, t0.g.d
        public void e(g gVar) {
            l lVar = this.f3927a;
            if (lVar.F) {
                return;
            }
            lVar.F();
            this.f3927a.F = true;
        }
    }

    @Override // t0.g
    public void A(g.c cVar) {
        this.f3912x = cVar;
        this.G |= 8;
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.C.get(i3).A(cVar);
        }
    }

    @Override // t0.g
    public g B(TimeInterpolator timeInterpolator) {
        this.G |= 1;
        ArrayList<g> arrayList = this.C;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.C.get(i3).B(timeInterpolator);
            }
        }
        this.f3901i = timeInterpolator;
        return this;
    }

    @Override // t0.g
    public void C(androidx.activity.result.d dVar) {
        this.f3913y = dVar == null ? g.A : dVar;
        this.G |= 4;
        if (this.C != null) {
            for (int i3 = 0; i3 < this.C.size(); i3++) {
                this.C.get(i3).C(dVar);
            }
        }
    }

    @Override // t0.g
    public void D(androidx.activity.result.d dVar) {
        this.G |= 2;
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.C.get(i3).D(dVar);
        }
    }

    @Override // t0.g
    public g E(long j3) {
        this.g = j3;
        return this;
    }

    @Override // t0.g
    public String G(String str) {
        String strG = super.G(str);
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            StringBuilder sbA = p.g.a(strG, "\n");
            sbA.append(this.C.get(i3).G(str + "  "));
            strG = sbA.toString();
        }
        return strG;
    }

    public l H(g gVar) {
        this.C.add(gVar);
        gVar.f3905n = this;
        long j3 = this.f3900h;
        if (j3 >= 0) {
            gVar.z(j3);
        }
        if ((this.G & 1) != 0) {
            gVar.B(this.f3901i);
        }
        if ((this.G & 2) != 0) {
            gVar.D(null);
        }
        if ((this.G & 4) != 0) {
            gVar.C(this.f3913y);
        }
        if ((this.G & 8) != 0) {
            gVar.A(this.f3912x);
        }
        return this;
    }

    public g I(int i3) {
        if (i3 < 0 || i3 >= this.C.size()) {
            return null;
        }
        return this.C.get(i3);
    }

    public l J(int i3) {
        if (i3 == 0) {
            this.D = true;
        } else {
            if (i3 != 1) {
                throw new AndroidRuntimeException(androidx.activity.result.a.f("Invalid parameter for TransitionSet ordering: ", i3));
            }
            this.D = false;
        }
        return this;
    }

    @Override // t0.g
    public g a(g.d dVar) {
        super.a(dVar);
        return this;
    }

    @Override // t0.g
    public g b(View view) {
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            this.C.get(i3).b(view);
        }
        this.f3903k.add(view);
        return this;
    }

    @Override // t0.g
    public void d(n nVar) {
        if (s(nVar.f3931b)) {
            for (g gVar : this.C) {
                if (gVar.s(nVar.f3931b)) {
                    gVar.d(nVar);
                    nVar.c.add(gVar);
                }
            }
        }
    }

    @Override // t0.g
    public void f(n nVar) {
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.C.get(i3).f(nVar);
        }
    }

    @Override // t0.g
    public void g(n nVar) {
        if (s(nVar.f3931b)) {
            for (g gVar : this.C) {
                if (gVar.s(nVar.f3931b)) {
                    gVar.g(nVar);
                    nVar.c.add(gVar);
                }
            }
        }
    }

    @Override // t0.g
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public g clone() {
        l lVar = (l) super.clone();
        lVar.C = new ArrayList<>();
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVarClone = this.C.get(i3).clone();
            lVar.C.add(gVarClone);
            gVarClone.f3905n = lVar;
        }
        return lVar;
    }

    @Override // t0.g
    public void l(ViewGroup viewGroup, p.c cVar, p.c cVar2, ArrayList<n> arrayList, ArrayList<n> arrayList2) {
        long j3 = this.g;
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            g gVar = this.C.get(i3);
            if (j3 > 0 && (this.D || i3 == 0)) {
                long j5 = gVar.g;
                if (j5 > 0) {
                    gVar.E(j5 + j3);
                } else {
                    gVar.E(j3);
                }
            }
            gVar.l(viewGroup, cVar, cVar2, arrayList, arrayList2);
        }
    }

    @Override // t0.g
    public void u(View view) {
        super.u(view);
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.C.get(i3).u(view);
        }
    }

    @Override // t0.g
    public g v(g.d dVar) {
        super.v(dVar);
        return this;
    }

    @Override // t0.g
    public g w(View view) {
        for (int i3 = 0; i3 < this.C.size(); i3++) {
            this.C.get(i3).w(view);
        }
        this.f3903k.remove(view);
        return this;
    }

    @Override // t0.g
    public void x(View view) {
        super.x(view);
        int size = this.C.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.C.get(i3).x(view);
        }
    }

    @Override // t0.g
    public void y() {
        if (this.C.isEmpty()) {
            F();
            m();
            return;
        }
        b bVar = new b(this);
        Iterator<g> it = this.C.iterator();
        while (it.hasNext()) {
            it.next().a(bVar);
        }
        this.E = this.C.size();
        if (this.D) {
            Iterator<g> it2 = this.C.iterator();
            while (it2.hasNext()) {
                it2.next().y();
            }
            return;
        }
        for (int i3 = 1; i3 < this.C.size(); i3++) {
            this.C.get(i3 - 1).a(new a(this, this.C.get(i3)));
        }
        g gVar = this.C.get(0);
        if (gVar != null) {
            gVar.y();
        }
    }

    @Override // t0.g
    public g z(long j3) {
        ArrayList<g> arrayList;
        this.f3900h = j3;
        if (j3 >= 0 && (arrayList = this.C) != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.C.get(i3).z(j3);
            }
        }
        return this;
    }
}
