package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import h0.b;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean E;
    public int F;
    public int[] G;
    public View[] H;
    public final SparseIntArray I;
    public final SparseIntArray J;
    public c K;
    public final Rect L;

    public static final class a extends c {
    }

    public static class b extends RecyclerView.m {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1167e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1168f;

        public b(int i3, int i5) {
            super(i3, i5);
            this.f1167e = -1;
            this.f1168f = 0;
        }

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1167e = -1;
            this.f1168f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1167e = -1;
            this.f1168f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f1167e = -1;
            this.f1168f = 0;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseIntArray f1169a = new SparseIntArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final SparseIntArray f1170b = new SparseIntArray();

        public int a(int i3, int i5) {
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i3; i8++) {
                i6++;
                if (i6 == i5) {
                    i7++;
                    i6 = 0;
                } else if (i6 > i5) {
                    i7++;
                    i6 = 1;
                }
            }
            return i6 + 1 > i5 ? i7 + 1 : i7;
        }
    }

    public GridLayoutManager(Context context, int i3, int i5, boolean z4) {
        super(i5, z4);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        z1(i3);
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i3, int i5) {
        super(context, attributeSet, i3, i5);
        this.E = false;
        this.F = -1;
        this.I = new SparseIntArray();
        this.J = new SparseIntArray();
        this.K = new a();
        this.L = new Rect();
        z1(RecyclerView.l.R(context, attributeSet, i3, i5).f1264b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void A0(Rect rect, int i3, int i5) {
        int iH;
        int iH2;
        if (this.G == null) {
            super.A0(rect, i3, i5);
        }
        int iO = O() + N();
        int iM = M() + P();
        if (this.f1171p == 1) {
            iH2 = RecyclerView.l.h(i5, rect.height() + iM, K());
            int[] iArr = this.G;
            iH = RecyclerView.l.h(i3, iArr[iArr.length - 1] + iO, L());
        } else {
            iH = RecyclerView.l.h(i3, rect.width() + iO, L());
            int[] iArr2 = this.G;
            iH2 = RecyclerView.l.h(i5, iArr2[iArr2.length - 1] + iM, K());
        }
        this.f1251b.setMeasuredDimension(iH, iH2);
    }

    public final void A1() {
        int iM;
        int iP;
        if (this.f1171p == 1) {
            iM = this.f1260n - O();
            iP = N();
        } else {
            iM = this.o - M();
            iP = P();
        }
        r1(iM - iP);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public boolean I0() {
        return this.f1179z == null && !this.E;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void K0(RecyclerView.w wVar, LinearLayoutManager.c cVar, RecyclerView.l.c cVar2) {
        int i3 = this.F;
        for (int i5 = 0; i5 < this.F && cVar.b(wVar) && i3 > 0; i5++) {
            ((m.b) cVar2).a(cVar.f1189d, Math.max(0, cVar.g));
            Objects.requireNonNull(this.K);
            i3--;
            cVar.f1189d += cVar.f1190e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int S(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1171p == 0) {
            return this.F;
        }
        if (wVar.b() < 1) {
            return 0;
        }
        return u1(rVar, wVar, wVar.b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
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
            if (iQ >= 0 && iQ < i6 && v1(rVar, wVar, iQ) == 0) {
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

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cc, code lost:
    
        if (r13 == (r2 > r15)) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010a  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View a0(View view, int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        int iX;
        int iX2;
        int i5;
        View view2;
        View view3;
        int i6;
        int i7;
        boolean z4;
        RecyclerView.r rVar2 = rVar;
        RecyclerView.w wVar2 = wVar;
        View viewR = r(view);
        View view4 = null;
        if (viewR == null) {
            return null;
        }
        b bVar = (b) viewR.getLayoutParams();
        int i8 = bVar.f1167e;
        int i9 = bVar.f1168f + i8;
        if (super.a0(view, i3, rVar, wVar) == null) {
            return null;
        }
        if ((O0(i3) == 1) != this.f1175u) {
            iX2 = x() - 1;
            iX = -1;
            i5 = -1;
        } else {
            iX = x();
            iX2 = 0;
            i5 = 1;
        }
        boolean z5 = this.f1171p == 1 && e1();
        int iU1 = u1(rVar2, wVar2, iX2);
        int i10 = iX2;
        int i11 = i5;
        int i12 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i13 = -1;
        View view5 = null;
        while (i10 != iX) {
            int i14 = iX;
            int iU12 = u1(rVar2, wVar2, i10);
            View viewW = w(i10);
            if (viewW == viewR) {
                break;
            }
            if (!viewW.hasFocusable() || iU12 == iU1) {
                b bVar2 = (b) viewW.getLayoutParams();
                int i15 = bVar2.f1167e;
                view2 = viewR;
                int i16 = bVar2.f1168f + i15;
                if (viewW.hasFocusable() && i15 == i8 && i16 == i9) {
                    return viewW;
                }
                if (!(viewW.hasFocusable() && view4 == null) && (viewW.hasFocusable() || view5 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i16, i9) - Math.max(i15, i8);
                    if (!viewW.hasFocusable()) {
                        if (view4 == null) {
                            i6 = iMin;
                            i7 = iU1;
                            if (!(this.c.b(viewW, 24579) && this.f1252d.b(viewW, 24579))) {
                                if (iMin3 <= iMin2) {
                                    if (iMin3 == iMin2) {
                                        if (z5 == (i15 > i12)) {
                                        }
                                        if (z4) {
                                            if (viewW.hasFocusable()) {
                                                int i17 = bVar2.f1167e;
                                                iMin = Math.min(i16, i9) - Math.max(i15, i8);
                                                i13 = i17;
                                                view5 = view3;
                                                view4 = viewW;
                                            } else {
                                                int i18 = bVar2.f1167e;
                                                iMin2 = Math.min(i16, i9) - Math.max(i15, i8);
                                                i12 = i18;
                                                iMin = i6;
                                                view5 = viewW;
                                            }
                                        }
                                    }
                                }
                                z4 = true;
                                if (z4) {
                                }
                            }
                            i10 += i11;
                            rVar2 = rVar;
                            wVar2 = wVar;
                            iX = i14;
                            viewR = view2;
                            iU1 = i7;
                        }
                        z4 = false;
                        if (z4) {
                        }
                        i10 += i11;
                        rVar2 = rVar;
                        wVar2 = wVar;
                        iX = i14;
                        viewR = view2;
                        iU1 = i7;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                    i6 = iMin;
                    i7 = iU1;
                    z4 = false;
                    if (z4) {
                    }
                    i10 += i11;
                    rVar2 = rVar;
                    wVar2 = wVar;
                    iX = i14;
                    viewR = view2;
                    iU1 = i7;
                } else {
                    view3 = view5;
                }
                i6 = iMin;
                i7 = iU1;
                z4 = true;
                if (z4) {
                }
                i10 += i11;
                rVar2 = rVar;
                wVar2 = wVar;
                iX = i14;
                viewR = view2;
                iU1 = i7;
            } else {
                if (view4 != null) {
                    break;
                }
                view2 = viewR;
                view3 = view5;
                i6 = iMin;
                i7 = iU1;
            }
            iMin = i6;
            view5 = view3;
            i10 += i11;
            rVar2 = rVar;
            wVar2 = wVar;
            iX = i14;
            viewR = view2;
            iU1 = i7;
        }
        return view4 != null ? view4 : view5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void d0(RecyclerView.r rVar, RecyclerView.w wVar, View view, h0.b bVar) {
        int i3;
        int i5;
        int i6;
        boolean z4;
        boolean z5;
        int i7;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            c0(view, bVar);
            return;
        }
        b bVar2 = (b) layoutParams;
        int iU1 = u1(rVar, wVar, bVar2.a());
        if (this.f1171p == 0) {
            i7 = bVar2.f1167e;
            i3 = bVar2.f1168f;
            i6 = 1;
            z4 = false;
            z5 = false;
            i5 = iU1;
        } else {
            i3 = 1;
            i5 = bVar2.f1167e;
            i6 = bVar2.f1168f;
            z4 = false;
            z5 = false;
            i7 = iU1;
        }
        bVar.j(b.c.a(i7, i3, i5, i6, z4, z5));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void e0(RecyclerView recyclerView, int i3, int i5) {
        this.K.f1169a.clear();
        this.K.f1170b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void f0(RecyclerView recyclerView) {
        this.K.f1169a.clear();
        this.K.f1170b.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x025b  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f1(RecyclerView.r rVar, RecyclerView.w wVar, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        int i3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iD;
        int iP;
        int iN;
        int iD2;
        int i10;
        int i11;
        int iD3;
        int i12;
        int i13;
        int iY;
        int iY2;
        View viewC;
        int iJ = this.f1173r.j();
        boolean z4 = iJ != 1073741824;
        int i14 = x() > 0 ? this.G[this.F] : 0;
        if (z4) {
            A1();
        }
        boolean z5 = cVar.f1190e == 1;
        int iV1 = this.F;
        if (!z5) {
            iV1 = v1(rVar, wVar, cVar.f1189d) + w1(rVar, wVar, cVar.f1189d);
        }
        int i15 = 0;
        while (i15 < this.F && cVar.b(wVar) && iV1 > 0) {
            int i16 = cVar.f1189d;
            int iW1 = w1(rVar, wVar, i16);
            if (iW1 > this.F) {
                throw new IllegalArgumentException("Item at position " + i16 + " requires " + iW1 + " spans but GridLayoutManager has only " + this.F + " spans.");
            }
            iV1 -= iW1;
            if (iV1 < 0 || (viewC = cVar.c(rVar)) == null) {
                break;
            }
            this.H[i15] = viewC;
            i15++;
        }
        if (i15 == 0) {
            bVar.f1185b = true;
            return;
        }
        if (z5) {
            i5 = i15;
            i3 = 0;
            i6 = 0;
            i7 = 1;
        } else {
            i3 = i15 - 1;
            i5 = -1;
            i6 = 0;
            i7 = -1;
        }
        while (i3 != i5) {
            View view = this.H[i3];
            b bVar2 = (b) view.getLayoutParams();
            int iW12 = w1(rVar, wVar, Q(view));
            bVar2.f1168f = iW12;
            bVar2.f1167e = i6;
            i6 += iW12;
            i3 += i7;
        }
        float f5 = 0.0f;
        int i17 = 0;
        for (int i18 = 0; i18 < i15; i18++) {
            View view2 = this.H[i18];
            if (cVar.f1195k == null) {
                if (z5) {
                    b(view2);
                } else {
                    c(view2, 0, false);
                }
            } else if (z5) {
                c(view2, -1, true);
            } else {
                c(view2, 0, true);
            }
            Rect rect = this.L;
            RecyclerView recyclerView = this.f1251b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.L(view2));
            }
            x1(view2, iJ, false);
            int iC = this.f1173r.c(view2);
            if (iC > i17) {
                i17 = iC;
            }
            float fD = (this.f1173r.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f1168f;
            if (fD > f5) {
                f5 = fD;
            }
        }
        if (z4) {
            r1(Math.max(Math.round(f5 * this.F), i14));
            i17 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                View view3 = this.H[i19];
                x1(view3, 1073741824, true);
                int iC2 = this.f1173r.c(view3);
                if (iC2 > i17) {
                    i17 = iC2;
                }
            }
        }
        for (int i20 = 0; i20 < i15; i20++) {
            View view4 = this.H[i20];
            if (this.f1173r.c(view4) != i17) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect2 = bVar3.f1267b;
                int i21 = rect2.top + rect2.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i22 = rect2.left + rect2.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int iT1 = t1(bVar3.f1167e, bVar3.f1168f);
                if (this.f1171p == 1) {
                    iY2 = RecyclerView.l.y(iT1, 1073741824, i22, ((ViewGroup.MarginLayoutParams) bVar3).width, false);
                    iY = View.MeasureSpec.makeMeasureSpec(i17 - i21, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i17 - i22, 1073741824);
                    iY = RecyclerView.l.y(iT1, 1073741824, i21, ((ViewGroup.MarginLayoutParams) bVar3).height, false);
                    iY2 = iMakeMeasureSpec;
                }
                y1(view4, iY2, iY, true);
            }
        }
        bVar.f1184a = i17;
        if (this.f1171p == 1) {
            if (cVar.f1191f == -1) {
                iD2 = cVar.f1188b;
                i13 = iD2 - i17;
            } else {
                i13 = cVar.f1188b;
                iD2 = i17 + i13;
            }
            iP = i13;
            iN = 0;
            iD = 0;
        } else {
            if (cVar.f1191f == -1) {
                i9 = cVar.f1188b;
                i8 = i9 - i17;
            } else {
                i8 = cVar.f1188b;
                i9 = i17 + i8;
            }
            iD = i8;
            iP = 0;
            iN = i9;
            iD2 = 0;
        }
        int i23 = 0;
        while (i23 < i15) {
            View view5 = this.H[i23];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f1171p != 1) {
                iP = this.G[bVar4.f1167e] + P();
                iD2 = this.f1173r.d(view5) + iP;
            } else if (e1()) {
                iN = N() + this.G[this.F - bVar4.f1167e];
                iD = iN - this.f1173r.d(view5);
            } else {
                int iN2 = N() + this.G[bVar4.f1167e];
                i12 = iD2;
                i10 = iN2;
                i11 = iP;
                iD3 = this.f1173r.d(view5) + iN2;
                W(view5, i10, i11, iD3, i12);
                if (!bVar4.c() || bVar4.b()) {
                    bVar.c = true;
                }
                bVar.f1186d |= view5.hasFocusable();
                i23++;
                iD2 = i12;
                iN = iD3;
                iP = i11;
                iD = i10;
            }
            i12 = iD2;
            iD3 = iN;
            i11 = iP;
            i10 = iD;
            W(view5, i10, i11, iD3, i12);
            if (!bVar4.c()) {
                bVar.c = true;
            }
            bVar.f1186d |= view5.hasFocusable();
            i23++;
            iD2 = i12;
            iN = iD3;
            iP = i11;
            iD = i10;
        }
        Arrays.fill(this.H, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public boolean g(RecyclerView.m mVar) {
        return mVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void g0(RecyclerView recyclerView, int i3, int i5, int i6) {
        this.K.f1169a.clear();
        this.K.f1170b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void g1(RecyclerView.r rVar, RecyclerView.w wVar, LinearLayoutManager.a aVar, int i3) {
        A1();
        if (wVar.b() > 0 && !wVar.g) {
            boolean z4 = i3 == 1;
            int iV1 = v1(rVar, wVar, aVar.f1181b);
            if (z4) {
                while (iV1 > 0) {
                    int i5 = aVar.f1181b;
                    if (i5 <= 0) {
                        break;
                    }
                    int i6 = i5 - 1;
                    aVar.f1181b = i6;
                    iV1 = v1(rVar, wVar, i6);
                }
            } else {
                int iB = wVar.b() - 1;
                int i7 = aVar.f1181b;
                while (i7 < iB) {
                    int i8 = i7 + 1;
                    int iV12 = v1(rVar, wVar, i8);
                    if (iV12 <= iV1) {
                        break;
                    }
                    i7 = i8;
                    iV1 = iV12;
                }
                aVar.f1181b = i7;
            }
        }
        s1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void h0(RecyclerView recyclerView, int i3, int i5) {
        this.K.f1169a.clear();
        this.K.f1170b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public void i0(RecyclerView recyclerView, int i3, int i5, Object obj) {
        this.K.f1169a.clear();
        this.K.f1170b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public void j0(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (wVar.g) {
            int iX = x();
            for (int i3 = 0; i3 < iX; i3++) {
                b bVar = (b) w(i3).getLayoutParams();
                int iA = bVar.a();
                this.I.put(iA, bVar.f1168f);
                this.J.put(iA, bVar.f1167e);
            }
        }
        super.j0(rVar, wVar);
        this.I.clear();
        this.J.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public void k0(RecyclerView.w wVar) {
        this.f1179z = null;
        this.f1177x = -1;
        this.f1178y = Integer.MIN_VALUE;
        this.A.d();
        this.E = false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public int l(RecyclerView.w wVar) {
        return M0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public int m(RecyclerView.w wVar) {
        return N0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void n1(boolean z4) {
        if (z4) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        d(null);
        if (this.v) {
            this.v = false;
            u0();
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public int o(RecyclerView.w wVar) {
        return M0(wVar);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public int p(RecyclerView.w wVar) {
        return N0(wVar);
    }

    public final void r1(int i3) {
        int i5;
        int[] iArr = this.G;
        int i6 = this.F;
        if (iArr == null || iArr.length != i6 + 1 || iArr[iArr.length - 1] != i3) {
            iArr = new int[i6 + 1];
        }
        int i7 = 0;
        iArr[0] = 0;
        int i8 = i3 / i6;
        int i9 = i3 % i6;
        int i10 = 0;
        for (int i11 = 1; i11 <= i6; i11++) {
            i7 += i9;
            if (i7 <= 0 || i6 - i7 >= i9) {
                i5 = i8;
            } else {
                i5 = i8 + 1;
                i7 -= i6;
            }
            i10 += i5;
            iArr[i11] = i10;
        }
        this.G = iArr;
    }

    public final void s1() {
        View[] viewArr = this.H;
        if (viewArr == null || viewArr.length != this.F) {
            this.H = new View[this.F];
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m t() {
        return this.f1171p == 0 ? new b(-2, -1) : new b(-1, -2);
    }

    public int t1(int i3, int i5) {
        if (this.f1171p != 1 || !e1()) {
            int[] iArr = this.G;
            return iArr[i5 + i3] - iArr[i3];
        }
        int[] iArr2 = this.G;
        int i6 = this.F;
        return iArr2[i6 - i3] - iArr2[(i6 - i3) - i5];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m u(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    public final int u1(RecyclerView.r rVar, RecyclerView.w wVar, int i3) {
        if (!wVar.g) {
            return this.K.a(i3, this.F);
        }
        int iC = rVar.c(i3);
        if (iC != -1) {
            return this.K.a(iC, this.F);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i3);
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public RecyclerView.m v(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new b((ViewGroup.MarginLayoutParams) layoutParams) : new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public int v0(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        A1();
        s1();
        if (this.f1171p == 1) {
            return 0;
        }
        return l1(i3, rVar, wVar);
    }

    public final int v1(RecyclerView.r rVar, RecyclerView.w wVar, int i3) {
        if (!wVar.g) {
            c cVar = this.K;
            int i5 = this.F;
            Objects.requireNonNull(cVar);
            return i3 % i5;
        }
        int i6 = this.J.get(i3, -1);
        if (i6 != -1) {
            return i6;
        }
        int iC = rVar.c(i3);
        if (iC != -1) {
            c cVar2 = this.K;
            int i7 = this.F;
            Objects.requireNonNull(cVar2);
            return iC % i7;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 0;
    }

    public final int w1(RecyclerView.r rVar, RecyclerView.w wVar, int i3) {
        if (!wVar.g) {
            Objects.requireNonNull(this.K);
            return 1;
        }
        int i5 = this.I.get(i3, -1);
        if (i5 != -1) {
            return i5;
        }
        if (rVar.c(i3) != -1) {
            Objects.requireNonNull(this.K);
            return 1;
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i3);
        return 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.l
    public int x0(int i3, RecyclerView.r rVar, RecyclerView.w wVar) {
        A1();
        s1();
        if (this.f1171p == 0) {
            return 0;
        }
        return l1(i3, rVar, wVar);
    }

    public final void x1(View view, int i3, boolean z4) {
        int iY;
        int iY2;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f1267b;
        int i5 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i6 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int iT1 = t1(bVar.f1167e, bVar.f1168f);
        if (this.f1171p == 1) {
            iY2 = RecyclerView.l.y(iT1, i3, i6, ((ViewGroup.MarginLayoutParams) bVar).width, false);
            iY = RecyclerView.l.y(this.f1173r.l(), this.f1259m, i5, ((ViewGroup.MarginLayoutParams) bVar).height, true);
        } else {
            int iY3 = RecyclerView.l.y(iT1, i3, i5, ((ViewGroup.MarginLayoutParams) bVar).height, false);
            int iY4 = RecyclerView.l.y(this.f1173r.l(), this.l, i6, ((ViewGroup.MarginLayoutParams) bVar).width, true);
            iY = iY3;
            iY2 = iY4;
        }
        y1(view, iY2, iY, z4);
    }

    public final void y1(View view, int i3, int i5, boolean z4) {
        RecyclerView.m mVar = (RecyclerView.m) view.getLayoutParams();
        if (z4 ? F0(view, i3, i5, mVar) : D0(view, i3, i5, mVar)) {
            view.measure(i3, i5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public int z(RecyclerView.r rVar, RecyclerView.w wVar) {
        if (this.f1171p == 1) {
            return this.F;
        }
        if (wVar.b() < 1) {
            return 0;
        }
        return u1(rVar, wVar, wVar.b() - 1) + 1;
    }

    public void z1(int i3) {
        if (i3 == this.F) {
            return;
        }
        this.E = true;
        if (i3 < 1) {
            throw new IllegalArgumentException(androidx.activity.result.a.f("Span count should be at least 1. Provided ", i3));
        }
        this.F = i3;
        this.K.f1169a.clear();
        u0();
    }
}
