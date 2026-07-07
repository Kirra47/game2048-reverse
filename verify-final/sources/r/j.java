package r;

/* JADX INFO: loaded from: classes.dex */
public class j extends p {
    public j(q.d dVar) {
        super(dVar);
        dVar.f3625d.f();
        dVar.f3627e.f();
        this.f3797f = ((q.f) dVar).f3666p0;
    }

    @Override // r.p, r.d
    public void a(d dVar) {
        f fVar = this.f3798h;
        if (fVar.c && !fVar.f3780j) {
            this.f3798h.c((int) ((fVar.l.get(0).g * ((q.f) this.f3794b).f3663l0) + 0.5f));
        }
    }

    @Override // r.p
    public void d() {
        p pVar;
        q.d dVar = this.f3794b;
        q.f fVar = (q.f) dVar;
        int i3 = fVar.f3664m0;
        int i5 = fVar.n0;
        if (fVar.f3666p0 == 1) {
            f fVar2 = this.f3798h;
            if (i3 != -1) {
                fVar2.l.add(dVar.P.f3625d.f3798h);
                this.f3794b.P.f3625d.f3798h.f3781k.add(this.f3798h);
                this.f3798h.f3777f = i3;
            } else if (i5 != -1) {
                fVar2.l.add(dVar.P.f3625d.f3799i);
                this.f3794b.P.f3625d.f3799i.f3781k.add(this.f3798h);
                this.f3798h.f3777f = -i5;
            } else {
                fVar2.f3774b = true;
                fVar2.l.add(dVar.P.f3625d.f3799i);
                this.f3794b.P.f3625d.f3799i.f3781k.add(this.f3798h);
            }
            m(this.f3794b.f3625d.f3798h);
            pVar = this.f3794b.f3625d;
        } else {
            f fVar3 = this.f3798h;
            if (i3 != -1) {
                fVar3.l.add(dVar.P.f3627e.f3798h);
                this.f3794b.P.f3627e.f3798h.f3781k.add(this.f3798h);
                this.f3798h.f3777f = i3;
            } else if (i5 != -1) {
                fVar3.l.add(dVar.P.f3627e.f3799i);
                this.f3794b.P.f3627e.f3799i.f3781k.add(this.f3798h);
                this.f3798h.f3777f = -i5;
            } else {
                fVar3.f3774b = true;
                fVar3.l.add(dVar.P.f3627e.f3799i);
                this.f3794b.P.f3627e.f3799i.f3781k.add(this.f3798h);
            }
            m(this.f3794b.f3627e.f3798h);
            pVar = this.f3794b.f3627e;
        }
        m(pVar.f3799i);
    }

    @Override // r.p
    public void e() {
        q.d dVar = this.f3794b;
        if (((q.f) dVar).f3666p0 == 1) {
            dVar.U = this.f3798h.g;
        } else {
            dVar.V = this.f3798h.g;
        }
    }

    @Override // r.p
    public void f() {
        this.f3798h.b();
    }

    @Override // r.p
    public boolean k() {
        return false;
    }

    public final void m(f fVar) {
        this.f3798h.f3781k.add(fVar);
        fVar.l.add(this.f3798h);
    }
}
