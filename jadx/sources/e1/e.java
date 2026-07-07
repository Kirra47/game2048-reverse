package e1;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public class e implements d {
    @Override // e1.d
    public void a(int i3) {
    }

    @Override // e1.d
    public void b() {
    }

    @Override // e1.d
    public Bitmap c(int i3, int i5, Bitmap.Config config) {
        return Bitmap.createBitmap(i3, i5, config);
    }

    @Override // e1.d
    public Bitmap d(int i3, int i5, Bitmap.Config config) {
        return Bitmap.createBitmap(i3, i5, config);
    }

    @Override // e1.d
    public void e(Bitmap bitmap) {
        bitmap.recycle();
    }
}
