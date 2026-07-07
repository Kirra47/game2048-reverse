package d;

import android.util.Log;
import android.util.LongSparseArray;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Field f2366a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f2367b;
    public static Class<?> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f2368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f2369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f2370f;
    public static Field g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f2371h;

    public static void a(Object obj) {
        if (!f2368d) {
            try {
                c = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException e5) {
                Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e5);
            }
            f2368d = true;
        }
        Class<?> cls = c;
        if (cls == null) {
            return;
        }
        if (!f2370f) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f2369e = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e6) {
                Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e6);
            }
            f2370f = true;
        }
        Field field = f2369e;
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
