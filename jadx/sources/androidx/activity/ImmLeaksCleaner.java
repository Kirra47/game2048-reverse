package androidx.activity;

import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
final class ImmLeaksCleaner implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f82b;
    public static Field c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Field f83d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f84e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f85a;

    public ImmLeaksCleaner(Activity activity) {
        this.f85a = activity;
    }

    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        if (bVar != d.b.ON_DESTROY) {
            return;
        }
        if (f82b == 0) {
            try {
                f82b = 2;
                Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
                f83d = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
                f84e = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
                c = declaredField3;
                declaredField3.setAccessible(true);
                f82b = 1;
            } catch (NoSuchFieldException unused) {
            }
        }
        if (f82b == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.f85a.getSystemService("input_method");
            try {
                Object obj = c.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            View view = (View) f83d.get(inputMethodManager);
                            if (view == null) {
                                return;
                            }
                            if (view.isAttachedToWindow()) {
                                return;
                            }
                            try {
                                f84e.set(inputMethodManager, null);
                                inputMethodManager.isActive();
                            } catch (IllegalAccessException unused2) {
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    } catch (ClassCastException unused3) {
                    } catch (IllegalAccessException unused4) {
                    }
                }
            } catch (IllegalAccessException unused5) {
            }
        }
    }
}
