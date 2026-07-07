package h1;

import android.net.Uri;
import h1.m;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class v<Data> implements m<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f3151b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<f, Data> f3152a;

    public static class a implements n<Uri, InputStream> {
        @Override // h1.n
        public m<Uri, InputStream> b(q qVar) {
            return new v(qVar.b(f.class, InputStream.class));
        }
    }

    public v(m<f, Data> mVar) {
        this.f3152a = mVar;
    }

    @Override // h1.m
    public m.a a(Uri uri, int i3, int i5, a1.j jVar) {
        return this.f3152a.a(new f(uri.toString()), i3, i5, jVar);
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        return f3151b.contains(uri.getScheme());
    }
}
