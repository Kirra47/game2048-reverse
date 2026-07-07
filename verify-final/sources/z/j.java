package z;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import d0.l;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import y.c;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SuppressLint({"BanConcurrentHashMap"})
    public ConcurrentHashMap<Long, c.b> f4593a = new ConcurrentHashMap<>();

    public Typeface a(Context context, c.b bVar, Resources resources, int i3) {
        throw null;
    }

    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        throw null;
    }

    public Typeface c(Context context, InputStream inputStream) {
        File fileC = k.c(context);
        if (fileC == null) {
            return null;
        }
        try {
            if (k.b(fileC, inputStream)) {
                return Typeface.createFromFile(fileC.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileC.delete();
        }
    }

    public Typeface d(Context context, Resources resources, int i3, String str, int i5) {
        File fileC = k.c(context);
        if (fileC == null) {
            return null;
        }
        try {
            if (k.a(fileC, resources, i3)) {
                return Typeface.createFromFile(fileC.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileC.delete();
        }
    }

    public l e(l[] lVarArr, int i3) {
        int i5 = (i3 & 1) == 0 ? 400 : 700;
        boolean z4 = (i3 & 2) != 0;
        l lVar = null;
        int i6 = Integer.MAX_VALUE;
        for (l lVar2 : lVarArr) {
            int iAbs = (Math.abs(lVar2.c - i5) * 2) + (lVar2.f2433d == z4 ? 0 : 1);
            if (lVar == null || i6 > iAbs) {
                lVar = lVar2;
                i6 = iAbs;
            }
        }
        return lVar;
    }
}
