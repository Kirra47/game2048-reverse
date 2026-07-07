package i1;

import a1.j;
import android.content.Context;
import android.net.Uri;
import c1.a;
import h1.m;
import h1.n;
import h1.q;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class c implements m<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3199a;

    public static class a implements n<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f3200a;

        public a(Context context) {
            this.f3200a = context;
        }

        @Override // h1.n
        public m<Uri, InputStream> b(q qVar) {
            return new c(this.f3200a);
        }
    }

    public c(Context context) {
        this.f3199a = context.getApplicationContext();
    }

    @Override // h1.m
    public m.a<InputStream> a(Uri uri, int i3, int i5, j jVar) {
        Uri uri2 = uri;
        if (!s.d.P(i3, i5)) {
            return null;
        }
        w1.b bVar = new w1.b(uri2);
        Context context = this.f3199a;
        return new m.a<>(bVar, c1.a.e(context, uri2, new a.C0013a(context.getContentResolver())));
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return s.d.O(uri2) && !uri2.getPathSegments().contains("video");
    }
}
