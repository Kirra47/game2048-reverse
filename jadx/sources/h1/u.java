package h1;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import h1.m;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class u<Data> implements m<Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<String> f3132b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", "content")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c<Data> f3133a;

    public static final class a implements n<Uri, AssetFileDescriptor>, c<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f3134a;

        public a(ContentResolver contentResolver) {
            this.f3134a = contentResolver;
        }

        @Override // h1.u.c
        public b1.c<AssetFileDescriptor> a(Uri uri) {
            return new b1.a(this.f3134a, uri, 0);
        }

        @Override // h1.n
        public m<Uri, AssetFileDescriptor> b(q qVar) {
            return new u(this);
        }
    }

    public static class b implements n<Uri, ParcelFileDescriptor>, c<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f3135a;

        public b(ContentResolver contentResolver) {
            this.f3135a = contentResolver;
        }

        @Override // h1.u.c
        public b1.c<ParcelFileDescriptor> a(Uri uri) {
            return new b1.a(this.f3135a, uri, 1);
        }

        @Override // h1.n
        public m<Uri, ParcelFileDescriptor> b(q qVar) {
            return new u(this);
        }
    }

    public interface c<Data> {
        b1.c<Data> a(Uri uri);
    }

    public static class d implements n<Uri, InputStream>, c<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f3136a;

        public d(ContentResolver contentResolver) {
            this.f3136a = contentResolver;
        }

        @Override // h1.u.c
        public b1.c<InputStream> a(Uri uri) {
            return new b1.k(this.f3136a, uri);
        }

        @Override // h1.n
        public m<Uri, InputStream> b(q qVar) {
            return new u(this);
        }
    }

    public u(c<Data> cVar) {
        this.f3133a = cVar;
    }

    @Override // h1.m
    public m.a a(Uri uri, int i3, int i5, a1.j jVar) {
        Uri uri2 = uri;
        return new m.a(new w1.b(uri2), this.f3133a.a(uri2));
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        return f3132b.contains(uri.getScheme());
    }
}
