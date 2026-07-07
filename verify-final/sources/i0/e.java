package i0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f3190a;

    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InputContentInfo f3191a;

        public a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3191a = new InputContentInfo(uri, clipDescription, uri2);
        }

        public a(Object obj) {
            this.f3191a = (InputContentInfo) obj;
        }

        @Override // i0.e.c
        public void a() {
            this.f3191a.requestPermission();
        }

        @Override // i0.e.c
        public Uri b() {
            return this.f3191a.getLinkUri();
        }

        @Override // i0.e.c
        public ClipDescription c() {
            return this.f3191a.getDescription();
        }

        @Override // i0.e.c
        public Object d() {
            return this.f3191a;
        }

        @Override // i0.e.c
        public Uri e() {
            return this.f3191a.getContentUri();
        }
    }

    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f3192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ClipDescription f3193b;
        public final Uri c;

        public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.f3192a = uri;
            this.f3193b = clipDescription;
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
            return this.f3193b;
        }

        @Override // i0.e.c
        public Object d() {
            return null;
        }

        @Override // i0.e.c
        public Uri e() {
            return this.f3192a;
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
        this.f3190a = cVar;
    }
}
