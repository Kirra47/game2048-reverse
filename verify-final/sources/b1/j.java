package b1;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import b1.c;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class j<T> implements c<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f1546f;
    public final ContentResolver g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T f1547h;

    public j(ContentResolver contentResolver, Uri uri) {
        this.g = contentResolver;
        this.f1546f = uri;
    }

    @Override // b1.c
    public void b() {
        T t = this.f1547h;
        if (t != null) {
            try {
                e(t);
            } catch (IOException unused) {
            }
        }
    }

    @Override // b1.c
    public final void c(x0.f fVar, c.a<? super T> aVar) {
        try {
            T tF = f(this.f1546f, this.g);
            this.f1547h = tF;
            aVar.f(tF);
        } catch (FileNotFoundException e5) {
            if (Log.isLoggable("LocalUriFetcher", 3)) {
                Log.d("LocalUriFetcher", "Failed to open Uri", e5);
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

    public abstract void e(T t);

    public abstract T f(Uri uri, ContentResolver contentResolver);
}
