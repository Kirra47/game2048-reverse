package p3;

import s.d;
import w3.j;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3574a;

    /* JADX WARN: Removed duplicated region for block: B:44:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        int i3;
        a aVar;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            int iC0 = j.C0(property, '.', 0, false, 6);
            try {
                if (iC0 < 0) {
                    i3 = Integer.parseInt(property) * 65536;
                } else {
                    int i5 = iC0 + 1;
                    int iC02 = j.C0(property, '.', i5, false, 4);
                    if (iC02 < 0) {
                        iC02 = property.length();
                    }
                    String strSubstring = property.substring(0, iC0);
                    d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    String strSubstring2 = property.substring(i5, iC02);
                    d.y(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    i3 = Integer.parseInt(strSubstring2) + (Integer.parseInt(strSubstring) * 65536);
                }
            } catch (NumberFormatException unused) {
                i3 = 65542;
            }
        } else {
            i3 = 65542;
        }
        if (i3 >= 65544) {
            try {
                try {
                    Object objNewInstance = Class.forName("kotlin.internal.jdk8.JDK8PlatformImplementations").newInstance();
                    d.y(objNewInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
                    try {
                        aVar = (a) objNewInstance;
                    } catch (ClassCastException e5) {
                        Throwable thInitCause = new ClassCastException("Instance classloader: " + objNewInstance.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e5);
                        d.y(thInitCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw thInitCause;
                    }
                } catch (ClassNotFoundException unused2) {
                    if (i3 < 65543) {
                    }
                }
            } catch (ClassNotFoundException unused3) {
                Object objNewInstance2 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                d.y(objNewInstance2, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    aVar = (a) objNewInstance2;
                } catch (ClassCastException e6) {
                    Throwable thInitCause2 = new ClassCastException("Instance classloader: " + objNewInstance2.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e6);
                    d.y(thInitCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw thInitCause2;
                }
            }
        } else if (i3 < 65543) {
            try {
                try {
                    Object objNewInstance3 = q3.a.class.newInstance();
                    d.y(objNewInstance3, "Class.forName(\"kotlin.in…entations\").newInstance()");
                    try {
                        aVar = (a) objNewInstance3;
                    } catch (ClassCastException e7) {
                        Throwable thInitCause3 = new ClassCastException("Instance classloader: " + objNewInstance3.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e7);
                        d.y(thInitCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw thInitCause3;
                    }
                } catch (ClassNotFoundException unused4) {
                    aVar = new a();
                }
            } catch (ClassNotFoundException unused5) {
                Object objNewInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                d.y(objNewInstance4, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    aVar = (a) objNewInstance4;
                } catch (ClassCastException e8) {
                    Throwable thInitCause4 = new ClassCastException("Instance classloader: " + objNewInstance4.getClass().getClassLoader() + ", base type classloader: " + a.class.getClassLoader()).initCause(e8);
                    d.y(thInitCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw thInitCause4;
                }
            }
        } else {
            aVar = new a();
        }
        f3574a = aVar;
    }
}
