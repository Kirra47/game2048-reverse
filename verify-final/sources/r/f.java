package r;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p f3775d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3777f;
    public int g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f3773a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3774b = false;
    public boolean c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3776e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3778h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f3779i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3780j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<d> f3781k = new ArrayList();
    public List<f> l = new ArrayList();

    public f(p pVar) {
        this.f3775d = pVar;
    }

    @Override // r.d
    public void a(d dVar) {
        Iterator<f> it = this.l.iterator();
        while (it.hasNext()) {
            if (!it.next().f3780j) {
                return;
            }
        }
        this.c = true;
        d dVar2 = this.f3773a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f3774b) {
            this.f3775d.a(this);
            return;
        }
        f fVar = null;
        int i3 = 0;
        for (f fVar2 : this.l) {
            if (!(fVar2 instanceof g)) {
                i3++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i3 == 1 && fVar.f3780j) {
            g gVar = this.f3779i;
            if (gVar != null) {
                if (!gVar.f3780j) {
                    return;
                } else {
                    this.f3777f = this.f3778h * gVar.g;
                }
            }
            c(fVar.g + this.f3777f);
        }
        d dVar3 = this.f3773a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b() {
        this.l.clear();
        this.f3781k.clear();
        this.f3780j = false;
        this.g = 0;
        this.c = false;
        this.f3774b = false;
    }

    public void c(int i3) {
        if (this.f3780j) {
            return;
        }
        this.f3780j = true;
        this.g = i3;
        for (d dVar : this.f3781k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f3775d.f3794b.f3626d0);
        sb.append(":");
        sb.append(androidx.activity.result.a.q(this.f3776e));
        sb.append("(");
        sb.append(this.f3780j ? Integer.valueOf(this.g) : "unresolved");
        sb.append(") <t=");
        sb.append(this.l.size());
        sb.append(":d=");
        sb.append(this.f3781k.size());
        sb.append(">");
        return sb.toString();
    }
}
