package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import com.magicalstory.game2048.R;
import java.util.HashSet;
import java.util.Objects;
import r0.a;
import r0.b;
import r0.c;

/* JADX INFO: loaded from: classes.dex */
public final class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            throw new c("Context cannot be null");
        }
        if (a.f3787d == null) {
            synchronized (a.f3788e) {
                if (a.f3787d == null) {
                    a.f3787d = new a(context);
                }
            }
        }
        a aVar = a.f3787d;
        Objects.requireNonNull(aVar);
        try {
            try {
                Trace.beginSection("Startup");
                Bundle bundle = aVar.c.getPackageManager().getProviderInfo(new ComponentName(aVar.c.getPackageName(), InitializationProvider.class.getName()), 128).metaData;
                String string = aVar.c.getString(R.string.androidx_startup);
                if (bundle != null) {
                    HashSet hashSet = new HashSet();
                    for (String str : bundle.keySet()) {
                        if (string.equals(bundle.getString(str, null))) {
                            Class<?> cls = Class.forName(str);
                            if (b.class.isAssignableFrom(cls)) {
                                aVar.f3790b.add((Class<? extends b<?>>) cls);
                                aVar.a(cls, hashSet);
                            }
                        }
                    }
                }
                Trace.endSection();
                return true;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException e5) {
            throw new c(e5);
        }
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
