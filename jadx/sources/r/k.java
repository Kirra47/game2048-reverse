package r;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class k extends p {
    public k(q.d dVar) {
        super(dVar);
    }

    @Override // r.p, r.d
    public void a(d dVar) {
        q.a aVar = (q.a) this.f3780b;
        int i3 = aVar.n0;
        int i5 = 0;
        Iterator<f> it = this.f3784h.l.iterator();
        int i6 = -1;
        while (it.hasNext()) {
            int i7 = it.next().g;
            if (i6 == -1 || i7 < i6) {
                i6 = i7;
            }
            if (i5 < i7) {
                i5 = i7;
            }
        }
        if (i3 == 0 || i3 == 2) {
            this.f3784h.c(i6 + aVar.f3576p0);
        } else {
            this.f3784h.c(i5 + aVar.f3576p0);
        }
    }

    @Override // r.p
    public void d() {
        p pVar;
        q.d dVar = this.f3780b;
        if (dVar instanceof q.a) {
            f fVar = this.f3784h;
            fVar.f3760b = true;
            q.a aVar = (q.a) dVar;
            int i3 = aVar.n0;
            boolean z4 = aVar.f3575o0;
            int i5 = 0;
            if (i3 == 0) {
                fVar.f3762e = 4;
                while (i5 < aVar.f3654m0) {
                    q.d dVar2 = aVar.f3653l0[i5];
                    if (z4 || dVar2.f3610c0 != 8) {
                        f fVar2 = dVar2.f3611d.f3784h;
                        fVar2.f3767k.add(this.f3784h);
                        this.f3784h.l.add(fVar2);
                    }
                    i5++;
                }
            } else {
                if (i3 != 1) {
                    if (i3 == 2) {
                        fVar.f3762e = 6;
                        while (i5 < aVar.f3654m0) {
                            q.d dVar3 = aVar.f3653l0[i5];
                            if (z4 || dVar3.f3610c0 != 8) {
                                f fVar3 = dVar3.f3613e.f3784h;
                                fVar3.f3767k.add(this.f3784h);
                                this.f3784h.l.add(fVar3);
                            }
                            i5++;
                        }
                    } else {
                        if (i3 != 3) {
                            return;
                        }
                        fVar.f3762e = 7;
                        while (i5 < aVar.f3654m0) {
                            q.d dVar4 = aVar.f3653l0[i5];
                            if (z4 || dVar4.f3610c0 != 8) {
                                f fVar4 = dVar4.f3613e.f3785i;
                                fVar4.f3767k.add(this.f3784h);
                                this.f3784h.l.add(fVar4);
                            }
                            i5++;
                        }
                    }
                    m(this.f3780b.f3613e.f3784h);
                    pVar = this.f3780b.f3613e;
                    m(pVar.f3785i);
                }
                fVar.f3762e = 5;
                while (i5 < aVar.f3654m0) {
                    q.d dVar5 = aVar.f3653l0[i5];
                    if (z4 || dVar5.f3610c0 != 8) {
                        f fVar5 = dVar5.f3611d.f3785i;
                        fVar5.f3767k.add(this.f3784h);
                        this.f3784h.l.add(fVar5);
                    }
                    i5++;
                }
            }
            m(this.f3780b.f3611d.f3784h);
            pVar = this.f3780b.f3611d;
            m(pVar.f3785i);
        }
    }

    @Override // r.p
    public void e() {
        q.d dVar = this.f3780b;
        if (dVar instanceof q.a) {
            int i3 = ((q.a) dVar).n0;
            if (i3 == 0 || i3 == 1) {
                dVar.U = this.f3784h.g;
            } else {
                dVar.V = this.f3784h.g;
            }
        }
    }

    @Override // r.p
    public void f() {
        this.c = null;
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
