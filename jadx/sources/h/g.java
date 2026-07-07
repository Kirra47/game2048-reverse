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
    public r f3044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3045e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3043b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s.d f3046f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<q> f3042a = new ArrayList<>();

    public class a extends s.d {

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public boolean f3047f0 = false;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f3048g0 = 0;

        public a() {
        }

        @Override // g0.r
        public void h(View view) {
            int i3 = this.f3048g0 + 1;
            this.f3048g0 = i3;
            if (i3 == g.this.f3042a.size()) {
                r rVar = g.this.f3044d;
                if (rVar != null) {
                    rVar.h(null);
                }
                this.f3048g0 = 0;
                this.f3047f0 = false;
                g.this.f3045e = false;
            }
        }

        @Override // s.d, g0.r
        public void k(View view) {
            if (this.f3047f0) {
                return;
            }
            this.f3047f0 = true;
            r rVar = g.this.f3044d;
            if (rVar != null) {
                rVar.k(null);
            }
        }
    }

    public void a() {
        if (this.f3045e) {
            Iterator<q> it = this.f3042a.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            this.f3045e = false;
        }
    }

    public void b() {
        View view;
        if (this.f3045e) {
            return;
        }
        for (q qVar : this.f3042a) {
            long j3 = this.f3043b;
            if (j3 >= 0) {
                qVar.c(j3);
            }
            Interpolator interpolator = this.c;
            if (interpolator != null && (view = qVar.f2942a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f3044d != null) {
                qVar.d(this.f3046f);
            }
            View view2 = qVar.f2942a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f3045e = true;
    }
}
