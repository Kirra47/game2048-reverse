package c1;

import a1.g;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import b1.c;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import x0.f;

/* JADX INFO: loaded from: classes.dex */
public class a implements b1.c<InputStream> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f1705f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InputStream f1706h;

    /* JADX INFO: renamed from: c1.a$a, reason: collision with other inner class name */
    public static class C0013a implements c1.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f1707b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f1708a;

        public C0013a(ContentResolver contentResolver) {
            this.f1708a = contentResolver;
        }

        @Override // c1.b
        public Cursor a(Uri uri) {
            return this.f1708a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f1707b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class b implements c1.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final String[] f1709b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ContentResolver f1710a;

        public b(ContentResolver contentResolver) {
            this.f1710a = contentResolver;
        }

        @Override // c1.b
        public Cursor a(Uri uri) {
            return this.f1710a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f1709b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public a(Uri uri, c cVar) {
        this.f1705f = uri;
        this.g = cVar;
    }

    public static a e(Context context, Uri uri, c1.b bVar) {
        return new a(uri, new c(x0.c.b(context).f4229i.e(), bVar, x0.c.b(context).f4230j, context.getContentResolver()));
    }

    @Override // b1.c
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // b1.c
    public void b() {
        InputStream inputStream = this.f1706h;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // b1.c
    public void c(f fVar, c.a<? super InputStream> aVar) {
        try {
            InputStream inputStreamF = f();
            this.f1706h = inputStreamF;
            aVar.f(inputStreamF);
        } catch (FileNotFoundException e5) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e5);
            }
            aVar.e(e5);
        }
    }

    @Override // b1.c
    public void cancel() {
    }

    @Override // b1.c
    public a1.a d() {
        return a1.a.LOCAL;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InputStream f() throws FileNotFoundException {
        String string;
        InputStream inputStreamOpenInputStream;
        int iA;
        c cVar = this.g;
        Uri uri = this.f1705f;
        Cursor cursorA = cVar.f1713b.a(uri);
        boolean z4 = false;
        InputStream inputStreamOpenInputStream2 = null;
        if (cursorA != null) {
            try {
                if (cursorA.moveToFirst()) {
                    string = cursorA.getString(0);
                } else {
                    if (cursorA != null) {
                    }
                    string = null;
                }
            } finally {
                cursorA.close();
            }
        }
        if (TextUtils.isEmpty(string)) {
            inputStreamOpenInputStream = null;
        } else {
            Objects.requireNonNull(cVar.f1712a);
            File file = new File(string);
            Objects.requireNonNull(cVar.f1712a);
            if (file.exists()) {
                Objects.requireNonNull(cVar.f1712a);
                if (0 < file.length()) {
                    z4 = true;
                }
            }
            if (z4) {
                Uri uriFromFile = Uri.fromFile(file);
                try {
                    inputStreamOpenInputStream = cVar.f1714d.openInputStream(uriFromFile);
                } catch (NullPointerException e5) {
                    throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e5));
                }
            }
        }
        if (inputStreamOpenInputStream != null) {
            c cVar2 = this.g;
            Uri uri2 = this.f1705f;
            Objects.requireNonNull(cVar2);
            try {
                try {
                    inputStreamOpenInputStream2 = cVar2.f1714d.openInputStream(uri2);
                    iA = g.a(cVar2.f1715e, inputStreamOpenInputStream2, cVar2.c);
                    if (inputStreamOpenInputStream2 != null) {
                        try {
                            inputStreamOpenInputStream2.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            inputStreamOpenInputStream2.close();
                        } catch (IOException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (IOException | NullPointerException e6) {
                if (Log.isLoggable("ThumbStreamOpener", 3)) {
                    Log.d("ThumbStreamOpener", "Failed to open uri: " + uri2, e6);
                }
                if (inputStreamOpenInputStream2 != null) {
                    try {
                        inputStreamOpenInputStream2.close();
                    } catch (IOException unused3) {
                    }
                }
                iA = -1;
            }
        } else {
            iA = -1;
        }
        return iA != -1 ? new b1.f(inputStreamOpenInputStream, iA) : inputStreamOpenInputStream;
    }
}
