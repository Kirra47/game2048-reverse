package h1;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import h1.m;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class r<Data> implements m<Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<Uri, Data> f3136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f3137b;

    public static final class a implements n<Integer, AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f3138a;

        public a(Resources resources) {
            this.f3138a = resources;
        }

        @Override // h1.n
        public m<Integer, AssetFileDescriptor> b(q qVar) {
            return new r(this.f3138a, qVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements n<Integer, ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f3139a;

        public b(Resources resources) {
            this.f3139a = resources;
        }

        @Override // h1.n
        public m<Integer, ParcelFileDescriptor> b(q qVar) {
            return new r(this.f3139a, qVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements n<Integer, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f3140a;

        public c(Resources resources) {
            this.f3140a = resources;
        }

        @Override // h1.n
        public m<Integer, InputStream> b(q qVar) {
            return new r(this.f3140a, qVar.b(Uri.class, InputStream.class));
        }
    }

    public static class d implements n<Integer, Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Resources f3141a;

        public d(Resources resources) {
            this.f3141a = resources;
        }

        @Override // h1.n
        public m<Integer, Uri> b(q qVar) {
            return new r(this.f3141a, t.f3143a);
        }
    }

    public r(Resources resources, m<Uri, Data> mVar) {
        this.f3137b = resources;
        this.f3136a = mVar;
    }

    @Override // h1.m
    public m.a a(Integer num, int i3, int i5, a1.j jVar) {
        Uri uri;
        Integer num2 = num;
        try {
            uri = Uri.parse("android.resource://" + this.f3137b.getResourcePackageName(num2.intValue()) + '/' + this.f3137b.getResourceTypeName(num2.intValue()) + '/' + this.f3137b.getResourceEntryName(num2.intValue()));
        } catch (Resources.NotFoundException e5) {
            if (Log.isLoggable("ResourceLoader", 5)) {
                Log.w("ResourceLoader", "Received invalid resource id: " + num2, e5);
            }
            uri = null;
        }
        if (uri == null) {
            return null;
        }
        return this.f3136a.a(uri, i3, i5, jVar);
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(Integer num) {
        return true;
    }
}
