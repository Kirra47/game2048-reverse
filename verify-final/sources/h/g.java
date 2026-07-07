package h;

import android.view.View;
import android.view.animation.Interpolator;
import g0.q;
import g0.r;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g {
    public Interpolator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3059e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3057b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s.d f3060f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<q> f3056a = new ArrayList<>();

    public class a extends s.d {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public boolean f3061f0 = false;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f3062g0 = 0;

        public a() {
        }

        @Override // g0.r
        public void h(View view) {
            int i3 = this.f3062g0 + 1;
            this.f3062g0 = i3;
            if (i3 == g.this.f3056a.size()) {
                r rVar = g.this.f3058d;
                if (rVar != null) {
                    rVar.h(null);
                }
                this.f3062g0 = 0;
                this.f3061f0 = false;
                g.this.f3059e = false;
            }
        }

        @Override // s.d, g0.r
        public void k(View view) {
            if (this.f3061f0) {
                return;
            }
            this.f3061f0 = true;
            r rVar = g.this.f3058d;
            if (rVar != null) {
                rVar.k(null);
            }
        }
    }

    public void a() {
        if (this.f3059e) {
            Iterator<q> it = this.f3056a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f3059e = false;
        }
    }

    public void b() {
        View view;
        if (this.f3059e) {
            return;
        }
        for (q qVar : this.f3056a) {
            long j3 = this.f3057b;
            if (j3 >= 0) {
                qVar.c(j3);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = qVar.f2956a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f3058d != null) {
                qVar.d(this.f3060f);
            }
            View view2 = qVar.f2956a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f3059e = true;
    }
}
