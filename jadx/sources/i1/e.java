package i1;

import a1.j;
import h1.f;
import h1.m;
import h1.n;
import h1.q;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class e implements m<URL, InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<f, InputStream> f3189a;

    public static class a implements n<URL, InputStream> {
        @Override // h1.n
        public m<URL, InputStream> b(q qVar) {
            return new e(qVar.b(f.class, InputStream.class));
        }
    }

    public e(m<f, InputStream> mVar) {
        this.f3189a = mVar;
    }

    @Override // h1.m
    public m.a<InputStream> a(URL url, int i3, int i5, j jVar) {
        return this.f3189a.a(new f(url), i3, i5, jVar);
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(URL url) {
        return true;
    }
}
