package d;

import android.content.res.Resources;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class r implements a1.d, p1.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2351f;
    public Object g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(int i3) {
        this(5, 5L, TimeUnit.MINUTES);
        this.f2351f = i3;
        if (i3 == 1) {
            this.g = new HashMap();
            return;
        }
        if (i3 == 6) {
            this.g = new ArrayList();
        } else if (i3 != 7) {
            this.g = new ArrayDeque();
        }
    }

    @Override // p1.b
    public d1.t f(d1.t tVar, a1.j jVar) {
        return k1.c.f((Resources) this.g, tVar);
    }

    @Override // a1.d
    public boolean l(Object obj, File file, a1.j jVar) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream inputStream = (InputStream) obj;
        byte[] bArr = (byte[]) ((e1.b) this.g).e(65536, byte[].class);
        boolean z4 = false;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
            } catch (IOException e5) {
                e = e5;
            }
        } catch (IOException unused) {
        }
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                fileOutputStream.write(bArr, 0, i3);
            } catch (IOException e6) {
                e = e6;
                fileOutputStream2 = fileOutputStream;
                if (Log.isLoggable("StreamEncoder", 3)) {
                    Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                }
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                ((e1.b) this.g).d(bArr);
                return z4;
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused2) {
                    }
                }
                ((e1.b) this.g).d(bArr);
                throw th;
            }
            ((e1.b) this.g).d(bArr);
            return z4;
        }
        fileOutputStream.close();
        z4 = true;
        fileOutputStream.close();
        ((e1.b) this.g).d(bArr);
        return z4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public r(int i3, long j3, TimeUnit timeUnit) {
        this(new b4.j(a4.d.f63h, i3, j3, timeUnit));
        this.f2351f = 7;
        s.d.z(timeUnit, "timeUnit");
    }

    public r(Resources resources) {
        this.f2351f = 5;
        this.g = resources;
    }

    public r(b4.j jVar) {
        this.f2351f = 7;
        this.g = jVar;
    }

    public r(e1.b bVar) {
        this.f2351f = 4;
        this.g = bVar;
    }
}
