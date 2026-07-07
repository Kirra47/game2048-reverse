package o1;

import a1.f;
import a1.j;
import a1.k;
import android.util.Log;
import d1.t;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g implements k<InputStream, c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a1.f> f3522a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k<ByteBuffer, c> f3523b;
    public final e1.b c;

    public g(List<a1.f> list, k<ByteBuffer, c> kVar, e1.b bVar) {
        this.f3522a = list;
        this.f3523b = kVar;
        this.c = bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    @Override // a1.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t<c> a(InputStream inputStream, int i3, int i5, j jVar) {
        byte[] byteArray;
        byte[] bArr;
        InputStream inputStream2 = inputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            bArr = new byte[16384];
        } catch (IOException e5) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e5);
            }
            byteArray = null;
        }
        while (true) {
            int i6 = inputStream2.read(bArr);
            if (i6 == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i6);
            if (byteArray != null) {
                return null;
            }
            return this.f3523b.a(ByteBuffer.wrap(byteArray), i3, i5, jVar);
        }
        byteArrayOutputStream.flush();
        byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray != null) {
        }
    }

    @Override // a1.k
    public boolean b(InputStream inputStream, j jVar) {
        return !((Boolean) jVar.c(f.f3521b)).booleanValue() && a1.g.b(this.f3522a, inputStream, this.c) == f.a.GIF;
    }
}
