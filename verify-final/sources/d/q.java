package d;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.b0;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?>[] f2358b = {Context.class, AttributeSet.class};
    public static final int[] c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f2359d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n.g<String, Constructor<? extends View>> f2360e = new n.g<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f2361a = new Object[2];

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final View f2362f;
        public final String g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Method f2363h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Context f2364i;

        public a(View view, String str) {
            this.f2362f = view;
            this.g = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String string;
            Method method;
            if (this.f2363h == null) {
                Context context = this.f2362f.getContext();
                while (context != null) {
                    try {
                        if (!context.isRestricted() && (method = context.getClass().getMethod(this.g, View.class)) != null) {
                            this.f2363h = method;
                            this.f2364i = context;
                        }
                    } catch (NoSuchMethodException unused) {
                    }
                    context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
                }
                int id = this.f2362f.getId();
                if (id == -1) {
                    string = "";
                } else {
                    StringBuilder sbL = androidx.activity.result.a.l(" with id '");
                    sbL.append(this.f2362f.getContext().getResources().getResourceEntryName(id));
                    sbL.append("'");
                    string = sbL.toString();
                }
                StringBuilder sbL2 = androidx.activity.result.a.l("Could not find method ");
                sbL2.append(this.g);
                sbL2.append("(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                sbL2.append(this.f2362f.getClass());
                sbL2.append(string);
                throw new IllegalStateException(sbL2.toString());
            }
            try {
                this.f2363h.invoke(this.f2364i, view);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e5);
            } catch (InvocationTargetException e6) {
                throw new IllegalStateException("Could not execute method for android:onClick", e6);
            }
        }
    }

    public androidx.appcompat.widget.d a(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.d(context, attributeSet);
    }

    public androidx.appcompat.widget.f b(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.f(context, attributeSet);
    }

    public androidx.appcompat.widget.g c(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.g(context, attributeSet);
    }

    public androidx.appcompat.widget.r d(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.r(context, attributeSet, com.magicalstory.game2048.R.attr.radioButtonStyle);
    }

    public b0 e(Context context, AttributeSet attributeSet) {
        return new b0(context, attributeSet);
    }

    public final View f(Context context, String str, String str2) {
        String str3;
        n.g<String, Constructor<? extends View>> gVar = f2360e;
        Constructor<? extends View> orDefault = gVar.getOrDefault(str, null);
        if (orDefault == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            orDefault = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f2358b);
            gVar.put(str, orDefault);
        }
        orDefault.setAccessible(true);
        return orDefault.newInstance(this.f2361a);
    }

    public final void g(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
