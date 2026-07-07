package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ThreadLocal<m> f1447j = new ThreadLocal<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Comparator<c> f1448k = new a();
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1450h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<RecyclerView> f1449f = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<c> f1451i = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Removed duplicated region for block: B:17:0x0022  */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.f1457d;
            int i3 = 1;
            if ((recyclerView == null) == (cVar4.f1457d == null)) {
                boolean z4 = cVar3.f1455a;
                if (z4 == cVar4.f1455a) {
                    int i5 = cVar4.f1456b - cVar3.f1456b;
                    if (i5 != 0) {
                        return i5;
                    }
                    int i6 = cVar3.c - cVar4.c;
                    if (i6 != 0) {
                        return i6;
                    }
                    return 0;
                }
                if (z4) {
                }
            } else if (recyclerView != null) {
                i3 = -1;
            }
            return i3;
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.l.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1452a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1453b;
        public int[] c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1454d;

        public void a(int i3, int i5) {
            if (i3 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i5 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i6 = this.f1454d * 2;
            int[] iArr = this.c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i6 >= iArr.length) {
                int[] iArr3 = new int[i6 * 2];
                this.c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.c;
            iArr4[i6] = i3;
            iArr4[i6 + 1] = i5;
            this.f1454d++;
        }

        public void b(RecyclerView recyclerView, boolean z4) {
            this.f1454d = 0;
            int[] iArr = this.c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.l lVar = recyclerView.f1222q;
            if (recyclerView.f1220p == null || lVar == null || !lVar.f1256i) {
                return;
            }
            if (z4) {
                if (!recyclerView.f1209i.g()) {
                    lVar.j(recyclerView.f1220p.a(), this);
                }
            } else if (!recyclerView.M()) {
                lVar.i(this.f1452a, this.f1453b, recyclerView.f1210i0, this);
            }
            int i3 = this.f1454d;
            if (i3 > lVar.f1257j) {
                lVar.f1257j = i3;
                lVar.f1258k = z4;
                recyclerView.g.l();
            }
        }

        public boolean c(int i3) {
            if (this.c != null) {
                int i5 = this.f1454d * 2;
                for (int i6 = 0; i6 < i5; i6 += 2) {
                    if (this.c[i6] == i3) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1455a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1456b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RecyclerView f1457d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1458e;
    }

    public void a(RecyclerView recyclerView, int i3, int i5) {
        if (recyclerView.isAttachedToWindow() && this.g == 0) {
            this.g = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.f1208h0;
        bVar.f1452a = i3;
        bVar.f1453b = i5;
    }

    public void b(long j3) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        int size = this.f1449f.size();
        int i3 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            RecyclerView recyclerView3 = this.f1449f.get(i5);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.f1208h0.b(recyclerView3, false);
                i3 += recyclerView3.f1208h0.f1454d;
            }
        }
        this.f1451i.ensureCapacity(i3);
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView recyclerView4 = this.f1449f.get(i7);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar = recyclerView4.f1208h0;
                int iAbs = Math.abs(bVar.f1453b) + Math.abs(bVar.f1452a);
                for (int i8 = 0; i8 < bVar.f1454d * 2; i8 += 2) {
                    if (i6 >= this.f1451i.size()) {
                        cVar2 = new c();
                        this.f1451i.add(cVar2);
                    } else {
                        cVar2 = this.f1451i.get(i6);
                    }
                    int[] iArr = bVar.c;
                    int i9 = iArr[i8 + 1];
                    cVar2.f1455a = i9 <= iAbs;
                    cVar2.f1456b = iAbs;
                    cVar2.c = i9;
                    cVar2.f1457d = recyclerView4;
                    cVar2.f1458e = iArr[i8];
                    i6++;
                }
            }
        }
        Collections.sort(this.f1451i, f1448k);
        for (int i10 = 0; i10 < this.f1451i.size() && (recyclerView = (cVar = this.f1451i.get(i10)).f1457d) != null; i10++) {
            RecyclerView.z zVarC = c(recyclerView, cVar.f1458e, cVar.f1455a ? Long.MAX_VALUE : j3);
            if (zVarC != null && zVarC.f1311b != null && zVarC.i() && !zVarC.j() && (recyclerView2 = zVarC.f1311b.get()) != null) {
                if (recyclerView2.E && recyclerView2.f1211j.h() != 0) {
                    recyclerView2.Z();
                }
                b bVar2 = recyclerView2.f1208h0;
                bVar2.b(recyclerView2, true);
                if (bVar2.f1454d != 0) {
                    try {
                        int i11 = c0.b.f1704a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.w wVar = recyclerView2.f1210i0;
                        RecyclerView.d dVar = recyclerView2.f1220p;
                        wVar.f1295d = 1;
                        wVar.f1296e = dVar.a();
                        wVar.g = false;
                        wVar.f1298h = false;
                        wVar.f1299i = false;
                        for (int i12 = 0; i12 < bVar2.f1454d * 2; i12 += 2) {
                            c(recyclerView2, bVar2.c[i12], j3);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i13 = c0.b.f1704a;
                        Trace.endSection();
                        throw th;
                    }
                } else {
                    continue;
                }
            }
            cVar.f1455a = false;
            cVar.f1456b = 0;
            cVar.c = 0;
            cVar.f1457d = null;
            cVar.f1458e = 0;
        }
    }

    public final RecyclerView.z c(RecyclerView recyclerView, int i3, long j3) {
        boolean z4;
        int iH = recyclerView.f1211j.h();
        int i5 = 0;
        while (true) {
            if (i5 >= iH) {
                z4 = false;
                break;
            }
            RecyclerView.z zVarK = RecyclerView.K(recyclerView.f1211j.g(i5));
            if (zVarK.c == i3 && !zVarK.j()) {
                z4 = true;
                break;
            }
            i5++;
        }
        if (z4) {
            return null;
        }
        RecyclerView.r rVar = recyclerView.g;
        try {
            recyclerView.S();
            RecyclerView.z zVarJ = rVar.j(i3, false, j3);
            if (zVarJ != null) {
                if (!zVarJ.i() || zVarJ.j()) {
                    rVar.a(zVarJ, false);
                } else {
                    rVar.g(zVarJ.f1310a);
                }
            }
            return zVarJ;
        } finally {
            recyclerView.T(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i3 = c0.b.f1704a;
            Trace.beginSection("RV Prefetch");
            if (this.f1449f.isEmpty()) {
                this.g = 0L;
                Trace.endSection();
                return;
            }
            int size = this.f1449f.size();
            long jMax = 0;
            for (int i5 = 0; i5 < size; i5++) {
                RecyclerView recyclerView = this.f1449f.get(i5);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.g = 0L;
                Trace.endSection();
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f1450h);
                this.g = 0L;
                Trace.endSection();
            }
        } catch (Throwable th) {
            this.g = 0L;
            int i6 = c0.b.f1704a;
            Trace.endSection();
            throw th;
        }
    }
}
