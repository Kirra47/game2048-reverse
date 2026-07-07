package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0010b f1368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1369b = new a();
    public final List<View> c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f1370a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f1371b;

        public void a(int i3) {
            if (i3 < 64) {
                this.f1370a &= ~(1 << i3);
                return;
            }
            a aVar = this.f1371b;
            if (aVar != null) {
                aVar.a(i3 - 64);
            }
        }

        public int b(int i3) {
            long j3;
            a aVar = this.f1371b;
            if (aVar == null) {
                if (i3 >= 64) {
                    j3 = this.f1370a;
                }
                return Long.bitCount(j3);
            }
            if (i3 >= 64) {
                return Long.bitCount(this.f1370a) + aVar.b(i3 - 64);
            }
            j3 = this.f1370a & ((1 << i3) - 1);
            return Long.bitCount(j3);
        }

        public final void c() {
            if (this.f1371b == null) {
                this.f1371b = new a();
            }
        }

        public boolean d(int i3) {
            if (i3 < 64) {
                return (this.f1370a & (1 << i3)) != 0;
            }
            c();
            return this.f1371b.d(i3 - 64);
        }

        public void e(int i3, boolean z4) {
            if (i3 >= 64) {
                c();
                this.f1371b.e(i3 - 64, z4);
                return;
            }
            long j3 = this.f1370a;
            boolean z5 = (Long.MIN_VALUE & j3) != 0;
            long j5 = (1 << i3) - 1;
            this.f1370a = ((j3 & (~j5)) << 1) | (j3 & j5);
            if (z4) {
                h(i3);
            } else {
                a(i3);
            }
            if (z5 || this.f1371b != null) {
                c();
                this.f1371b.e(0, z5);
            }
        }

        public boolean f(int i3) {
            if (i3 >= 64) {
                c();
                return this.f1371b.f(i3 - 64);
            }
            long j3 = 1 << i3;
            long j5 = this.f1370a;
            boolean z4 = (j5 & j3) != 0;
            long j6 = j5 & (~j3);
            this.f1370a = j6;
            long j7 = j3 - 1;
            this.f1370a = (j6 & j7) | Long.rotateRight((~j7) & j6, 1);
            a aVar = this.f1371b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f1371b.f(0);
            }
            return z4;
        }

        public void g() {
            this.f1370a = 0L;
            a aVar = this.f1371b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public void h(int i3) {
            if (i3 < 64) {
                this.f1370a |= 1 << i3;
            } else {
                c();
                this.f1371b.h(i3 - 64);
            }
        }

        public String toString() {
            if (this.f1371b == null) {
                return Long.toBinaryString(this.f1370a);
            }
            return this.f1371b.toString() + "xx" + Long.toBinaryString(this.f1370a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    public interface InterfaceC0010b {
    }

    public b(InterfaceC0010b interfaceC0010b) {
        this.f1368a = interfaceC0010b;
    }

    public void a(View view, int i3, boolean z4) {
        int iB = i3 < 0 ? ((v) this.f1368a).b() : f(i3);
        this.f1369b.e(iB, z4);
        if (z4) {
            i(view);
        }
        v vVar = (v) this.f1368a;
        vVar.f1477a.addView(view, iB);
        Objects.requireNonNull(vVar.f1477a);
        RecyclerView.K(view);
    }

    public void b(View view, int i3, ViewGroup.LayoutParams layoutParams, boolean z4) {
        int iB = i3 < 0 ? ((v) this.f1368a).b() : f(i3);
        this.f1369b.e(iB, z4);
        if (z4) {
            i(view);
        }
        v vVar = (v) this.f1368a;
        Objects.requireNonNull(vVar);
        RecyclerView.z zVarK = RecyclerView.K(view);
        if (zVarK != null) {
            if (!zVarK.n() && !zVarK.t()) {
                StringBuilder sb = new StringBuilder();
                sb.append("Called attach on a child which is not detached: ");
                sb.append(zVarK);
                throw new IllegalArgumentException(androidx.activity.result.a.e(vVar.f1477a, sb));
            }
            zVarK.f1317j &= -257;
        }
        vVar.f1477a.attachViewToParent(view, iB, layoutParams);
    }

    public void c(int i3) {
        RecyclerView.z zVarK;
        int iF = f(i3);
        this.f1369b.f(iF);
        v vVar = (v) this.f1368a;
        View childAt = vVar.f1477a.getChildAt(iF);
        if (childAt != null && (zVarK = RecyclerView.K(childAt)) != null) {
            if (zVarK.n() && !zVarK.t()) {
                StringBuilder sb = new StringBuilder();
                sb.append("called detach on an already detached child ");
                sb.append(zVarK);
                throw new IllegalArgumentException(androidx.activity.result.a.e(vVar.f1477a, sb));
            }
            zVarK.b(256);
        }
        vVar.f1477a.detachViewFromParent(iF);
    }

    public View d(int i3) {
        return ((v) this.f1368a).a(f(i3));
    }

    public int e() {
        return ((v) this.f1368a).b() - this.c.size();
    }

    public final int f(int i3) {
        if (i3 < 0) {
            return -1;
        }
        int iB = ((v) this.f1368a).b();
        int i5 = i3;
        while (i5 < iB) {
            int iB2 = i3 - (i5 - this.f1369b.b(i5));
            if (iB2 == 0) {
                while (this.f1369b.d(i5)) {
                    i5++;
                }
                return i5;
            }
            i5 += iB2;
        }
        return -1;
    }

    public View g(int i3) {
        return ((v) this.f1368a).f1477a.getChildAt(i3);
    }

    public int h() {
        return ((v) this.f1368a).b();
    }

    public final void i(View view) {
        this.c.add(view);
        v vVar = (v) this.f1368a;
        Objects.requireNonNull(vVar);
        RecyclerView.z zVarK = RecyclerView.K(view);
        if (zVarK != null) {
            RecyclerView recyclerView = vVar.f1477a;
            int importantForAccessibility = zVarK.f1322q;
            if (importantForAccessibility == -1) {
                View view2 = zVarK.f1310a;
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
                importantForAccessibility = view2.getImportantForAccessibility();
            }
            zVarK.f1321p = importantForAccessibility;
            recyclerView.f0(zVarK, 4);
        }
    }

    public int j(View view) {
        int iIndexOfChild = ((v) this.f1368a).f1477a.indexOfChild(view);
        if (iIndexOfChild == -1 || this.f1369b.d(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - this.f1369b.b(iIndexOfChild);
    }

    public boolean k(View view) {
        return this.c.contains(view);
    }

    public final boolean l(View view) {
        if (!this.c.remove(view)) {
            return false;
        }
        v vVar = (v) this.f1368a;
        Objects.requireNonNull(vVar);
        RecyclerView.z zVarK = RecyclerView.K(view);
        if (zVarK == null) {
            return true;
        }
        vVar.f1477a.f0(zVarK, zVarK.f1321p);
        zVarK.f1321p = 0;
        return true;
    }

    public String toString() {
        return this.f1369b.toString() + ", hidden list:" + this.c.size();
    }
}
