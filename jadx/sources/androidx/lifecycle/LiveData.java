package androidx.lifecycle;

import android.util.Log;
import android.view.View;
import androidx.fragment.app.a0;
import androidx.fragment.app.l;
import androidx.lifecycle.d;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Object f1123j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1124a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public k.b<l<? super T>, LiveData<T>.b> f1125b = new k.b<>();
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1126d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f1127e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Object f1128f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1129h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1130i;

    public class LifecycleBoundObserver extends LiveData<T>.b implements e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final g f1131e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ LiveData f1132f;

        @Override // androidx.lifecycle.e
        public void b(g gVar, d.b bVar) {
            d.c cVar = ((h) this.f1131e.a()).f1156b;
            if (cVar == d.c.DESTROYED) {
                this.f1132f.g(this.f1133a);
                return;
            }
            d.c cVar2 = null;
            while (cVar2 != cVar) {
                f(h());
                cVar2 = cVar;
                cVar = ((h) this.f1131e.a()).f1156b;
            }
        }

        @Override // androidx.lifecycle.LiveData.b
        public void g() {
            h hVar = (h) this.f1131e.a();
            hVar.c("removeObserver");
            hVar.f1155a.e(this);
        }

        @Override // androidx.lifecycle.LiveData.b
        public boolean h() {
            return ((h) this.f1131e.a()).f1156b.compareTo(d.c.STARTED) >= 0;
        }
    }

    public class a extends LiveData<T>.b {
        public a(LiveData liveData, l<? super T> lVar) {
            super(lVar);
        }

        @Override // androidx.lifecycle.LiveData.b
        public boolean h() {
            return true;
        }
    }

    public abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<? super T> f1133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1134b;
        public int c = -1;

        public b(l<? super T> lVar) {
            this.f1133a = lVar;
        }

        public void f(boolean z4) {
            if (z4 == this.f1134b) {
                return;
            }
            this.f1134b = z4;
            LiveData liveData = LiveData.this;
            int i3 = z4 ? 1 : -1;
            int i5 = liveData.c;
            liveData.c = i3 + i5;
            if (!liveData.f1126d) {
                liveData.f1126d = true;
                while (true) {
                    try {
                        int i6 = liveData.c;
                        if (i5 == i6) {
                            break;
                        }
                        boolean z5 = i5 == 0 && i6 > 0;
                        boolean z6 = i5 > 0 && i6 == 0;
                        if (z5) {
                            liveData.e();
                        } else if (z6) {
                            liveData.f();
                        }
                        i5 = i6;
                    } finally {
                        liveData.f1126d = false;
                    }
                }
            }
            if (this.f1134b) {
                LiveData.this.c(this);
            }
        }

        public void g() {
        }

        public abstract boolean h();
    }

    public LiveData() {
        Object obj = f1123j;
        this.f1128f = obj;
        this.f1127e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (!j.a.t().m()) {
            throw new IllegalStateException(androidx.activity.result.a.j("Cannot invoke ", str, " on a background thread"));
        }
    }

    public final void b(LiveData<T>.b bVar) {
        if (bVar.f1134b) {
            if (!bVar.h()) {
                bVar.f(false);
                return;
            }
            int i3 = bVar.c;
            int i5 = this.g;
            if (i3 >= i5) {
                return;
            }
            bVar.c = i5;
            l<? super T> lVar = bVar.f1133a;
            Object obj = this.f1127e;
            l.d dVar = (l.d) lVar;
            Objects.requireNonNull(dVar);
            if (((g) obj) != null) {
                androidx.fragment.app.l lVar2 = androidx.fragment.app.l.this;
                if (lVar2.f981e0) {
                    View viewX = lVar2.X();
                    if (viewX.getParent() != null) {
                        throw new IllegalStateException("DialogFragment can not be attached to a container view");
                    }
                    if (androidx.fragment.app.l.this.f985i0 != null) {
                        if (a0.N(3)) {
                            Log.d("FragmentManager", "DialogFragment " + dVar + " setting the content view on " + androidx.fragment.app.l.this.f985i0);
                        }
                        androidx.fragment.app.l.this.f985i0.setContentView(viewX);
                    }
                }
            }
        }
    }

    public void c(LiveData<T>.b bVar) {
        if (this.f1129h) {
            this.f1130i = true;
            return;
        }
        this.f1129h = true;
        do {
            this.f1130i = false;
            if (bVar != null) {
                b(bVar);
                bVar = null;
            } else {
                k.b<l<? super T>, LiveData<T>.b>.d dVarB = this.f1125b.b();
                while (dVarB.hasNext()) {
                    b((b) ((Map.Entry) dVarB.next()).getValue());
                    if (this.f1130i) {
                        break;
                    }
                }
            }
        } while (this.f1130i);
        this.f1129h = false;
    }

    public void d(l<? super T> lVar) {
        a("observeForever");
        a aVar = new a(this, lVar);
        LiveData<T>.b bVarD = this.f1125b.d(lVar, aVar);
        if (bVarD instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (bVarD != null) {
            return;
        }
        aVar.f(true);
    }

    public void e() {
    }

    public void f() {
    }

    public void g(l<? super T> lVar) {
        a("removeObserver");
        LiveData<T>.b bVarE = this.f1125b.e(lVar);
        if (bVarE == null) {
            return;
        }
        bVarE.g();
        bVarE.f(false);
    }
}
