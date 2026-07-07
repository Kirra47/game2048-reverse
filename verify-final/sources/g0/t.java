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
    public static final t f2960b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2961a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static Field f2962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static Field f2963b;
        public static Field c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static boolean f2964d;

        static {
            try {
                Field declaredField = View.class.getDeclaredField("mAttachInfo");
                f2962a = declaredField;
                declaredField.setAccessible(true);
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                Field declaredField2 = cls.getDeclaredField("mStableInsets");
                f2963b = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mContentInsets");
                c = declaredField3;
                declaredField3.setAccessible(true);
                f2964d = true;
            } catch (ReflectiveOperationException e5) {
                StringBuilder sbL = androidx.activity.result.a.l("Failed to get visible insets from AttachInfo ");
                sbL.append(e5.getMessage());
                Log.w("WindowInsetsCompat", sbL.toString(), e5);
            }
        }
    }

    public static class b extends e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Field f2965d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static boolean f2966e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static Constructor<WindowInsets> f2967f;
        public static boolean g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public WindowInsets f2968b;
        public z.b c;

        public b() {
            this.f2968b = e();
        }

        public b(t tVar) {
            this.f2968b = tVar.h();
        }

        private static WindowInsets e() {
            if (!f2966e) {
                try {
                    f2965d = WindowInsets.class.getDeclaredField("CONSUMED");
                } catch (ReflectiveOperationException e5) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e5);
                }
                f2966e = true;
            }
            Field field = f2965d;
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
                    f2967f = WindowInsets.class.getConstructor(Rect.class);
                } catch (ReflectiveOperationException e7) {
                    Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e7);
                }
                g = true;
            }
            Constructor<WindowInsets> constructor = f2967f;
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
            t tVarI = t.i(this.f2968b);
            tVarI.f2961a.l(null);
            tVarI.f2961a.n(this.c);
            return tVarI;
        }

        @Override // g0.t.e
        public void c(z.b bVar) {
            this.c = bVar;
        }

        @Override // g0.t.e
        public void d(z.b bVar) {
            WindowInsets windowInsets = this.f2968b;
            if (windowInsets != null) {
                this.f2968b = windowInsets.replaceSystemWindowInsets(bVar.f4574a, bVar.f4575b, bVar.c, bVar.f4576d);
            }
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final WindowInsets.Builder f2969b;

        public c() {
            this.f2969b = new WindowInsets.Builder();
        }

        public c(t tVar) {
            WindowInsets windowInsetsH = tVar.h();
            this.f2969b = windowInsetsH != null ? new WindowInsets.Builder(windowInsetsH) : new WindowInsets.Builder();
        }

        @Override // g0.t.e
        public t b() {
            a();
            t tVarI = t.i(this.f2969b.build());
            tVarI.f2961a.l(null);
            return tVarI;
        }

        @Override // g0.t.e
        public void c(z.b bVar) {
            this.f2969b.setStableInsets(bVar.b());
        }

        @Override // g0.t.e
        public void d(z.b bVar) {
            this.f2969b.setSystemWindowInsets(bVar.b());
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
        public final t f2970a;

        public e() {
            this(new t((t) null));
        }

        public e(t tVar) {
            this.f2970a = tVar;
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
        public static boolean g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static Method f2971h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static Class<?> f2972i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static Class<?> f2973j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static Field f2974k;
        public static Field l;
        public final WindowInsets c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public z.b f2975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t f2976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public z.b f2977f;

        public f(t tVar, WindowInsets windowInsets) {
            super(tVar);
            this.f2975d = null;
            this.c = windowInsets;
        }

        private z.b o(View view) {
            if (Build.VERSION.SDK_INT >= 30) {
                throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            }
            if (!g) {
                p();
            }
            Method method = f2971h;
            if (method != null && f2973j != null && f2974k != null) {
                try {
                    Object objInvoke = method.invoke(view, new Object[0]);
                    if (objInvoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f2974k.get(l.get(objInvoke));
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
                f2971h = View.class.getDeclaredMethod("getViewRootImpl", new Class[0]);
                f2972i = Class.forName("android.view.ViewRootImpl");
                Class<?> cls = Class.forName("android.view.View$AttachInfo");
                f2973j = cls;
                f2974k = cls.getDeclaredField("mVisibleInsets");
                l = f2972i.getDeclaredField("mAttachInfo");
                f2974k.setAccessible(true);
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
                bVarO = z.b.f4573e;
            }
            q(bVarO);
        }

        @Override // g0.t.k
        public boolean equals(Object obj) {
            if (super.equals(obj)) {
                return Objects.equals(this.f2977f, ((f) obj).f2977f);
            }
            return false;
        }

        @Override // g0.t.k
        public final z.b h() {
            if (this.f2975d == null) {
                this.f2975d = z.b.a(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
            }
            return this.f2975d;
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
            this.f2976e = tVar;
        }

        public void q(z.b bVar) {
            this.f2977f = bVar;
        }
    }

    public static class g extends f {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public z.b f2978m;

        public g(t tVar, WindowInsets windowInsets) {
            super(tVar, windowInsets);
            this.f2978m = null;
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
            if (this.f2978m == null) {
                this.f2978m = z.b.a(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
            }
            return this.f2978m;
        }

        @Override // g0.t.k
        public boolean j() {
            return this.c.isConsumed();
        }

        @Override // g0.t.k
        public void n(z.b bVar) {
            this.f2978m = bVar;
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
            return Objects.equals(this.c, hVar.c) && Objects.equals(this.f2977f, hVar.f2977f);
        }

        @Override // g0.t.k
        public int hashCode() {
            return this.c.hashCode();
        }
    }

    public static class i extends h {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public z.b f2979n;

        public i(t tVar, WindowInsets windowInsets) {
            super(tVar, windowInsets);
            this.f2979n = null;
        }

        @Override // g0.t.k
        public z.b f() {
            if (this.f2979n == null) {
                Insets mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
                this.f2979n = z.b.a(mandatorySystemGestureInsets.left, mandatorySystemGestureInsets.top, mandatorySystemGestureInsets.right, mandatorySystemGestureInsets.bottom);
            }
            return this.f2979n;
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
        public static final t f2980b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final t f2981a;

        static {
            int i3 = Build.VERSION.SDK_INT;
            f2980b = (i3 >= 30 ? new d() : i3 >= 29 ? new c() : new b()).b().f2961a.a().f2961a.b().f2961a.c();
        }

        public k(t tVar) {
            this.f2981a = tVar;
        }

        public t a() {
            return this.f2981a;
        }

        public t b() {
            return this.f2981a;
        }

        public t c() {
            return this.f2981a;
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
            return z.b.f4573e;
        }

        public z.b h() {
            return z.b.f4573e;
        }

        public int hashCode() {
            return Objects.hash(Boolean.valueOf(k()), Boolean.valueOf(j()), h(), g(), e());
        }

        public t i(int i3, int i5, int i6, int i7) {
            return f2980b;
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
        f2960b = Build.VERSION.SDK_INT >= 30 ? j.o : k.f2980b;
    }

    public t(WindowInsets windowInsets) {
        int i3 = Build.VERSION.SDK_INT;
        this.f2961a = i3 >= 30 ? new j(this, windowInsets) : i3 >= 29 ? new i(this, windowInsets) : i3 >= 28 ? new h(this, windowInsets) : new g(this, windowInsets);
    }

    public t(t tVar) {
        this.f2961a = new k(this);
    }

    public static z.b e(z.b bVar, int i3, int i5, int i6, int i7) {
        int iMax = Math.max(0, bVar.f4574a - i3);
        int iMax2 = Math.max(0, bVar.f4575b - i5);
        int iMax3 = Math.max(0, bVar.c - i6);
        int iMax4 = Math.max(0, bVar.f4576d - i7);
        return (iMax == i3 && iMax2 == i5 && iMax3 == i6 && iMax4 == i7) ? bVar : z.b.a(iMax, iMax2, iMax3, iMax4);
    }

    public static t i(WindowInsets windowInsets) {
        return j(windowInsets, null);
    }

    public static t j(WindowInsets windowInsets, View view) {
        Objects.requireNonNull(windowInsets);
        t tVar = new t(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            tVar.f2961a.m(Build.VERSION.SDK_INT >= 23 ? o.c.a(view) : o.b.c(view));
            tVar.f2961a.d(view.getRootView());
        }
        return tVar;
    }

    @Deprecated
    public int a() {
        return this.f2961a.h().f4576d;
    }

    @Deprecated
    public int b() {
        return this.f2961a.h().f4574a;
    }

    @Deprecated
    public int c() {
        return this.f2961a.h().c;
    }

    @Deprecated
    public int d() {
        return this.f2961a.h().f4575b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return Objects.equals(this.f2961a, ((t) obj).f2961a);
        }
        return false;
    }

    public boolean f() {
        return this.f2961a.j();
    }

    @Deprecated
    public t g(int i3, int i5, int i6, int i7) {
        int i8 = Build.VERSION.SDK_INT;
        e dVar = i8 >= 30 ? new d(this) : i8 >= 29 ? new c(this) : new b(this);
        dVar.d(z.b.a(i3, i5, i6, i7));
        return dVar.b();
    }

    public WindowInsets h() {
        k kVar = this.f2961a;
        if (kVar instanceof f) {
            return ((f) kVar).c;
        }
        return null;
    }

    public int hashCode() {
        k kVar = this.f2961a;
        if (kVar == null) {
            return 0;
        }
        return kVar.hashCode();
    }
}
