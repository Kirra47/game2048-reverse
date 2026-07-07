package o1;

import a1.f;
import a1.j;
import a1.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import d1.t;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import x1.h;

/* JADX INFO: loaded from: classes.dex */
public class a implements k<ByteBuffer, c> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0074a f3474f = new C0074a();
    public static final b g = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a1.f> f3476b;
    public final b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0074a f3477d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o1.b f3478e;

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    public static class C0074a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Queue<z0.d> f3479a;

        public b() {
            char[] cArr = h.f4296a;
            this.f3479a = new ArrayDeque(0);
        }

        public synchronized void a(z0.d dVar) {
            dVar.f4599b = null;
            dVar.c = null;
            this.f3479a.offer(dVar);
        }
    }

    public a(Context context, List<a1.f> list, e1.d dVar, e1.b bVar) {
        b bVar2 = g;
        C0074a c0074a = f3474f;
        this.f3475a = context.getApplicationContext();
        this.f3476b = list;
        this.f3477d = c0074a;
        this.f3478e = new o1.b(dVar, bVar);
        this.c = bVar2;
    }

    public static int d(z0.c cVar, int i3, int i5) {
        int iMin = Math.min(cVar.g / i5, cVar.f4593f / i3);
        int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
        if (Log.isLoggable("BufferGifDecoder", 2) && iMax > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i3 + "x" + i5 + "], actual dimens: [" + cVar.f4593f + "x" + cVar.g + "]");
        }
        return iMax;
    }

    @Override // a1.k
    public t<c> a(ByteBuffer byteBuffer, int i3, int i5, j jVar) {
        z0.d dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        b bVar = this.c;
        synchronized (bVar) {
            z0.d dVarPoll = bVar.f3479a.poll();
            if (dVarPoll == null) {
                dVarPoll = new z0.d();
            }
            dVar = dVarPoll;
            dVar.f4599b = null;
            Arrays.fill(dVar.f4598a, (byte) 0);
            dVar.c = new z0.c();
            dVar.f4600d = 0;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            dVar.f4599b = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            dVar.f4599b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return c(byteBuffer2, i3, i5, dVar, jVar);
        } finally {
            this.c.a(dVar);
        }
    }

    @Override // a1.k
    public boolean b(ByteBuffer byteBuffer, j jVar) {
        ByteBuffer byteBuffer2 = byteBuffer;
        if (((Boolean) jVar.c(f.f3507b)).booleanValue()) {
            return false;
        }
        List<a1.f> list = this.f3476b;
        f.a aVar = f.a.UNKNOWN;
        if (byteBuffer2 != null) {
            int size = list.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    break;
                }
                f.a aVarA = list.get(i3).a(byteBuffer2);
                if (aVarA != aVar) {
                    aVar = aVarA;
                    break;
                }
                i3++;
            }
        }
        return aVar == f.a.GIF;
    }

    public final m1.c c(ByteBuffer byteBuffer, int i3, int i5, z0.d dVar, j jVar) {
        int i6 = x1.d.f4290b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            z0.c cVarB = dVar.b();
            if (cVarB.c > 0 && cVarB.f4590b == 0) {
                Bitmap.Config config = jVar.c(f.f3506a) == a1.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iD = d(cVarB, i3, i5);
                C0074a c0074a = this.f3477d;
                o1.b bVar = this.f3478e;
                Objects.requireNonNull(c0074a);
                z0.e eVar = new z0.e(bVar, cVarB, byteBuffer, iD);
                eVar.i(config);
                eVar.f4609k = (eVar.f4609k + 1) % eVar.l.c;
                Bitmap bitmapC = eVar.c();
                if (bitmapC == null) {
                    return null;
                }
                m1.c cVar = new m1.c(new c(this.f3475a, eVar, (j1.a) j1.a.f3231b, i3, i5, bitmapC), 1);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    StringBuilder sbL = androidx.activity.result.a.l("Decoded GIF from stream in ");
                    sbL.append(x1.d.a(jElapsedRealtimeNanos));
                    Log.v("BufferGifDecoder", sbL.toString());
                }
                return cVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder sbL2 = androidx.activity.result.a.l("Decoded GIF from stream in ");
                sbL2.append(x1.d.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sbL2.toString());
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder sbL3 = androidx.activity.result.a.l("Decoded GIF from stream in ");
                sbL3.append(x1.d.a(jElapsedRealtimeNanos));
                Log.v("BufferGifDecoder", sbL3.toString());
            }
        }
    }
}
