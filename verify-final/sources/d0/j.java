package d0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n.e<String, Typeface> f2424a = new n.e<>(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ExecutorService f2425b;
    public static final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n.g<String, ArrayList<f0.a<a>>> f2426d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Typeface f2427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2428b;

        public a(int i3) {
            this.f2427a = null;
            this.f2428b = i3;
        }

        @SuppressLint({"WrongConstant"})
        public a(Typeface typeface) {
            this.f2427a = typeface;
            this.f2428b = 0;
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new m("fonts-androidx", 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f2425b = threadPoolExecutor;
        c = new Object();
        f2426d = new n.g<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a a(String str, Context context, e eVar, int i3) {
        int i5;
        Typeface typefaceA = f2424a.a(str);
        if (typefaceA != null) {
            return new a(typefaceA);
        }
        try {
            k kVarA = d.a(context, eVar, null);
            int i6 = kVarA.f2429a;
            int i7 = 1;
            if (i6 != 0) {
                i5 = i6 != 1 ? -3 : -2;
            } else {
                l[] lVarArr = kVarA.f2430b;
                if (lVarArr == null || lVarArr.length == 0) {
                    i5 = i7;
                } else {
                    for (l lVar : lVarArr) {
                        int i8 = lVar.f2434e;
                        if (i8 != 0) {
                            if (i8 >= 0) {
                                i5 = i8;
                            }
                        }
                    }
                    i7 = 0;
                    i5 = i7;
                }
            }
            if (i5 != 0) {
                return new a(i5);
            }
            Typeface typefaceB = z.d.f4579a.b(context, null, kVarA.f2430b, i3);
            if (typefaceB == null) {
                return new a(-3);
            }
            f2424a.b(str, typefaceB);
            return new a(typefaceB);
        } catch (PackageManager.NameNotFoundException unused) {
            return new a(-1);
        }
    }
}
