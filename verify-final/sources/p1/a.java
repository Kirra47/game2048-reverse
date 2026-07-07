package p1;

import a1.j;
import android.graphics.Bitmap;
import d1.t;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class a implements b<Bitmap, byte[]> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bitmap.CompressFormat f3581f = Bitmap.CompressFormat.JPEG;
    public final int g = 100;

    @Override // p1.b
    public t<byte[]> f(t<Bitmap> tVar, j jVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        tVar.c().compress(this.f3581f, this.g, byteArrayOutputStream);
        tVar.a();
        return new l1.b(byteArrayOutputStream.toByteArray());
    }
}
