package t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends t0.g {
    public static final String[] C = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final Property<i, PointF> D;
    public static final Property<i, PointF> E;
    public static final Property<View, PointF> F;
    public static final Property<View, PointF> G;
    public static final Property<View, PointF> H;

    public static class a extends Property<Drawable, PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Rect f3880a;

        public a(Class cls, String str) {
            super(cls, str);
            this.f3880a = new Rect();
        }

        @Override // android.util.Property
        public PointF get(Drawable drawable) {
            drawable.copyBounds(this.f3880a);
            Rect rect = this.f3880a;
            return new PointF(rect.left, rect.top);
        }

        @Override // android.util.Property
        public void set(Drawable drawable, PointF pointF) {
            Drawable drawable2 = drawable;
            PointF pointF2 = pointF;
            drawable2.copyBounds(this.f3880a);
            this.f3880a.offsetTo(Math.round(pointF2.x), Math.round(pointF2.y));
            drawable2.setBounds(this.f3880a);
        }
    }

    /* JADX INFO: renamed from: t0.b$b, reason: collision with other inner class name */
    public static class C0081b extends Property<i, PointF> {
        public C0081b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.f3883a = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f3884b = iRound;
            int i3 = iVar2.f3887f + 1;
            iVar2.f3887f = i3;
            if (i3 == iVar2.g) {
                p.b(iVar2.f3886e, iVar2.f3883a, iRound, iVar2.c, iVar2.f3885d);
                iVar2.f3887f = 0;
                iVar2.g = 0;
            }
        }
    }

    public static class c extends Property<i, PointF> {
        public c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        public void set(i iVar, PointF pointF) {
            i iVar2 = iVar;
            PointF pointF2 = pointF;
            Objects.requireNonNull(iVar2);
            iVar2.c = Math.round(pointF2.x);
            int iRound = Math.round(pointF2.y);
            iVar2.f3885d = iRound;
            int i3 = iVar2.g + 1;
            iVar2.g = i3;
            if (iVar2.f3887f == i3) {
                p.b(iVar2.f3886e, iVar2.f3883a, iVar2.f3884b, iVar2.c, iRound);
                iVar2.f3887f = 0;
                iVar2.g = 0;
            }
        }
    }

    public static class d extends Property<View, PointF> {
        public d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            p.b(view2, view2.getLeft(), view2.getTop(), Math.round(pointF2.x), Math.round(pointF2.y));
        }
    }

    public static class e extends Property<View, PointF> {
        public e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            p.b(view2, Math.round(pointF2.x), Math.round(pointF2.y), view2.getRight(), view2.getBottom());
        }
    }

    public static class f extends Property<View, PointF> {
        public f(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public /* bridge */ /* synthetic */ PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        public void set(View view, PointF pointF) {
            View view2 = view;
            PointF pointF2 = pointF;
            int iRound = Math.round(pointF2.x);
            int iRound2 = Math.round(pointF2.y);
            p.b(view2, iRound, iRound2, view2.getWidth() + iRound, view2.getHeight() + iRound2);
        }
    }

    public class g extends AnimatorListenerAdapter {
        private i mViewBounds;

        public g(b bVar, i iVar) {
            this.mViewBounds = iVar;
        }
    }

    public class h extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3881a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f3882b;

        public h(b bVar, ViewGroup viewGroup) {
            this.f3882b = viewGroup;
        }

        @Override // t0.j, t0.g.d
        public void a(t0.g gVar) {
            o.a(this.f3882b, false);
        }

        @Override // t0.g.d
        public void b(t0.g gVar) {
            if (!this.f3881a) {
                o.a(this.f3882b, false);
            }
            gVar.v(this);
        }

        @Override // t0.j, t0.g.d
        public void c(t0.g gVar) {
            o.a(this.f3882b, true);
        }

        @Override // t0.j, t0.g.d
        public void d(t0.g gVar) {
            o.a(this.f3882b, false);
            this.f3881a = true;
        }
    }

    public static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3884b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f3886e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3887f;
        public int g;

        public i(View view) {
            this.f3886e = view;
        }
    }

    static {
        new a(PointF.class, "boundsOrigin");
        D = new C0081b(PointF.class, "topLeft");
        E = new c(PointF.class, "bottomRight");
        F = new d(PointF.class, "bottomRight");
        G = new e(PointF.class, "topLeft");
        H = new f(PointF.class, "position");
    }

    public final void H(n nVar) {
        View view = nVar.f3931b;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        nVar.f3930a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        nVar.f3930a.put("android:changeBounds:parent", nVar.f3931b.getParent());
    }

    @Override // t0.g
    public void d(n nVar) {
        H(nVar);
    }

    @Override // t0.g
    public void g(n nVar) {
        H(nVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    @Override // t0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator k(ViewGroup viewGroup, n nVar, n nVar2) {
        int i3;
        b bVar;
        Path pathL;
        Property<View, PointF> property;
        Animator animatorA;
        if (nVar == null || nVar2 == null) {
            return null;
        }
        Map<String, Object> map = nVar.f3930a;
        Map<String, Object> map2 = nVar2.f3930a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = nVar2.f3931b;
        Rect rect = (Rect) nVar.f3930a.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) nVar2.f3930a.get("android:changeBounds:bounds");
        int i5 = rect.left;
        int i6 = rect2.left;
        int i7 = rect.top;
        int i8 = rect2.top;
        int i9 = rect.right;
        int i10 = rect2.right;
        int i11 = rect.bottom;
        int i12 = rect2.bottom;
        int i13 = i9 - i5;
        int i14 = i11 - i7;
        int i15 = i10 - i6;
        int i16 = i12 - i8;
        Rect rect3 = (Rect) nVar.f3930a.get("android:changeBounds:clip");
        Rect rect4 = (Rect) nVar2.f3930a.get("android:changeBounds:clip");
        if ((i13 == 0 || i14 == 0) && (i15 == 0 || i16 == 0)) {
            i3 = 0;
        } else {
            i3 = (i5 == i6 && i7 == i8) ? 0 : 1;
            if (i9 != i10 || i11 != i12) {
                i3++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i3++;
        }
        int i17 = i3;
        if (i17 <= 0) {
            return null;
        }
        p.b(view, i5, i7, i9, i11);
        if (i17 != 2) {
            bVar = this;
            if (i5 == i6 && i7 == i8) {
                pathL = bVar.f3913y.l(i9, i11, i10, i12);
                property = F;
            } else {
                pathL = bVar.f3913y.l(i5, i7, i6, i8);
                property = G;
            }
        } else {
            if (i13 != i15 || i14 != i16) {
                bVar = this;
                i iVar = new i(view);
                ObjectAnimator objectAnimatorA = t0.e.a(iVar, D, bVar.f3913y.l(i5, i7, i6, i8));
                ObjectAnimator objectAnimatorA2 = t0.e.a(iVar, E, bVar.f3913y.l(i9, i11, i10, i12));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA, objectAnimatorA2);
                animatorSet.addListener(new g(bVar, iVar));
                animatorA = animatorSet;
                if (view.getParent() instanceof ViewGroup) {
                    ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                    o.a(viewGroup4, true);
                    bVar.a(new h(bVar, viewGroup4));
                }
                return animatorA;
            }
            bVar = this;
            pathL = bVar.f3913y.l(i5, i7, i6, i8);
            property = H;
        }
        animatorA = t0.e.a(view, property, pathL);
        if (view.getParent() instanceof ViewGroup) {
        }
        return animatorA;
    }

    @Override // t0.g
    public String[] p() {
        return C;
    }
}
