package d;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.c;
import androidx.appcompat.view.menu.c.a;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.d0;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.f0;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.g1;
import androidx.appcompat.widget.p0;
import androidx.appcompat.widget.x;
import androidx.appcompat.widget.z0;
import androidx.lifecycle.d;
import d.q;
import d.u;
import d.v;
import d.v.d;
import g0.e;
import g0.o;
import h.a;
import h.e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class k extends d.j implements e.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final n.g<String, Integer> f2291d0 = new n.g<>();

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int[] f2292e0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final boolean f2293f0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final boolean f2294g0 = true;
    public View A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public i[] J;
    public i K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;
    public int R;
    public boolean S;
    public boolean T;
    public f U;
    public f V;
    public boolean W;
    public int X;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public Rect f2295a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Rect f2296b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public q f2297c0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f2298h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f2299i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Window f2300j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f2301k;
    public final d.i l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public d.a f2302m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public MenuInflater f2303n;
    public CharSequence o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e0 f2304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public b f2305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public j f2306r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h.a f2307s;
    public ActionBarContextView t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public PopupWindow f2308u;
    public Runnable v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f2310x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ViewGroup f2311y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public TextView f2312z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public g0.q f2309w = null;
    public final Runnable Y = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k kVar = k.this;
            if ((kVar.X & 1) != 0) {
                kVar.H(0);
            }
            k kVar2 = k.this;
            if ((kVar2.X & 4096) != 0) {
                kVar2.H(108);
            }
            k kVar3 = k.this;
            kVar3.W = false;
            kVar3.X = 0;
        }
    }

    public final class b implements i.a {
        public b() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z4) {
            k.this.D(eVar);
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackO = k.this.O();
            if (callbackO == null) {
                return true;
            }
            callbackO.onMenuOpened(108, eVar);
            return true;
        }
    }

    public class c implements a.InterfaceC0049a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a.InterfaceC0049a f2315a;

        public class a extends s.d {
            public a() {
            }

            @Override // g0.r
            public void h(View view) {
                k.this.t.setVisibility(8);
                k kVar = k.this;
                PopupWindow popupWindow = kVar.f2308u;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (kVar.t.getParent() instanceof View) {
                    View view2 = (View) k.this.t.getParent();
                    WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                    view2.requestApplyInsets();
                }
                k.this.t.h();
                k.this.f2309w.d(null);
                k kVar2 = k.this;
                kVar2.f2309w = null;
                ViewGroup viewGroup = kVar2.f2311y;
                WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2931a;
                viewGroup.requestApplyInsets();
            }
        }

        public c(a.InterfaceC0049a interfaceC0049a) {
            this.f2315a = interfaceC0049a;
        }

        @Override // h.a.InterfaceC0049a
        public boolean a(h.a aVar, MenuItem menuItem) {
            return this.f2315a.a(aVar, menuItem);
        }

        @Override // h.a.InterfaceC0049a
        public boolean b(h.a aVar, Menu menu) {
            return this.f2315a.b(aVar, menu);
        }

        @Override // h.a.InterfaceC0049a
        public boolean c(h.a aVar, Menu menu) {
            ViewGroup viewGroup = k.this.f2311y;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            viewGroup.requestApplyInsets();
            return this.f2315a.c(aVar, menu);
        }

        @Override // h.a.InterfaceC0049a
        public void d(h.a aVar) {
            this.f2315a.d(aVar);
            k kVar = k.this;
            if (kVar.f2308u != null) {
                kVar.f2300j.getDecorView().removeCallbacks(k.this.v);
            }
            k kVar2 = k.this;
            if (kVar2.t != null) {
                kVar2.I();
                k kVar3 = k.this;
                g0.q qVarB = g0.o.b(kVar3.t);
                qVarB.a(0.0f);
                kVar3.f2309w = qVarB;
                g0.q qVar = k.this.f2309w;
                a aVar2 = new a();
                View view = qVar.f2942a.get();
                if (view != null) {
                    qVar.e(view, aVar2);
                }
            }
            k kVar4 = k.this;
            d.i iVar = kVar4.l;
            if (iVar != null) {
                iVar.i(kVar4.f2307s);
            }
            k kVar5 = k.this;
            kVar5.f2307s = null;
            ViewGroup viewGroup = kVar5.f2311y;
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            viewGroup.requestApplyInsets();
        }
    }

    public class e extends f {
        public final PowerManager c;

        public e(Context context) {
            super();
            this.c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // d.k.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // d.k.f
        public int c() {
            return this.c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // d.k.f
        public void d() {
            k.this.z();
        }
    }

    public abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public BroadcastReceiver f2319a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                f.this.d();
            }
        }

        public f() {
        }

        public void a() {
            BroadcastReceiver broadcastReceiver = this.f2319a;
            if (broadcastReceiver != null) {
                try {
                    k.this.f2299i.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f2319a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f2319a == null) {
                this.f2319a = new a();
            }
            k.this.f2299i.registerReceiver(this.f2319a, intentFilterB);
        }
    }

    public class g extends f {
        public final u c;

        public g(u uVar) {
            super();
            this.c = uVar;
        }

        @Override // d.k.f
        public IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // d.k.f
        public int c() {
            boolean z4;
            long j3;
            u uVar = this.c;
            u.a aVar = uVar.c;
            if (aVar.f2365b > System.currentTimeMillis()) {
                z4 = aVar.f2364a;
            } else {
                Location locationA = s.d.B(uVar.f2362a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? uVar.a("network") : null;
                Location locationA2 = s.d.B(uVar.f2362a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? uVar.a("gps") : null;
                if (locationA2 == null || locationA == null ? locationA2 != null : locationA2.getTime() > locationA.getTime()) {
                    locationA = locationA2;
                }
                if (locationA != null) {
                    u.a aVar2 = uVar.c;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (t.f2358d == null) {
                        t.f2358d = new t();
                    }
                    t tVar = t.f2358d;
                    tVar.a(jCurrentTimeMillis - 86400000, locationA.getLatitude(), locationA.getLongitude());
                    tVar.a(jCurrentTimeMillis, locationA.getLatitude(), locationA.getLongitude());
                    boolean z5 = tVar.c == 1;
                    long j5 = tVar.f2360b;
                    long j6 = tVar.f2359a;
                    tVar.a(jCurrentTimeMillis + 86400000, locationA.getLatitude(), locationA.getLongitude());
                    long j7 = tVar.f2360b;
                    if (j5 == -1 || j6 == -1) {
                        j3 = 43200000 + jCurrentTimeMillis;
                    } else {
                        j3 = (jCurrentTimeMillis > j6 ? j7 + 0 : jCurrentTimeMillis > j5 ? j6 + 0 : j5 + 0) + 60000;
                    }
                    aVar2.f2364a = z5;
                    aVar2.f2365b = j3;
                    z4 = aVar.f2364a;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i3 = Calendar.getInstance().get(11);
                    z4 = i3 < 6 || i3 >= 22;
                }
            }
            return z4 ? 2 : 1;
        }

        @Override // d.k.f
        public void d() {
            k.this.z();
        }
    }

    public class h extends ContentFrameLayout {
        public h(Context context) {
            super(context, null);
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return k.this.G(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x4 = (int) motionEvent.getX();
                int y4 = (int) motionEvent.getY();
                if (x4 < -5 || y4 < -5 || x4 > getWidth() + 5 || y4 > getHeight() + 5) {
                    k kVar = k.this;
                    kVar.E(kVar.N(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public void setBackgroundResource(int i3) {
            setBackgroundDrawable(e.a.b(getContext(), i3));
        }
    }

    public static final class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2325b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f2326d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f2327e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f2328f;
        public View g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.e f2329h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.c f2330i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public Context f2331j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f2332k;
        public boolean l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f2333m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f2334n = false;
        public boolean o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f2335p;

        public i(int i3) {
            this.f2324a = i3;
        }

        public void a(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f2329h;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.t(this.f2330i);
            }
            this.f2329h = eVar;
            if (eVar == null || (cVar = this.f2330i) == null) {
                return;
            }
            eVar.b(cVar, eVar.f208a);
        }
    }

    public final class j implements i.a {
        public j() {
        }

        @Override // androidx.appcompat.view.menu.i.a
        public void b(androidx.appcompat.view.menu.e eVar, boolean z4) {
            androidx.appcompat.view.menu.e eVarK = eVar.k();
            boolean z5 = eVarK != eVar;
            k kVar = k.this;
            if (z5) {
                eVar = eVarK;
            }
            i iVarL = kVar.L(eVar);
            if (iVarL != null) {
                if (!z5) {
                    k.this.E(iVarL, z4);
                } else {
                    k.this.C(iVarL.f2324a, iVarL, eVarK);
                    k.this.E(iVarL, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.i.a
        public boolean c(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackO;
            if (eVar != eVar.k()) {
                return true;
            }
            k kVar = k.this;
            if (!kVar.D || (callbackO = kVar.O()) == null || k.this.P) {
                return true;
            }
            callbackO.onMenuOpened(108, eVar);
            return true;
        }
    }

    public k(Context context, Window window, d.i iVar, Object obj) {
        n.g<String, Integer> gVar;
        Integer orDefault;
        d.h hVar;
        this.Q = -100;
        this.f2299i = context;
        this.l = iVar;
        this.f2298h = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof d.h)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    hVar = (d.h) context;
                    break;
                }
            }
            hVar = null;
            if (hVar != null) {
                this.Q = hVar.p().f();
            }
        }
        if (this.Q == -100 && (orDefault = (gVar = f2291d0).getOrDefault(this.f2298h.getClass().getName(), null)) != null) {
            this.Q = orDefault.intValue();
            gVar.remove(this.f2298h.getClass().getName());
        }
        if (window != null) {
            B(window);
        }
        androidx.appcompat.widget.j.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A(boolean z4) {
        boolean z5;
        boolean z6;
        Object obj;
        if (this.P) {
            return false;
        }
        int i3 = this.Q;
        if (i3 == -100) {
            i3 = -100;
        }
        Map map = null;
        obj = null;
        obj = null;
        Object obj2 = null;
        Object obj3 = null;
        Configuration configurationF = F(this.f2299i, R(this.f2299i, i3), null);
        boolean z7 = true;
        if (this.T || !(this.f2298h instanceof Activity)) {
            this.T = true;
            z5 = this.S;
        } else {
            PackageManager packageManager = this.f2299i.getPackageManager();
            if (packageManager == null) {
                z5 = false;
            } else {
                try {
                    int i5 = Build.VERSION.SDK_INT;
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(this.f2299i, this.f2298h.getClass()), i5 >= 29 ? 269221888 : i5 >= 24 ? 786432 : 0);
                    this.S = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e5) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e5);
                    this.S = false;
                }
                this.T = true;
                z5 = this.S;
            }
        }
        int i6 = this.f2299i.getResources().getConfiguration().uiMode & 48;
        int i7 = configurationF.uiMode & 48;
        if (i6 != i7 && z4 && !z5 && this.M && (f2293f0 || this.N)) {
            Object obj4 = this.f2298h;
            if ((obj4 instanceof Activity) && !((Activity) obj4).isChild()) {
                Activity activity = (Activity) this.f2298h;
                int i8 = w.b.f4185b;
                int i9 = Build.VERSION.SDK_INT;
                if (i9 < 28) {
                    if (i9 <= 23) {
                        new Handler(activity.getMainLooper()).post(new w.a(activity));
                    } else if (!w.c.b(activity)) {
                        activity.recreate();
                    }
                    z6 = true;
                }
            }
        } else {
            z6 = false;
        }
        if (z6 || i6 == i7) {
            z7 = z6;
        } else {
            Resources resources = this.f2299i.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = i7 | (resources.getConfiguration().uiMode & (-49));
            resources.updateConfiguration(configuration, null);
            int i10 = Build.VERSION.SDK_INT;
            if (i10 < 26 && i10 < 28) {
                if (i10 >= 24) {
                    if (!s.f2357h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            s.g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e6) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e6);
                        }
                        s.f2357h = true;
                    }
                    Field field = s.g;
                    if (field != null) {
                        try {
                            obj = field.get(resources);
                        } catch (IllegalAccessException e7) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e7);
                            obj = null;
                        }
                        if (obj != null) {
                            if (!s.f2353b) {
                                try {
                                    Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                    s.f2352a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e8) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e8);
                                }
                                s.f2353b = true;
                            }
                            Field field2 = s.f2352a;
                            if (field2 != null) {
                                try {
                                    obj2 = field2.get(obj);
                                } catch (IllegalAccessException e9) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e9);
                                }
                            }
                            if (obj2 != null) {
                                s.a(obj2);
                            }
                        }
                    }
                } else if (i10 >= 23) {
                    if (!s.f2353b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            s.f2352a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e10) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e10);
                        }
                        s.f2353b = true;
                    }
                    Field field3 = s.f2352a;
                    if (field3 != null) {
                        try {
                            obj3 = field3.get(resources);
                        } catch (IllegalAccessException e11) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e11);
                        }
                    }
                    if (obj3 != null) {
                        s.a(obj3);
                    }
                } else {
                    if (!s.f2353b) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            s.f2352a = declaredField4;
                            declaredField4.setAccessible(true);
                        } catch (NoSuchFieldException e12) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e12);
                        }
                        s.f2353b = true;
                    }
                    Field field4 = s.f2352a;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e13) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e13);
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i11 = this.R;
            if (i11 != 0) {
                this.f2299i.setTheme(i11);
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f2299i.getTheme().applyStyle(this.R, true);
                }
            }
            if (z5) {
                Object obj5 = this.f2298h;
                if (obj5 instanceof Activity) {
                    Activity activity2 = (Activity) obj5;
                    if (activity2 instanceof androidx.lifecycle.g) {
                        if (((androidx.lifecycle.h) ((androidx.lifecycle.g) activity2).a()).f1156b.compareTo(d.c.STARTED) >= 0) {
                            activity2.onConfigurationChanged(configuration);
                        }
                    } else if (this.O) {
                    }
                }
            }
        }
        if (z7) {
            Object obj6 = this.f2298h;
            if (obj6 instanceof d.h) {
                Objects.requireNonNull((d.h) obj6);
            }
        }
        if (i3 == 0) {
            M(this.f2299i).e();
        } else {
            f fVar = this.U;
            if (fVar != null) {
                fVar.a();
            }
        }
        if (i3 == 3) {
            Context context = this.f2299i;
            if (this.V == null) {
                this.V = new e(context);
            }
            this.V.e();
        } else {
            f fVar2 = this.V;
            if (fVar2 != null) {
                fVar2.a();
            }
        }
        return z7;
    }

    public final void B(Window window) {
        if (this.f2300j != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof d) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        d dVar = new d(callback);
        this.f2301k = dVar;
        window.setCallback(dVar);
        z0 z0VarP = z0.p(this.f2299i, null, f2292e0);
        Drawable drawableH = z0VarP.h(0);
        if (drawableH != null) {
            window.setBackgroundDrawable(drawableH);
        }
        z0VarP.f650b.recycle();
        this.f2300j = window;
    }

    public void C(int i3, i iVar, Menu menu) {
        if (menu == null) {
            menu = iVar.f2329h;
        }
        if (iVar.f2333m && !this.P) {
            this.f2301k.f3050f.onPanelClosed(i3, menu);
        }
    }

    public void D(androidx.appcompat.view.menu.e eVar) {
        if (this.I) {
            return;
        }
        this.I = true;
        this.f2304p.l();
        Window.Callback callbackO = O();
        if (callbackO != null && !this.P) {
            callbackO.onPanelClosed(108, eVar);
        }
        this.I = false;
    }

    public void E(i iVar, boolean z4) {
        ViewGroup viewGroup;
        e0 e0Var;
        if (z4 && iVar.f2324a == 0 && (e0Var = this.f2304p) != null && e0Var.c()) {
            D(iVar.f2329h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2299i.getSystemService("window");
        if (windowManager != null && iVar.f2333m && (viewGroup = iVar.f2327e) != null) {
            windowManager.removeView(viewGroup);
            if (z4) {
                C(iVar.f2324a, iVar, null);
            }
        }
        iVar.f2332k = false;
        iVar.l = false;
        iVar.f2333m = false;
        iVar.f2328f = null;
        iVar.f2334n = true;
        if (this.K == iVar) {
            this.K = null;
        }
    }

    public final Configuration F(Context context, int i3, Configuration configuration) {
        int i5 = i3 != 1 ? i3 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i5 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean G(KeyEvent keyEvent) {
        View decorView;
        boolean z4;
        boolean z5;
        boolean zD;
        boolean zU;
        Object obj = this.f2298h;
        if (((obj instanceof e.a) || (obj instanceof p)) && (decorView = this.f2300j.getDecorView()) != null && g0.e.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f2301k.f3050f.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.L = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                i iVarN = N(0);
                if (iVarN.f2333m) {
                    return true;
                }
                U(iVarN, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z6 = this.L;
            this.L = false;
            i iVarN2 = N(0);
            if (iVarN2.f2333m) {
                if (z6) {
                    return true;
                }
                E(iVarN2, true);
                return true;
            }
            h.a aVar = this.f2307s;
            if (aVar != null) {
                aVar.c();
            } else {
                P();
                d.a aVar2 = this.f2302m;
                if (aVar2 != null) {
                    v vVar = (v) aVar2;
                    f0 f0Var = vVar.f2370e;
                    if (f0Var == null || !f0Var.s()) {
                        z5 = false;
                    } else {
                        vVar.f2370e.collapseActionView();
                        z5 = true;
                    }
                    if (z5) {
                    }
                    if (z4) {
                        return true;
                    }
                }
                z4 = false;
                if (z4) {
                }
            }
            z4 = true;
            if (z4) {
            }
        } else if (keyCode == 82) {
            if (this.f2307s != null) {
                return true;
            }
            i iVarN3 = N(0);
            e0 e0Var = this.f2304p;
            if (e0Var == null || !e0Var.g() || ViewConfiguration.get(this.f2299i).hasPermanentMenuKey()) {
                boolean z7 = iVarN3.f2333m;
                if (z7 || iVarN3.l) {
                    E(iVarN3, true);
                    zD = z7;
                } else if (iVarN3.f2332k) {
                    if (iVarN3.o) {
                        iVarN3.f2332k = false;
                        zU = U(iVarN3, keyEvent);
                    } else {
                        zU = true;
                    }
                    if (zU) {
                        S(iVarN3, keyEvent);
                        zD = true;
                    }
                } else {
                    zD = false;
                }
            } else if (this.f2304p.c()) {
                zD = this.f2304p.d();
            } else if (!this.P && U(iVarN3, keyEvent)) {
                zD = this.f2304p.e();
            }
            if (!zD) {
                return true;
            }
            AudioManager audioManager = (AudioManager) this.f2299i.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public void H(int i3) {
        i iVarN = N(i3);
        if (iVarN.f2329h != null) {
            Bundle bundle = new Bundle();
            iVarN.f2329h.v(bundle);
            if (bundle.size() > 0) {
                iVarN.f2335p = bundle;
            }
            iVarN.f2329h.y();
            iVarN.f2329h.clear();
        }
        iVarN.o = true;
        iVarN.f2334n = true;
        if ((i3 == 108 || i3 == 0) && this.f2304p != null) {
            i iVarN2 = N(0);
            iVarN2.f2332k = false;
            U(iVarN2, null);
        }
    }

    public void I() {
        g0.q qVar = this.f2309w;
        if (qVar != null) {
            qVar.b();
        }
    }

    public final void J() {
        ViewGroup viewGroup;
        if (this.f2310x) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = this.f2299i.obtainStyledAttributes(v2.e.o);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            t(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            t(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            t(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            t(10);
        }
        this.G = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        K();
        this.f2300j.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2299i);
        if (this.H) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.F ? com.magicalstory.game2048.R.layout.abc_screen_simple_overlay_action_mode : com.magicalstory.game2048.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.G) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.magicalstory.game2048.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.E = false;
            this.D = false;
        } else if (this.D) {
            TypedValue typedValue = new TypedValue();
            this.f2299i.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new h.c(this.f2299i, typedValue.resourceId) : this.f2299i).inflate(com.magicalstory.game2048.R.layout.abc_screen_toolbar, (ViewGroup) null);
            e0 e0Var = (e0) viewGroup.findViewById(com.magicalstory.game2048.R.id.decor_content_parent);
            this.f2304p = e0Var;
            e0Var.setWindowCallback(O());
            if (this.E) {
                this.f2304p.k(109);
            }
            if (this.B) {
                this.f2304p.k(2);
            }
            if (this.C) {
                this.f2304p.k(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sbL = androidx.activity.result.a.l("AppCompat does not support the current theme features: { windowActionBar: ");
            sbL.append(this.D);
            sbL.append(", windowActionBarOverlay: ");
            sbL.append(this.E);
            sbL.append(", android:windowIsFloating: ");
            sbL.append(this.G);
            sbL.append(", windowActionModeOverlay: ");
            sbL.append(this.F);
            sbL.append(", windowNoTitle: ");
            sbL.append(this.H);
            sbL.append(" }");
            throw new IllegalArgumentException(sbL.toString());
        }
        l lVar = new l(this);
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        o.b.d(viewGroup, lVar);
        if (this.f2304p == null) {
            this.f2312z = (TextView) viewGroup.findViewById(com.magicalstory.game2048.R.id.title);
        }
        Method method = g1.f491a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e5) {
            e = e5;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e6) {
            e = e6;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.magicalstory.game2048.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f2300j.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f2300j.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new m(this));
        this.f2311y = viewGroup;
        Object obj = this.f2298h;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.o;
        if (!TextUtils.isEmpty(title)) {
            e0 e0Var2 = this.f2304p;
            if (e0Var2 != null) {
                e0Var2.setWindowTitle(title);
            } else {
                d.a aVar = this.f2302m;
                if (aVar != null) {
                    ((v) aVar).f2370e.setWindowTitle(title);
                } else {
                    TextView textView = this.f2312z;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f2311y.findViewById(R.id.content);
        View decorView = this.f2300j.getDecorView();
        contentFrameLayout2.l.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap<View, g0.q> weakHashMap2 = g0.o.f2931a;
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = this.f2299i.obtainStyledAttributes(v2.e.o);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f2310x = true;
        i iVarN = N(0);
        if (this.P || iVarN.f2329h != null) {
            return;
        }
        Q(108);
    }

    public final void K() {
        if (this.f2300j == null) {
            Object obj = this.f2298h;
            if (obj instanceof Activity) {
                B(((Activity) obj).getWindow());
            }
        }
        if (this.f2300j == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public i L(Menu menu) {
        i[] iVarArr = this.J;
        int length = iVarArr != null ? iVarArr.length : 0;
        for (int i3 = 0; i3 < length; i3++) {
            i iVar = iVarArr[i3];
            if (iVar != null && iVar.f2329h == menu) {
                return iVar;
            }
        }
        return null;
    }

    public final f M(Context context) {
        if (this.U == null) {
            if (u.f2361d == null) {
                Context applicationContext = context.getApplicationContext();
                u.f2361d = new u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.U = new g(u.f2361d);
        }
        return this.U;
    }

    public i N(int i3) {
        i[] iVarArr = this.J;
        if (iVarArr == null || iVarArr.length <= i3) {
            i[] iVarArr2 = new i[i3 + 1];
            if (iVarArr != null) {
                System.arraycopy(iVarArr, 0, iVarArr2, 0, iVarArr.length);
            }
            this.J = iVarArr2;
            iVarArr = iVarArr2;
        }
        i iVar = iVarArr[i3];
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(i3);
        iVarArr[i3] = iVar2;
        return iVar2;
    }

    public final Window.Callback O() {
        return this.f2300j.getCallback();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P() {
        v vVar;
        d.a aVar;
        J();
        if (!this.D || this.f2302m != null) {
            return;
        }
        Object obj = this.f2298h;
        if (!(obj instanceof Activity)) {
            if (obj instanceof Dialog) {
                vVar = new v((Dialog) this.f2298h);
            }
            aVar = this.f2302m;
            if (aVar == null) {
                aVar.c(this.Z);
                return;
            }
            return;
        }
        vVar = new v((Activity) this.f2298h, this.E);
        this.f2302m = vVar;
        aVar = this.f2302m;
        if (aVar == null) {
        }
    }

    public final void Q(int i3) {
        this.X = (1 << i3) | this.X;
        if (this.W) {
            return;
        }
        View decorView = this.f2300j.getDecorView();
        Runnable runnable = this.Y;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        decorView.postOnAnimation(runnable);
        this.W = true;
    }

    public int R(Context context, int i3) {
        f fVarM;
        if (i3 == -100) {
            return -1;
        }
        if (i3 != -1) {
            if (i3 != 0) {
                if (i3 != 1 && i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.V == null) {
                        this.V = new e(context);
                    }
                    fVarM = this.V;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                fVarM = M(context);
            }
            return fVarM.c();
        }
        return i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S(i iVar, KeyEvent keyEvent) {
        boolean z4;
        int i3;
        ViewGroup.LayoutParams layoutParams;
        if (iVar.f2333m || this.P) {
            return;
        }
        if (iVar.f2324a == 0) {
            if ((this.f2299i.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackO = O();
        if (callbackO != null && !callbackO.onMenuOpened(iVar.f2324a, iVar.f2329h)) {
            E(iVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f2299i.getSystemService("window");
        if (windowManager != null && U(iVar, keyEvent)) {
            ViewGroup viewGroup = iVar.f2327e;
            if (viewGroup != null && !iVar.f2334n) {
                View view = iVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i3 = -1;
                }
                iVar.l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i3, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = iVar.c;
                layoutParams2.windowAnimations = iVar.f2326d;
                windowManager.addView(iVar.f2327e, layoutParams2);
                iVar.f2333m = true;
            }
            if (viewGroup == null) {
                P();
                d.a aVar = this.f2302m;
                Context contextB = aVar != null ? aVar.b() : null;
                if (contextB == null) {
                    contextB = this.f2299i;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = contextB.getResources().newTheme();
                themeNewTheme.setTo(contextB.getTheme());
                themeNewTheme.resolveAttribute(com.magicalstory.game2048.R.attr.actionBarPopupTheme, typedValue, true);
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    themeNewTheme.applyStyle(i5, true);
                }
                themeNewTheme.resolveAttribute(com.magicalstory.game2048.R.attr.panelMenuListTheme, typedValue, true);
                int i6 = typedValue.resourceId;
                if (i6 == 0) {
                    i6 = com.magicalstory.game2048.R.style.Theme_AppCompat_CompactMenu;
                }
                themeNewTheme.applyStyle(i6, true);
                h.c cVar = new h.c(contextB, 0);
                cVar.getTheme().setTo(themeNewTheme);
                iVar.f2331j = cVar;
                TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(v2.e.o);
                iVar.f2325b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                iVar.f2326d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                iVar.f2327e = new h(iVar.f2331j);
                iVar.c = 81;
            } else if (iVar.f2334n && viewGroup.getChildCount() > 0) {
                iVar.f2327e.removeAllViews();
            }
            View view2 = iVar.g;
            if (view2 == null) {
                if (iVar.f2329h != null) {
                    if (this.f2306r == null) {
                        this.f2306r = new j();
                    }
                    j jVar = this.f2306r;
                    if (iVar.f2330i == null) {
                        androidx.appcompat.view.menu.c cVar2 = new androidx.appcompat.view.menu.c(iVar.f2331j, com.magicalstory.game2048.R.layout.abc_list_menu_item_layout);
                        iVar.f2330i = cVar2;
                        cVar2.f199j = jVar;
                        androidx.appcompat.view.menu.e eVar = iVar.f2329h;
                        eVar.b(cVar2, eVar.f208a);
                    }
                    androidx.appcompat.view.menu.c cVar3 = iVar.f2330i;
                    ViewGroup viewGroup2 = iVar.f2327e;
                    if (cVar3.f198i == null) {
                        cVar3.f198i = (ExpandedMenuView) cVar3.g.inflate(com.magicalstory.game2048.R.layout.abc_expanded_menu_layout, viewGroup2, false);
                        if (cVar3.f200k == null) {
                            cVar3.f200k = cVar3.new a();
                        }
                        cVar3.f198i.setAdapter((ListAdapter) cVar3.f200k);
                        cVar3.f198i.setOnItemClickListener(cVar3);
                    }
                    ExpandedMenuView expandedMenuView = cVar3.f198i;
                    iVar.f2328f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                    if (z4) {
                        if (iVar.f2328f != null && (iVar.g != null || ((c.a) iVar.f2330i.a()).getCount() > 0)) {
                            ViewGroup.LayoutParams layoutParams3 = iVar.f2328f.getLayoutParams();
                            if (layoutParams3 == null) {
                                layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                            }
                            iVar.f2327e.setBackgroundResource(iVar.f2325b);
                            ViewParent parent = iVar.f2328f.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(iVar.f2328f);
                            }
                            iVar.f2327e.addView(iVar.f2328f, layoutParams3);
                            if (!iVar.f2328f.hasFocus()) {
                                iVar.f2328f.requestFocus();
                            }
                        }
                    }
                    iVar.f2334n = true;
                    return;
                }
                z4 = false;
                if (z4) {
                }
                iVar.f2334n = true;
                return;
            }
            iVar.f2328f = view2;
            z4 = true;
            if (z4) {
            }
            iVar.f2334n = true;
            return;
            i3 = -2;
            iVar.l = false;
            WindowManager.LayoutParams layoutParams22 = new WindowManager.LayoutParams(i3, -2, 0, 0, 1002, 8519680, -3);
            layoutParams22.gravity = iVar.c;
            layoutParams22.windowAnimations = iVar.f2326d;
            windowManager.addView(iVar.f2327e, layoutParams22);
            iVar.f2333m = true;
        }
    }

    public final boolean T(i iVar, int i3, KeyEvent keyEvent, int i5) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((iVar.f2332k || U(iVar, keyEvent)) && (eVar = iVar.f2329h) != null) {
            zPerformShortcut = eVar.performShortcut(i3, keyEvent, i5);
        }
        if (zPerformShortcut && (i5 & 1) == 0 && this.f2304p == null) {
            E(iVar, true);
        }
        return zPerformShortcut;
    }

    public final boolean U(i iVar, KeyEvent keyEvent) {
        e0 e0Var;
        e0 e0Var2;
        Resources.Theme themeNewTheme;
        e0 e0Var3;
        e0 e0Var4;
        if (this.P) {
            return false;
        }
        if (iVar.f2332k) {
            return true;
        }
        i iVar2 = this.K;
        if (iVar2 != null && iVar2 != iVar) {
            E(iVar2, false);
        }
        Window.Callback callbackO = O();
        if (callbackO != null) {
            iVar.g = callbackO.onCreatePanelView(iVar.f2324a);
        }
        int i3 = iVar.f2324a;
        boolean z4 = i3 == 0 || i3 == 108;
        if (z4 && (e0Var4 = this.f2304p) != null) {
            e0Var4.f();
        }
        if (iVar.g == null) {
            androidx.appcompat.view.menu.e eVar = iVar.f2329h;
            if (eVar == null || iVar.o) {
                if (eVar == null) {
                    Context context = this.f2299i;
                    int i5 = iVar.f2324a;
                    if ((i5 == 0 || i5 == 108) && this.f2304p != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.magicalstory.game2048.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(com.magicalstory.game2048.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(com.magicalstory.game2048.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            h.c cVar = new h.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                    }
                    androidx.appcompat.view.menu.e eVar2 = new androidx.appcompat.view.menu.e(context);
                    eVar2.f211e = this;
                    iVar.a(eVar2);
                    if (iVar.f2329h == null) {
                        return false;
                    }
                }
                if (z4 && (e0Var2 = this.f2304p) != null) {
                    if (this.f2305q == null) {
                        this.f2305q = new b();
                    }
                    e0Var2.a(iVar.f2329h, this.f2305q);
                }
                iVar.f2329h.y();
                if (!callbackO.onCreatePanelMenu(iVar.f2324a, iVar.f2329h)) {
                    iVar.a(null);
                    if (z4 && (e0Var = this.f2304p) != null) {
                        e0Var.a(null, this.f2305q);
                    }
                    return false;
                }
                iVar.o = false;
            }
            iVar.f2329h.y();
            Bundle bundle = iVar.f2335p;
            if (bundle != null) {
                iVar.f2329h.u(bundle);
                iVar.f2335p = null;
            }
            if (!callbackO.onPreparePanel(0, iVar.g, iVar.f2329h)) {
                if (z4 && (e0Var3 = this.f2304p) != null) {
                    e0Var3.a(null, this.f2305q);
                }
                iVar.f2329h.x();
                return false;
            }
            iVar.f2329h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            iVar.f2329h.x();
        }
        iVar.f2332k = true;
        iVar.l = false;
        this.K = iVar;
        return true;
    }

    public final boolean V() {
        ViewGroup viewGroup;
        if (this.f2310x && (viewGroup = this.f2311y) != null) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            if (viewGroup.isLaidOut()) {
                return true;
            }
        }
        return false;
    }

    public final void W() {
        if (this.f2310x) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final int X(g0.t tVar, Rect rect) {
        boolean z4;
        boolean z5;
        Context context;
        int i3;
        int iD = tVar.d();
        ActionBarContextView actionBarContextView = this.t;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z4 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
            if (this.t.isShown()) {
                if (this.f2295a0 == null) {
                    this.f2295a0 = new Rect();
                    this.f2296b0 = new Rect();
                }
                Rect rect2 = this.f2295a0;
                Rect rect3 = this.f2296b0;
                rect2.set(tVar.b(), tVar.d(), tVar.c(), tVar.a());
                g1.a(this.f2311y, rect2, rect3);
                int i5 = rect2.top;
                int i6 = rect2.left;
                int i7 = rect2.right;
                ViewGroup viewGroup = this.f2311y;
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                g0.t tVarA = Build.VERSION.SDK_INT >= 23 ? o.c.a(viewGroup) : o.b.c(viewGroup);
                int iB = tVarA == null ? 0 : tVarA.b();
                int iC = tVarA == null ? 0 : tVarA.c();
                if (marginLayoutParams.topMargin == i5 && marginLayoutParams.leftMargin == i6 && marginLayoutParams.rightMargin == i7) {
                    z5 = false;
                } else {
                    marginLayoutParams.topMargin = i5;
                    marginLayoutParams.leftMargin = i6;
                    marginLayoutParams.rightMargin = i7;
                    z5 = true;
                }
                if (i5 <= 0 || this.A != null) {
                    View view = this.A;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i8 = marginLayoutParams2.height;
                        int i9 = marginLayoutParams.topMargin;
                        if (i8 != i9 || marginLayoutParams2.leftMargin != iB || marginLayoutParams2.rightMargin != iC) {
                            marginLayoutParams2.height = i9;
                            marginLayoutParams2.leftMargin = iB;
                            marginLayoutParams2.rightMargin = iC;
                            this.A.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f2299i);
                    this.A = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = iB;
                    layoutParams.rightMargin = iC;
                    this.f2311y.addView(this.A, -1, layoutParams);
                }
                View view3 = this.A;
                z4 = view3 != null;
                if (z4 && view3.getVisibility() != 0) {
                    View view4 = this.A;
                    if ((view4.getWindowSystemUiVisibility() & 8192) != 0) {
                        context = this.f2299i;
                        i3 = com.magicalstory.game2048.R.color.abc_decor_view_status_guard_light;
                    } else {
                        context = this.f2299i;
                        i3 = com.magicalstory.game2048.R.color.abc_decor_view_status_guard;
                    }
                    view4.setBackgroundColor(x.a.b(context, i3));
                }
                if (!this.F && z4) {
                    iD = 0;
                }
                z = z5;
            } else {
                if (marginLayoutParams.topMargin != 0) {
                    marginLayoutParams.topMargin = 0;
                } else {
                    z = false;
                }
                z4 = false;
            }
            if (z) {
                this.t.setLayoutParams(marginLayoutParams);
            }
        }
        View view5 = this.A;
        if (view5 != null) {
            view5.setVisibility(z4 ? 0 : 8);
        }
        return iD;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        i iVarL;
        Window.Callback callbackO = O();
        if (callbackO == null || this.P || (iVarL = L(eVar.k())) == null) {
            return false;
        }
        return callbackO.onMenuItemSelected(iVarL.f2324a, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        e0 e0Var = this.f2304p;
        if (e0Var == null || !e0Var.g() || (ViewConfiguration.get(this.f2299i).hasPermanentMenuKey() && !this.f2304p.b())) {
            i iVarN = N(0);
            iVarN.f2334n = true;
            E(iVarN, false);
            S(iVarN, null);
            return;
        }
        Window.Callback callbackO = O();
        if (this.f2304p.c()) {
            this.f2304p.d();
            if (this.P) {
                return;
            }
            callbackO.onPanelClosed(108, N(0).f2329h);
            return;
        }
        if (callbackO == null || this.P) {
            return;
        }
        if (this.W && (1 & this.X) != 0) {
            this.f2300j.getDecorView().removeCallbacks(this.Y);
            this.Y.run();
        }
        i iVarN2 = N(0);
        androidx.appcompat.view.menu.e eVar2 = iVarN2.f2329h;
        if (eVar2 == null || iVarN2.o || !callbackO.onPreparePanel(0, iVarN2.g, eVar2)) {
            return;
        }
        callbackO.onMenuOpened(108, iVarN2.f2329h);
        this.f2304p.e();
    }

    @Override // d.j
    public void c(View view, ViewGroup.LayoutParams layoutParams) {
        J();
        ((ViewGroup) this.f2311y.findViewById(R.id.content)).addView(view, layoutParams);
        this.f2301k.f3050f.onContentChanged();
    }

    @Override // d.j
    public Context d(Context context) {
        Configuration configuration;
        this.M = true;
        int i3 = this.Q;
        if (i3 == -100) {
            i3 = -100;
        }
        int iR = R(context, i3);
        if (f2294g0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(F(context, iR, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof h.c) {
            try {
                ((h.c) context).a(F(context, iR, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f2293f0) {
            return context;
        }
        int i5 = Build.VERSION.SDK_INT;
        Configuration configuration2 = new Configuration();
        configuration2.uiMode = -1;
        configuration2.fontScale = 0.0f;
        Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
        Configuration configuration4 = context.getResources().getConfiguration();
        configuration3.uiMode = configuration4.uiMode;
        if (configuration3.equals(configuration4)) {
            configuration = null;
        } else {
            configuration = new Configuration();
            configuration.fontScale = 0.0f;
            if (configuration3.diff(configuration4) != 0) {
                float f5 = configuration3.fontScale;
                float f6 = configuration4.fontScale;
                if (f5 != f6) {
                    configuration.fontScale = f6;
                }
                int i6 = configuration3.mcc;
                int i7 = configuration4.mcc;
                if (i6 != i7) {
                    configuration.mcc = i7;
                }
                int i8 = configuration3.mnc;
                int i9 = configuration4.mnc;
                if (i8 != i9) {
                    configuration.mnc = i9;
                }
                if (i5 >= 24) {
                    LocaleList locales = configuration3.getLocales();
                    LocaleList locales2 = configuration4.getLocales();
                    if (!locales.equals(locales2)) {
                        configuration.setLocales(locales2);
                        configuration.locale = configuration4.locale;
                    }
                } else if (!Objects.equals(configuration3.locale, configuration4.locale)) {
                    configuration.locale = configuration4.locale;
                }
                int i10 = configuration3.touchscreen;
                int i11 = configuration4.touchscreen;
                if (i10 != i11) {
                    configuration.touchscreen = i11;
                }
                int i12 = configuration3.keyboard;
                int i13 = configuration4.keyboard;
                if (i12 != i13) {
                    configuration.keyboard = i13;
                }
                int i14 = configuration3.keyboardHidden;
                int i15 = configuration4.keyboardHidden;
                if (i14 != i15) {
                    configuration.keyboardHidden = i15;
                }
                int i16 = configuration3.navigation;
                int i17 = configuration4.navigation;
                if (i16 != i17) {
                    configuration.navigation = i17;
                }
                int i18 = configuration3.navigationHidden;
                int i19 = configuration4.navigationHidden;
                if (i18 != i19) {
                    configuration.navigationHidden = i19;
                }
                int i20 = configuration3.orientation;
                int i21 = configuration4.orientation;
                if (i20 != i21) {
                    configuration.orientation = i21;
                }
                int i22 = configuration3.screenLayout & 15;
                int i23 = configuration4.screenLayout & 15;
                if (i22 != i23) {
                    configuration.screenLayout |= i23;
                }
                int i24 = configuration3.screenLayout & 192;
                int i25 = configuration4.screenLayout & 192;
                if (i24 != i25) {
                    configuration.screenLayout |= i25;
                }
                int i26 = configuration3.screenLayout & 48;
                int i27 = configuration4.screenLayout & 48;
                if (i26 != i27) {
                    configuration.screenLayout |= i27;
                }
                int i28 = configuration3.screenLayout & 768;
                int i29 = configuration4.screenLayout & 768;
                if (i28 != i29) {
                    configuration.screenLayout |= i29;
                }
                if (i5 >= 26) {
                    int i30 = configuration3.colorMode & 3;
                    int i31 = configuration4.colorMode & 3;
                    if (i30 != i31) {
                        configuration.colorMode |= i31;
                    }
                    int i32 = configuration3.colorMode & 12;
                    int i33 = configuration4.colorMode & 12;
                    if (i32 != i33) {
                        configuration.colorMode |= i33;
                    }
                }
                int i34 = configuration3.uiMode & 15;
                int i35 = configuration4.uiMode & 15;
                if (i34 != i35) {
                    configuration.uiMode |= i35;
                }
                int i36 = configuration3.uiMode & 48;
                int i37 = configuration4.uiMode & 48;
                if (i36 != i37) {
                    configuration.uiMode |= i37;
                }
                int i38 = configuration3.screenWidthDp;
                int i39 = configuration4.screenWidthDp;
                if (i38 != i39) {
                    configuration.screenWidthDp = i39;
                }
                int i40 = configuration3.screenHeightDp;
                int i41 = configuration4.screenHeightDp;
                if (i40 != i41) {
                    configuration.screenHeightDp = i41;
                }
                int i42 = configuration3.smallestScreenWidthDp;
                int i43 = configuration4.smallestScreenWidthDp;
                if (i42 != i43) {
                    configuration.smallestScreenWidthDp = i43;
                }
                int i44 = configuration3.densityDpi;
                int i45 = configuration4.densityDpi;
                if (i44 != i45) {
                    configuration.densityDpi = i45;
                }
            }
        }
        Configuration configurationF = F(context, iR, configuration);
        h.c cVar = new h.c(context, com.magicalstory.game2048.R.style.Theme_AppCompat_Empty);
        cVar.a(configurationF);
        boolean z4 = context.getTheme() != null;
        if (z4) {
            Resources.Theme theme = cVar.getTheme();
            int i46 = Build.VERSION.SDK_INT;
            if (i46 >= 29) {
                theme.rebase();
            } else if (i46 >= 23) {
                synchronized (y.f.f4483a) {
                    if (!y.f.c) {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                            y.f.f4484b = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e5) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e5);
                        }
                        y.f.c = true;
                    }
                    Method method = y.f.f4484b;
                    if (method != null) {
                        try {
                            method.invoke(theme, new Object[0]);
                        } catch (IllegalAccessException | InvocationTargetException e6) {
                            Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e6);
                            y.f.f4484b = null;
                        }
                    }
                }
            }
        }
        return cVar;
    }

    @Override // d.j
    public <T extends View> T e(int i3) {
        J();
        return (T) this.f2300j.findViewById(i3);
    }

    @Override // d.j
    public int f() {
        return this.Q;
    }

    @Override // d.j
    public MenuInflater g() {
        if (this.f2303n == null) {
            P();
            d.a aVar = this.f2302m;
            this.f2303n = new h.f(aVar != null ? aVar.b() : this.f2299i);
        }
        return this.f2303n;
    }

    @Override // d.j
    public d.a h() {
        P();
        return this.f2302m;
    }

    @Override // d.j
    public void i() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f2299i);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof k) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // d.j
    public void j() {
        P();
        d.a aVar = this.f2302m;
        Q(0);
    }

    @Override // d.j
    public void k(Configuration configuration) {
        if (this.D && this.f2310x) {
            P();
            d.a aVar = this.f2302m;
            if (aVar != null) {
                v vVar = (v) aVar;
                vVar.f(vVar.f2367a.getResources().getBoolean(com.magicalstory.game2048.R.bool.abc_action_bar_embed_tabs));
            }
        }
        androidx.appcompat.widget.j jVarA = androidx.appcompat.widget.j.a();
        Context context = this.f2299i;
        synchronized (jVarA) {
            p0 p0Var = jVarA.f510a;
            synchronized (p0Var) {
                n.d<WeakReference<Drawable.ConstantState>> dVar = p0Var.f574d.get(context);
                if (dVar != null) {
                    dVar.b();
                }
            }
        }
        A(false);
    }

    @Override // d.j
    public void l(Bundle bundle) {
        this.M = true;
        A(false);
        K();
        Object obj = this.f2298h;
        if (obj instanceof Activity) {
            String strC = null;
            try {
                Activity activity = (Activity) obj;
                try {
                    strC = w.f.c(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e5) {
                    throw new IllegalArgumentException(e5);
                }
            } catch (IllegalArgumentException unused) {
            }
            if (strC != null) {
                d.a aVar = this.f2302m;
                if (aVar == null) {
                    this.Z = true;
                } else {
                    aVar.c(true);
                }
            }
            synchronized (d.j.g) {
                d.j.s(this);
                d.j.f2290f.add(new WeakReference<>(this));
            }
        }
        this.N = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    @Override // d.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m() {
        if (this.f2298h instanceof Activity) {
            synchronized (d.j.g) {
                d.j.s(this);
            }
        }
        if (this.W) {
            this.f2300j.getDecorView().removeCallbacks(this.Y);
        }
        this.O = false;
        this.P = true;
        if (this.Q != -100) {
            Object obj = this.f2298h;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f2291d0.put(this.f2298h.getClass().getName(), Integer.valueOf(this.Q));
            } else {
                f2291d0.remove(this.f2298h.getClass().getName());
            }
        }
        d.a aVar = this.f2302m;
        if (aVar != null) {
            Objects.requireNonNull(aVar);
        }
        f fVar = this.U;
        if (fVar != null) {
            fVar.a();
        }
        f fVar2 = this.V;
        if (fVar2 != null) {
            fVar2.a();
        }
    }

    @Override // d.j
    public void n(Bundle bundle) {
        J();
    }

    @Override // d.j
    public void o() {
        P();
        d.a aVar = this.f2302m;
        if (aVar != null) {
            ((v) aVar).f2382u = true;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:81:0x013d  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View sVar;
        q qVar;
        if (this.f2297c0 == null) {
            String string = this.f2299i.obtainStyledAttributes(v2.e.o).getString(116);
            if (string == null) {
                qVar = new q();
            } else {
                try {
                    this.f2297c0 = (q) Class.forName(string).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    qVar = new q();
                    this.f2297c0 = qVar;
                }
            }
            this.f2297c0 = qVar;
        }
        q qVar2 = this.f2297c0;
        int i3 = f1.f486a;
        Objects.requireNonNull(qVar2);
        byte b5 = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.C, 0, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof h.c) && ((h.c) context).f3001a == resourceId)) ? context : new h.c(context, resourceId);
        Objects.requireNonNull(str);
        switch (str.hashCode()) {
            case -1946472170:
                b5 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b5 = 1;
                    break;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b5 = 2;
                    break;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b5 = 3;
                    break;
                }
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b5 = 5;
                    break;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b5 = 6;
                    break;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b5 = 7;
                    break;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b5 = 8;
                    break;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b5 = 9;
                    break;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b5 = 10;
                    break;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b5 = 11;
                    break;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b5 = 12;
                    break;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b5 = 13;
                    break;
                }
                break;
        }
        View view2 = null;
        switch (b5) {
            case 0:
                sVar = new androidx.appcompat.widget.s(cVar, attributeSet);
                break;
            case 1:
                sVar = new androidx.appcompat.widget.h(cVar, attributeSet);
                break;
            case 2:
                sVar = new androidx.appcompat.widget.o(cVar, attributeSet);
                break;
            case 3:
                sVar = qVar2.e(cVar, attributeSet);
                qVar2.g(sVar, str);
                break;
            case 4:
                sVar = new androidx.appcompat.widget.l(cVar, attributeSet);
                break;
            case 5:
                sVar = new androidx.appcompat.widget.u(cVar, attributeSet);
                break;
            case 6:
                sVar = new x(cVar, attributeSet, com.magicalstory.game2048.R.attr.spinnerStyle);
                break;
            case 7:
                sVar = qVar2.d(cVar, attributeSet);
                qVar2.g(sVar, str);
                break;
            case 8:
                sVar = new d0(cVar, attributeSet);
                break;
            case 9:
                sVar = new androidx.appcompat.widget.n(cVar, attributeSet, 0);
                break;
            case 10:
                sVar = qVar2.a(cVar, attributeSet);
                qVar2.g(sVar, str);
                break;
            case 11:
                sVar = qVar2.c(cVar, attributeSet);
                qVar2.g(sVar, str);
                break;
            case 12:
                sVar = new androidx.appcompat.widget.k(cVar, attributeSet);
                break;
            case 13:
                sVar = qVar2.b(cVar, attributeSet);
                qVar2.g(sVar, str);
                break;
            default:
                sVar = null;
                break;
        }
        if (sVar == null && context != cVar) {
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                Object[] objArr = qVar2.f2347a;
                objArr[0] = cVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i5 = 0;
                    while (true) {
                        String[] strArr = q.f2345d;
                        if (i5 < strArr.length) {
                            View viewF = qVar2.f(cVar, str, strArr[i5]);
                            if (viewF != null) {
                                Object[] objArr2 = qVar2.f2347a;
                                objArr2[0] = null;
                                objArr2[1] = null;
                                view2 = viewF;
                            } else {
                                i5++;
                            }
                        }
                    }
                } else {
                    View viewF2 = qVar2.f(cVar, str, null);
                    Object[] objArr3 = qVar2.f2347a;
                    objArr3[0] = null;
                    objArr3[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
            } finally {
                Object[] objArr4 = qVar2.f2347a;
                objArr4[0] = null;
                objArr4[1] = null;
            }
            sVar = view2;
        }
        if (sVar != null) {
            Context context2 = sVar.getContext();
            if (context2 instanceof ContextWrapper) {
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                if (sVar.hasOnClickListeners()) {
                    TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, q.c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        sVar.setOnClickListener(new q.a(sVar, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
        }
        return sVar;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // d.j
    public void p(Bundle bundle) {
    }

    @Override // d.j
    public void q() {
        this.O = true;
        z();
    }

    @Override // d.j
    public void r() {
        this.O = false;
        P();
        d.a aVar = this.f2302m;
        if (aVar != null) {
            v vVar = (v) aVar;
            vVar.f2382u = false;
            h.g gVar = vVar.t;
            if (gVar != null) {
                gVar.a();
            }
        }
    }

    @Override // d.j
    public boolean t(int i3) {
        if (i3 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i3 = 108;
        } else if (i3 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i3 = 109;
        }
        if (this.H && i3 == 108) {
            return false;
        }
        if (this.D && i3 == 1) {
            this.D = false;
        }
        if (i3 == 1) {
            W();
            this.H = true;
            return true;
        }
        if (i3 == 2) {
            W();
            this.B = true;
            return true;
        }
        if (i3 == 5) {
            W();
            this.C = true;
            return true;
        }
        if (i3 == 10) {
            W();
            this.F = true;
            return true;
        }
        if (i3 == 108) {
            W();
            this.D = true;
            return true;
        }
        if (i3 != 109) {
            return this.f2300j.requestFeature(i3);
        }
        W();
        this.E = true;
        return true;
    }

    @Override // d.j
    public void u(int i3) {
        J();
        ViewGroup viewGroup = (ViewGroup) this.f2311y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f2299i).inflate(i3, viewGroup);
        this.f2301k.f3050f.onContentChanged();
    }

    @Override // d.j
    public void v(View view) {
        J();
        ViewGroup viewGroup = (ViewGroup) this.f2311y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f2301k.f3050f.onContentChanged();
    }

    @Override // d.j
    public void w(View view, ViewGroup.LayoutParams layoutParams) {
        J();
        ViewGroup viewGroup = (ViewGroup) this.f2311y.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f2301k.f3050f.onContentChanged();
    }

    @Override // d.j
    public void x(int i3) {
        this.R = i3;
    }

    @Override // d.j
    public final void y(CharSequence charSequence) {
        this.o = charSequence;
        e0 e0Var = this.f2304p;
        if (e0Var != null) {
            e0Var.setWindowTitle(charSequence);
            return;
        }
        d.a aVar = this.f2302m;
        if (aVar != null) {
            ((v) aVar).f2370e.setWindowTitle(charSequence);
            return;
        }
        TextView textView = this.f2312z;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public boolean z() {
        return A(true);
    }

    public class d extends h.h {
        public d(Window.Callback callback) {
            super(callback);
        }

        /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final ActionMode a(ActionMode.Callback callback) {
            h.a aVarF;
            Context cVar;
            h.a aVar;
            d.i iVar;
            d.i iVar2;
            e.a aVar2 = new e.a(k.this.f2299i, callback);
            k kVar = k.this;
            Objects.requireNonNull(kVar);
            h.a aVar3 = kVar.f2307s;
            if (aVar3 != null) {
                aVar3.c();
            }
            c cVar2 = kVar.new c(aVar2);
            kVar.P();
            d.a aVar4 = kVar.f2302m;
            if (aVar4 != null) {
                v vVar = (v) aVar4;
                v.d dVar = vVar.f2373i;
                if (dVar != null) {
                    dVar.c();
                }
                vVar.c.setHideOnContentScrollEnabled(false);
                vVar.f2371f.h();
                v.d dVar2 = vVar.new d(vVar.f2371f.getContext(), cVar2);
                dVar2.f2390i.y();
                try {
                    if (dVar2.f2391j.b(dVar2, dVar2.f2390i)) {
                        vVar.f2373i = dVar2;
                        dVar2.i();
                        vVar.f2371f.f(dVar2);
                        vVar.d(true);
                        vVar.f2371f.sendAccessibilityEvent(32);
                    } else {
                        dVar2 = null;
                    }
                    kVar.f2307s = dVar2;
                    if (dVar2 != null && (iVar2 = kVar.l) != null) {
                        iVar2.g(dVar2);
                    }
                } finally {
                    dVar2.f2390i.x();
                }
            }
            if (kVar.f2307s == null) {
                kVar.I();
                h.a aVar5 = kVar.f2307s;
                if (aVar5 != null) {
                    aVar5.c();
                }
                d.i iVar3 = kVar.l;
                if (iVar3 == null || kVar.P) {
                    aVarF = null;
                    if (aVarF == null) {
                        kVar.f2307s = aVarF;
                    } else {
                        if (kVar.t == null) {
                            if (kVar.G) {
                                TypedValue typedValue = new TypedValue();
                                Resources.Theme theme = kVar.f2299i.getTheme();
                                theme.resolveAttribute(com.magicalstory.game2048.R.attr.actionBarTheme, typedValue, true);
                                if (typedValue.resourceId != 0) {
                                    Resources.Theme themeNewTheme = kVar.f2299i.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                    themeNewTheme.applyStyle(typedValue.resourceId, true);
                                    cVar = new h.c(kVar.f2299i, 0);
                                    cVar.getTheme().setTo(themeNewTheme);
                                } else {
                                    cVar = kVar.f2299i;
                                }
                                kVar.t = new ActionBarContextView(cVar, null);
                                PopupWindow popupWindow = new PopupWindow(cVar, (AttributeSet) null, com.magicalstory.game2048.R.attr.actionModePopupWindowStyle);
                                kVar.f2308u = popupWindow;
                                j0.e.b(popupWindow, 2);
                                kVar.f2308u.setContentView(kVar.t);
                                kVar.f2308u.setWidth(-1);
                                cVar.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.actionBarSize, typedValue, true);
                                kVar.t.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, cVar.getResources().getDisplayMetrics()));
                                kVar.f2308u.setHeight(-2);
                                kVar.v = new n(kVar);
                            } else {
                                ViewStubCompat viewStubCompat = (ViewStubCompat) kVar.f2311y.findViewById(com.magicalstory.game2048.R.id.action_mode_bar_stub);
                                if (viewStubCompat != null) {
                                    kVar.P();
                                    d.a aVar6 = kVar.f2302m;
                                    Context contextB = aVar6 != null ? aVar6.b() : null;
                                    if (contextB == null) {
                                        contextB = kVar.f2299i;
                                    }
                                    viewStubCompat.setLayoutInflater(LayoutInflater.from(contextB));
                                    kVar.t = (ActionBarContextView) viewStubCompat.a();
                                }
                            }
                        }
                        if (kVar.t != null) {
                            kVar.I();
                            kVar.t.h();
                            h.d dVar3 = new h.d(kVar.t.getContext(), kVar.t, cVar2, kVar.f2308u == null);
                            if (cVar2.b(dVar3, dVar3.f3009m)) {
                                dVar3.i();
                                kVar.t.f(dVar3);
                                kVar.f2307s = dVar3;
                                if (kVar.V()) {
                                    kVar.t.setAlpha(0.0f);
                                    g0.q qVarB = g0.o.b(kVar.t);
                                    qVarB.a(1.0f);
                                    kVar.f2309w = qVarB;
                                    o oVar = new o(kVar);
                                    View view = qVarB.f2942a.get();
                                    if (view != null) {
                                        qVarB.e(view, oVar);
                                    }
                                } else {
                                    kVar.t.setAlpha(1.0f);
                                    kVar.t.setVisibility(0);
                                    kVar.t.sendAccessibilityEvent(32);
                                    if (kVar.t.getParent() instanceof View) {
                                        View view2 = (View) kVar.t.getParent();
                                        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                                        view2.requestApplyInsets();
                                    }
                                }
                                if (kVar.f2308u != null) {
                                    kVar.f2300j.getDecorView().post(kVar.v);
                                }
                            } else {
                                kVar.f2307s = null;
                            }
                        }
                    }
                    aVar = kVar.f2307s;
                    if (aVar != null && (iVar = kVar.l) != null) {
                        iVar.g(aVar);
                    }
                    kVar.f2307s = kVar.f2307s;
                } else {
                    try {
                        aVarF = iVar3.f(cVar2);
                    } catch (AbstractMethodError unused) {
                        aVarF = null;
                    }
                    if (aVarF == null) {
                    }
                    aVar = kVar.f2307s;
                    if (aVar != null) {
                        iVar.g(aVar);
                    }
                    kVar.f2307s = kVar.f2307s;
                }
            }
            h.a aVar7 = kVar.f2307s;
            if (aVar7 != null) {
                return aVar2.e(aVar7);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return k.this.G(keyEvent) || this.f3050f.dispatchKeyEvent(keyEvent);
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
        @Override // android.view.Window.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z4;
            boolean zPerformShortcut;
            androidx.appcompat.view.menu.e eVar;
            if (this.f3050f.dispatchKeyShortcutEvent(keyEvent)) {
                return true;
            }
            k kVar = k.this;
            int keyCode = keyEvent.getKeyCode();
            kVar.P();
            d.a aVar = kVar.f2302m;
            if (aVar == null) {
                i iVar = kVar.K;
                if (iVar == null || !kVar.T(iVar, keyEvent.getKeyCode(), keyEvent, 1)) {
                    if (kVar.K == null) {
                        i iVarN = kVar.N(0);
                        kVar.U(iVarN, keyEvent);
                        boolean zT = kVar.T(iVarN, keyEvent.getKeyCode(), keyEvent, 1);
                        iVarN.f2332k = false;
                        if (zT) {
                        }
                    }
                    z4 = false;
                } else {
                    i iVar2 = kVar.K;
                    if (iVar2 != null) {
                        iVar2.l = true;
                    }
                }
                z4 = true;
            } else {
                v.d dVar = ((v) aVar).f2373i;
                if (dVar == null || (eVar = dVar.f2390i) == null) {
                    zPerformShortcut = false;
                } else {
                    eVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
                    zPerformShortcut = eVar.performShortcut(keyCode, keyEvent, 0);
                }
                if (zPerformShortcut) {
                    z4 = true;
                }
            }
            return z4;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
        }

        @Override // android.view.Window.Callback
        public boolean onCreatePanelMenu(int i3, Menu menu) {
            if (i3 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return this.f3050f.onCreatePanelMenu(i3, menu);
            }
            return false;
        }

        @Override // android.view.Window.Callback
        public boolean onMenuOpened(int i3, Menu menu) {
            this.f3050f.onMenuOpened(i3, menu);
            k kVar = k.this;
            Objects.requireNonNull(kVar);
            if (i3 == 108) {
                kVar.P();
                d.a aVar = kVar.f2302m;
                if (aVar != null) {
                    aVar.a(true);
                }
            }
            return true;
        }

        @Override // android.view.Window.Callback
        public void onPanelClosed(int i3, Menu menu) {
            this.f3050f.onPanelClosed(i3, menu);
            k kVar = k.this;
            Objects.requireNonNull(kVar);
            if (i3 == 108) {
                kVar.P();
                d.a aVar = kVar.f2302m;
                if (aVar != null) {
                    aVar.a(false);
                    return;
                }
                return;
            }
            if (i3 == 0) {
                i iVarN = kVar.N(i3);
                if (iVarN.f2333m) {
                    kVar.E(iVarN, false);
                }
            }
        }

        @Override // android.view.Window.Callback
        public boolean onPreparePanel(int i3, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i3 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.f225x = true;
            }
            boolean zOnPreparePanel = this.f3050f.onPreparePanel(i3, view, menu);
            if (eVar != null) {
                eVar.f225x = false;
            }
            return zOnPreparePanel;
        }

        @Override // android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i3) {
            androidx.appcompat.view.menu.e eVar = k.this.N(0).f2329h;
            if (eVar != null) {
                this.f3050f.onProvideKeyboardShortcuts(list, eVar, i3);
            } else {
                this.f3050f.onProvideKeyboardShortcuts(list, menu, i3);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            Objects.requireNonNull(k.this);
            return a(callback);
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i3) {
            Objects.requireNonNull(k.this);
            if (i3 != 0) {
                return this.f3050f.onWindowStartingActionMode(callback, i3);
            }
            return a(callback);
        }
    }
}
