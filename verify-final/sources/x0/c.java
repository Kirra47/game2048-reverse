package x0;

import android.content.ComponentCallbacks2;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.appcompat.widget.y;
import androidx.fragment.app.h0;
import b1.i;
import d.r;
import d1.k;
import f1.j;
import g1.a;
import h1.a;
import h1.b;
import h1.c;
import h1.d;
import h1.e;
import h1.j;
import h1.r;
import h1.s;
import h1.t;
import h1.u;
import h1.v;
import i1.a;
import i1.b;
import i1.c;
import i1.d;
import i1.e;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k1.q;
import k1.s;
import k1.t;
import l1.a;

/* JADX INFO: loaded from: classes.dex */
public class c implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static volatile c f4240n;
    public static volatile boolean o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e1.d f4241f;
    public final f1.i g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f4242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f4243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e1.b f4244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q1.j f4245k;
    public final q1.c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List<i> f4246m = new ArrayList();

    public c(Context context, k kVar, f1.i iVar, e1.d dVar, e1.b bVar, q1.j jVar, q1.c cVar, int i3, t1.d dVar2, Map<Class<?>, j<?, ?>> map) {
        this.f4241f = dVar;
        this.f4244j = bVar;
        this.g = iVar;
        this.f4245k = jVar;
        this.l = cVar;
        new Handler(Looper.getMainLooper());
        Resources resources = context.getResources();
        g gVar = new g();
        this.f4243i = gVar;
        k1.h hVar = new k1.h();
        r rVar = gVar.g;
        synchronized (rVar) {
            ((List) rVar.g).add(hVar);
        }
        k1.j jVar2 = new k1.j(gVar.e(), resources.getDisplayMetrics(), dVar, bVar);
        o1.a aVar = new o1.a(context, gVar.e(), dVar, bVar);
        t tVar = new t(dVar, new t.f());
        k1.e eVar = new k1.e(jVar2, 0);
        q qVar = new q(jVar2, bVar);
        m1.d dVar3 = new m1.d(context);
        r.c cVar2 = new r.c(resources);
        r.d dVar4 = new r.d(resources);
        r.b bVar2 = new r.b(resources);
        r.a aVar2 = new r.a(resources);
        k1.b bVar3 = new k1.b();
        p1.a aVar3 = new p1.a();
        v2.e eVar2 = new v2.e();
        ContentResolver contentResolver = context.getContentResolver();
        gVar.a(ByteBuffer.class, new v2.e());
        gVar.a(InputStream.class, new d.r(bVar));
        gVar.d("Bitmap", ByteBuffer.class, Bitmap.class, eVar);
        gVar.d("Bitmap", InputStream.class, Bitmap.class, qVar);
        gVar.d("Bitmap", ParcelFileDescriptor.class, Bitmap.class, tVar);
        gVar.d("Bitmap", AssetFileDescriptor.class, Bitmap.class, new t(dVar, new t.c(null)));
        t.a<?> aVar4 = t.a.f3144a;
        gVar.c(Bitmap.class, Bitmap.class, aVar4);
        gVar.d("Bitmap", Bitmap.class, Bitmap.class, new s());
        gVar.b(Bitmap.class, bVar3);
        gVar.d("BitmapDrawable", ByteBuffer.class, BitmapDrawable.class, new k1.a(resources, eVar));
        gVar.d("BitmapDrawable", InputStream.class, BitmapDrawable.class, new k1.a(resources, qVar));
        gVar.d("BitmapDrawable", ParcelFileDescriptor.class, BitmapDrawable.class, new k1.a(resources, tVar));
        gVar.b(BitmapDrawable.class, new y(dVar, bVar3));
        gVar.d("Gif", InputStream.class, o1.c.class, new o1.g(gVar.e(), aVar, bVar));
        gVar.d("Gif", ByteBuffer.class, o1.c.class, aVar);
        gVar.b(o1.c.class, new s.d());
        gVar.c(z0.a.class, z0.a.class, aVar4);
        int i5 = 1;
        gVar.d("Bitmap", z0.a.class, Bitmap.class, new k1.e(dVar, i5));
        gVar.d("legacy_append", Uri.class, Drawable.class, dVar3);
        gVar.d("legacy_append", Uri.class, Bitmap.class, new k1.a(dVar3, dVar));
        gVar.g(new a.C0066a());
        gVar.c(File.class, ByteBuffer.class, new c.b());
        gVar.c(File.class, InputStream.class, new e.C0056e());
        gVar.d("legacy_append", File.class, File.class, new m1.e(i5));
        gVar.c(File.class, ParcelFileDescriptor.class, new e.b());
        gVar.c(File.class, File.class, aVar4);
        gVar.g(new i.a(bVar));
        Class cls = Integer.TYPE;
        gVar.c(cls, InputStream.class, cVar2);
        gVar.c(cls, ParcelFileDescriptor.class, bVar2);
        gVar.c(Integer.class, InputStream.class, cVar2);
        gVar.c(Integer.class, ParcelFileDescriptor.class, bVar2);
        gVar.c(Integer.class, Uri.class, dVar4);
        gVar.c(cls, AssetFileDescriptor.class, aVar2);
        gVar.c(Integer.class, AssetFileDescriptor.class, aVar2);
        gVar.c(cls, Uri.class, dVar4);
        gVar.c(String.class, InputStream.class, new d.c());
        gVar.c(String.class, InputStream.class, new s.c());
        gVar.c(String.class, ParcelFileDescriptor.class, new s.b());
        gVar.c(String.class, AssetFileDescriptor.class, new s.a());
        gVar.c(Uri.class, InputStream.class, new b.a());
        gVar.c(Uri.class, InputStream.class, new a.c(context.getAssets()));
        gVar.c(Uri.class, ParcelFileDescriptor.class, new a.b(context.getAssets()));
        gVar.c(Uri.class, InputStream.class, new c.a(context));
        gVar.c(Uri.class, InputStream.class, new d.a(context));
        gVar.c(Uri.class, InputStream.class, new u.d(contentResolver));
        gVar.c(Uri.class, ParcelFileDescriptor.class, new u.b(contentResolver));
        gVar.c(Uri.class, AssetFileDescriptor.class, new u.a(contentResolver));
        gVar.c(Uri.class, InputStream.class, new v.a());
        gVar.c(URL.class, InputStream.class, new e.a());
        gVar.c(Uri.class, File.class, new j.a(context));
        gVar.c(h1.f.class, InputStream.class, new a.C0059a());
        gVar.c(byte[].class, ByteBuffer.class, new b.a());
        gVar.c(byte[].class, InputStream.class, new b.d());
        gVar.c(Uri.class, Uri.class, aVar4);
        gVar.c(Drawable.class, Drawable.class, aVar4);
        gVar.d("legacy_append", Drawable.class, Drawable.class, new m1.e(0));
        gVar.h(Bitmap.class, BitmapDrawable.class, new d.r(resources));
        gVar.h(Bitmap.class, byte[].class, aVar3);
        gVar.h(Drawable.class, byte[].class, new h0(dVar, aVar3, eVar2));
        gVar.h(o1.c.class, byte[].class, eVar2);
        this.f4242h = new e(context, bVar, gVar, new s.d(), dVar2, map, kVar, i3);
    }

    public static void a(Context context) {
        a aVar;
        if (o) {
            throw new IllegalStateException("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        }
        o = true;
        d dVar = new d();
        Context applicationContext = context.getApplicationContext();
        try {
            aVar = (a) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (ClassNotFoundException unused) {
            if (Log.isLoggable("Glide", 5)) {
                Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
            }
            aVar = null;
        } catch (IllegalAccessException e5) {
            c(e5);
            throw null;
        } catch (InstantiationException e6) {
            c(e6);
            throw null;
        } catch (NoSuchMethodException e7) {
            c(e7);
            throw null;
        } catch (InvocationTargetException e8) {
            c(e8);
            throw null;
        }
        Collections.emptyList();
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList<r1.b> arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        arrayList.add(r1.c.a(str));
                        if (Log.isLoggable("ManifestParser", 3)) {
                            Log.d("ManifestParser", "Loaded Glide module: " + str);
                        }
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            if (aVar != null && !aVar.t().isEmpty()) {
                Set<Class<?>> setT = aVar.t();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    r1.b bVar = (r1.b) it.next();
                    if (setT.contains(bVar.getClass())) {
                        if (Log.isLoggable("Glide", 3)) {
                            Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + bVar);
                        }
                        it.remove();
                    }
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                for (r1.b bVar2 : arrayList) {
                    StringBuilder sbL = androidx.activity.result.a.l("Discovered GlideModule from manifest: ");
                    sbL.append(bVar2.getClass());
                    Log.d("Glide", sbL.toString());
                }
            }
            dVar.l = null;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((r1.b) it2.next()).e(applicationContext, dVar);
            }
            if (dVar.f4251f == null) {
                int iA = g1.a.a();
                dVar.f4251f = new g1.a(new ThreadPoolExecutor(iA, iA, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0044a("source", a.b.f2988a, false)));
            }
            if (dVar.g == null) {
                dVar.g = new g1.a(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new a.ThreadFactoryC0044a("disk-cache", a.b.f2988a, true)));
            }
            if (dVar.f4256m == null) {
                dVar.f4256m = g1.a.b();
            }
            if (dVar.f4253i == null) {
                dVar.f4253i = new f1.j(new j.a(applicationContext));
            }
            if (dVar.f4254j == null) {
                dVar.f4254j = new q1.e();
            }
            if (dVar.c == null) {
                int i3 = dVar.f4253i.f2858a;
                if (i3 > 0) {
                    dVar.c = new e1.i(i3);
                } else {
                    dVar.c = new e1.e();
                }
            }
            if (dVar.f4249d == null) {
                dVar.f4249d = new e1.h(dVar.f4253i.f2860d);
            }
            if (dVar.f4250e == null) {
                dVar.f4250e = new f1.h(dVar.f4253i.f2859b);
            }
            if (dVar.f4252h == null) {
                dVar.f4252h = new f1.g(applicationContext);
            }
            if (dVar.f4248b == null) {
                dVar.f4248b = new k(dVar.f4250e, dVar.f4252h, dVar.g, dVar.f4251f, new g1.a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, g1.a.f2982b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new a.ThreadFactoryC0044a("source-unlimited", a.b.f2988a, false))), g1.a.b(), false);
            }
            q1.j jVar = new q1.j(dVar.l);
            k kVar = dVar.f4248b;
            f1.i iVar = dVar.f4250e;
            e1.d dVar2 = dVar.c;
            e1.b bVar3 = dVar.f4249d;
            q1.c cVar = dVar.f4254j;
            t1.d dVar3 = dVar.f4255k;
            dVar3.f3963y = true;
            c cVar2 = new c(applicationContext, kVar, iVar, dVar2, bVar3, jVar, cVar, 4, dVar3, dVar.f4247a);
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((r1.b) it3.next()).f(applicationContext, cVar2, cVar2.f4243i);
            }
            applicationContext.registerComponentCallbacks(cVar2);
            f4240n = cVar2;
            o = false;
        } catch (PackageManager.NameNotFoundException e9) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e9);
        }
    }

    public static c b(Context context) {
        if (f4240n == null) {
            synchronized (c.class) {
                if (f4240n == null) {
                    a(context);
                }
            }
        }
        return f4240n;
    }

    public static void c(Exception exc) {
        throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", exc);
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        x1.h.a();
        ((x1.e) this.g).e(0L);
        this.f4241f.b();
        this.f4244j.b();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i3) {
        long j3;
        x1.h.a();
        f1.h hVar = (f1.h) this.g;
        Objects.requireNonNull(hVar);
        if (i3 >= 40) {
            hVar.e(0L);
        } else if (i3 >= 20) {
            synchronized (hVar) {
                j3 = hVar.f4306b;
            }
            hVar.e(j3 / 2);
        }
        this.f4241f.a(i3);
        this.f4244j.a(i3);
    }
}
