package i1;

import a1.j;
import android.content.Context;
import android.net.Uri;
import c1.a;
import h1.m;
import h1.n;
import h1.q;
import java.io.InputStream;
import k1.t;

/* JADX INFO: loaded from: classes.dex */
public class d implements m<Uri, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3187a;

    public static class a implements n<Uri, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f3188a;

        public a(Context context) {
            this.f3188a = context;
        }

        @Override // h1.n
        public m<Uri, InputStream> b(q qVar) {
            return new d(this.f3188a);
        }
    }

    public d(Context context) {
        this.f3187a = context.getApplicationContext();
    }

    @Override // h1.m
    public m.a<InputStream> a(Uri uri, int i3, int i5, j jVar) {
        Uri uri2 = uri;
        if (s.d.P(i3, i5)) {
            Long l = (Long) jVar.c(t.f3350d);
            if (l != null && l.longValue() == -1) {
                w1.b bVar = new w1.b(uri2);
                Context context = this.f3187a;
                return new m.a<>(bVar, c1.a.e(context, uri2, new a.b(context.getContentResolver())));
            }
        }
        return null;
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return s.d.O(uri2) && uri2.getPathSegments().contains("video");
    }
}
