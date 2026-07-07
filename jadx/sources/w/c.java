package w;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f4186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f4187b;
    public static final Field c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f4188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f4189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f4190f;
    public static final Handler g = new Handler(Looper.getMainLooper());

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ C0089c f4191f;
        public final /* synthetic */ Object g;

        public a(C0089c c0089c, Object obj) {
            this.f4191f = c0089c;
            this.g = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4191f.f4193a = this.g;
        }
    }

    public class b implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Application f4192f;
        public final /* synthetic */ C0089c g;

        public b(Application application, C0089c c0089c) {
            this.f4192f = application;
            this.g = c0089c;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4192f.unregisterActivityLifecycleCallbacks(this.g);
        }
    }

    /* JADX INFO: renamed from: w.c$c, reason: collision with other inner class name */
    public static final class C0089c implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f4193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f4194b;
        public final int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4195d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4196e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4197f = false;

        public C0089c(Activity activity) {
            this.f4194b = activity;
            this.c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f4194b == activity) {
                this.f4194b = null;
                this.f4196e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f4196e || this.f4197f || this.f4195d) {
                return;
            }
            Object obj = this.f4193a;
            int i3 = this.c;
            boolean z4 = false;
            try {
                Object obj2 = c.c.get(activity);
                if (obj2 == obj && activity.hashCode() == i3) {
                    c.g.postAtFrontOfQueue(new d(c.f4187b.get(activity), obj2));
                    z4 = true;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
            if (z4) {
                this.f4197f = true;
                this.f4193a = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f4194b == activity) {
                this.f4195d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f4186a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f4187b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        c = declaredField2;
        Class<?> cls2 = f4186a;
        if (cls2 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f4188d = declaredMethod;
        Class<?> cls3 = f4186a;
        if (cls3 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls3.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f4189e = declaredMethod2;
        Class<?> cls4 = f4186a;
        if (a() && cls4 != null) {
            try {
                Class<?> cls5 = Boolean.TYPE;
                Method declaredMethod3 = cls4.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls5, Configuration.class, Configuration.class, cls5, cls5);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f4190f = method;
    }

    public static boolean a() {
        int i3 = Build.VERSION.SDK_INT;
        return i3 == 26 || i3 == 27;
    }

    public static boolean b(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (a() && f4190f == null) {
            return false;
        }
        if (f4189e == null && f4188d == null) {
            return false;
        }
        try {
            Object obj2 = c.get(activity);
            if (obj2 == null || (obj = f4187b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0089c c0089c = new C0089c(activity);
            application.registerActivityLifecycleCallbacks(c0089c);
            Handler handler = g;
            handler.post(new a(c0089c, obj2));
            try {
                if (a()) {
                    Method method = f4190f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0089c));
                return true;
            } catch (Throwable th) {
                g.post(new b(application, c0089c));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
