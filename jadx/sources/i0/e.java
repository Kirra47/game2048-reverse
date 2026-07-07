package i0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3176a;

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputContentInfo f3177a;

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3177a = new InputContentInfo(uri, clipDescription, uri2);
        }

        public a(Object obj) {
            this.f3177a = (InputContentInfo) obj;
        }

        @Override // i0.e.c
        public void a() {
            this.f3177a.requestPermission();
        }

        @Override // i0.e.c
        public Uri b() {
            return this.f3177a.getLinkUri();
        }

        @Override // i0.e.c
        public ClipDescription c() {
            return this.f3177a.getDescription();
        }

        @Override // i0.e.c
        public Object d() {
            return this.f3177a;
        }

        @Override // i0.e.c
        public Uri e() {
            return this.f3177a.getContentUri();
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3178a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ClipDescription f3179b;
        public final Uri c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3178a = uri;
            this.f3179b = clipDescription;
            this.c = uri2;
        }

        @Override // i0.e.c
        public void a() {
        }

        @Override // i0.e.c
        public Uri b() {
            return this.c;
        }

        @Override // i0.e.c
        public ClipDescription c() {
            return this.f3179b;
        }

        @Override // i0.e.c
        public Object d() {
            return null;
        }

        @Override // i0.e.c
        public Uri e() {
            return this.f3178a;
        }
    }

    public interface c {
        void a();

        Uri b();

        ClipDescription c();

        Object d();

        Uri e();
    }

    public e(c cVar) {
        this.f3176a = cVar;
    }
}
