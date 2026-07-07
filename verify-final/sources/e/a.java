package e;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.appcompat.widget.p0;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal<TypedValue> f2608a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final WeakHashMap<Context, SparseArray<C0033a>> f2609b = new WeakHashMap<>(0);
    public static final Object c = new Object();

    /* JADX INFO: renamed from: e.a$a, reason: collision with other inner class name */
    public static class C0033a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ColorStateList f2610a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Configuration f2611b;

        public C0033a(ColorStateList colorStateList, Configuration configuration) {
            this.f2610a = colorStateList;
            this.f2611b = configuration;
        }
    }

    public static ColorStateList a(Context context, int i3) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        C0033a c0033a;
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getColorStateList(i3);
        }
        synchronized (c) {
            SparseArray<C0033a> sparseArray = f2609b.get(context);
            colorStateListA = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (c0033a = sparseArray.get(i3)) == null) {
                colorStateList = null;
            } else if (c0033a.f2611b.equals(context.getResources().getConfiguration())) {
                colorStateList = c0033a.f2610a;
            } else {
                sparseArray.remove(i3);
                colorStateList = null;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        Resources resources = context.getResources();
        ThreadLocal<TypedValue> threadLocal = f2608a;
        TypedValue typedValue = threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i3, typedValue, true);
        int i5 = typedValue.type;
        if (!(i5 >= 28 && i5 <= 31)) {
            Resources resources2 = context.getResources();
            try {
                colorStateListA = y.a.a(resources2, resources2.getXml(i3), context.getTheme());
            } catch (Exception e5) {
                Log.e("AppCompatResources", "Failed to inflate ColorStateList, leaving it to the framework", e5);
            }
        }
        if (colorStateListA == null) {
            Object obj = x.a.f4239a;
            return Build.VERSION.SDK_INT >= 23 ? context.getColorStateList(i3) : context.getResources().getColorStateList(i3);
        }
        synchronized (c) {
            WeakHashMap<Context, SparseArray<C0033a>> weakHashMap = f2609b;
            SparseArray<C0033a> sparseArray2 = weakHashMap.get(context);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray<>();
                weakHashMap.put(context, sparseArray2);
            }
            sparseArray2.append(i3, new C0033a(colorStateListA, context.getResources().getConfiguration()));
        }
        return colorStateListA;
    }

    public static Drawable b(Context context, int i3) {
        return p0.d().f(context, i3);
    }
}
