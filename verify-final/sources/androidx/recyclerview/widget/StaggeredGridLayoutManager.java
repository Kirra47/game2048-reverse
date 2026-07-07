package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import h0.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public boolean D;
    public boolean E;
    public e F;
    public int[] J;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1324p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public f[] f1325q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s f1326r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s f1327s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1328u;
    public final n v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1329w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public BitSet f1331y;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f1330x = false;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f1332z = -1;
    public int A = Integer.MIN_VALUE;
    public d B = new d();
    public int C = 2;
    public final Rect G = new Rect();
    public final b H = new b();
    public boolean I = true;
    public final Runnable K = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.K0();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1335b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1336d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1337e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f1338f;

        public b() {
            b();
        }

        public void a() {
            this.f1335b = this.c ? StaggeredGridLayoutManager.this.f1326r.g() : StaggeredGridLayoutManager.this.f1326r.k();
        }

        public void b() {
            this.f1334a = -1;
            this.f1335b = Integer.MIN_VALUE;
            this.c = false;
            this.f1336d = false;
            this.f1337e = false;
            int[] iArr = this.f1338f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f1339e;

        public c(int i3, int i5) {
            super(i3, i5);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f1340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<a> f1341b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0008a();

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f1342f;
            public int g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public int[] f1343h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public boolean f1344i;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0008a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public a[] newArray(int i3) {
                    return new a[i3];
                }
            }

            public a() {
            }

            public a(Parcel parcel) {
                this.f1342f = parcel.readInt();
                this.g = parcel.readInt();
                this.f1344i = parcel.readInt() == 1;
                int i3 = parcel.readInt();
                if (i3 > 0) {
                    int[] iArr = new int[i3];
                    this.f1343h = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                StringBuilder sbL = androidx.activity.result.a.l("FullSpanItem{mPosition=");
                sbL.append(this.f1342f);
                sbL.append(", mGapDir=");
                sbL.append(this.g);
                sbL.append(", mHasUnwantedGapAfter=");
                sbL.append(this.f1344i);
                sbL.append(", mGapPerSpan=");
                sbL.append(Arrays.toString(this.f1343h));
                sbL.append('}');
                return sbL.toString();
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i3) {
                parcel.writeInt(this.f1342f);
                parcel.writeInt(this.g);
                parcel.writeInt(this.f1344i ? 1 : 0);
                int[] iArr = this.f1343h;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f1343h);
                }
            }
        }

        public void a() {
            int[] iArr = this.f1340a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f1341b = null;
        }

        public void b(int i3) {
            int[] iArr = this.f1340a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i3, 10) + 1];
                this.f1340a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i3 >= iArr.length) {
                int length = iArr.length;
                while (length <= i3) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f1340a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f1340a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        public a c(int i3) {
            List<a> list = this.f1341b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1341b.get(size);
                if (aVar.f1342f == i3) {
                    return aVar;
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x000e  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int d(int i3) {
            int i5;
            int[] iArr = this.f1340a;
            if (iArr == null || i3 >= iArr.length) {
                return -1;
            }
            if (this.f1341b != null) {
                a aVarC = c(i3);
                if (aVarC != null) {
                    this.f1341b.remove(aVarC);
                }
                int size = this.f1341b.size();
                int i6 = 0;
                while (true) {
                    if (i6 >= size) {
                        i6 = -1;
                        break;
                    }
                    if (this.f1341b.get(i6).f1342f >= i3) {
                        break;
                    }
                    i6++;
                }
                if (i6 != -1) {
                    a aVar = this.f1341b.get(i6);
                    this.f1341b.remove(i6);
                    i5 = aVar.f1342f;
                } else {
                    i5 = -1;
                }
            }
            if (i5 == -1) {
                int[] iArr2 = this.f1340a;
                Arrays.fill(iArr2, i3, iArr2.length, -1);
                return this.f1340a.length;
            }
            int i7 = i5 + 1;
            Arrays.fill(this.f1340a, i3, i7, -1);
            return i7;
        }

        public void e(int i3, int i5) {
            int[] iArr = this.f1340a;
            if (iArr == null || i3 >= iArr.length) {
                return;
            }
            int i6 = i3 + i5;
            b(i6);
            int[] iArr2 = this.f1340a;
            System.arraycopy(iArr2, i3, iArr2, i6, (iArr2.length - i3) - i5);
            Arrays.fill(this.f1340a, i3, i6, -1);
            List<a> list = this.f1341b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1341b.get(size);
                int i7 = aVar.f1342f;
                if (i7 >= i3) {
                    aVar.f1342f = i7 + i5;
                }
            }
        }

        public void f(int i3, int i5) {
            int[] iArr = this.f1340a;
            if (iArr == null || i3 >= iArr.length) {
                return;
            }
            int i6 = i3 + i5;
            b(i6);
            int[] iArr2 = this.f1340a;
            System.arraycopy(iArr2, i6, iArr2, i3, (iArr2.length - i3) - i5);
            int[] iArr3 = this.f1340a;
            Arrays.fill(iArr3, iArr3.length - i5, iArr3.length, -1);
            List<a> list = this.f1341b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f1341b.get(size);
                int i7 = aVar.f1342f;
                if (i7 >= i3) {
                    if (i7 < i6) {
                        this.f1341b.remove(size);
                    } else {
                        aVar.f1342f = i7 - i5;
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1345f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1346h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int[] f1347i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1348j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int[] f1349k;
        public List<d.a> l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f1350m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f1351n;
        public boolean o;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i3) {
                return new e[i3];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f1345f = parcel.readInt();
            this.g = parcel.readInt();
            int i3 = parcel.readInt();
            this.f1346h = i3;
            if (i3 > 0) {
                int[] iArr = new int[i3];
                this.f1347i = iArr;
                parcel.readIntArray(iArr);
            }
            int i5 = parcel.readInt();
            this.f1348j = i5;
            if (i5 > 0) {
                int[] iArr2 = new int[i5];
                this.f1349k = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f1350m = parcel.readInt() == 1;
            this.f1351n = parcel.readInt() == 1;
            this.o = parcel.readInt() == 1;
            this.l = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f1346h = eVar.f1346h;
            this.f1345f = eVar.f1345f;
            this.g = eVar.g;
            this.f1347i = eVar.f1347i;
            this.f1348j = eVar.f1348j;
            this.f1349k = eVar.f1349k;
            this.f1350m = eVar.f1350m;
            this.f1351n = eVar.f1351n;
            this.o = eVar.o;
            this.l = eVar.l;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f1345f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.f1346h);
            if (this.f1346h > 0) {
                parcel.writeIntArray(this.f1347i);
            }
            parcel.writeInt(this.f1348j);
            if (this.f1348j > 0) {
                parcel.writeIntArray(this.f1349k);
            }
            parcel.writeInt(this.f1350m ? 1 : 0);
            parcel.writeInt(this.f1351n ? 1 : 0);
            parcel.writeInt(this.o ? 1 : 0);
            parcel.writeList(this.l);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<View> f1352a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1353b = Integer.MIN_VALUE;
        public int c = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1354d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f1355e;

        public f(int i3) {
            this.f1355e = i3;
        }

        public void a(View view) {
            c cVarJ = j(view);
            cVarJ.f1339e = this;
            this.f1352a.add(view);
            this.c = Integer.MIN_VALUE;
            if (this.f1352a.size() == 1) {
                this.f1353b = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f1354d = StaggeredGridLayoutManager.this.f1326r.c(view) + this.f1354d;
            }
        }

        public void b() {
            View view = this.f1352a.get(r0.size() - 1);
            c cVarJ = j(view);
            this.c = StaggeredGridLayoutManager.this.f1326r.b(view);
            Objects.requireNonNull(cVarJ);
        }

        public void c() {
            View view = this.f1352a.get(0);
            c cVarJ = j(view);
            this.f1353b = StaggeredGridLayoutManager.this.f1326r.e(view);
            Objects.requireNonNull(cVarJ);
        }

        public void d() {
            this.f1352a.clear();
            this.f1353b = Integer.MIN_VALUE;
            this.c = Integer.MIN_VALUE;
            this.f1354d = 0;
        }

        public int e() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.f1329w) {
                size = this.f1352a.size() - 1;
                size2 = -1;
            } else {
                size = 0;
                size2 = this.f1352a.size();
            }
            return g(size, size2, true);
        }

        public int f() {
            int size;
            int size2;
            if (StaggeredGridLayoutManager.this.f1329w) {
                size = 0;
                size2 = this.f1352a.size();
            } else {
                size = this.f1352a.size() - 1;
                size2 = -1;
            }
            return g(size, size2, true);
        }

        public int g(int i3, int i5, boolean z4) {
            int iK = StaggeredGridLayoutManager.this.f1326r.k();
            int iG = StaggeredGridLayoutManager.this.f1326r.g();
            int i6 = i5 > i3 ? 1 : -1;
            while (i3 != i5) {
                View view = this.f1352a.get(i3);
                int iE = StaggeredGridLayoutManager.this.f1326r.e(view);
                int iB = StaggeredGridLayoutManager.this.f1326r.b(view);
                boolean z5 = false;
                boolean z6 = !z4 ? iE >= iG : iE > iG;
                if (!z4 ? iB > iK : iB >= iK) {
                    z5 = true;
                }
                if (z6 && z5 && (iE < iK || iB > iG)) {
                    return StaggeredGridLayoutManager.this.Q(view);
                }
                i3 += i6;
            }
            return -1;
        }

        public int h(int i3) {
            int i5 = this.c;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.f1352a.size() == 0) {
                return i3;
            }
            b();
            return this.c;
        }

        public View i(int i3, int i5) {
            View view = null;
            if (i5 != -1) {
                int size = this.f1352a.size() - 1;
                while (size >= 0) {
                    View view2 = this.f1352a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f1329w && staggeredGridLayoutManager.Q(view2) >= i3) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f1329w && staggeredGridLayoutManager2.Q(view2) <= i3) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = this.f1352a.size();
                int i6 = 0;
                while (i6 < size2) {
                    View view3 = this.f1352a.get(i6);
                    StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager3.f1329w && staggeredGridLayoutManager3.Q(view3) <= i3) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager4.f1329w && staggeredGridLayoutManager4.Q(view3) >= i3) || !view3.hasFocusable()) {
                        break;
                    }
                    i6++;
                    view = view3;
                }
            }
            return view;
        }

        public c j(View view) {
            return (c) view.getLayoutParams();
        }

        public int k(int i3) {
            int i5 = this.f1353b;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            if (this.f1352a.size() == 0) {
                return i3;
            }
            c();
            return this.f1353b;
        }

        public void l() {
            int size = this.f1352a.size();
            View viewRemove = this.f1352a.remove(size - 1);
            c cVarJ = j(viewRemove);
            cVarJ.f1339e = null;
            if (cVarJ.c() || cVarJ.b()) {
                this.f1354d -= StaggeredGridLayoutManager.this.f1326r.c(viewRemove);
            }
            if (size == 1) {
                this.f1353b = Integer.MIN_VALUE;
            }
            this.c = Integer.MIN_VALUE;
        }

        public void m() {
            View viewRemove = this.f1352a.remove(0);
            c cVarJ = j(viewRemove);
            cVarJ.f1339e = null;
            if (this.f1352a.size() == 0) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f1354d -= StaggeredGridLayoutManager.this.f1326r.c(viewRemove);
            }
            this.f1353b = Integer.MIN_VALUE;
        }

        public void n(View view) {
            c cVarJ = j(view);
            cVarJ.f1339e = this;
            this.f1352a.add(0, view);
            this.f1353b = Integer.MIN_VALUE;
            if (this.f1352a.size() == 1) {
                this.c = Integer.MIN_VALUE;
            }
            if (cVarJ.c() || cVarJ.b()) {
                this.f1354d = StaggeredGridLayoutManager.this.f1326r.c(view) + this.f1354d;
            }
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i5) {
        this.f1324p = -1;
        this.f1329w = false;
        RecyclerView.l.d dVarR = RecyclerView.l.R(context, attributeSet, i3, i5);
        int i6 = dVarR.f1263a;
        if (i6 != 0 && i6 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        d(null);
        if (i6 != this.t) {
            this.t = i6;
            s sVar = this.f1326r;
            this.f1326r = this.f1327s;
            this.f1327s = sVar;
            u0();
        }
        int i7 = dVarR.f1264b;
        d(null);
        if (i7 != this.f1324p) {
            this.B.a();
            u0();
            this.f1324p = i7;
            this.f1331y = new BitSet(this.f1324p);
            this.f1325q = new f[this.f1324p];
            for (int i8 = 0; i8 < this.f1324p; i8++) {
                this.f1325q[i8] = new f(i8);
            }
            u0();
        }
        boolean z4 = dVarR.c;
        d(null);
        e eVar = this.F;
        if (eVar != null && eVar.f1350m != z4) {
            eVar.f1350m = z4;
        }
        this.f1329w = z4;
        u0();
        this.v = new n();
        this.f1326r = s.a(this, this.t);
        this.f1327s = s.a(this, 1 - this.t);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void A0(Rect rect, int i3, int i5) {
        int iH;
        int iH2;
        int iO = O() + N();
        int iM = M() + P();
        if (this.t == 1) {
            iH2 = RecyclerView.l.h(i5, rect.height() + iM, K());
            iH = RecyclerView.l.h(i3, (this.f1328u * this.f1324p) + iO, L());
        } else {
            iH = RecyclerView.l.h(i3, rect.width() + iO, L());
            iH2 = RecyclerView.l.h(i5, (this.f1328u * this.f1324p) + iM, K());
        }
        this.f1251b.setMeasuredDimension(iH, iH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void G0(RecyclerView recyclerView, RecyclerView.w wVar, int i3) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1282a = i3;
        H0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean I0() {
        return this.F == null;
    }

    public final int J0(int i3) {
        if (x() == 0) {
            return this.f1330x ? 1 : -1;
        }
        return (i3 < T0()) != this.f1330x ? -1 : 1;
    }

    public boolean K0() {
        int iT0;
        if (x() != 0 && this.C != 0 && this.g) {
            if (this.f1330x) {
                iT0 = U0();
                T0();
            } else {
                iT0 = T0();
                U0();
            }
            if (iT0 == 0 && Y0() != null) {
                this.B.a();
                this.f1254f = true;
                u0();
                return true;
            }
        }
        return false;
    }

    public final int L0(RecyclerView.w wVar) {
        if (x() == 0) {
            return 0;
        }
        return y.a(wVar, this.f1326r, Q0(!this.I), P0(!this.I), this, this.I);
    }

    public final int M0(RecyclerView.w wVar) {
        if (x() == 0) {
            return 0;
        }
        return y.b(wVar, this.f1326r, Q0(!this.I), P0(!this.I), this, this.I, this.f1330x);
    }

    public final int N0(RecyclerView.w wVar) {
        if (x() == 0) {
            return 0;
        }
        return y.c(wVar, this.f1326r, Q0(!this.I), P0(!this.I), this, this.I);
    }

    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    public final int O0(RecyclerView.r rVar, n nVar, RecyclerView.w wVar) {
        int i3;
        f fVar;
        ?? r22;
        int iY;
        boolean z4;
        int iY2;
        int iK;
        int iC;
        int iK2;
        int iC2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5 = false;
        this.f1331y.set(0, this.f1324p, true);
        if (this.v.f1465i) {
            i3 = nVar.f1462e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i3 = nVar.f1462e == 1 ? nVar.g + nVar.f1460b : nVar.f1463f - nVar.f1460b;
        }
        k1(nVar.f1462e, i3);
        int iG = this.f1330x ? this.f1326r.g() : this.f1326r.k();
        boolean z6 = false;
        while (true) {
            int i11 = nVar.c;
            if (!(i11 >= 0 && i11 < wVar.b()) || (!this.v.f1465i && this.f1331y.isEmpty())) {
                break;
            }
            View view = rVar.j(nVar.c, z5, Long.MAX_VALUE).f1310a;
            nVar.c += nVar.f1461d;
            c cVar = (c) view.getLayoutParams();
            int iA = cVar.a();
            int[] iArr = this.B.f1340a;
            int i12 = (iArr == null || iA >= iArr.length) ? -1 : iArr[iA];
            if (i12 == -1) {
                if (c1(nVar.f1462e)) {
                    i9 = this.f1324p - 1;
                    i8 = -1;
                    i10 = -1;
                } else {
                    i8 = this.f1324p;
                    i9 = 0;
                    i10 = 1;
                }
                f fVar2 = null;
                if (nVar.f1462e == 1) {
                    int iK3 = this.f1326r.k();
                    int i13 = Integer.MAX_VALUE;
                    while (i9 != i8) {
                        f fVar3 = this.f1325q[i9];
                        int iH = fVar3.h(iK3);
                        if (iH < i13) {
                            fVar2 = fVar3;
                            i13 = iH;
                        }
                        i9 += i10;
                    }
                } else {
                    int iG2 = this.f1326r.g();
                    int i14 = Integer.MIN_VALUE;
                    while (i9 != i8) {
                        f fVar4 = this.f1325q[i9];
                        int iK4 = fVar4.k(iG2);
                        if (iK4 > i14) {
                            fVar2 = fVar4;
                            i14 = iK4;
                        }
                        i9 += i10;
                    }
                }
                fVar = fVar2;
                d dVar = this.B;
                dVar.b(iA);
                dVar.f1340a[iA] = fVar.f1355e;
            } else {
                fVar = this.f1325q[i12];
            }
            f fVar5 = fVar;
            cVar.f1339e = fVar5;
            if (nVar.f1462e == 1) {
                r22 = 0;
                c(view, -1, false);
            } else {
                r22 = 0;
                c(view, 0, false);
            }
            if (this.t == 1) {
                iY = RecyclerView.l.y(this.f1328u, this.l, r22, ((ViewGroup.MarginLayoutParams) cVar).width, r22);
                iY2 = RecyclerView.l.y(this.o, this.f1259m, M() + P(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
                z4 = false;
            } else {
                iY = RecyclerView.l.y(this.f1260n, this.l, O() + N(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                z4 = false;
                iY2 = RecyclerView.l.y(this.f1328u, this.f1259m, 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            }
            a1(view, iY, iY2, z4);
            if (nVar.f1462e == 1) {
                iC = fVar5.h(iG);
                iK = this.f1326r.c(view) + iC;
            } else {
                iK = fVar5.k(iG);
                iC = iK - this.f1326r.c(view);
            }
            int i15 = nVar.f1462e;
            f fVar6 = cVar.f1339e;
            if (i15 == 1) {
                fVar6.a(view);
            } else {
                fVar6.n(view);
            }
            if (Z0() && this.t == 1) {
                iC2 = this.f1327s.g() - (((this.f1324p - 1) - fVar5.f1355e) * this.f1328u);
                iK2 = iC2 - this.f1327s.c(view);
            } else {
                iK2 = this.f1327s.k() + (fVar5.f1355e * this.f1328u);
                iC2 = this.f1327s.c(view) + iK2;
            }
            if (this.t == 1) {
                i6 = iC2;
                i5 = iK;
                i7 = iK2;
                iK2 = iC;
            } else {
                i5 = iC2;
                i6 = iK;
                i7 = iC;
            }
            W(view, i7, iK2, i6, i5);
            m1(fVar5, this.v.f1462e, i3);
            e1(rVar, this.v);
            if (this.v.f1464h && view.hasFocusable()) {
                this.f1331y.set(fVar5.f1355e, false);
            }
            z6 = true;
            z5 = false;
        }
        if (!z6) {
            e1(rVar, this.v);
        }
        int iK5 = this.v.f1462e == -1 ? this.f1326r.k() - W0(this.f1326r.k()) : V0(this.f1326r.g()) - this.f1326r.g();
        if (iK5 > 0) {
            return Math.min(nVar.f1460b, iK5);
        }
        return 0;
    }

    public View P0(boolean z4) {
        int iK = this.f1326r.k();
        int iG = this.f1326r.g();
        View view = null;
        for (int iX = x() - 1; iX >= 0; iX--) {
            View viewW = w(iX);
            int iE = this.f1326r.e(viewW);
            int iB = this.f1326r.b(viewW);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z4) {
                    return viewW;
                }
                if (view == null) {
                    view = viewW;
                }
            }
        }
        return view;
    }

    public View Q0(boolean z4) {
        int iK = this.f1326r.k();
        int iG = this.f1326r.g();
        int iX = x();
        View view = null;
        for (int i3 = 0; i3 < iX; i3++) {
            View viewW = w(i3);
            int iE = this.f1326r.e(viewW);
            if (this.f1326r.b(viewW) > iK && iE < iG) {
                if (iE >= iK || !z4) {
                    return viewW;
                }
                if (view == null) {
                    view = viewW;
                }
            }
        }
        return view;
    }

    public final void R0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z4) {
        int iG;
        int iV0 = V0(Integer.MIN_VALUE);
        if (iV0 != Integer.MIN_VALUE && (iG = this.f1326r.g() - iV0) > 0) {
            int i3 = iG - (-i1(-iG, rVar, wVar));
            if (!z4 || i3 <= 0) {
                return;
            }
            this.f1326r.p(i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int S(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.t == 0 ? this.f1324p : super.S(rVar, wVar);
    }

    public final void S0(RecyclerView.r rVar, RecyclerView.w wVar, boolean z4) {
        int iK;
        int iW0 = W0(Integer.MAX_VALUE);
        if (iW0 != Integer.MAX_VALUE && (iK = iW0 - this.f1326r.k()) > 0) {
            int iI1 = iK - i1(iK, rVar, wVar);
            if (!z4 || iI1 <= 0) {
                return;
            }
            this.f1326r.p(-iI1);
        }
    }

    public int T0() {
        if (x() == 0) {
            return 0;
        }
        return Q(w(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean U() {
        return this.C != 0;
    }

    public int U0() {
        int iX = x();
        if (iX == 0) {
            return 0;
        }
        return Q(w(iX - 1));
    }

    public final int V0(int i3) {
        int iH = this.f1325q[0].h(i3);
        for (int i5 = 1; i5 < this.f1324p; i5++) {
            int iH2 = this.f1325q[i5].h(i3);
            if (iH2 > iH) {
                iH = iH2;
            }
        }
        return iH;
    }

    public final int W0(int i3) {
        int iK = this.f1325q[0].k(i3);
        for (int i5 = 1; i5 < this.f1324p; i5++) {
            int iK2 = this.f1325q[i5].k(i3);
            if (iK2 < iK) {
                iK = iK2;
            }
        }
        return iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void X(int i3) {
        super.X(i3);
        for (int i5 = 0; i5 < this.f1324p; i5++) {
            f fVar = this.f1325q[i5];
            int i6 = fVar.f1353b;
            if (i6 != Integer.MIN_VALUE) {
                fVar.f1353b = i6 + i3;
            }
            int i7 = fVar.c;
            if (i7 != Integer.MIN_VALUE) {
                fVar.c = i7 + i3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void X0(int i3, int i5, int i6) {
        int i7;
        int i8;
        int iU0 = this.f1330x ? U0() : T0();
        if (i6 != 8) {
            i7 = i3 + i5;
        } else {
            if (i3 >= i5) {
                i7 = i3 + 1;
                i8 = i5;
                this.B.d(i8);
                if (i6 != 1) {
                    this.B.e(i3, i5);
                } else if (i6 == 2) {
                    this.B.f(i3, i5);
                } else if (i6 == 8) {
                    this.B.f(i3, 1);
                    this.B.e(i5, 1);
                }
                if (i7 > iU0) {
                    return;
                }
                if (i8 <= (this.f1330x ? T0() : U0())) {
                    u0();
                    return;
                }
                return;
            }
            i7 = i5 + 1;
        }
        i8 = i3;
        this.B.d(i8);
        if (i6 != 1) {
        }
        if (i7 > iU0) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void Y(int i3) {
        super.Y(i3);
        for (int i5 = 0; i5 < this.f1324p; i5++) {
            f fVar = this.f1325q[i5];
            int i6 = fVar.f1353b;
            if (i6 != Integer.MIN_VALUE) {
                fVar.f1353b = i6 + i3;
            }
            int i7 = fVar.c;
            if (i7 != Integer.MIN_VALUE) {
                fVar.c = i7 + i3;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View Y0() {
        int i3;
        boolean z4;
        View view;
        boolean z5;
        int iX = x() - 1;
        BitSet bitSet = new BitSet(this.f1324p);
        bitSet.set(0, this.f1324p, true);
        byte b5 = (this.t == 1 && Z0()) ? (byte) 1 : (byte) -1;
        if (this.f1330x) {
            i3 = -1;
        } else {
            i3 = iX + 1;
            iX = 0;
        }
        int i5 = iX < i3 ? 1 : -1;
        while (iX != i3) {
            View viewW = w(iX);
            c cVar = (c) viewW.getLayoutParams();
            if (bitSet.get(cVar.f1339e.f1355e)) {
                f fVar = cVar.f1339e;
                if (this.f1330x) {
                    int i6 = fVar.c;
                    if (i6 == Integer.MIN_VALUE) {
                        fVar.b();
                        i6 = fVar.c;
                    }
                    if (i6 < this.f1326r.g()) {
                        ArrayList<View> arrayList = fVar.f1352a;
                        view = arrayList.get(arrayList.size() - 1);
                        Objects.requireNonNull(fVar.j(view));
                        z5 = true;
                    }
                    z5 = false;
                } else {
                    int i7 = fVar.f1353b;
                    if (i7 == Integer.MIN_VALUE) {
                        fVar.c();
                        i7 = fVar.f1353b;
                    }
                    if (i7 > this.f1326r.k()) {
                        view = fVar.f1352a.get(0);
                        Objects.requireNonNull(fVar.j(view));
                        z5 = true;
                    }
                    z5 = false;
                }
                if (z5) {
                    return viewW;
                }
                bitSet.clear(cVar.f1339e.f1355e);
            }
            int i8 = iX + i5;
            if (i8 != i3) {
                View viewW2 = w(i8);
                if (this.f1330x) {
                    int iB = this.f1326r.b(viewW);
                    int iB2 = this.f1326r.b(viewW2);
                    if (iB < iB2) {
                        return viewW;
                    }
                    z4 = iB == iB2;
                } else {
                    int iE = this.f1326r.e(viewW);
                    int iE2 = this.f1326r.e(viewW2);
                    if (iE > iE2) {
                        return viewW;
                    }
                    if (iE == iE2) {
                    }
                }
                if (z4) {
                    if ((cVar.f1339e.f1355e - ((c) viewW2.getLayoutParams()).f1339e.f1355e < 0) != (b5 < 0)) {
                        return viewW;
                    }
                } else {
                    continue;
                }
            }
            iX += i5;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void Z(RecyclerView recyclerView, RecyclerView.r rVar) {
        Runnable runnable = this.K;
        RecyclerView recyclerView2 = this.f1251b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(runnable);
        }
        for (int i3 = 0; i3 < this.f1324p; i3++) {
            this.f1325q[i3].d();
        }
        recyclerView.requestLayout();
    }

    public boolean Z0() {
        return J() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public PointF a(int i3) {
        int iJ0 = J0(i3);
        PointF pointF = new PointF();
        if (iJ0 == 0) {
            return null;
        }
        if (this.t == 0) {
            pointF.x = iJ0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iJ0;
        }
        return pointF;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x005c  */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View a0(View view, int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        View viewR;
        int i5;
        if (x() == 0 || (viewR = r(view)) == null) {
            return null;
        }
        h1();
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 17) {
                    if (i3 != 33) {
                        if (i3 == 66 ? this.t == 0 : !(i3 != 130 || this.t != 1)) {
                            i5 = 1;
                        }
                    } else if (this.t == 1) {
                        i5 = -1;
                    }
                    i5 = Integer.MIN_VALUE;
                } else if (this.t != 0) {
                    i5 = Integer.MIN_VALUE;
                }
            } else if (this.t != 1 && Z0()) {
            }
        } else if (this.t != 1 && Z0()) {
        }
        if (i5 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewR.getLayoutParams();
        Objects.requireNonNull(cVar);
        f fVar = cVar.f1339e;
        int iU0 = i5 == 1 ? U0() : T0();
        l1(iU0, wVar);
        j1(i5);
        n nVar = this.v;
        nVar.c = nVar.f1461d + iU0;
        nVar.f1460b = (int) (this.f1326r.l() * 0.33333334f);
        n nVar2 = this.v;
        nVar2.f1464h = true;
        nVar2.f1459a = false;
        O0(rVar, nVar2, wVar);
        this.D = this.f1330x;
        View viewI = fVar.i(iU0, i5);
        if (viewI != null && viewI != viewR) {
            return viewI;
        }
        if (c1(i5)) {
            for (int i6 = this.f1324p - 1; i6 >= 0; i6--) {
                View viewI2 = this.f1325q[i6].i(iU0, i5);
                if (viewI2 != null && viewI2 != viewR) {
                    return viewI2;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f1324p; i7++) {
                View viewI3 = this.f1325q[i7].i(iU0, i5);
                if (viewI3 != null && viewI3 != viewR) {
                    return viewI3;
                }
            }
        }
        boolean z4 = (this.f1329w ^ true) == (i5 == -1);
        View viewS = s(z4 ? fVar.e() : fVar.f());
        if (viewS != null && viewS != viewR) {
            return viewS;
        }
        if (c1(i5)) {
            for (int i8 = this.f1324p - 1; i8 >= 0; i8--) {
                if (i8 != fVar.f1355e) {
                    f[] fVarArr = this.f1325q;
                    View viewS2 = s(z4 ? fVarArr[i8].e() : fVarArr[i8].f());
                    if (viewS2 != null && viewS2 != viewR) {
                        return viewS2;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f1324p; i9++) {
                f[] fVarArr2 = this.f1325q;
                View viewS3 = s(z4 ? fVarArr2[i9].e() : fVarArr2[i9].f());
                if (viewS3 != null && viewS3 != viewR) {
                    return viewS3;
                }
            }
        }
        return null;
    }

    public final void a1(View view, int i3, int i5, boolean z4) {
        Rect rect = this.G;
        RecyclerView recyclerView = this.f1251b;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.L(view));
        }
        c cVar = (c) view.getLayoutParams();
        int i6 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect2 = this.G;
        int iN1 = n1(i3, i6 + rect2.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect2.right);
        int i7 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect3 = this.G;
        int iN12 = n1(i5, i7 + rect3.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect3.bottom);
        if (z4 ? F0(view, iN1, iN12, cVar) : D0(view, iN1, iN12, cVar)) {
            view.measure(iN1, iN12);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void b0(AccessibilityEvent accessibilityEvent) {
        super.b0(accessibilityEvent);
        if (x() > 0) {
            View viewQ0 = Q0(false);
            View viewP0 = P0(false);
            if (viewQ0 == null || viewP0 == null) {
                return;
            }
            int iQ = Q(viewQ0);
            int iQ2 = Q(viewP0);
            if (iQ < iQ2) {
                accessibilityEvent.setFromIndex(iQ);
                accessibilityEvent.setToIndex(iQ2);
            } else {
                accessibilityEvent.setFromIndex(iQ2);
                accessibilityEvent.setToIndex(iQ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(RecyclerView.r rVar, RecyclerView.w wVar, boolean z4) {
        e eVar;
        boolean z5;
        int iQ;
        int i3;
        int iG;
        int iG2;
        int iK;
        int iE;
        boolean z6;
        b bVar = this.H;
        if (!(this.F == null && this.f1332z == -1) && wVar.b() == 0) {
            o0(rVar);
            bVar.b();
            return;
        }
        boolean z7 = true;
        boolean z8 = (bVar.f1337e && this.f1332z == -1 && this.F == null) ? false : true;
        if (z8) {
            bVar.b();
            e eVar2 = this.F;
            if (eVar2 != null) {
                int i5 = eVar2.f1346h;
                if (i5 > 0) {
                    if (i5 == this.f1324p) {
                        for (int i6 = 0; i6 < this.f1324p; i6++) {
                            this.f1325q[i6].d();
                            e eVar3 = this.F;
                            int iG3 = eVar3.f1347i[i6];
                            if (iG3 != Integer.MIN_VALUE) {
                                iG3 += eVar3.f1351n ? this.f1326r.g() : this.f1326r.k();
                            }
                            f fVar = this.f1325q[i6];
                            fVar.f1353b = iG3;
                            fVar.c = iG3;
                        }
                    } else {
                        eVar2.f1347i = null;
                        eVar2.f1346h = 0;
                        eVar2.f1348j = 0;
                        eVar2.f1349k = null;
                        eVar2.l = null;
                        eVar2.f1345f = eVar2.g;
                    }
                }
                e eVar4 = this.F;
                this.E = eVar4.o;
                boolean z9 = eVar4.f1350m;
                d(null);
                e eVar5 = this.F;
                if (eVar5 != null && eVar5.f1350m != z9) {
                    eVar5.f1350m = z9;
                }
                this.f1329w = z9;
                u0();
                h1();
                e eVar6 = this.F;
                int i7 = eVar6.f1345f;
                if (i7 != -1) {
                    this.f1332z = i7;
                    z6 = eVar6.f1351n;
                } else {
                    z6 = this.f1330x;
                }
                bVar.c = z6;
                if (eVar6.f1348j > 1) {
                    d dVar = this.B;
                    dVar.f1340a = eVar6.f1349k;
                    dVar.f1341b = eVar6.l;
                }
            } else {
                h1();
                bVar.c = this.f1330x;
            }
            if (wVar.g || (i3 = this.f1332z) == -1) {
                z5 = false;
                if (!z5) {
                    boolean z10 = this.D;
                    int iB = wVar.b();
                    if (z10) {
                        int iX = x();
                        while (true) {
                            iX--;
                            if (iX < 0) {
                                break;
                            }
                            iQ = Q(w(iX));
                            if (iQ >= 0 && iQ < iB) {
                                break;
                            }
                        }
                        bVar.f1334a = iQ;
                        bVar.f1335b = Integer.MIN_VALUE;
                    } else {
                        int iX2 = x();
                        for (int i8 = 0; i8 < iX2; i8++) {
                            int iQ2 = Q(w(i8));
                            if (iQ2 >= 0 && iQ2 < iB) {
                                iQ = iQ2;
                                break;
                            }
                        }
                        iQ = 0;
                        bVar.f1334a = iQ;
                        bVar.f1335b = Integer.MIN_VALUE;
                    }
                }
                bVar.f1337e = true;
            } else if (i3 < 0 || i3 >= wVar.b()) {
                this.f1332z = -1;
                this.A = Integer.MIN_VALUE;
                z5 = false;
                if (!z5) {
                }
                bVar.f1337e = true;
            } else {
                e eVar7 = this.F;
                if (eVar7 == null || eVar7.f1345f == -1 || eVar7.f1346h < 1) {
                    View viewS = s(this.f1332z);
                    if (viewS != null) {
                        bVar.f1334a = this.f1330x ? U0() : T0();
                        if (this.A != Integer.MIN_VALUE) {
                            if (bVar.c) {
                                iK = this.f1326r.g() - this.A;
                                iE = this.f1326r.b(viewS);
                            } else {
                                iK = this.f1326r.k() + this.A;
                                iE = this.f1326r.e(viewS);
                            }
                            iG = iK - iE;
                        } else {
                            if (this.f1326r.c(viewS) > this.f1326r.l()) {
                                iG2 = bVar.c ? this.f1326r.g() : this.f1326r.k();
                            } else {
                                int iE2 = this.f1326r.e(viewS) - this.f1326r.k();
                                if (iE2 < 0) {
                                    iG2 = -iE2;
                                } else {
                                    iG = this.f1326r.g() - this.f1326r.b(viewS);
                                    if (iG >= 0) {
                                        bVar.f1335b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                            bVar.f1335b = iG2;
                        }
                        bVar.f1335b = iG;
                    } else {
                        int i9 = this.f1332z;
                        bVar.f1334a = i9;
                        int i10 = this.A;
                        if (i10 == Integer.MIN_VALUE) {
                            bVar.c = J0(i9) == 1;
                            bVar.a();
                        } else {
                            bVar.f1335b = bVar.c ? StaggeredGridLayoutManager.this.f1326r.g() - i10 : StaggeredGridLayoutManager.this.f1326r.k() + i10;
                        }
                        bVar.f1336d = true;
                    }
                } else {
                    bVar.f1335b = Integer.MIN_VALUE;
                    bVar.f1334a = this.f1332z;
                }
                z5 = true;
                if (!z5) {
                }
                bVar.f1337e = true;
            }
        }
        if (this.F == null && this.f1332z == -1 && (bVar.c != this.D || Z0() != this.E)) {
            this.B.a();
            bVar.f1336d = true;
        }
        if (x() > 0 && ((eVar = this.F) == null || eVar.f1346h < 1)) {
            if (bVar.f1336d) {
                for (int i11 = 0; i11 < this.f1324p; i11++) {
                    this.f1325q[i11].d();
                    int i12 = bVar.f1335b;
                    if (i12 != Integer.MIN_VALUE) {
                        f fVar2 = this.f1325q[i11];
                        fVar2.f1353b = i12;
                        fVar2.c = i12;
                    }
                }
            } else if (z8 || this.H.f1338f == null) {
                for (int i13 = 0; i13 < this.f1324p; i13++) {
                    f fVar3 = this.f1325q[i13];
                    boolean z11 = this.f1330x;
                    int i14 = bVar.f1335b;
                    int iH = z11 ? fVar3.h(Integer.MIN_VALUE) : fVar3.k(Integer.MIN_VALUE);
                    fVar3.d();
                    if (iH != Integer.MIN_VALUE && ((!z11 || iH >= StaggeredGridLayoutManager.this.f1326r.g()) && (z11 || iH <= StaggeredGridLayoutManager.this.f1326r.k()))) {
                        if (i14 != Integer.MIN_VALUE) {
                            iH += i14;
                        }
                        fVar3.c = iH;
                        fVar3.f1353b = iH;
                    }
                }
                b bVar2 = this.H;
                f[] fVarArr = this.f1325q;
                Objects.requireNonNull(bVar2);
                int length = fVarArr.length;
                int[] iArr = bVar2.f1338f;
                if (iArr == null || iArr.length < length) {
                    bVar2.f1338f = new int[StaggeredGridLayoutManager.this.f1325q.length];
                }
                for (int i15 = 0; i15 < length; i15++) {
                    bVar2.f1338f[i15] = fVarArr[i15].k(Integer.MIN_VALUE);
                }
            } else {
                for (int i16 = 0; i16 < this.f1324p; i16++) {
                    f fVar4 = this.f1325q[i16];
                    fVar4.d();
                    int i17 = this.H.f1338f[i16];
                    fVar4.f1353b = i17;
                    fVar4.c = i17;
                }
            }
        }
        q(rVar);
        this.v.f1459a = false;
        int iL = this.f1327s.l();
        this.f1328u = iL / this.f1324p;
        View.MeasureSpec.makeMeasureSpec(iL, this.f1327s.i());
        l1(bVar.f1334a, wVar);
        if (bVar.c) {
            j1(-1);
            O0(rVar, this.v, wVar);
            j1(1);
        } else {
            j1(1);
            O0(rVar, this.v, wVar);
            j1(-1);
        }
        n nVar = this.v;
        nVar.c = bVar.f1334a + nVar.f1461d;
        O0(rVar, nVar, wVar);
        if (this.f1327s.i() != 1073741824) {
            float fMax = 0.0f;
            int iX3 = x();
            for (int i18 = 0; i18 < iX3; i18++) {
                View viewW = w(i18);
                float fC = this.f1327s.c(viewW);
                if (fC >= fMax) {
                    Objects.requireNonNull((c) viewW.getLayoutParams());
                    fMax = Math.max(fMax, fC);
                }
            }
            int i19 = this.f1328u;
            int iRound = Math.round(fMax * this.f1324p);
            if (this.f1327s.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f1327s.l());
            }
            this.f1328u = iRound / this.f1324p;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f1327s.i());
            if (this.f1328u != i19) {
                for (int i20 = 0; i20 < iX3; i20++) {
                    View viewW2 = w(i20);
                    c cVar = (c) viewW2.getLayoutParams();
                    Objects.requireNonNull(cVar);
                    if (Z0() && this.t == 1) {
                        int i21 = this.f1324p;
                        int i22 = cVar.f1339e.f1355e;
                        viewW2.offsetLeftAndRight(((-((i21 - 1) - i22)) * this.f1328u) - ((-((i21 - 1) - i22)) * i19));
                    } else {
                        int i23 = cVar.f1339e.f1355e;
                        int i24 = this.t;
                        int i25 = (this.f1328u * i23) - (i23 * i19);
                        if (i24 == 1) {
                            viewW2.offsetLeftAndRight(i25);
                        } else {
                            viewW2.offsetTopAndBottom(i25);
                        }
                    }
                }
            }
        }
        if (x() > 0) {
            if (this.f1330x) {
                R0(rVar, wVar, true);
                S0(rVar, wVar, false);
            } else {
                S0(rVar, wVar, true);
                R0(rVar, wVar, false);
            }
        }
        if (!z4 || wVar.g) {
            z7 = false;
        } else if ((this.C == 0 || x() <= 0 || Y0() == null) ? false : true) {
            Runnable runnable = this.K;
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(runnable);
            }
            if (!K0()) {
            }
        }
        if (wVar.g) {
            this.H.b();
        }
        this.D = bVar.c;
        this.E = Z0();
        if (z7) {
            this.H.b();
            b1(rVar, wVar, false);
        }
    }

    public final boolean c1(int i3) {
        if (this.t == 0) {
            return (i3 == -1) != this.f1330x;
        }
        return ((i3 == -1) == this.f1330x) == Z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.F != null || (recyclerView = this.f1251b) == null) {
            return;
        }
        recyclerView.i(str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d0(RecyclerView.r rVar, RecyclerView.w wVar, View view, h0.b bVar) {
        int i3;
        int i5;
        int i6;
        int i7;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            c0(view, bVar);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.t == 0) {
            f fVar = cVar.f1339e;
            i5 = fVar == null ? -1 : fVar.f1355e;
            i6 = 1;
            i3 = -1;
            i7 = -1;
        } else {
            f fVar2 = cVar.f1339e;
            i3 = fVar2 == null ? -1 : fVar2.f1355e;
            i5 = -1;
            i6 = -1;
            i7 = 1;
        }
        bVar.f3068a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) b.c.a(i5, i6, i3, i7, false, false).f3080a);
    }

    public void d1(int i3, RecyclerView.w wVar) {
        int iT0;
        int i5;
        if (i3 > 0) {
            iT0 = U0();
            i5 = 1;
        } else {
            iT0 = T0();
            i5 = -1;
        }
        this.v.f1459a = true;
        l1(iT0, wVar);
        j1(i5);
        n nVar = this.v;
        nVar.c = iT0 + nVar.f1461d;
        nVar.f1460b = Math.abs(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean e() {
        return this.t == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void e0(RecyclerView recyclerView, int i3, int i5) {
        X0(i3, i5, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r6.f1462e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e1(RecyclerView.r rVar, n nVar) {
        if (!nVar.f1459a || nVar.f1465i) {
            return;
        }
        if (nVar.f1460b != 0) {
            int i3 = 1;
            if (nVar.f1462e == -1) {
                int i5 = nVar.f1463f;
                int iK = this.f1325q[0].k(i5);
                while (i3 < this.f1324p) {
                    int iK2 = this.f1325q[i3].k(i5);
                    if (iK2 > iK) {
                        iK = iK2;
                    }
                    i3++;
                }
                int i6 = i5 - iK;
                int iMin = i6 < 0 ? nVar.g : nVar.g - Math.min(i6, nVar.f1460b);
                f1(rVar, iMin);
                return;
            }
            int i7 = nVar.g;
            int iH = this.f1325q[0].h(i7);
            while (i3 < this.f1324p) {
                int iH2 = this.f1325q[i3].h(i7);
                if (iH2 < iH) {
                    iH = iH2;
                }
                i3++;
            }
            int i8 = iH - nVar.g;
            int iMin2 = i8 < 0 ? nVar.f1463f : Math.min(i8, nVar.f1460b) + nVar.f1463f;
            g1(rVar, iMin2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f() {
        return this.t == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void f0(RecyclerView recyclerView) {
        this.B.a();
        u0();
    }

    public final void f1(RecyclerView.r rVar, int i3) {
        for (int iX = x() - 1; iX >= 0; iX--) {
            View viewW = w(iX);
            if (this.f1326r.e(viewW) < i3 || this.f1326r.o(viewW) < i3) {
                return;
            }
            c cVar = (c) viewW.getLayoutParams();
            Objects.requireNonNull(cVar);
            if (cVar.f1339e.f1352a.size() == 1) {
                return;
            }
            cVar.f1339e.l();
            q0(viewW, rVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.m mVar) {
        return mVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void g0(RecyclerView recyclerView, int i3, int i5, int i6) {
        X0(i3, i5, 8);
    }

    public final void g1(RecyclerView.r rVar, int i3) {
        while (x() > 0) {
            View viewW = w(0);
            if (this.f1326r.b(viewW) > i3 || this.f1326r.n(viewW) > i3) {
                return;
            }
            c cVar = (c) viewW.getLayoutParams();
            Objects.requireNonNull(cVar);
            if (cVar.f1339e.f1352a.size() == 1) {
                return;
            }
            cVar.f1339e.m();
            q0(viewW, rVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void h0(RecyclerView recyclerView, int i3, int i5) {
        X0(i3, i5, 2);
    }

    public final void h1() {
        this.f1330x = (this.t == 1 || !Z0()) ? this.f1329w : !this.f1329w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i(int i3, int i5, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        int iH;
        int iK;
        if (this.t != 0) {
            i3 = i5;
        }
        if (x() == 0 || i3 == 0) {
            return;
        }
        d1(i3, wVar);
        int[] iArr = this.J;
        if (iArr == null || iArr.length < this.f1324p) {
            this.J = new int[this.f1324p];
        }
        int i6 = 0;
        for (int i7 = 0; i7 < this.f1324p; i7++) {
            n nVar = this.v;
            if (nVar.f1461d == -1) {
                iH = nVar.f1463f;
                iK = this.f1325q[i7].k(iH);
            } else {
                iH = this.f1325q[i7].h(nVar.g);
                iK = this.v.g;
            }
            int i8 = iH - iK;
            if (i8 >= 0) {
                this.J[i6] = i8;
                i6++;
            }
        }
        Arrays.sort(this.J, 0, i6);
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.v.c;
            if (!(i10 >= 0 && i10 < wVar.b())) {
                return;
            }
            ((m.b) cVar).a(this.v.c, this.J[i9]);
            n nVar2 = this.v;
            nVar2.c += nVar2.f1461d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i0(RecyclerView recyclerView, int i3, int i5, Object obj) {
        X0(i3, i5, 4);
    }

    public int i1(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (x() == 0 || i3 == 0) {
            return 0;
        }
        d1(i3, wVar);
        int iO0 = O0(rVar, this.v, wVar);
        if (this.v.f1460b >= iO0) {
            i3 = i3 < 0 ? -iO0 : iO0;
        }
        this.f1326r.p(-i3);
        this.D = this.f1330x;
        n nVar = this.v;
        nVar.f1460b = 0;
        e1(rVar, nVar);
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j0(RecyclerView.r rVar, RecyclerView.w wVar) {
        b1(rVar, wVar, true);
    }

    public final void j1(int i3) {
        n nVar = this.v;
        nVar.f1462e = i3;
        nVar.f1461d = this.f1330x != (i3 == -1) ? -1 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int k(RecyclerView.w wVar) {
        return L0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k0(RecyclerView.w wVar) {
        this.f1332z = -1;
        this.A = Integer.MIN_VALUE;
        this.F = null;
        this.H.b();
    }

    public final void k1(int i3, int i5) {
        for (int i6 = 0; i6 < this.f1324p; i6++) {
            if (!this.f1325q[i6].f1352a.isEmpty()) {
                m1(this.f1325q[i6], i3, i5);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return M0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void l0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.F = (e) parcelable;
            u0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l1(int i3, RecyclerView.w wVar) {
        int iL;
        int iL2;
        RecyclerView recyclerView;
        int i5;
        n nVar = this.v;
        boolean z4 = false;
        nVar.f1460b = 0;
        nVar.c = i3;
        RecyclerView.v vVar = this.f1253e;
        if (!(vVar != null && vVar.f1285e) || (i5 = wVar.f1293a) == -1) {
            iL = 0;
        } else {
            if (this.f1330x != (i5 < i3)) {
                iL2 = this.f1326r.l();
                iL = 0;
                recyclerView = this.f1251b;
                if (recyclerView == null && recyclerView.l) {
                    this.v.g = this.f1326r.f() + iL;
                    this.v.f1463f = -iL2;
                } else {
                    this.v.f1463f = this.f1326r.k() - iL2;
                    this.v.g = this.f1326r.g() + iL;
                }
                n nVar2 = this.v;
                nVar2.f1464h = false;
                nVar2.f1459a = true;
                if (this.f1326r.i() == 0 && this.f1326r.f() == 0) {
                    z4 = true;
                }
                nVar2.f1465i = z4;
            }
            iL = this.f1326r.l();
        }
        iL2 = 0;
        recyclerView = this.f1251b;
        if (recyclerView == null && recyclerView.l) {
        }
        n nVar22 = this.v;
        nVar22.f1464h = false;
        nVar22.f1459a = true;
        if (this.f1326r.i() == 0) {
            z4 = true;
        }
        nVar22.f1465i = z4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int m(RecyclerView.w wVar) {
        return N0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public Parcelable m0() {
        int iK;
        int iK2;
        int[] iArr;
        e eVar = this.F;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.f1350m = this.f1329w;
        eVar2.f1351n = this.D;
        eVar2.o = this.E;
        d dVar = this.B;
        if (dVar == null || (iArr = dVar.f1340a) == null) {
            eVar2.f1348j = 0;
        } else {
            eVar2.f1349k = iArr;
            eVar2.f1348j = iArr.length;
            eVar2.l = dVar.f1341b;
        }
        if (x() > 0) {
            eVar2.f1345f = this.D ? U0() : T0();
            View viewP0 = this.f1330x ? P0(true) : Q0(true);
            eVar2.g = viewP0 != null ? Q(viewP0) : -1;
            int i3 = this.f1324p;
            eVar2.f1346h = i3;
            eVar2.f1347i = new int[i3];
            for (int i5 = 0; i5 < this.f1324p; i5++) {
                if (this.D) {
                    iK = this.f1325q[i5].h(Integer.MIN_VALUE);
                    if (iK != Integer.MIN_VALUE) {
                        iK2 = this.f1326r.g();
                        iK -= iK2;
                    }
                } else {
                    iK = this.f1325q[i5].k(Integer.MIN_VALUE);
                    if (iK != Integer.MIN_VALUE) {
                        iK2 = this.f1326r.k();
                        iK -= iK2;
                    }
                }
                eVar2.f1347i[i5] = iK;
            }
        } else {
            eVar2.f1345f = -1;
            eVar2.g = -1;
            eVar2.f1346h = 0;
        }
        return eVar2;
    }

    public final void m1(f fVar, int i3, int i5) {
        int i6 = fVar.f1354d;
        if (i3 == -1) {
            int i7 = fVar.f1353b;
            if (i7 == Integer.MIN_VALUE) {
                fVar.c();
                i7 = fVar.f1353b;
            }
            if (i7 + i6 > i5) {
                return;
            }
        } else {
            int i8 = fVar.c;
            if (i8 == Integer.MIN_VALUE) {
                fVar.b();
                i8 = fVar.c;
            }
            if (i8 - i6 < i5) {
                return;
            }
        }
        this.f1331y.set(fVar.f1355e, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int n(RecyclerView.w wVar) {
        return L0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void n0(int i3) {
        if (i3 == 0) {
            K0();
        }
    }

    public final int n1(int i3, int i5, int i6) {
        if (i5 == 0 && i6 == 0) {
            return i3;
        }
        int mode = View.MeasureSpec.getMode(i3);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i3) - i5) - i6), mode) : i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return M0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int p(RecyclerView.w wVar) {
        return N0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m t() {
        return this.t == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m u(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m v(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int v0(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        return i1(i3, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void w0(int i3) {
        e eVar = this.F;
        if (eVar != null && eVar.f1345f != i3) {
            eVar.f1347i = null;
            eVar.f1346h = 0;
            eVar.f1345f = -1;
            eVar.g = -1;
        }
        this.f1332z = i3;
        this.A = Integer.MIN_VALUE;
        u0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int x0(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        return i1(i3, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int z(RecyclerView.r rVar, RecyclerView.w wVar) {
        return this.t == 1 ? this.f1324p : super.z(rVar, wVar);
    }
}
