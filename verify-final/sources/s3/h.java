package s3;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static Object a(Object obj, int i3) {
        if (obj != null) {
            boolean z4 = false;
            if (obj instanceof m3.a) {
                if ((obj instanceof b ? ((b) obj).c() : obj instanceof r3.a ? 0 : obj instanceof r3.b ? 1 : obj instanceof r3.c ? 2 : -1) == i3) {
                    z4 = true;
                }
            }
            if (!z4) {
                b(obj, "kotlin.jvm.functions.Function" + i3);
                throw null;
            }
        }
        return obj;
    }

    public static void b(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(androidx.activity.result.a.j(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        s.d.Z(classCastException, h.class.getName());
        throw classCastException;
    }
}
