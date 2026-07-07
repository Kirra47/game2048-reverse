package r;

/* JADX INFO: loaded from: classes.dex */
public class j extends p {
    public j(q.d dVar) {
        super(dVar);
        dVar.f3611d.f();
        dVar.f3613e.f();
        this.f3783f = ((q.f) dVar).f3652p0;
    }

    @Override // r.p, r.d
    public void a(d dVar) {
        f fVar = this.f3784h;
        if (fVar.c && !fVar.f3766j) {
            this.f3784h.c((int) ((fVar.l.get(0).g * ((q.f) this.f3780b).f3649l0) + 0.5f));
        }
    }

    @Override // r.p
    public void d() {
        p pVar;
        q.d dVar = this.f3780b;
        q.f fVar = (q.f) dVar;
        int i3 = fVar.f3650m0;
        int i5 = fVar.n0;
        if (fVar.f3652p0 == 1) {
            f fVar2 = this.f3784h;
            if (i3 != -1) {
                fVar2.l.add(dVar.P.f3611d.f3784h);
                this.f3780b.P.f3611d.f3784h.f3767k.add(this.f3784h);
                this.f3784h.f3763f = i3;
            } else if (i5 != -1) {
                fVar2.l.add(dVar.P.f3611d.f3785i);
                this.f3780b.P.f3611d.f3785i.f3767k.add(this.f3784h);
                this.f3784h.f3763f = -i5;
            } else {
                fVar2.f3760b = true;
                fVar2.l.add(dVar.P.f3611d.f3785i);
                this.f3780b.P.f3611d.f3785i.f3767k.add(this.f3784h);
            }
            m(this.f3780b.f3611d.f3784h);
            pVar = this.f3780b.f3611d;
        } else {
            f fVar3 = this.f3784h;
            if (i3 != -1) {
                fVar3.l.add(dVar.P.f3613e.f3784h);
                this.f3780b.P.f3613e.f3784h.f3767k.add(this.f3784h);
                this.f3784h.f3763f = i3;
            } else if (i5 != -1) {
                fVar3.l.add(dVar.P.f3613e.f3785i);
                this.f3780b.P.f3613e.f3785i.f3767k.add(this.f3784h);
                this.f3784h.f3763f = -i5;
            } else {
                fVar3.f3760b = true;
                fVar3.l.add(dVar.P.f3613e.f3785i);
                this.f3780b.P.f3613e.f3785i.f3767k.add(this.f3784h);
            }
            m(this.f3780b.f3613e.f3784h);
            pVar = this.f3780b.f3613e;
        }
        m(pVar.f3785i);
    }

    @Override // r.p
    public void e() {
        q.d dVar = this.f3780b;
        if (((q.f) dVar).f3652p0 == 1) {
            dVar.U = this.f3784h.g;
        } else {
            dVar.V = this.f3784h.g;
        }
    }

    @Override // r.p
    public void f() {
        this.f3784h.b();
    }

    @Override // r.p
    public boolean k() {
        return false;
    }

    public final void m(f fVar) {
        this.f3784h.f3767k.add(fVar);
        fVar.l.add(this.f3784h);
    }
}
