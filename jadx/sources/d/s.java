package d;

import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f2352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2353b;
    public static Class<?> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f2355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2356f;
    public static Field g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f2357h;

    public static void a(Object obj) {
        if (!f2354d) {
            try {
                c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e5) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e5);
            }
            f2354d = true;
        }
        Class<?> cls = c;
        if (cls == null) {
            return;
        }
        if (!f2356f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f2355e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e6);
            }
            f2356f = true;
        }
        Field field = f2355e;
        if (field == null) {
            return;
        }
        LongSparseArray longSparseArray = null;
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException e7) {
            Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e7);
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}
