package k1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class s implements a1.k<Bitmap, Bitmap> {

    public static final class a implements d1.t<Bitmap> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Bitmap f3363f;

        public a(Bitmap bitmap) {
            this.f3363f = bitmap;
        }

        @Override // d1.t
        public void a() {
        }

        @Override // d1.t
        public Bitmap c() {
            return this.f3363f;
        }

        @Override // d1.t
        public int d() {
            return x1.h.d(this.f3363f);
        }

        @Override // d1.t
        public Class<Bitmap> e() {
            return Bitmap.class;
        }
    }

    @Override // a1.k
    public d1.t<Bitmap> a(Bitmap bitmap, int i3, int i5, a1.j jVar) {
        return new a(bitmap);
    }

    @Override // a1.k
    public /* bridge */ /* synthetic */ boolean b(Bitmap bitmap, a1.j jVar) {
        return true;
    }
}
