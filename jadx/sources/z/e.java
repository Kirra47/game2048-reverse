package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import d0.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import y.c;

/* JADX INFO: loaded from: classes.dex */
public class e extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Class<?> f4567b = null;
    public static Constructor<?> c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Method f4568d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Method f4569e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f4570f = false;

    public static boolean f(Object obj, String str, int i3, boolean z4) throws NoSuchMethodException {
        g();
        try {
            return ((Boolean) f4568d.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static void g() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f4570f) {
            return;
        }
        f4570f = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi21Impl", e5.getClass().getName(), e5);
            method = null;
            cls = null;
            method2 = null;
        }
        c = constructor;
        f4567b = cls;
        f4568d = method2;
        f4569e = method;
    }

    @Override // z.j
    public Typeface a(Context context, c.b bVar, Resources resources, int i3) throws NoSuchMethodException {
        g();
        try {
            Object objNewInstance = c.newInstance(new Object[0]);
            for (c.C0092c c0092c : bVar.f4470a) {
                File fileC = k.c(context);
                if (fileC == null) {
                    return null;
                }
                try {
                    if (!k.a(fileC, resources, c0092c.f4475f)) {
                        return null;
                    }
                    if (!f(objNewInstance, fileC.getPath(), c0092c.f4472b, c0092c.c)) {
                        return null;
                    }
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileC.delete();
                }
            }
            g();
            try {
                Object objNewInstance2 = Array.newInstance(f4567b, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f4569e.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e5) {
                throw new RuntimeException(e5);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e6) {
            throw new RuntimeException(e6);
        }
    }

    @Override // z.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        String str;
        if (lVarArr.length < 1) {
            return null;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(e(lVarArr, i3).f2417a, "r", cancellationSignal);
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                }
                return null;
            }
            try {
                try {
                    str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                } finally {
                }
            } catch (ErrnoException unused) {
            }
            File file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
            if (file != null && file.canRead()) {
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceCreateFromFile;
            }
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                Typeface typefaceC = c(context, fileInputStream);
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return typefaceC;
            } finally {
            }
        } catch (IOException unused2) {
            return null;
        }
    }
}
