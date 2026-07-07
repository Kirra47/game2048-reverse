package z;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import d0.j;
import d0.n;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import y.c;
import y.e;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f4565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n.e<String, Typeface> f4566b;

    public static class a extends v2.e {
        public e.a T;

        public a(e.a aVar) {
            this.T = aVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    static {
        j eVar;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            eVar = new i();
        } else if (i3 >= 28) {
            eVar = new h();
        } else if (i3 >= 26) {
            eVar = new g();
        } else if (i3 < 24) {
            eVar = new e();
        } else {
            Method method = f.f4572d;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                eVar = new f();
            }
        }
        f4565a = eVar;
        f4566b = new n.e<>(16);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, c.a aVar, Resources resources, int i3, int i5, e.a aVar2, Handler handler, boolean z4) {
        Typeface typefaceA;
        Typeface typefaceCreate;
        if (aVar instanceof c.d) {
            c.d dVar = (c.d) aVar;
            String str = dVar.f4478d;
            typefaceA = null;
            boolean z5 = false;
            if (str == null || str.isEmpty()) {
                typefaceCreate = null;
                if (typefaceCreate == null) {
                    if (aVar2 != null) {
                        aVar2.b(typefaceCreate, handler);
                    }
                    return typefaceCreate;
                }
                if (!z4 ? aVar2 == null : dVar.c == 0) {
                    z5 = true;
                }
                int i6 = z4 ? dVar.f4477b : -1;
                Handler handlerC = e.a.c(handler);
                a aVar3 = new a(aVar2);
                d0.e eVar = dVar.f4476a;
                d0.c cVar = new d0.c(aVar3, handlerC);
                if (z5) {
                    n.e<String, Typeface> eVar2 = d0.j.f2410a;
                    String str2 = eVar.f2401e + "-" + i5;
                    Typeface typefaceA2 = d0.j.f2410a.a(str2);
                    if (typefaceA2 != null) {
                        handlerC.post(new d0.a(cVar, aVar3, typefaceA2));
                        typefaceA = typefaceA2;
                    } else if (i6 == -1) {
                        j.a aVarA = d0.j.a(str2, context, eVar, i5);
                        cVar.a(aVarA);
                        typefaceA = aVarA.f2413a;
                    } else {
                        try {
                            try {
                                try {
                                    j.a aVar4 = (j.a) d0.j.f2411b.submit(new d0.f(str2, context, eVar, i5)).get(i6, TimeUnit.MILLISECONDS);
                                    cVar.a(aVar4);
                                    typefaceA = aVar4.f2413a;
                                } catch (ExecutionException e5) {
                                    throw new RuntimeException(e5);
                                }
                            } catch (InterruptedException e6) {
                                throw e6;
                            } catch (TimeoutException unused) {
                                throw new InterruptedException("timeout");
                            }
                        } catch (InterruptedException unused2) {
                            cVar.f2396b.post(new d0.b(cVar, cVar.f2395a, -3));
                        }
                    }
                } else {
                    n.e<String, Typeface> eVar3 = d0.j.f2410a;
                    String str3 = eVar.f2401e + "-" + i5;
                    Typeface typefaceA3 = d0.j.f2410a.a(str3);
                    if (typefaceA3 != null) {
                        handlerC.post(new d0.a(cVar, aVar3, typefaceA3));
                        typefaceA = typefaceA3;
                    } else {
                        d0.g gVar = new d0.g(cVar);
                        synchronized (d0.j.c) {
                            n.g<String, ArrayList<f0.a<j.a>>> gVar2 = d0.j.f2412d;
                            ArrayList<f0.a<j.a>> orDefault = gVar2.getOrDefault(str3, null);
                            if (orDefault != null) {
                                orDefault.add(gVar);
                            } else {
                                ArrayList<f0.a<j.a>> arrayList = new ArrayList<>();
                                arrayList.add(gVar);
                                gVar2.put(str3, arrayList);
                                ((ThreadPoolExecutor) d0.j.f2411b).execute(new n(Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler(), new d0.h(str3, context, eVar, i5), new d0.i(str3)));
                            }
                        }
                    }
                }
            } else {
                typefaceCreate = Typeface.create(str, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                }
                if (typefaceCreate == null) {
                }
            }
        } else {
            typefaceA = f4565a.a(context, (c.b) aVar, resources, i5);
            if (aVar2 != null) {
                if (typefaceA != null) {
                    aVar2.b(typefaceA, handler);
                } else {
                    aVar2.a(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f4566b.b(c(resources, i3, i5), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface b(Context context, Resources resources, int i3, String str, int i5) {
        Typeface typefaceD = f4565a.d(context, resources, i3, str, i5);
        if (typefaceD != null) {
            f4566b.b(c(resources, i3, i5), typefaceD);
        }
        return typefaceD;
    }

    public static String c(Resources resources, int i3, int i5) {
        return resources.getResourcePackageName(i3) + "-" + i3 + "-" + i5;
    }
}
