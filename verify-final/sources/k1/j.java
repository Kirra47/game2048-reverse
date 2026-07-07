package k1;

import a1.f;
import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a1.i<a1.b> f3336f = a1.i.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DecodeFormat", a1.b.PREFER_ARGB_8888_DISALLOW_HARDWARE);
    public static final a1.i<i> g = a1.i.a("com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy", i.f3335d);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a1.i<Boolean> f3337h = a1.i.a("com.bumptech.glide.load.resource.bitmap.Downsampler.FixBitmapSize", Boolean.FALSE);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a1.i<Boolean> f3338i = a1.i.a("com.bumtpech.glide.load.resource.bitmap.Downsampler.AllowHardwareDecode", null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set<String> f3339j = Collections.unmodifiableSet(new HashSet(Arrays.asList("image/vnd.wap.wbmp", "image/x-ico")));

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f3340k = new a();
    public static final Queue<BitmapFactory.Options> l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1.d f3341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DisplayMetrics f3342b;
    public final e1.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<a1.f> f3343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f3344e;

    public class a implements b {
        @Override // k1.j.b
        public void a(e1.d dVar, Bitmap bitmap) {
        }

        @Override // k1.j.b
        public void b() {
        }
    }

    public interface b {
        void a(e1.d dVar, Bitmap bitmap);

        void b();
    }

    static {
        Collections.unmodifiableSet(EnumSet.of(f.a.JPEG, f.a.PNG_A, f.a.PNG));
        char[] cArr = x1.h.f4310a;
        l = new ArrayDeque(0);
    }

    public j(List<a1.f> list, DisplayMetrics displayMetrics, e1.d dVar, e1.b bVar) {
        if (n.f3348d == null) {
            synchronized (n.class) {
                if (n.f3348d == null) {
                    n.f3348d = new n();
                }
            }
        }
        this.f3344e = n.f3348d;
        this.f3343d = list;
        Objects.requireNonNull(displayMetrics, "Argument must not be null");
        this.f3342b = displayMetrics;
        Objects.requireNonNull(dVar, "Argument must not be null");
        this.f3341a = dVar;
        Objects.requireNonNull(bVar, "Argument must not be null");
        this.c = bVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        throw r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap c(InputStream inputStream, BitmapFactory.Options options, b bVar, e1.d dVar) throws IOException {
        if (options.inJustDecodeBounds) {
            inputStream.mark(10485760);
        } else {
            bVar.b();
        }
        int i3 = options.outWidth;
        int i5 = options.outHeight;
        String str = options.outMimeType;
        Lock lock = r.f3362b;
        lock.lock();
        try {
            try {
                Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream, null, options);
                lock.unlock();
                if (options.inJustDecodeBounds) {
                    inputStream.reset();
                }
                return bitmapDecodeStream;
            } catch (IllegalArgumentException e5) {
                IOException iOExceptionG = g(e5, i3, i5, str, options);
                if (Log.isLoggable("Downsampler", 3)) {
                    Log.d("Downsampler", "Failed to decode with inBitmap, trying again without Bitmap re-use", iOExceptionG);
                }
                if (options.inBitmap == null) {
                    throw iOExceptionG;
                }
                try {
                    inputStream.reset();
                    dVar.e(options.inBitmap);
                    options.inBitmap = null;
                    Bitmap bitmapC = c(inputStream, options, bVar, dVar);
                    r.f3362b.unlock();
                    return bitmapC;
                } catch (IOException unused) {
                    throw iOExceptionG;
                }
            }
        } catch (Throwable th) {
            r.f3362b.unlock();
            throw th;
        }
    }

    @TargetApi(19)
    public static String d(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        StringBuilder sbL = androidx.activity.result.a.l(" (");
        sbL.append(bitmap.getAllocationByteCount());
        sbL.append(")");
        String string = sbL.toString();
        StringBuilder sbL2 = androidx.activity.result.a.l("[");
        sbL2.append(bitmap.getWidth());
        sbL2.append("x");
        sbL2.append(bitmap.getHeight());
        sbL2.append("] ");
        sbL2.append(bitmap.getConfig());
        sbL2.append(string);
        return sbL2.toString();
    }

    public static int e(double d5) {
        if (d5 > 1.0d) {
            d5 = 1.0d / d5;
        }
        return (int) Math.round(d5 * 2.147483647E9d);
    }

    public static int[] f(InputStream inputStream, BitmapFactory.Options options, b bVar, e1.d dVar) throws IOException {
        options.inJustDecodeBounds = true;
        c(inputStream, options, bVar, dVar);
        options.inJustDecodeBounds = false;
        return new int[]{options.outWidth, options.outHeight};
    }

    public static IOException g(IllegalArgumentException illegalArgumentException, int i3, int i5, String str, BitmapFactory.Options options) {
        return new IOException("Exception decoding bitmap, outWidth: " + i3 + ", outHeight: " + i5 + ", outMimeType: " + str + ", inBitmap: " + d(options.inBitmap), illegalArgumentException);
    }

    public static void h(BitmapFactory.Options options) {
        i(options);
        Queue<BitmapFactory.Options> queue = l;
        synchronized (queue) {
            ((ArrayDeque) queue).offer(options);
        }
    }

    public static void i(BitmapFactory.Options options) {
        options.inTempStorage = null;
        options.inDither = false;
        options.inScaled = false;
        options.inSampleSize = 1;
        options.inPreferredConfig = null;
        options.inJustDecodeBounds = false;
        options.inDensity = 0;
        options.inTargetDensity = 0;
        options.outWidth = 0;
        options.outHeight = 0;
        options.outMimeType = null;
        options.inBitmap = null;
        options.inMutable = true;
    }

    public static int j(double d5) {
        return (int) (d5 + 0.5d);
    }

    public d1.t<Bitmap> a(InputStream inputStream, int i3, int i5, a1.j jVar, b bVar) {
        BitmapFactory.Options options;
        BitmapFactory.Options options2;
        s.d.u(inputStream.markSupported(), "You must provide an InputStream that supports mark()");
        byte[] bArr = (byte[]) this.c.e(65536, byte[].class);
        synchronized (j.class) {
            Queue<BitmapFactory.Options> queue = l;
            synchronized (queue) {
                options = (BitmapFactory.Options) ((ArrayDeque) queue).poll();
            }
            if (options == null) {
                options = new BitmapFactory.Options();
                i(options);
            }
            options2 = options;
        }
        options2.inTempStorage = bArr;
        a1.b bVar2 = (a1.b) jVar.c(f3336f);
        i iVar = (i) jVar.c(g);
        boolean zBooleanValue = ((Boolean) jVar.c(f3337h)).booleanValue();
        a1.i<Boolean> iVar2 = f3338i;
        try {
            return c.g(b(inputStream, options2, iVar, bVar2, bVar2 == a1.b.PREFER_ARGB_8888_DISALLOW_HARDWARE ? false : jVar.c(iVar2) != null && ((Boolean) jVar.c(iVar2)).booleanValue(), i3, i5, zBooleanValue, bVar), this.f3341a);
        } finally {
            h(options2);
            this.c.d(bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a7  */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [e1.d] */
    /* JADX WARN: Type inference failed for: r36v0, types: [k1.j$b] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap b(InputStream inputStream, BitmapFactory.Options options, i iVar, a1.b bVar, boolean z4, int i3, int i5, boolean z5, b bVar2) throws IOException {
        char c;
        boolean z6;
        boolean z7;
        a1.b bVar3;
        boolean z8;
        int i6;
        int i7;
        int i8;
        ?? C;
        boolean z9;
        Bitmap.Config config;
        boolean z10;
        boolean z11;
        String str;
        int iMax;
        int iFloor;
        int iFloor2;
        int i9;
        int i10;
        int iE;
        int i11;
        int i12 = x1.d.f4304b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        int[] iArrF = f(inputStream, options, bVar2, this.f3341a);
        int i13 = iArrF[0];
        int i14 = iArrF[1];
        String str2 = options.outMimeType;
        boolean z12 = (i13 == -1 || i14 == -1) ? false : z4;
        int iA = a1.g.a(this.f3343d, inputStream, this.c);
        switch (iA) {
            case 3:
            case 4:
                c = 180;
                break;
            case 5:
            case 6:
                c = 'Z';
                break;
            case 7:
            case 8:
                c = 270;
                break;
            default:
                c = 0;
                break;
        }
        switch (iA) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z6 = true;
                break;
            default:
                z6 = false;
                break;
        }
        int iRound = i3 == Integer.MIN_VALUE ? i13 : i3;
        int iRound2 = i5 == Integer.MIN_VALUE ? i14 : i5;
        f.a aVarB = a1.g.b(this.f3343d, inputStream, this.c);
        e1.d dVar = this.f3341a;
        if (i13 <= 0 || i14 <= 0) {
            z7 = z12;
            if (Log.isLoggable("Downsampler", 3)) {
                Log.d("Downsampler", "Unable to determine dimensions for: " + aVarB + " with target [" + iRound + "x" + iRound2 + "]");
            }
        } else {
            z7 = z12;
            float fB = (c == 'Z' || c == 270) ? iVar.b(i14, i13, iRound, iRound2) : iVar.b(i13, i14, iRound, iRound2);
            if (fB <= 0.0f) {
                throw new IllegalArgumentException("Cannot scale with factor: " + fB + " from: " + iVar + ", source: [" + i13 + "x" + i14 + "], target: [" + iRound + "x" + iRound2 + "]");
            }
            int iA2 = iVar.a(i13, i14, iRound, iRound2);
            if (iA2 == 0) {
                throw new IllegalArgumentException("Cannot round with null rounding");
            }
            float f5 = i13;
            int i15 = iRound;
            int i16 = iRound2;
            float f6 = i14;
            int iJ = i13 / j(fB * f5);
            int iJ2 = i14 / j(fB * f6);
            int iMax2 = iA2 == 1 ? Math.max(iJ, iJ2) : Math.min(iJ, iJ2);
            int i17 = Build.VERSION.SDK_INT;
            if (i17 <= 23) {
                str = "x";
                if (f3339j.contains(options.outMimeType)) {
                    iMax = 1;
                }
                options.inSampleSize = iMax;
                if (aVarB != f.a.JPEG) {
                    float fMin = Math.min(iMax, 8);
                    iFloor = (int) Math.ceil(f5 / fMin);
                    iFloor2 = (int) Math.ceil(f6 / fMin);
                    int i18 = iMax / 8;
                    if (i18 > 0) {
                        iFloor /= i18;
                        iFloor2 /= i18;
                    }
                } else if (aVarB == f.a.PNG || aVarB == f.a.PNG_A) {
                    float f7 = iMax;
                    iFloor = (int) Math.floor(f5 / f7);
                    iFloor2 = (int) Math.floor(f6 / f7);
                } else if (aVarB == f.a.WEBP || aVarB == f.a.WEBP_A) {
                    if (i17 >= 24) {
                        float f8 = iMax;
                        iFloor = Math.round(f5 / f8);
                        iFloor2 = Math.round(f6 / f8);
                    }
                } else if (i13 % iMax == 0 && i14 % iMax == 0) {
                    iFloor = i13 / iMax;
                    iFloor2 = i14 / iMax;
                } else {
                    int[] iArrF2 = f(inputStream, options, bVar2, dVar);
                    i9 = iArrF2[0];
                    i10 = iArrF2[1];
                    iRound = i15;
                    iRound2 = i16;
                    double dB = iVar.b(i9, i10, iRound, iRound2);
                    int iE2 = e(dB);
                    int iJ3 = j(((double) iE2) * dB);
                    int i19 = i10;
                    options.inTargetDensity = j((dB / ((double) (iJ3 / iE2))) * ((double) iJ3));
                    iE = e(dB);
                    options.inDensity = iE;
                    i11 = options.inTargetDensity;
                    if (i11 > 0 && iE > 0 && i11 != iE) {
                        options.inTargetDensity = 0;
                        options.inDensity = 0;
                    } else {
                        options.inScaled = true;
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Calculate scaling, source: [");
                        sb.append(i13);
                        String str3 = str;
                        sb.append(str3);
                        sb.append(i14);
                        sb.append("], target: [");
                        sb.append(iRound);
                        sb.append(str3);
                        sb.append(iRound2);
                        sb.append("], power of two scaled: [");
                        sb.append(i9);
                        sb.append(str3);
                        sb.append(i19);
                        sb.append("], exact scale factor: ");
                        sb.append(fB);
                        sb.append(", power of 2 sample size: ");
                        sb.append(iMax);
                        sb.append(", adjusted scale factor: ");
                        sb.append(dB);
                        sb.append(", target density: ");
                        sb.append(options.inTargetDensity);
                        sb.append(", density: ");
                        sb.append(options.inDensity);
                        Log.v("Downsampler", sb.toString());
                    }
                }
                iRound = i15;
                iRound2 = i16;
                int i20 = iFloor2;
                i9 = iFloor;
                i10 = i20;
                double dB2 = iVar.b(i9, i10, iRound, iRound2);
                int iE22 = e(dB2);
                int iJ32 = j(((double) iE22) * dB2);
                int i192 = i10;
                options.inTargetDensity = j((dB2 / ((double) (iJ32 / iE22))) * ((double) iJ32));
                iE = e(dB2);
                options.inDensity = iE;
                i11 = options.inTargetDensity;
                if (i11 > 0) {
                    if (i11 > 0 && iE > 0 && i11 != iE) {
                    }
                    if (Log.isLoggable("Downsampler", 2)) {
                    }
                }
            } else {
                str = "x";
            }
            iMax = Math.max(1, Integer.highestOneBit(iMax2));
            if (iA2 == 1 && iMax < 1.0f / fB) {
                iMax <<= 1;
            }
            options.inSampleSize = iMax;
            if (aVarB != f.a.JPEG) {
            }
            iRound = i15;
            iRound2 = i16;
            int i202 = iFloor2;
            i9 = iFloor;
            i10 = i202;
            double dB22 = iVar.b(i9, i10, iRound, iRound2);
            int iE222 = e(dB22);
            int iJ322 = j(((double) iE222) * dB22);
            int i1922 = i10;
            options.inTargetDensity = j((dB22 / ((double) (iJ322 / iE222))) * ((double) iJ322));
            iE = e(dB22);
            options.inDensity = iE;
            i11 = options.inTargetDensity;
        }
        a1.b bVar4 = a1.b.PREFER_ARGB_8888_DISALLOW_HARDWARE;
        n nVar = this.f3344e;
        Objects.requireNonNull(nVar);
        if (z7 && Build.VERSION.SDK_INT >= 26) {
            bVar3 = bVar;
            if (bVar3 != bVar4 && !z6) {
                if (iRound < 128 || iRound2 < 128) {
                    z8 = false;
                    if (z8) {
                        options.inPreferredConfig = Bitmap.Config.HARDWARE;
                        options.inMutable = false;
                    }
                } else {
                    synchronized (nVar) {
                        int i21 = nVar.f3349a + 1;
                        nVar.f3349a = i21;
                        if (i21 >= 50) {
                            nVar.f3349a = 0;
                            int length = n.c.list().length;
                            nVar.f3350b = length < 700;
                            if (!nVar.f3350b && Log.isLoggable("Downsampler", 5)) {
                                Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit 700");
                            }
                        }
                        z11 = nVar.f3350b;
                    }
                    if (z11) {
                        z8 = true;
                    }
                    if (z8) {
                    }
                }
            }
            if (!z8) {
                if (bVar3 == a1.b.PREFER_ARGB_8888 || bVar3 == bVar4) {
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                } else {
                    try {
                        z10 = a1.g.b(this.f3343d, inputStream, this.c).f31f;
                    } catch (IOException e5) {
                        if (Log.isLoggable("Downsampler", 3)) {
                            Log.d("Downsampler", "Cannot determine whether the image has alpha or not from header, format " + bVar3, e5);
                        }
                        z10 = false;
                    }
                    Bitmap.Config config2 = z10 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565;
                    options.inPreferredConfig = config2;
                    if (config2 == Bitmap.Config.RGB_565) {
                        options.inDither = true;
                    }
                }
            }
            i6 = Build.VERSION.SDK_INT;
            i7 = options.inSampleSize;
            if (i13 >= 0 || i14 < 0 || !z5) {
                int i22 = options.inTargetDensity;
                float f9 = !(i22 <= 0 && (i8 = options.inDensity) > 0 && i22 != i8) ? i22 / options.inDensity : 1.0f;
                float f10 = i7;
                int iCeil = (int) Math.ceil(i13 / f10);
                int iCeil2 = (int) Math.ceil(i14 / f10);
                iRound = Math.round(iCeil * f9);
                iRound2 = Math.round(iCeil2 * f9);
                if (Log.isLoggable("Downsampler", 2)) {
                    Log.v("Downsampler", "Calculated target [" + iRound + "x" + iRound2 + "] for source [" + i13 + "x" + i14 + "], sampleSize: " + i7 + ", targetDensity: " + options.inTargetDensity + ", density: " + options.inDensity + ", density multiplier: " + f9);
                }
            }
            ?? r4 = 0;
            if (iRound > 0 && iRound2 > 0) {
                e1.d dVar2 = this.f3341a;
                if (i6 >= 26) {
                    config = null;
                } else if (options.inPreferredConfig != Bitmap.Config.HARDWARE) {
                    config = options.outConfig;
                }
                if (config == null) {
                    config = options.inPreferredConfig;
                }
                options.inBitmap = dVar2.c(iRound, iRound2, config);
            }
            C = c(inputStream, options, bVar2, this.f3341a);
            bVar2.a(this.f3341a, C);
            if (Log.isLoggable("Downsampler", 2)) {
                StringBuilder sbL = androidx.activity.result.a.l("Decoded ");
                sbL.append(d(C));
                sbL.append(" from [");
                sbL.append(i13);
                sbL.append("x");
                sbL.append(i14);
                sbL.append("] ");
                sbL.append(str2);
                sbL.append(" with inBitmap ");
                sbL.append(d(options.inBitmap));
                sbL.append(" for [");
                sbL.append(i3);
                sbL.append("x");
                sbL.append(i5);
                sbL.append("], sample size: ");
                sbL.append(options.inSampleSize);
                sbL.append(", density: ");
                sbL.append(options.inDensity);
                sbL.append(", target density: ");
                sbL.append(options.inTargetDensity);
                sbL.append(", thread: ");
                sbL.append(Thread.currentThread().getName());
                sbL.append(", duration: ");
                sbL.append(x1.d.a(jElapsedRealtimeNanos));
                Log.v("Downsampler", sbL.toString());
            }
            if (C != 0) {
                C.setDensity(this.f3342b.densityDpi);
                e1.d dVar3 = this.f3341a;
                switch (iA) {
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                        z9 = true;
                        break;
                    default:
                        z9 = false;
                        break;
                }
                if (z9) {
                    Matrix matrix = new Matrix();
                    switch (iA) {
                        case 2:
                            matrix.setScale(-1.0f, 1.0f);
                            break;
                        case 3:
                            matrix.setRotate(180.0f);
                            break;
                        case 4:
                            matrix.setRotate(180.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 5:
                            matrix.setRotate(90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 6:
                            matrix.setRotate(90.0f);
                            break;
                        case 7:
                            matrix.setRotate(-90.0f);
                            matrix.postScale(-1.0f, 1.0f);
                            break;
                        case 8:
                            matrix.setRotate(-90.0f);
                            break;
                    }
                    RectF rectF = new RectF(0.0f, 0.0f, C.getWidth(), C.getHeight());
                    matrix.mapRect(rectF);
                    Bitmap bitmapD = dVar3.d(Math.round(rectF.width()), Math.round(rectF.height()), r.c(C));
                    matrix.postTranslate(-rectF.left, -rectF.top);
                    r.a(C, bitmapD, matrix);
                    r4 = bitmapD;
                } else {
                    r4 = C;
                }
                if (!C.equals(r4)) {
                    this.f3341a.e(C);
                }
            }
            return r4;
        }
        bVar3 = bVar;
        z8 = false;
        if (!z8) {
        }
        i6 = Build.VERSION.SDK_INT;
        i7 = options.inSampleSize;
        if (i13 >= 0) {
            int i222 = options.inTargetDensity;
            if (i222 <= 0) {
                if (!(i222 <= 0 && (i8 = options.inDensity) > 0 && i222 != i8)) {
                }
                float f102 = i7;
                int iCeil3 = (int) Math.ceil(i13 / f102);
                int iCeil22 = (int) Math.ceil(i14 / f102);
                iRound = Math.round(iCeil3 * f9);
                iRound2 = Math.round(iCeil22 * f9);
                if (Log.isLoggable("Downsampler", 2)) {
                }
            }
        }
        ?? r42 = 0;
        if (iRound > 0) {
            e1.d dVar22 = this.f3341a;
            if (i6 >= 26) {
            }
            if (config == null) {
            }
            options.inBitmap = dVar22.c(iRound, iRound2, config);
        }
        C = c(inputStream, options, bVar2, this.f3341a);
        bVar2.a(this.f3341a, C);
        if (Log.isLoggable("Downsampler", 2)) {
        }
        if (C != 0) {
        }
        return r42;
    }
}
