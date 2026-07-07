package z;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import d0.l;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import y.c;

/* JADX INFO: loaded from: classes.dex */
public class g extends e {
    public final Class<?> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Constructor<?> f4588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Method f4589i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Method f4590j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Method f4591k;
    public final Method l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Method f4592m;

    public g() throws NoSuchMethodException {
        Method methodP;
        Method method;
        Constructor<?> constructor;
        Method methodN;
        Method methodO;
        Method method2;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(new Class[0]);
            methodN = n(cls2);
            methodO = o(cls2);
            method2 = cls2.getMethod("freeze", new Class[0]);
            method = cls2.getMethod("abortCreation", new Class[0]);
            methodP = p(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            StringBuilder sbL = androidx.activity.result.a.l("Unable to collect necessary methods for class ");
            sbL.append(e5.getClass().getName());
            Log.e("TypefaceCompatApi26Impl", sbL.toString(), e5);
            methodP = null;
            method = null;
            constructor = null;
            methodN = null;
            methodO = null;
            method2 = null;
        }
        this.g = cls;
        this.f4588h = constructor;
        this.f4589i = methodN;
        this.f4590j = methodO;
        this.f4591k = method2;
        this.l = method;
        this.f4592m = methodP;
    }

    private Object m() {
        try {
            return this.f4588h.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // z.e, z.j
    public Typeface a(Context context, c.b bVar, Resources resources, int i3) {
        if (!l()) {
            return super.a(context, bVar, resources, i3);
        }
        Object objM = m();
        if (objM == null) {
            return null;
        }
        for (c.C0092c c0092c : bVar.f4484a) {
            if (!i(context, objM, c0092c.f4485a, c0092c.f4488e, c0092c.f4486b, c0092c.c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c0092c.f4487d))) {
                h(objM);
                return null;
            }
        }
        if (k(objM)) {
            return j(objM);
        }
        return null;
    }

    @Override // z.e, z.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        Typeface typefaceJ;
        boolean zBooleanValue;
        if (lVarArr.length < 1) {
            return null;
        }
        if (!l()) {
            l lVarE = e(lVarArr, i3);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(lVarE.f2431a, "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(lVarE.c).setItalic(lVarE.f2433d).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap map = new HashMap();
        for (l lVar : lVarArr) {
            if (lVar.f2434e == 0) {
                Uri uri = lVar.f2431a;
                if (!map.containsKey(uri)) {
                    map.put(uri, k.d(context, cancellationSignal, uri));
                }
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
        Object objM = m();
        if (objM == null) {
            return null;
        }
        boolean z4 = false;
        for (l lVar2 : lVarArr) {
            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(lVar2.f2431a);
            if (byteBuffer != null) {
                try {
                    zBooleanValue = ((Boolean) this.f4590j.invoke(objM, byteBuffer, Integer.valueOf(lVar2.f2432b), null, Integer.valueOf(lVar2.c), Integer.valueOf(lVar2.f2433d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    h(objM);
                    return null;
                }
                z4 = true;
            }
        }
        if (!z4) {
            h(objM);
            return null;
        }
        if (k(objM) && (typefaceJ = j(objM)) != null) {
            return Typeface.create(typefaceJ, i3);
        }
        return null;
    }

    @Override // z.j
    public Typeface d(Context context, Resources resources, int i3, String str, int i5) {
        if (!l()) {
            return super.d(context, resources, i3, str, i5);
        }
        Object objM = m();
        if (objM == null) {
            return null;
        }
        if (!i(context, objM, str, 0, -1, -1, null)) {
            h(objM);
            return null;
        }
        if (k(objM)) {
            return j(objM);
        }
        return null;
    }

    public final void h(Object obj) {
        try {
            this.l.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean i(Context context, Object obj, String str, int i3, int i5, int i6, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f4589i.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i5), Integer.valueOf(i6), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface j(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.g, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f4592m.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean k(Object obj) {
        try {
            return ((Boolean) this.f4591k.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean l() {
        if (this.f4589i == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f4589i != null;
    }

    public Method n(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public Method o(Class<?> cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    public Method p(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
