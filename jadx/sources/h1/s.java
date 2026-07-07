package h1;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import h1.m;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class s<Data> implements m<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m<Uri, Data> f3128a;

    public static final class a implements n<String, AssetFileDescriptor> {
        @Override // h1.n
        public m<String, AssetFileDescriptor> b(q qVar) {
            return new s(qVar.b(Uri.class, AssetFileDescriptor.class));
        }
    }

    public static class b implements n<String, ParcelFileDescriptor> {
        @Override // h1.n
        public m<String, ParcelFileDescriptor> b(q qVar) {
            return new s(qVar.b(Uri.class, ParcelFileDescriptor.class));
        }
    }

    public static class c implements n<String, InputStream> {
        @Override // h1.n
        public m<String, InputStream> b(q qVar) {
            return new s(qVar.b(Uri.class, InputStream.class));
        }
    }

    public s(m<Uri, Data> mVar) {
        this.f3128a = mVar;
    }

    @Override // h1.m
    public m.a a(String str, int i3, int i5, a1.j jVar) {
        Uri uriFromFile;
        File file;
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            uriFromFile = null;
        } else {
            if (str2.charAt(0) == '/') {
                file = new File(str2);
            } else {
                uriFromFile = Uri.parse(str2);
                if (uriFromFile.getScheme() == null) {
                    file = new File(str2);
                }
            }
            uriFromFile = Uri.fromFile(file);
        }
        if (uriFromFile == null) {
            return null;
        }
        return this.f3128a.a(uriFromFile, i3, i5, jVar);
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(String str) {
        return true;
    }
}
