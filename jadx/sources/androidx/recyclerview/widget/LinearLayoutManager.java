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
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.l implements RecyclerView.v.b {
    public final a A;
    public final b B;
    public int C;
    public int[] D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1171p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f1172q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public s f1173r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1174s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1175u;
    public boolean v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1176w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1177x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1178y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public d f1179z;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f1180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1181b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1182d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f1183e;

        public a() {
            d();
        }

        public void a() {
            this.c = this.f1182d ? this.f1180a.g() : this.f1180a.k();
        }

        public void b(View view, int i3) {
            if (this.f1182d) {
                this.c = this.f1180a.m() + this.f1180a.b(view);
            } else {
                this.c = this.f1180a.e(view);
            }
            this.f1181b = i3;
        }

        public void c(View view, int i3) {
            int iMin;
            int iM = this.f1180a.m();
            if (iM >= 0) {
                b(view, i3);
                return;
            }
            this.f1181b = i3;
            if (this.f1182d) {
                int iG = (this.f1180a.g() - iM) - this.f1180a.b(view);
                this.c = this.f1180a.g() - iG;
                if (iG <= 0) {
                    return;
                }
                int iC = this.c - this.f1180a.c(view);
                int iK = this.f1180a.k();
                int iMin2 = iC - (Math.min(this.f1180a.e(view) - iK, 0) + iK);
                if (iMin2 >= 0) {
                    return;
                }
                iMin = Math.min(iG, -iMin2) + this.c;
            } else {
                int iE = this.f1180a.e(view);
                int iK2 = iE - this.f1180a.k();
                this.c = iE;
                if (iK2 <= 0) {
                    return;
                }
                int iG2 = (this.f1180a.g() - Math.min(0, (this.f1180a.g() - iM) - this.f1180a.b(view))) - (this.f1180a.c(view) + iE);
                if (iG2 >= 0) {
                    return;
                } else {
                    iMin = this.c - Math.min(iK2, -iG2);
                }
            }
            this.c = iMin;
        }

        public void d() {
            this.f1181b = -1;
            this.c = Integer.MIN_VALUE;
            this.f1182d = false;
            this.f1183e = false;
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("AnchorInfo{mPosition=");
            sbL.append(this.f1181b);
            sbL.append(", mCoordinate=");
            sbL.append(this.c);
            sbL.append(", mLayoutFromEnd=");
            sbL.append(this.f1182d);
            sbL.append(", mValid=");
            sbL.append(this.f1183e);
            sbL.append('}');
            return sbL.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1185b;
        public boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f1186d;
    }

    public static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1188b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1189d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1190e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1191f;
        public int g;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f1194j;
        public boolean l;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f1187a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f1192h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f1193i = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<RecyclerView.z> f1195k = null;

        public void a(View view) {
            int iA;
            int size = this.f1195k.size();
            View view2 = null;
            int i3 = Integer.MAX_VALUE;
            for (int i5 = 0; i5 < size; i5++) {
                View view3 = this.f1195k.get(i5).f1310a;
                RecyclerView.m mVar = (RecyclerView.m) view3.getLayoutParams();
                if (view3 != view && !mVar.c() && (iA = (mVar.a() - this.f1189d) * this.f1190e) >= 0 && iA < i3) {
                    view2 = view3;
                    if (iA == 0) {
                        break;
                    } else {
                        i3 = iA;
                    }
                }
            }
            this.f1189d = view2 == null ? -1 : ((RecyclerView.m) view2.getLayoutParams()).a();
        }

        public boolean b(RecyclerView.w wVar) {
            int i3 = this.f1189d;
            return i3 >= 0 && i3 < wVar.b();
        }

        public View c(RecyclerView.r rVar) {
            List<RecyclerView.z> list = this.f1195k;
            if (list == null) {
                View view = rVar.j(this.f1189d, false, Long.MAX_VALUE).f1310a;
                this.f1189d += this.f1190e;
                return view;
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                View view2 = this.f1195k.get(i3).f1310a;
                RecyclerView.m mVar = (RecyclerView.m) view2.getLayoutParams();
                if (!mVar.c() && this.f1189d == mVar.a()) {
                    a(view2);
                    return view2;
                }
            }
            return null;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1196f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1197h;

        public static class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public d[] newArray(int i3) {
                return new d[i3];
            }
        }

        public d() {
        }

        public d(Parcel parcel) {
            this.f1196f = parcel.readInt();
            this.g = parcel.readInt();
            this.f1197h = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f1196f = dVar.f1196f;
            this.g = dVar.g;
            this.f1197h = dVar.f1197h;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean j() {
            return this.f1196f >= 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeInt(this.f1196f);
            parcel.writeInt(this.g);
            parcel.writeInt(this.f1197h ? 1 : 0);
        }
    }

    public LinearLayoutManager(int i3, boolean z4) {
        this.f1171p = 1;
        this.t = false;
        this.f1175u = false;
        this.v = false;
        this.f1176w = true;
        this.f1177x = -1;
        this.f1178y = Integer.MIN_VALUE;
        this.f1179z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        m1(i3);
        d(null);
        if (z4 == this.t) {
            return;
        }
        this.t = z4;
        u0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean E0() {
        boolean z4;
        if (this.f1259m != 1073741824 && this.l != 1073741824) {
            int iX = x();
            int i3 = 0;
            while (true) {
                if (i3 >= iX) {
                    z4 = false;
                    break;
                }
                ViewGroup.LayoutParams layoutParams = w(i3).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z4 = true;
                    break;
                }
                i3++;
            }
            if (z4) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void G0(RecyclerView recyclerView, RecyclerView.w wVar, int i3) {
        o oVar = new o(recyclerView.getContext());
        oVar.f1282a = i3;
        H0(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean I0() {
        return this.f1179z == null && this.f1174s == this.v;
    }

    public void J0(RecyclerView.w wVar, int[] iArr) {
        int i3;
        int iL = wVar.f1293a != -1 ? this.f1173r.l() : 0;
        if (this.f1172q.f1191f == -1) {
            i3 = 0;
        } else {
            i3 = iL;
            iL = 0;
        }
        iArr[0] = iL;
        iArr[1] = i3;
    }

    public void K0(RecyclerView.w wVar, c cVar, RecyclerView.l.c cVar2) {
        int i3 = cVar.f1189d;
        if (i3 < 0 || i3 >= wVar.b()) {
            return;
        }
        ((m.b) cVar2).a(i3, Math.max(0, cVar.g));
    }

    public final int L0(RecyclerView.w wVar) {
        if (x() == 0) {
            return 0;
        }
        P0();
        return y.a(wVar, this.f1173r, T0(!this.f1176w, true), S0(!this.f1176w, true), this, this.f1176w);
    }

    public final int M0(RecyclerView.w wVar) {
        if (x() == 0) {
            return 0;
        }
        P0();
        return y.b(wVar, this.f1173r, T0(!this.f1176w, true), S0(!this.f1176w, true), this, this.f1176w, this.f1175u);
    }

    public final int N0(RecyclerView.w wVar) {
        if (x() == 0) {
            return 0;
        }
        P0();
        return y.c(wVar, this.f1173r, T0(!this.f1176w, true), S0(!this.f1176w, true), this, this.f1176w);
    }

    public int O0(int i3) {
        return i3 != 1 ? i3 != 2 ? i3 != 17 ? i3 != 33 ? i3 != 66 ? (i3 == 130 && this.f1171p == 1) ? 1 : Integer.MIN_VALUE : this.f1171p == 0 ? 1 : Integer.MIN_VALUE : this.f1171p == 1 ? -1 : Integer.MIN_VALUE : this.f1171p == 0 ? -1 : Integer.MIN_VALUE : (this.f1171p != 1 && e1()) ? -1 : 1 : (this.f1171p != 1 && e1()) ? 1 : -1;
    }

    public void P0() {
        if (this.f1172q == null) {
            this.f1172q = new c();
        }
    }

    public int Q0(RecyclerView.r rVar, c cVar, RecyclerView.w wVar, boolean z4) {
        int i3 = cVar.c;
        int i5 = cVar.g;
        if (i5 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                cVar.g = i5 + i3;
            }
            h1(rVar, cVar);
        }
        int i6 = cVar.c + cVar.f1192h;
        b bVar = this.B;
        while (true) {
            if ((!cVar.l && i6 <= 0) || !cVar.b(wVar)) {
                break;
            }
            bVar.f1184a = 0;
            bVar.f1185b = false;
            bVar.c = false;
            bVar.f1186d = false;
            f1(rVar, wVar, cVar, bVar);
            if (!bVar.f1185b) {
                int i7 = cVar.f1188b;
                int i8 = bVar.f1184a;
                cVar.f1188b = (cVar.f1191f * i8) + i7;
                if (!bVar.c || cVar.f1195k != null || !wVar.g) {
                    cVar.c -= i8;
                    i6 -= i8;
                }
                int i9 = cVar.g;
                if (i9 != Integer.MIN_VALUE) {
                    int i10 = i9 + i8;
                    cVar.g = i10;
                    int i11 = cVar.c;
                    if (i11 < 0) {
                        cVar.g = i10 + i11;
                    }
                    h1(rVar, cVar);
                }
                if (z4 && bVar.f1186d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - cVar.c;
    }

    public final View R0(RecyclerView.r rVar, RecyclerView.w wVar) {
        return Z0(rVar, wVar, 0, x(), wVar.b());
    }

    public View S0(boolean z4, boolean z5) {
        int iX;
        int iX2;
        if (this.f1175u) {
            iX = 0;
            iX2 = x();
        } else {
            iX = x() - 1;
            iX2 = -1;
        }
        return Y0(iX, iX2, z4, z5);
    }

    public View T0(boolean z4, boolean z5) {
        int iX;
        int iX2;
        if (this.f1175u) {
            iX = x() - 1;
            iX2 = -1;
        } else {
            iX = 0;
            iX2 = x();
        }
        return Y0(iX, iX2, z4, z5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean U() {
        return true;
    }

    public int U0() {
        View viewY0 = Y0(0, x(), false, true);
        if (viewY0 == null) {
            return -1;
        }
        return Q(viewY0);
    }

    public final View V0(RecyclerView.r rVar, RecyclerView.w wVar) {
        return Z0(rVar, wVar, x() - 1, -1, wVar.b());
    }

    public int W0() {
        View viewY0 = Y0(x() - 1, -1, false, true);
        if (viewY0 == null) {
            return -1;
        }
        return Q(viewY0);
    }

    public View X0(int i3, int i5) {
        int i6;
        int i7;
        P0();
        if ((i5 > i3 ? (byte) 1 : i5 < i3 ? (byte) -1 : (byte) 0) == 0) {
            return w(i3);
        }
        if (this.f1173r.e(w(i3)) < this.f1173r.k()) {
            i6 = 16644;
            i7 = 16388;
        } else {
            i6 = 4161;
            i7 = 4097;
        }
        return (this.f1171p == 0 ? this.c : this.f1252d).a(i3, i5, i6, i7);
    }

    public View Y0(int i3, int i5, boolean z4, boolean z5) {
        P0();
        return (this.f1171p == 0 ? this.c : this.f1252d).a(i3, i5, z4 ? 24579 : 320, z5 ? 320 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void Z(RecyclerView recyclerView, RecyclerView.r rVar) {
    }

    public View Z0(RecyclerView.r rVar, RecyclerView.w wVar, int i3, int i5, int i6) {
        P0();
        int iK = this.f1173r.k();
        int iG = this.f1173r.g();
        int i7 = i5 > i3 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i3 != i5) {
            View viewW = w(i3);
            int iQ = Q(viewW);
            if (iQ >= 0 && iQ < i6) {
                if (((RecyclerView.m) viewW.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = viewW;
                    }
                } else {
                    if (this.f1173r.e(viewW) < iG && this.f1173r.b(viewW) >= iK) {
                        return viewW;
                    }
                    if (view == null) {
                        view = viewW;
                    }
                }
            }
            i3 += i7;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.v.b
    public PointF a(int i3) {
        if (x() == 0) {
            return null;
        }
        int i5 = (i3 < Q(w(0))) != this.f1175u ? -1 : 1;
        return this.f1171p == 0 ? new PointF(i5, 0.0f) : new PointF(0.0f, i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public View a0(View view, int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        int iO0;
        k1();
        if (x() == 0 || (iO0 = O0(i3)) == Integer.MIN_VALUE) {
            return null;
        }
        P0();
        o1(iO0, (int) (this.f1173r.l() * 0.33333334f), false, wVar);
        c cVar = this.f1172q;
        cVar.g = Integer.MIN_VALUE;
        cVar.f1187a = false;
        Q0(rVar, cVar, wVar, true);
        View viewX0 = iO0 == -1 ? this.f1175u ? X0(x() - 1, -1) : X0(0, x()) : this.f1175u ? X0(0, x()) : X0(x() - 1, -1);
        View viewD1 = iO0 == -1 ? d1() : c1();
        if (!viewD1.hasFocusable()) {
            return viewX0;
        }
        if (viewX0 == null) {
            return null;
        }
        return viewD1;
    }

    public final int a1(int i3, RecyclerView.r rVar, RecyclerView.w wVar, boolean z4) {
        int iG;
        int iG2 = this.f1173r.g() - i3;
        if (iG2 <= 0) {
            return 0;
        }
        int i5 = -l1(-iG2, rVar, wVar);
        int i6 = i3 + i5;
        if (!z4 || (iG = this.f1173r.g() - i6) <= 0) {
            return i5;
        }
        this.f1173r.p(iG);
        return iG + i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void b0(AccessibilityEvent accessibilityEvent) {
        super.b0(accessibilityEvent);
        if (x() > 0) {
            accessibilityEvent.setFromIndex(U0());
            accessibilityEvent.setToIndex(W0());
        }
    }

    public final int b1(int i3, RecyclerView.r rVar, RecyclerView.w wVar, boolean z4) {
        int iK;
        int iK2 = i3 - this.f1173r.k();
        if (iK2 <= 0) {
            return 0;
        }
        int i5 = -l1(iK2, rVar, wVar);
        int i6 = i3 + i5;
        if (!z4 || (iK = i6 - this.f1173r.k()) <= 0) {
            return i5;
        }
        this.f1173r.p(-iK);
        return i5 - iK;
    }

    public final View c1() {
        return w(this.f1175u ? 0 : x() - 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d(String str) {
        RecyclerView recyclerView;
        if (this.f1179z != null || (recyclerView = this.f1251b) == null) {
            return;
        }
        recyclerView.i(str);
    }

    public final View d1() {
        return w(this.f1175u ? x() - 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean e() {
        return this.f1171p == 0;
    }

    public boolean e1() {
        return J() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean f() {
        return this.f1171p == 1;
    }

    public void f1(RecyclerView.r rVar, RecyclerView.w wVar, c cVar, b bVar) {
        int i3;
        int i5;
        int i6;
        int iN;
        int iD;
        View viewC = cVar.c(rVar);
        if (viewC == null) {
            bVar.f1185b = true;
            return;
        }
        RecyclerView.m mVar = (RecyclerView.m) viewC.getLayoutParams();
        if (cVar.f1195k == null) {
            if (this.f1175u == (cVar.f1191f == -1)) {
                c(viewC, -1, false);
            } else {
                c(viewC, 0, false);
            }
        } else {
            if (this.f1175u == (cVar.f1191f == -1)) {
                c(viewC, -1, true);
            } else {
                c(viewC, 0, true);
            }
        }
        RecyclerView.m mVar2 = (RecyclerView.m) viewC.getLayoutParams();
        Rect rectL = this.f1251b.L(viewC);
        int i7 = rectL.left + rectL.right + 0;
        int i8 = rectL.top + rectL.bottom + 0;
        int iY = RecyclerView.l.y(this.f1260n, this.l, O() + N() + ((ViewGroup.MarginLayoutParams) mVar2).leftMargin + ((ViewGroup.MarginLayoutParams) mVar2).rightMargin + i7, ((ViewGroup.MarginLayoutParams) mVar2).width, e());
        int iY2 = RecyclerView.l.y(this.o, this.f1259m, M() + P() + ((ViewGroup.MarginLayoutParams) mVar2).topMargin + ((ViewGroup.MarginLayoutParams) mVar2).bottomMargin + i8, ((ViewGroup.MarginLayoutParams) mVar2).height, f());
        if (D0(viewC, iY, iY2, mVar2)) {
            viewC.measure(iY, iY2);
        }
        bVar.f1184a = this.f1173r.c(viewC);
        if (this.f1171p == 1) {
            if (e1()) {
                iD = this.f1260n - O();
                iN = iD - this.f1173r.d(viewC);
            } else {
                iN = N();
                iD = this.f1173r.d(viewC) + iN;
            }
            int i9 = cVar.f1191f;
            int i10 = cVar.f1188b;
            if (i9 == -1) {
                i6 = i10;
                i5 = iD;
                i3 = i10 - bVar.f1184a;
            } else {
                i3 = i10;
                i5 = iD;
                i6 = bVar.f1184a + i10;
            }
        } else {
            int iP = P();
            int iD2 = this.f1173r.d(viewC) + iP;
            int i11 = cVar.f1191f;
            int i12 = cVar.f1188b;
            if (i11 == -1) {
                i5 = i12;
                i3 = iP;
                i6 = iD2;
                iN = i12 - bVar.f1184a;
            } else {
                i3 = iP;
                i5 = bVar.f1184a + i12;
                i6 = iD2;
                iN = i12;
            }
        }
        W(viewC, iN, i3, i5, i6);
        if (mVar.c() || mVar.b()) {
            bVar.c = true;
        }
        bVar.f1186d = viewC.hasFocusable();
    }

    public void g1(RecyclerView.r rVar, RecyclerView.w wVar, a aVar, int i3) {
    }

    public final void h1(RecyclerView.r rVar, c cVar) {
        if (!cVar.f1187a || cVar.l) {
            return;
        }
        int i3 = cVar.g;
        int i5 = cVar.f1193i;
        if (cVar.f1191f == -1) {
            int iX = x();
            if (i3 < 0) {
                return;
            }
            int iF = (this.f1173r.f() - i3) + i5;
            if (this.f1175u) {
                for (int i6 = 0; i6 < iX; i6++) {
                    View viewW = w(i6);
                    if (this.f1173r.e(viewW) < iF || this.f1173r.o(viewW) < iF) {
                        i1(rVar, 0, i6);
                        return;
                    }
                }
                return;
            }
            int i7 = iX - 1;
            for (int i8 = i7; i8 >= 0; i8--) {
                View viewW2 = w(i8);
                if (this.f1173r.e(viewW2) < iF || this.f1173r.o(viewW2) < iF) {
                    i1(rVar, i7, i8);
                    return;
                }
            }
            return;
        }
        if (i3 < 0) {
            return;
        }
        int i9 = i3 - i5;
        int iX2 = x();
        if (!this.f1175u) {
            for (int i10 = 0; i10 < iX2; i10++) {
                View viewW3 = w(i10);
                if (this.f1173r.b(viewW3) > i9 || this.f1173r.n(viewW3) > i9) {
                    i1(rVar, 0, i10);
                    return;
                }
            }
            return;
        }
        int i11 = iX2 - 1;
        for (int i12 = i11; i12 >= 0; i12--) {
            View viewW4 = w(i12);
            if (this.f1173r.b(viewW4) > i9 || this.f1173r.n(viewW4) > i9) {
                i1(rVar, i11, i12);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i(int i3, int i5, RecyclerView.w wVar, RecyclerView.l.c cVar) {
        if (this.f1171p != 0) {
            i3 = i5;
        }
        if (x() == 0 || i3 == 0) {
            return;
        }
        P0();
        o1(i3 > 0 ? 1 : -1, Math.abs(i3), true, wVar);
        K0(wVar, this.f1172q, cVar);
    }

    public final void i1(RecyclerView.r rVar, int i3, int i5) {
        if (i3 == i5) {
            return;
        }
        if (i5 <= i3) {
            while (i3 > i5) {
                r0(i3, rVar);
                i3--;
            }
        } else {
            for (int i6 = i5 - 1; i6 >= i3; i6--) {
                r0(i6, rVar);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void j(int i3, RecyclerView.l.c cVar) {
        boolean z4;
        int i5;
        d dVar = this.f1179z;
        if (dVar == null || !dVar.j()) {
            k1();
            z4 = this.f1175u;
            i5 = this.f1177x;
            if (i5 == -1) {
                i5 = z4 ? i3 - 1 : 0;
            }
        } else {
            d dVar2 = this.f1179z;
            z4 = dVar2.f1197h;
            i5 = dVar2.f1196f;
        }
        int i6 = z4 ? -1 : 1;
        for (int i7 = 0; i7 < this.C && i5 >= 0 && i5 < i3; i7++) {
            ((m.b) cVar).a(i5, 0);
            i5 += i6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0175  */
    @Override // androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j0(RecyclerView.r rVar, RecyclerView.w wVar) {
        boolean z4;
        boolean z5;
        int i3;
        int iK;
        int i5;
        int iG;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iA1;
        int i12;
        View viewS;
        int iE;
        int iG2;
        if (!(this.f1179z == null && this.f1177x == -1) && wVar.b() == 0) {
            o0(rVar);
            return;
        }
        d dVar = this.f1179z;
        if (dVar != null && dVar.j()) {
            this.f1177x = this.f1179z.f1196f;
        }
        P0();
        this.f1172q.f1187a = false;
        k1();
        View viewH = H();
        a aVar = this.A;
        if (!aVar.f1183e || this.f1177x != -1 || this.f1179z != null) {
            aVar.d();
            a aVar2 = this.A;
            aVar2.f1182d = this.f1175u ^ this.v;
            if (wVar.g || (i3 = this.f1177x) == -1) {
                z4 = false;
                if (!z4) {
                    if (x() != 0) {
                        View viewH2 = H();
                        if (viewH2 != null) {
                            RecyclerView.m mVar = (RecyclerView.m) viewH2.getLayoutParams();
                            if (!mVar.c() && mVar.a() >= 0 && mVar.a() < wVar.b()) {
                                aVar2.c(viewH2, Q(viewH2));
                            } else {
                                if (this.f1174s == this.v) {
                                    View viewR0 = aVar2.f1182d ? this.f1175u ? R0(rVar, wVar) : V0(rVar, wVar) : this.f1175u ? V0(rVar, wVar) : R0(rVar, wVar);
                                    if (viewR0 != null) {
                                        aVar2.b(viewR0, Q(viewR0));
                                        if (!wVar.g && I0()) {
                                            if (this.f1173r.e(viewR0) >= this.f1173r.g() || this.f1173r.b(viewR0) < this.f1173r.k()) {
                                                aVar2.c = aVar2.f1182d ? this.f1173r.g() : this.f1173r.k();
                                            }
                                        }
                                    }
                                }
                                z5 = false;
                                if (!z5) {
                                    aVar2.a();
                                    aVar2.f1181b = this.v ? wVar.b() - 1 : 0;
                                }
                            }
                            z5 = true;
                            if (!z5) {
                            }
                        }
                    } else {
                        z5 = false;
                        if (!z5) {
                        }
                    }
                }
                this.A.f1183e = true;
            } else if (i3 < 0 || i3 >= wVar.b()) {
                this.f1177x = -1;
                this.f1178y = Integer.MIN_VALUE;
                z4 = false;
                if (!z4) {
                }
                this.A.f1183e = true;
            } else {
                aVar2.f1181b = this.f1177x;
                d dVar2 = this.f1179z;
                if (dVar2 != null && dVar2.j()) {
                    boolean z6 = this.f1179z.f1197h;
                    aVar2.f1182d = z6;
                    if (z6) {
                        iG = this.f1173r.g();
                        i6 = this.f1179z.g;
                        i7 = iG - i6;
                    } else {
                        iK = this.f1173r.k();
                        i5 = this.f1179z.g;
                        i7 = iK + i5;
                    }
                } else if (this.f1178y == Integer.MIN_VALUE) {
                    View viewS2 = s(this.f1177x);
                    if (viewS2 != null) {
                        if (this.f1173r.c(viewS2) <= this.f1173r.l()) {
                            if (this.f1173r.e(viewS2) - this.f1173r.k() < 0) {
                                aVar2.c = this.f1173r.k();
                                aVar2.f1182d = false;
                            } else if (this.f1173r.g() - this.f1173r.b(viewS2) < 0) {
                                aVar2.c = this.f1173r.g();
                                aVar2.f1182d = true;
                            } else {
                                aVar2.c = aVar2.f1182d ? this.f1173r.m() + this.f1173r.b(viewS2) : this.f1173r.e(viewS2);
                            }
                        }
                        z4 = true;
                        if (!z4) {
                        }
                        this.A.f1183e = true;
                    } else if (x() > 0) {
                        aVar2.f1182d = (this.f1177x < Q(w(0))) == this.f1175u;
                    }
                    aVar2.a();
                    z4 = true;
                    if (!z4) {
                    }
                    this.A.f1183e = true;
                } else {
                    boolean z7 = this.f1175u;
                    aVar2.f1182d = z7;
                    if (z7) {
                        iG = this.f1173r.g();
                        i6 = this.f1178y;
                        i7 = iG - i6;
                    } else {
                        iK = this.f1173r.k();
                        i5 = this.f1178y;
                        i7 = iK + i5;
                    }
                }
                aVar2.c = i7;
                z4 = true;
                if (!z4) {
                }
                this.A.f1183e = true;
            }
        } else if (viewH != null && (this.f1173r.e(viewH) >= this.f1173r.g() || this.f1173r.b(viewH) <= this.f1173r.k())) {
            this.A.c(viewH, Q(viewH));
        }
        c cVar = this.f1172q;
        cVar.f1191f = cVar.f1194j >= 0 ? 1 : -1;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        J0(wVar, iArr);
        int iK2 = this.f1173r.k() + Math.max(0, this.D[0]);
        int iH = this.f1173r.h() + Math.max(0, this.D[1]);
        if (wVar.g && (i12 = this.f1177x) != -1 && this.f1178y != Integer.MIN_VALUE && (viewS = s(i12)) != null) {
            if (this.f1175u) {
                iG2 = this.f1173r.g() - this.f1173r.b(viewS);
                iE = this.f1178y;
            } else {
                iE = this.f1173r.e(viewS) - this.f1173r.k();
                iG2 = this.f1178y;
            }
            int i13 = iG2 - iE;
            if (i13 > 0) {
                iK2 += i13;
            } else {
                iH -= i13;
            }
        }
        a aVar3 = this.A;
        g1(rVar, wVar, aVar3, (!aVar3.f1182d ? this.f1175u : !this.f1175u) ? 1 : -1);
        q(rVar);
        this.f1172q.l = j1();
        Objects.requireNonNull(this.f1172q);
        this.f1172q.f1193i = 0;
        a aVar4 = this.A;
        if (aVar4.f1182d) {
            q1(aVar4.f1181b, aVar4.c);
            c cVar2 = this.f1172q;
            cVar2.f1192h = iK2;
            Q0(rVar, cVar2, wVar, false);
            c cVar3 = this.f1172q;
            i9 = cVar3.f1188b;
            int i14 = cVar3.f1189d;
            int i15 = cVar3.c;
            if (i15 > 0) {
                iH += i15;
            }
            a aVar5 = this.A;
            p1(aVar5.f1181b, aVar5.c);
            c cVar4 = this.f1172q;
            cVar4.f1192h = iH;
            cVar4.f1189d += cVar4.f1190e;
            Q0(rVar, cVar4, wVar, false);
            c cVar5 = this.f1172q;
            i8 = cVar5.f1188b;
            int i16 = cVar5.c;
            if (i16 > 0) {
                q1(i14, i9);
                c cVar6 = this.f1172q;
                cVar6.f1192h = i16;
                Q0(rVar, cVar6, wVar, false);
                i9 = this.f1172q.f1188b;
            }
        } else {
            p1(aVar4.f1181b, aVar4.c);
            c cVar7 = this.f1172q;
            cVar7.f1192h = iH;
            Q0(rVar, cVar7, wVar, false);
            c cVar8 = this.f1172q;
            i8 = cVar8.f1188b;
            int i17 = cVar8.f1189d;
            int i18 = cVar8.c;
            if (i18 > 0) {
                iK2 += i18;
            }
            a aVar6 = this.A;
            q1(aVar6.f1181b, aVar6.c);
            c cVar9 = this.f1172q;
            cVar9.f1192h = iK2;
            cVar9.f1189d += cVar9.f1190e;
            Q0(rVar, cVar9, wVar, false);
            c cVar10 = this.f1172q;
            i9 = cVar10.f1188b;
            int i19 = cVar10.c;
            if (i19 > 0) {
                p1(i17, i8);
                c cVar11 = this.f1172q;
                cVar11.f1192h = i19;
                Q0(rVar, cVar11, wVar, false);
                i8 = this.f1172q.f1188b;
            }
        }
        if (x() > 0) {
            if (this.f1175u ^ this.v) {
                int iA12 = a1(i8, rVar, wVar, true);
                i10 = i9 + iA12;
                i11 = i8 + iA12;
                iA1 = b1(i10, rVar, wVar, false);
            } else {
                int iB1 = b1(i9, rVar, wVar, true);
                i10 = i9 + iB1;
                i11 = i8 + iB1;
                iA1 = a1(i11, rVar, wVar, false);
            }
            i9 = i10 + iA1;
            i8 = i11 + iA1;
        }
        if (wVar.f1301k && x() != 0 && !wVar.g && I0()) {
            List<RecyclerView.z> list = rVar.f1276d;
            int size = list.size();
            int iQ = Q(w(0));
            int i20 = 0;
            int i21 = 0;
            for (int i22 = 0; i22 < size; i22++) {
                RecyclerView.z zVar = list.get(i22);
                if (!zVar.l()) {
                    byte b5 = (zVar.e() < iQ) != this.f1175u ? (byte) -1 : (byte) 1;
                    int iC = this.f1173r.c(zVar.f1310a);
                    if (b5 == -1) {
                        i20 += iC;
                    } else {
                        i21 += iC;
                    }
                }
            }
            this.f1172q.f1195k = list;
            if (i20 > 0) {
                q1(Q(d1()), i9);
                c cVar12 = this.f1172q;
                cVar12.f1192h = i20;
                cVar12.c = 0;
                cVar12.a(null);
                Q0(rVar, this.f1172q, wVar, false);
            }
            if (i21 > 0) {
                p1(Q(c1()), i8);
                c cVar13 = this.f1172q;
                cVar13.f1192h = i21;
                cVar13.c = 0;
                cVar13.a(null);
                Q0(rVar, this.f1172q, wVar, false);
            }
            this.f1172q.f1195k = null;
        }
        if (wVar.g) {
            this.A.d();
        } else {
            s sVar = this.f1173r;
            sVar.f1474b = sVar.l();
        }
        this.f1174s = this.v;
    }

    public boolean j1() {
        return this.f1173r.i() == 0 && this.f1173r.f() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int k(RecyclerView.w wVar) {
        return L0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void k0(RecyclerView.w wVar) {
        this.f1179z = null;
        this.f1177x = -1;
        this.f1178y = Integer.MIN_VALUE;
        this.A.d();
    }

    public final void k1() {
        this.f1175u = (this.f1171p == 1 || !e1()) ? this.t : !this.t;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return M0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void l0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            this.f1179z = (d) parcelable;
            u0();
        }
    }

    public int l1(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (x() == 0 || i3 == 0) {
            return 0;
        }
        P0();
        this.f1172q.f1187a = true;
        int i5 = i3 > 0 ? 1 : -1;
        int iAbs = Math.abs(i3);
        o1(i5, iAbs, true, wVar);
        c cVar = this.f1172q;
        int iQ0 = Q0(rVar, cVar, wVar, false) + cVar.g;
        if (iQ0 < 0) {
            return 0;
        }
        if (iAbs > iQ0) {
            i3 = i5 * iQ0;
        }
        this.f1173r.p(-i3);
        this.f1172q.f1194j = i3;
        return i3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int m(RecyclerView.w wVar) {
        return N0(wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public Parcelable m0() {
        d dVar = this.f1179z;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (x() > 0) {
            P0();
            boolean z4 = this.f1174s ^ this.f1175u;
            dVar2.f1197h = z4;
            if (z4) {
                View viewC1 = c1();
                dVar2.g = this.f1173r.g() - this.f1173r.b(viewC1);
                dVar2.f1196f = Q(viewC1);
            } else {
                View viewD1 = d1();
                dVar2.f1196f = Q(viewD1);
                dVar2.g = this.f1173r.e(viewD1) - this.f1173r.k();
            }
        } else {
            dVar2.f1196f = -1;
        }
        return dVar2;
    }

    public void m1(int i3) {
        if (i3 != 0 && i3 != 1) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("invalid orientation:", i3));
        }
        d(null);
        if (i3 != this.f1171p || this.f1173r == null) {
            s sVarA = s.a(this, i3);
            this.f1173r = sVarA;
            this.A.f1180a = sVarA;
            this.f1171p = i3;
            u0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int n(RecyclerView.w wVar) {
        return L0(wVar);
    }

    public void n1(boolean z4) {
        d(null);
        if (this.v == z4) {
            return;
        }
        this.v = z4;
        u0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return M0(wVar);
    }

    public final void o1(int i3, int i5, boolean z4, RecyclerView.w wVar) {
        int iK;
        this.f1172q.l = j1();
        this.f1172q.f1191f = i3;
        int[] iArr = this.D;
        iArr[0] = 0;
        iArr[1] = 0;
        J0(wVar, iArr);
        int iMax = Math.max(0, this.D[0]);
        int iMax2 = Math.max(0, this.D[1]);
        boolean z5 = i3 == 1;
        c cVar = this.f1172q;
        int i6 = z5 ? iMax2 : iMax;
        cVar.f1192h = i6;
        if (!z5) {
            iMax = iMax2;
        }
        cVar.f1193i = iMax;
        if (z5) {
            cVar.f1192h = this.f1173r.h() + i6;
            View viewC1 = c1();
            c cVar2 = this.f1172q;
            cVar2.f1190e = this.f1175u ? -1 : 1;
            int iQ = Q(viewC1);
            c cVar3 = this.f1172q;
            cVar2.f1189d = iQ + cVar3.f1190e;
            cVar3.f1188b = this.f1173r.b(viewC1);
            iK = this.f1173r.b(viewC1) - this.f1173r.g();
        } else {
            View viewD1 = d1();
            c cVar4 = this.f1172q;
            cVar4.f1192h = this.f1173r.k() + cVar4.f1192h;
            c cVar5 = this.f1172q;
            cVar5.f1190e = this.f1175u ? 1 : -1;
            int iQ2 = Q(viewD1);
            c cVar6 = this.f1172q;
            cVar5.f1189d = iQ2 + cVar6.f1190e;
            cVar6.f1188b = this.f1173r.e(viewD1);
            iK = (-this.f1173r.e(viewD1)) + this.f1173r.k();
        }
        c cVar7 = this.f1172q;
        cVar7.c = i5;
        if (z4) {
            cVar7.c = i5 - iK;
        }
        cVar7.g = iK;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int p(RecyclerView.w wVar) {
        return N0(wVar);
    }

    public final void p1(int i3, int i5) {
        this.f1172q.c = this.f1173r.g() - i5;
        c cVar = this.f1172q;
        cVar.f1190e = this.f1175u ? -1 : 1;
        cVar.f1189d = i3;
        cVar.f1191f = 1;
        cVar.f1188b = i5;
        cVar.g = Integer.MIN_VALUE;
    }

    public final void q1(int i3, int i5) {
        this.f1172q.c = i5 - this.f1173r.k();
        c cVar = this.f1172q;
        cVar.f1189d = i3;
        cVar.f1190e = this.f1175u ? 1 : -1;
        cVar.f1191f = -1;
        cVar.f1188b = i5;
        cVar.g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public View s(int i3) {
        int iX = x();
        if (iX == 0) {
            return null;
        }
        int iQ = i3 - Q(w(0));
        if (iQ >= 0 && iQ < iX) {
            View viewW = w(iQ);
            if (Q(viewW) == i3) {
                return viewW;
            }
        }
        return super.s(i3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m t() {
        return new RecyclerView.m(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int v0(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1171p == 1) {
            return 0;
        }
        return l1(i3, rVar, wVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void w0(int i3) {
        this.f1177x = i3;
        this.f1178y = Integer.MIN_VALUE;
        d dVar = this.f1179z;
        if (dVar != null) {
            dVar.f1196f = -1;
        }
        u0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int x0(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1171p == 0) {
            return 0;
        }
        return l1(i3, rVar, wVar);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i3, int i5) {
        this.f1171p = 1;
        this.t = false;
        this.f1175u = false;
        this.v = false;
        this.f1176w = true;
        this.f1177x = -1;
        this.f1178y = Integer.MIN_VALUE;
        this.f1179z = null;
        this.A = new a();
        this.B = new b();
        this.C = 2;
        this.D = new int[2];
        RecyclerView.l.d dVarR = RecyclerView.l.R(context, attributeSet, i3, i5);
        m1(dVarR.f1263a);
        boolean z4 = dVarR.c;
        d(null);
        if (z4 != this.t) {
            this.t = z4;
            u0();
        }
        n1(dVarR.f1265d);
    }
}
