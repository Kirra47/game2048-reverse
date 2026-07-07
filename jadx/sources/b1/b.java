package b1;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import b1.c;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> implements c<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1530f;
    public final AssetManager g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T f1531h;

    public b(AssetManager assetManager, String str) {
        this.g = assetManager;
        this.f1530f = str;
    }

    @Override // b1.c
    public void b() {
        T t = this.f1531h;
        if (t == null) {
            return;
        }
        try {
            switch (((g) this).f1538i) {
                case 0:
                    ((ParcelFileDescriptor) t).close();
                    break;
                default:
                    ((InputStream) t).close();
                    break;
            }
        } catch (IOException unused) {
        }
    }

    @Override // b1.c
    public void c(x0.f fVar, c.a<? super T> aVar) {
        T t;
        try {
            AssetManager assetManager = this.g;
            String str = this.f1530f;
            switch (((g) this).f1538i) {
                case 0:
                    t = (T) assetManager.openFd(str).getParcelFileDescriptor();
                    break;
                default:
                    t = (T) assetManager.open(str);
                    break;
            }
            this.f1531h = t;
            aVar.f(t);
        } catch (IOException e5) {
            if (Log.isLoggable("AssetPathFetcher", 3)) {
                Log.d("AssetPathFetcher", "Failed to load data from asset manager", e5);
            }
            aVar.e(e5);
        }
    }

    @Override // b1.c
    public void cancel() {
    }

    @Override // b1.c
    public a1.a d() {
        return a1.a.LOCAL;
    }
}
