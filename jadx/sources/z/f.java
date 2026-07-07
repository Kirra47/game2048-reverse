package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import d0.l;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import y.c;

/* JADX INFO: loaded from: classes.dex */
public class f extends j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Class<?> f4571b;
    public static final Constructor<?> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f4572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f4573e;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(new Class[0]);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi24Impl", e5.getClass().getName(), e5);
            cls = null;
            method = null;
            method2 = null;
        }
        c = constructor;
        f4571b = cls;
        f4572d = method2;
        f4573e = method;
    }

    public static boolean f(Object obj, ByteBuffer byteBuffer, int i3, int i5, boolean z4) {
        try {
            return ((Boolean) f4572d.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i5), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface g(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(f4571b, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f4573e.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // z.j
    public Typeface a(Context context, c.b bVar, Resources resources, int i3) {
        Object objNewInstance;
        MappedByteBuffer map;
        FileInputStream fileInputStream;
        try {
            objNewInstance = c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        for (c.C0092c c0092c : bVar.f4470a) {
            int i5 = c0092c.f4475f;
            File fileC = k.c(context);
            if (fileC == null) {
                map = null;
            } else {
                try {
                    if (k.a(fileC, resources, i5)) {
                        try {
                            fileInputStream = new FileInputStream(fileC);
                        } catch (IOException unused2) {
                            map = null;
                        }
                        try {
                            FileChannel channel = fileInputStream.getChannel();
                            map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                            fileInputStream.close();
                        } finally {
                        }
                    } else {
                        map = null;
                    }
                } finally {
                    fileC.delete();
                }
            }
            if (map == null || !f(objNewInstance, map, c0092c.f4474e, c0092c.f4472b, c0092c.c)) {
                return null;
            }
        }
        return g(objNewInstance);
    }

    @Override // z.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        Object objNewInstance;
        try {
            objNewInstance = c.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance == null) {
            return null;
        }
        n.g gVar = new n.g();
        for (l lVar : lVarArr) {
            Uri uri = lVar.f2417a;
            ByteBuffer byteBufferD = (ByteBuffer) gVar.get(uri);
            if (byteBufferD == null) {
                byteBufferD = k.d(context, cancellationSignal, uri);
                gVar.put(uri, byteBufferD);
            }
            if (byteBufferD == null || !f(objNewInstance, byteBufferD, lVar.f2418b, lVar.c, lVar.f2419d)) {
                return null;
            }
        }
        Typeface typefaceG = g(objNewInstance);
        if (typefaceG == null) {
            return null;
        }
        return Typeface.create(typefaceG, i3);
    }
}
