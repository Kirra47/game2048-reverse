package i1;

import a1.j;
import android.net.Uri;
import h1.f;
import h1.m;
import h1.n;
import h1.q;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class b implements m<Uri, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f3183b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<f, InputStream> f3184a;

    public static class a implements n<Uri, InputStream> {
        @Override // h1.n
        public m<Uri, InputStream> b(q qVar) {
            return new b(qVar.b(f.class, InputStream.class));
        }
    }

    public b(m<f, InputStream> mVar) {
        this.f3184a = mVar;
    }

    @Override // h1.m
    public m.a<InputStream> a(Uri uri, int i3, int i5, j jVar) {
        return this.f3184a.a(new f(uri.toString()), i3, i5, jVar);
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        return f3183b.contains(uri.getScheme());
    }
}
