package h1;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import b1.c;
import h1.m;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements m<Uri, File> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3108a;

    public static final class a implements n<Uri, File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f3109a;

        public a(Context context) {
            this.f3109a = context;
        }

        @Override // h1.n
        public m<Uri, File> b(q qVar) {
            return new j(this.f3109a);
        }
    }

    public static class b implements b1.c<File> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String[] f3110h = {"_data"};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Context f3111f;
        public final Uri g;

        public b(Context context, Uri uri) {
            this.f3111f = context;
            this.g = uri;
        }

        @Override // b1.c
        public Class<File> a() {
            return File.class;
        }

        @Override // b1.c
        public void b() {
        }

        @Override // b1.c
        public void c(x0.f fVar, c.a<? super File> aVar) {
            Cursor cursorQuery = this.f3111f.getContentResolver().query(this.g, f3110h, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.f(new File(string));
                return;
            }
            StringBuilder sbL = androidx.activity.result.a.l("Failed to find file path for: ");
            sbL.append(this.g);
            aVar.e(new FileNotFoundException(sbL.toString()));
        }

        @Override // b1.c
        public void cancel() {
        }

        @Override // b1.c
        public a1.a d() {
            return a1.a.LOCAL;
        }
    }

    public j(Context context) {
        this.f3108a = context;
    }

    @Override // h1.m
    public m.a<File> a(Uri uri, int i3, int i5, a1.j jVar) {
        Uri uri2 = uri;
        return new m.a<>(new w1.b(uri2), new b(this.f3108a, uri2));
    }

    @Override // h1.m
    public boolean b(Uri uri) {
        return s.d.O(uri);
    }
}
