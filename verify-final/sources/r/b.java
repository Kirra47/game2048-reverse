package r;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<q.d> f3756a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f3757b = new a();
    public q.e c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3759b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3760d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3761e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3762f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3763h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3764i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3765j;
    }

    /* JADX INFO: renamed from: r.b$b, reason: collision with other inner class name */
    public interface InterfaceC0077b {
    }

    public b(q.e eVar) {
        this.c = eVar;
    }

    public final boolean a(InterfaceC0077b interfaceC0077b, q.d dVar, int i3) {
        this.f3757b.f3758a = dVar.m();
        this.f3757b.f3759b = dVar.q();
        this.f3757b.c = dVar.r();
        this.f3757b.f3760d = dVar.l();
        a aVar = this.f3757b;
        aVar.f3764i = false;
        aVar.f3765j = i3;
        boolean z4 = aVar.f3758a == 3;
        boolean z5 = aVar.f3759b == 3;
        boolean z6 = z4 && dVar.S > 0.0f;
        boolean z7 = z5 && dVar.S > 0.0f;
        if (z6 && dVar.f3641n[0] == 4) {
            aVar.f3758a = 1;
        }
        if (z7 && dVar.f3641n[1] == 4) {
            aVar.f3759b = 1;
        }
        ((ConstraintLayout.b) interfaceC0077b).b(dVar, aVar);
        dVar.M(this.f3757b.f3761e);
        dVar.H(this.f3757b.f3762f);
        a aVar2 = this.f3757b;
        dVar.f3649y = aVar2.f3763h;
        dVar.E(aVar2.g);
        a aVar3 = this.f3757b;
        aVar3.f3765j = 0;
        return aVar3.f3764i;
    }

    public final void b(q.e eVar, int i3, int i5) {
        int i6 = eVar.X;
        int i7 = eVar.Y;
        eVar.K(0);
        eVar.J(0);
        eVar.Q = i3;
        int i8 = eVar.X;
        if (i3 < i8) {
            eVar.Q = i8;
        }
        eVar.R = i5;
        int i9 = eVar.Y;
        if (i5 < i9) {
            eVar.R = i9;
        }
        eVar.K(i6);
        eVar.J(i7);
        this.c.P();
    }

    public void c(q.e eVar) {
        this.f3756a.clear();
        int size = eVar.f3669l0.size();
        for (int i3 = 0; i3 < size; i3++) {
            q.d dVar = eVar.f3669l0.get(i3);
            if (dVar.m() == 3 || dVar.q() == 3) {
                this.f3756a.add(dVar);
            }
        }
        eVar.W();
    }
}
