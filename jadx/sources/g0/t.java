package g0;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import g0.o;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f2946b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2947a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static Field f2948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Field f2949b;
        public static Field c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static boolean f2950d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f2948a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f2949b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                f2950d = true;
            } catch (ReflectiveOperationException e5) {
                StringBuilder sbL = androidx.activity.result.a.l("Failed to get visible insets from AttachInfo ");
                sbL.append(e5.getMessage());
                Log.w("WindowInsetsCompat", sbL.toString(), e5);
            }
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Field f2951d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static boolean f2952e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static Constructor<WindowInsets> f2953f = null;
        public static boolean g = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WindowInsets f2954b;
        public z.b c;

        public b() {
            this.f2954b = e();
        }

        public b(t tVar) {
            this.f2954b = tVar.h();
        }

        private static WindowInsets e() {
            if (!f2952e) {
                try {
                    f2951d = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
                }
                f2952e = true;
            }
            Field field = f2951d;
            if (field != null) {
                try {
                    WindowInsets windowInsets = (WindowInsets) field.get(null);
                    if (windowInsets != null) {
                        return new WindowInsets(windowInsets);
                    }
                } catch (ReflectiveOperationException e6) {
                    Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e6);
                }
            }
            if (!g) {
                try {
                    f2953f = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
                }
                g = true;
            }
            Constructor<WindowInsets> constructor = f2953f;
            if (constructor != null) {
                try {
                    return constructor.newInstance(new Rect());
                } catch (ReflectiveOperationException e8) {
                    Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e8);
                }
            }
            return null;
        }

        @Override // g0.t.e
        public t b() {
            a();
            t tVarI = t.i(this.f2954b);
            tVarI.f2947a.l(null);
            tVarI.f2947a.n(this.c);
            return tVarI;
        }

        @Override // g0.t.e
        public void c(z.b bVar) {
            this.c = bVar;
        }

        @Override // g0.t.e
        public void d(z.b bVar) {
            WindowInsets windowInsets = this.f2954b;
            if (windowInsets != null) {
                this.f2954b = windowInsets.replaceSystemWindowInsets(bVar.f4560a, bVar.f4561b, bVar.c, bVar.f4562d);
            }
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f2955b;

        public c() {
            this.f2955b = new WindowInsets.Builder();
        }

        public c(t tVar) {
            WindowInsets windowInsetsH = tVar.h();
            this.f2955b = windowInsetsH != null ? new WindowInsets.Builder(windowInsetsH) : new WindowInsets.Builder();
        }

        @Override // g0.t.e
        public t b() {
            a();
            t tVarI = t.i(this.f2955b.build());
            tVarI.f2947a.l(null);
            return tVarI;
        }

        @Override // g0.t.e
        public void c(z.b bVar) {
            this.f2955b.setStableInsets(bVar.b());
        }

        @Override // g0.t.e
        public void d(z.b bVar) {
            this.f2955b.setSystemWindowInsets(bVar.b());
        }
    }

    public static class d extends c {
        public d() {
        }

        public d(t tVar) {
            super(tVar);
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f2956a;

        public e() {
            this(new t((t) null));
        }

        public e(t tVar) {
            this.f2956a = tVar;
        }

        public final void a() {
        }

        public t b() {
            throw null;
        }

        public void c(z.b bVar) {
            throw null;
        }

        public void d(z.b bVar) {
            throw null;
        }
    }

    public static class f extends k {
        public static boolean g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static Method f2957h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Class<?> f2958i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Class<?> f2959j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Field f2960k;
        public static Field l;
        public final WindowInsets c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public z.b f2961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t f2962e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public z.b f2963f;

        public f(t tVar, WindowInsets windowInsets) {
            super(tVar);
            this.f2961d = null;
            this.c = windowInsets;
        }

        private z.b o(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!g) {
                p();
            }
            Method method = f2957h;
            if (method != null && f2959j != null && f2960k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f2960k.get(l.get(objInvoke));
                    if (rect != null) {
                        return z.b.a(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e5) {
                    StringBuilder sbL = androidx.activity.result.a.l("Failed to get visible insets. (Reflection error). ");
                    sbL.append(e5.getMessage());
                    Log.e("WindowInsetsCompat", sbL.toString(), e5);
                }
            }
            return null;
        }

        @SuppressLint({"PrivateApi"})
        private static void p() {
            try {
                f2957h = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f2958i = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f2959j = cls;
                f2960k = cls.getDeclaredField("mVisibleInsets");
                l = f2958i.getDeclaredField("mAttachInfo");
                f2960k.setAccessible(true);
                l.setAccessible(true);
            } catch (ReflectiveOperationException e5) {
                StringBuilder sbL = androidx.activity.result.a.l("Failed to get visible insets. (Reflection error). ");
                sbL.append(e5.getMessage());
                Log.e("WindowInsetsCompat", sbL.toString(), e5);
            }
            g = true;
        }

        @Override // g0.t.k
        public void d(View view) {
            z.b bVarO = o(view);
            if (bVarO == null) {
                bVarO = z.b.f4559e;
            }
            q(bVarO);
        }

        @Override // g0.t.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f2963f, ((f) obj).f2963f);
            }
            return false;
        }

        @Override // g0.t.k
        public final z.b h() {
            if (this.f2961d == null) {
                this.f2961d = z.b.a(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.f2961d;
        }

        @Override // g0.t.k
        public t i(int i3, int i5, int i6, int i7) {
            t tVarI = t.i(this.c);
            int i8 = Build.VERSION.SDK_INT;
            e dVar = i8 >= 30 ? new d(tVarI) : i8 >= 29 ? new c(tVarI) : new b(tVarI);
            dVar.d(t.e(h(), i3, i5, i6, i7));
            dVar.c(t.e(g(), i3, i5, i6, i7));
            return dVar.b();
        }

        @Override // g0.t.k
        public boolean k() {
            return this.c.isRound();
        }

        @Override // g0.t.k
        public void l(z.b[] bVarArr) {
        }

        @Override // g0.t.k
        public void m(t tVar) {
            this.f2962e = tVar;
        }

        public void q(z.b bVar) {
            this.f2963f = bVar;
        }
    }

    public static class g extends f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public z.b f2964m;

        public g(t tVar, WindowInsets windowInsets) {
            super(tVar, windowInsets);
            this.f2964m = null;
        }

        @Override // g0.t.k
        public t b() {
            return t.i(this.c.consumeStableInsets());
        }

        @Override // g0.t.k
        public t c() {
            return t.i(this.c.consumeSystemWindowInsets());
        }

        @Override // g0.t.k
        public final z.b g() {
            if (this.f2964m == null) {
                this.f2964m = z.b.a(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.f2964m;
        }

        @Override // g0.t.k
        public boolean j() {
            return this.c.isConsumed();
        }

        @Override // g0.t.k
        public void n(z.b bVar) {
            this.f2964m = bVar;
        }
    }

    public static class h extends g {
        public h(t tVar, WindowInsets windowInsets) {
            super(tVar, windowInsets);
        }

        @Override // g0.t.k
        public t a() {
            return t.i(this.c.consumeDisplayCutout());
        }

        @Override // g0.t.k
        public g0.d e() {
            DisplayCutout displayCutout = this.c.getDisplayCutout();
            if (displayCutout == null) {
                return null;
            }
            return new g0.d(displayCutout);
        }

        @Override // g0.t.f, g0.t.k
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return Objects.equals(this.c, hVar.c) && Objects.equals(this.f2963f, hVar.f2963f);
        }

        @Override // g0.t.k
        public int hashCode() {
            return this.c.hashCode();
        }
    }

    public static class i extends h {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public z.b f2965n;

        public i(t tVar, WindowInsets windowInsets) {
            super(tVar, windowInsets);
            this.f2965n = null;
        }

        @Override // g0.t.k
        public z.b f() {
            if (this.f2965n == null) {
                Insets mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
                this.f2965n = z.b.a(mandatorySystemGestureInsets.left, mandatorySystemGestureInsets.top, mandatorySystemGestureInsets.right, mandatorySystemGestureInsets.bottom);
            }
            return this.f2965n;
        }

        @Override // g0.t.f, g0.t.k
        public t i(int i3, int i5, int i6, int i7) {
            return t.i(this.c.inset(i3, i5, i6, i7));
        }

        @Override // g0.t.g, g0.t.k
        public void n(z.b bVar) {
        }
    }

    public static class j extends i {
        public static final t o = t.i(WindowInsets.CONSUMED);

        public j(t tVar, WindowInsets windowInsets) {
            super(tVar, windowInsets);
        }

        @Override // g0.t.f, g0.t.k
        public final void d(View view) {
        }
    }

    public static class k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final t f2966b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f2967a;

        static {
            int i3 = Build.VERSION.SDK_INT;
            f2966b = (i3 >= 30 ? new d() : i3 >= 29 ? new c() : new b()).b().f2947a.a().f2947a.b().f2947a.c();
        }

        public k(t tVar) {
            this.f2967a = tVar;
        }

        public t a() {
            return this.f2967a;
        }

        public t b() {
            return this.f2967a;
        }

        public t c() {
            return this.f2967a;
        }

        public void d(View view) {
        }

        public g0.d e() {
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return k() == kVar.k() && j() == kVar.j() && Objects.equals(h(), kVar.h()) && Objects.equals(g(), kVar.g()) && Objects.equals(e(), kVar.e());
        }

        public z.b f() {
            return h();
        }

        public z.b g() {
            return z.b.f4559e;
        }

        public z.b h() {
            return z.b.f4559e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(k()), Boolean.valueOf(j()), h(), g(), e());
        }

        public t i(int i3, int i5, int i6, int i7) {
            return f2966b;
        }

        public boolean j() {
            return false;
        }

        public boolean k() {
            return false;
        }

        public void l(z.b[] bVarArr) {
        }

        public void m(t tVar) {
        }

        public void n(z.b bVar) {
        }
    }

    static {
        f2946b = Build.VERSION.SDK_INT >= 30 ? j.o : k.f2966b;
    }

    public t(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        this.f2947a = i3 >= 30 ? new j(this, windowInsets) : i3 >= 29 ? new i(this, windowInsets) : i3 >= 28 ? new h(this, windowInsets) : new g(this, windowInsets);
    }

    public t(t tVar) {
        this.f2947a = new k(this);
    }

    public static z.b e(z.b bVar, int i3, int i5, int i6, int i7) {
        int iMax = Math.max(0, bVar.f4560a - i3);
        int iMax2 = Math.max(0, bVar.f4561b - i5);
        int iMax3 = Math.max(0, bVar.c - i6);
        int iMax4 = Math.max(0, bVar.f4562d - i7);
        return (iMax == i3 && iMax2 == i5 && iMax3 == i6 && iMax4 == i7) ? bVar : z.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static t i(WindowInsets windowInsets) {
        return j(windowInsets, null);
    }

    public static t j(WindowInsets windowInsets, View view) {
        Objects.requireNonNull(windowInsets);
        t tVar = new t(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            tVar.f2947a.m(Build.VERSION.SDK_INT >= 23 ? o.c.a(view) : o.b.c(view));
            tVar.f2947a.d(view.getRootView());
        }
        return tVar;
    }

    @Deprecated
    public int a() {
        return this.f2947a.h().f4562d;
    }

    @Deprecated
    public int b() {
        return this.f2947a.h().f4560a;
    }

    @Deprecated
    public int c() {
        return this.f2947a.h().c;
    }

    @Deprecated
    public int d() {
        return this.f2947a.h().f4561b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return Objects.equals(this.f2947a, ((t) obj).f2947a);
        }
        return false;
    }

    public boolean f() {
        return this.f2947a.j();
    }

    @Deprecated
    public t g(int i3, int i5, int i6, int i7) {
        int i8 = Build.VERSION.SDK_INT;
        e dVar = i8 >= 30 ? new d(this) : i8 >= 29 ? new c(this) : new b(this);
        dVar.d(z.b.a(i3, i5, i6, i7));
        return dVar.b();
    }

    public WindowInsets h() {
        k kVar = this.f2947a;
        if (kVar instanceof f) {
            return ((f) kVar).c;
        }
        return null;
    }

    public int hashCode() {
        k kVar = this.f2947a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }
}
