package h1;

import android.content.res.AssetManager;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import h1.m;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class a<Data> implements m<Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AssetManager f3083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC0053a<Data> f3084b;

    /* JADX INFO: renamed from: h1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0053a<Data> {
        b1.c<Data> a(AssetManager assetManager, String str);
    }

    public static class b implements n<Uri, ParcelFileDescriptor>, InterfaceC0053a<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f3085a;

        public b(AssetManager assetManager) {
            this.f3085a = assetManager;
        }

        @Override // h1.a.InterfaceC0053a
        public b1.c<ParcelFileDescriptor> a(AssetManager assetManager, String str) {
            return new b1.g(assetManager, str, 0);
        }

        @Override // h1.n
        public m<Uri, ParcelFileDescriptor> b(q qVar) {
            return new a(this.f3085a, this);
        }
    }

    public static class c implements n<Uri, InputStream>, InterfaceC0053a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AssetManager f3086a;

        public c(AssetManager assetManager) {
            this.f3086a = assetManager;
        }

        @Override // h1.a.InterfaceC0053a
        public b1.c<InputStream> a(AssetManager assetManager, String str) {
            return new b1.g(assetManager, str, 1);
        }

        @Override // h1.n
        public m<Uri, InputStream> b(q qVar) {
            return new a(this.f3086a, this);
        }
    }

    public a(AssetManager assetManager, InterfaceC0053a<Data> interfaceC0053a) {
        this.f3083a = assetManager;
        this.f3084b = interfaceC0053a;
    }

    @Override // h1.m
    public m.a a(Uri uri, int i3, int i5, a1.j jVar) {
        Uri uri2 = uri;
        return new m.a(new w1.b(uri2), this.f3084b.a(this.f3083a, uri2.toString().substring(22)));
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        Uri uri2 = uri;
        return "file".equals(uri2.getScheme()) && !uri2.getPathSegments().isEmpty() && "android_asset".equals(uri2.getPathSegments().get(0));
    }
}
