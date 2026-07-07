package z0;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import z0.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f4615a;
    public final a.InterfaceC0096a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f4617d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f4618e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f4619f;
    public byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f4620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f4621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4623k;
    public c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f4624m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4625n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4626p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4627q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4628r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f4629s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f4616b = new int[256];
    public Bitmap.Config t = Bitmap.Config.ARGB_8888;

    public e(a.InterfaceC0096a interfaceC0096a, c cVar, ByteBuffer byteBuffer, int i3) {
        this.c = interfaceC0096a;
        this.l = new c();
        synchronized (this) {
            if (i3 <= 0) {
                throw new IllegalArgumentException("Sample size must be >=0, not: " + i3);
            }
            int iHighestOneBit = Integer.highestOneBit(i3);
            this.o = 0;
            this.l = cVar;
            this.f4623k = -1;
            ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
            this.f4617d = byteBufferAsReadOnlyBuffer;
            byteBufferAsReadOnlyBuffer.position(0);
            this.f4617d.order(ByteOrder.LITTLE_ENDIAN);
            this.f4625n = false;
            Iterator<b> it = cVar.f4606e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (it.next().g == 3) {
                    this.f4625n = true;
                    break;
                }
            }
            this.f4626p = iHighestOneBit;
            int i5 = cVar.f4607f;
            this.f4628r = i5 / iHighestOneBit;
            int i6 = cVar.g;
            this.f4627q = i6 / iHighestOneBit;
            this.f4621i = ((o1.b) this.c).a(i5 * i6);
            a.InterfaceC0096a interfaceC0096a2 = this.c;
            int i7 = this.f4628r * this.f4627q;
            e1.b bVar = ((o1.b) interfaceC0096a2).f3495b;
            this.f4622j = bVar == null ? new int[i7] : (int[]) bVar.e(i7, int[].class);
        }
    }

    @Override // z0.a
    public int a() {
        return this.f4623k;
    }

    @Override // z0.a
    public int b() {
        return (this.f4622j.length * 4) + this.f4617d.limit() + this.f4621i.length;
    }

    @Override // z0.a
    public synchronized Bitmap c() {
        if (this.l.c <= 0 || this.f4623k < 0) {
            if (Log.isLoggable("e", 3)) {
                Log.d("e", "Unable to decode frame, frameCount=" + this.l.c + ", framePointer=" + this.f4623k);
            }
            this.o = 1;
        }
        int i3 = this.o;
        if (i3 != 1 && i3 != 2) {
            this.o = 0;
            if (this.f4618e == null) {
                this.f4618e = ((o1.b) this.c).a(255);
            }
            b bVar = this.l.f4606e.get(this.f4623k);
            int i5 = this.f4623k - 1;
            b bVar2 = i5 >= 0 ? this.l.f4606e.get(i5) : null;
            int[] iArr = bVar.f4602k;
            if (iArr == null) {
                iArr = this.l.f4603a;
            }
            this.f4615a = iArr;
            if (iArr != null) {
                if (bVar.f4598f) {
                    System.arraycopy(iArr, 0, this.f4616b, 0, iArr.length);
                    int[] iArr2 = this.f4616b;
                    this.f4615a = iArr2;
                    iArr2[bVar.f4599h] = 0;
                }
                return j(bVar, bVar2);
            }
            if (Log.isLoggable("e", 3)) {
                Log.d("e", "No valid color table found for frame #" + this.f4623k);
            }
            this.o = 1;
            return null;
        }
        if (Log.isLoggable("e", 3)) {
            Log.d("e", "Unable to decode frame, status=" + this.o);
        }
        return null;
    }

    @Override // z0.a
    public void clear() {
        e1.b bVar;
        e1.b bVar2;
        e1.b bVar3;
        this.l = null;
        byte[] bArr = this.f4621i;
        if (bArr != null && (bVar3 = ((o1.b) this.c).f3495b) != null) {
            bVar3.d(bArr);
        }
        int[] iArr = this.f4622j;
        if (iArr != null && (bVar2 = ((o1.b) this.c).f3495b) != null) {
            bVar2.d(iArr);
        }
        Bitmap bitmap = this.f4624m;
        if (bitmap != null) {
            ((o1.b) this.c).f3494a.e(bitmap);
        }
        this.f4624m = null;
        this.f4617d = null;
        this.f4629s = null;
        byte[] bArr2 = this.f4618e;
        if (bArr2 == null || (bVar = ((o1.b) this.c).f3495b) == null) {
            return;
        }
        bVar.d(bArr2);
    }

    @Override // z0.a
    public void d() {
        this.f4623k = (this.f4623k + 1) % this.l.c;
    }

    @Override // z0.a
    public int e() {
        return this.l.c;
    }

    @Override // z0.a
    public int f() {
        int i3;
        c cVar = this.l;
        int i5 = cVar.c;
        if (i5 <= 0 || (i3 = this.f4623k) < 0) {
            return 0;
        }
        if (i3 < 0 || i3 >= i5) {
            return -1;
        }
        return cVar.f4606e.get(i3).f4600i;
    }

    @Override // z0.a
    public ByteBuffer g() {
        return this.f4617d;
    }

    public final Bitmap h() {
        Boolean bool = this.f4629s;
        Bitmap.Config config = (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.t;
        Bitmap bitmapC = ((o1.b) this.c).f3494a.c(this.f4628r, this.f4627q, config);
        bitmapC.setHasAlpha(true);
        return bitmapC;
    }

    public void i(Bitmap.Config config) {
        if (config == Bitmap.Config.ARGB_8888 || config == Bitmap.Config.RGB_565) {
            this.t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + Bitmap.Config.ARGB_8888 + " or " + Bitmap.Config.RGB_565);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v30, types: [short] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap j(b bVar, b bVar2) {
        int[] iArr;
        Boolean bool;
        int i3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        short s4;
        int i19;
        int i20;
        Bitmap bitmap;
        int i21;
        int i22;
        int i23;
        int[] iArr2 = this.f4622j;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f4624m;
            if (bitmap2 != null) {
                ((o1.b) this.c).f3494a.e(bitmap2);
            }
            this.f4624m = null;
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && bVar2.g == 3 && this.f4624m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && (i20 = bVar2.g) > 0) {
            if (i20 == 2) {
                if (!bVar.f4598f) {
                    c cVar = this.l;
                    i21 = cVar.f4611k;
                    if (bVar.f4602k != null && cVar.f4610j == bVar.f4599h) {
                    }
                    int i24 = bVar2.f4596d;
                    int i25 = this.f4626p;
                    int i26 = i24 / i25;
                    int i27 = bVar2.f4595b / i25;
                    int i28 = bVar2.c / i25;
                    int i29 = bVar2.f4594a / i25;
                    int i30 = this.f4628r;
                    i22 = (i27 * i30) + i29;
                    i23 = (i26 * i30) + i22;
                    while (i22 < i23) {
                        int i31 = i22 + i28;
                        for (int i32 = i22; i32 < i31; i32++) {
                            iArr2[i32] = i21;
                        }
                        i22 += this.f4628r;
                    }
                } else if (this.f4623k == 0) {
                    this.f4629s = Boolean.TRUE;
                }
                i21 = 0;
                int i242 = bVar2.f4596d;
                int i252 = this.f4626p;
                int i262 = i242 / i252;
                int i272 = bVar2.f4595b / i252;
                int i282 = bVar2.c / i252;
                int i292 = bVar2.f4594a / i252;
                int i302 = this.f4628r;
                i22 = (i272 * i302) + i292;
                i23 = (i262 * i302) + i22;
                while (i22 < i23) {
                }
            } else if (i20 == 3 && (bitmap = this.f4624m) != null) {
                int i33 = this.f4628r;
                bitmap.getPixels(iArr2, 0, i33, 0, 0, i33, this.f4627q);
            }
        }
        this.f4617d.position(bVar.f4601j);
        int i34 = bVar.c * bVar.f4596d;
        byte[] bArr = this.f4621i;
        if (bArr == null || bArr.length < i34) {
            this.f4621i = ((o1.b) this.c).a(i34);
        }
        byte[] bArr2 = this.f4621i;
        if (this.f4619f == null) {
            this.f4619f = new short[4096];
        }
        short[] sArr = this.f4619f;
        if (this.g == null) {
            this.g = new byte[4096];
        }
        byte[] bArr3 = this.g;
        if (this.f4620h == null) {
            this.f4620h = new byte[4097];
        }
        byte[] bArr4 = this.f4620h;
        int i35 = this.f4617d.get() & 255;
        int i36 = 1 << i35;
        int i37 = i36 + 1;
        int i38 = i36 + 2;
        int i39 = i35 + 1;
        int i40 = (1 << i39) - 1;
        for (int i41 = 0; i41 < i36; i41++) {
            sArr[i41] = 0;
            bArr3[i41] = (byte) i41;
        }
        byte[] bArr5 = this.f4618e;
        e eVar = this;
        int i42 = i39;
        int i43 = i38;
        int i44 = i40;
        int i45 = 0;
        int i46 = -1;
        int i47 = 0;
        int i48 = 0;
        int i49 = 0;
        int i50 = 0;
        int i51 = 0;
        int i52 = 0;
        int i53 = 0;
        while (true) {
            if (i45 >= i34) {
                iArr = iArr2;
                break;
            }
            if (i47 == 0) {
                int i54 = eVar.f4617d.get() & 255;
                if (i54 <= 0) {
                    i14 = i39;
                    i15 = i45;
                    iArr = iArr2;
                    i16 = i46;
                } else {
                    i14 = i39;
                    ByteBuffer byteBuffer = eVar.f4617d;
                    i15 = i45;
                    i16 = i46;
                    iArr = iArr2;
                    byteBuffer.get(eVar.f4618e, 0, Math.min(i54, byteBuffer.remaining()));
                }
                if (i54 <= 0) {
                    eVar.o = 3;
                    break;
                }
                i47 = i54;
                i48 = 0;
            } else {
                i14 = i39;
                i15 = i45;
                iArr = iArr2;
                i16 = i46;
            }
            i50 += (bArr5[i48] & 255) << i49;
            i48++;
            i47--;
            int i55 = i49 + 8;
            int i56 = i43;
            int i57 = i42;
            int i58 = i15;
            i46 = i16;
            byte[] bArr6 = bArr5;
            int i59 = i51;
            while (true) {
                if (i55 < i57) {
                    i17 = i59;
                    i18 = i58;
                    eVar = this;
                    break;
                }
                i18 = i58;
                int i60 = i50 & i44;
                i50 >>= i57;
                i55 -= i57;
                if (i60 == i36) {
                    i19 = i59;
                    i56 = i38;
                    i44 = i40;
                    i58 = i18;
                    i57 = i14;
                    i46 = -1;
                } else {
                    if (i60 == i37) {
                        i17 = i59;
                        break;
                    }
                    if (i46 == -1) {
                        bArr4[i53] = bArr3[i60];
                        i53++;
                        i19 = i60;
                    } else {
                        if (i60 >= i56) {
                            bArr4[i53] = (byte) i59;
                            i53++;
                            s4 = i46;
                        } else {
                            s4 = i60;
                        }
                        while (s4 >= i36) {
                            bArr4[i53] = bArr3[s4];
                            i53++;
                            s4 = sArr[s4];
                        }
                        int i61 = bArr3[s4] & 255;
                        byte b5 = (byte) i61;
                        bArr2[i52] = b5;
                        while (true) {
                            i52++;
                            i18++;
                            if (i53 <= 0) {
                                break;
                            }
                            i53--;
                            bArr2[i52] = bArr4[i53];
                        }
                        i19 = i61;
                        if (i56 < 4096) {
                            sArr[i56] = (short) i46;
                            bArr3[i56] = b5;
                            i56++;
                            if ((i56 & i44) == 0 && i56 < 4096) {
                                i57++;
                                i44 += i56;
                            }
                        }
                    }
                    eVar = this;
                    i46 = i60;
                    i58 = i18;
                }
                i59 = i19;
            }
            bArr5 = bArr6;
            i45 = i18;
            i51 = i17;
            i42 = i57;
            i49 = i55;
            i43 = i56;
            i39 = i14;
            iArr2 = iArr;
        }
        Arrays.fill(bArr2, i52, i34, (byte) 0);
        if (bVar.f4597e || this.f4626p != 1) {
            int[] iArr3 = this.f4622j;
            int i62 = bVar.f4596d;
            int i63 = this.f4626p;
            int i64 = i62 / i63;
            int i65 = bVar.f4595b / i63;
            int i66 = bVar.c / i63;
            int i67 = bVar.f4594a / i63;
            boolean z4 = this.f4623k == 0;
            int i68 = this.f4628r;
            int i69 = this.f4627q;
            byte[] bArr7 = this.f4621i;
            int[] iArr4 = this.f4615a;
            Boolean bool2 = this.f4629s;
            int i70 = 0;
            int i71 = 0;
            int i72 = 1;
            int i73 = 8;
            while (true) {
                bool = bool2;
                if (i70 >= i64) {
                    break;
                }
                if (bVar.f4597e) {
                    if (i71 >= i64) {
                        int i74 = i72 + 1;
                        i3 = i64;
                        if (i74 == 2) {
                            i72 = i74;
                            i71 = 4;
                        } else if (i74 != 3) {
                            i72 = i74;
                            if (i74 == 4) {
                                i71 = 1;
                                i73 = 2;
                            }
                        } else {
                            i72 = i74;
                            i71 = 2;
                            i73 = 4;
                        }
                    } else {
                        i3 = i64;
                    }
                    i5 = i71 + i73;
                } else {
                    i3 = i64;
                    i5 = i71;
                    i71 = i70;
                }
                int i75 = i71 + i65;
                boolean z5 = i63 == 1;
                if (i75 < i69) {
                    int i76 = i75 * i68;
                    int i77 = i76 + i67;
                    i6 = i5;
                    int i78 = i77 + i66;
                    int i79 = i76 + i68;
                    if (i79 < i78) {
                        i78 = i79;
                    }
                    i7 = i65;
                    int i80 = i70 * i63 * bVar.c;
                    if (z5) {
                        bool2 = bool;
                        int i81 = i77;
                        while (true) {
                            i8 = i66;
                            if (i81 >= i78) {
                                break;
                            }
                            int i82 = iArr4[bArr7[i80] & 255];
                            if (i82 != 0) {
                                iArr3[i81] = i82;
                            } else if (z4 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i80 += i63;
                            i81++;
                            i66 = i8;
                        }
                    } else {
                        i8 = i66;
                        int i83 = ((i78 - i77) * i63) + i80;
                        bool2 = bool;
                        int i84 = i77;
                        while (i84 < i78) {
                            int i85 = i78;
                            int i86 = bVar.c;
                            int i87 = i67;
                            int i88 = i68;
                            int i89 = i80;
                            int i90 = 0;
                            int i91 = 0;
                            int i92 = 0;
                            int i93 = 0;
                            int i94 = 0;
                            while (true) {
                                if (i89 >= this.f4626p + i80) {
                                    i12 = i69;
                                    break;
                                }
                                byte[] bArr8 = this.f4621i;
                                i12 = i69;
                                if (i89 >= bArr8.length || i89 >= i83) {
                                    break;
                                }
                                int i95 = this.f4615a[bArr8[i89] & 255];
                                if (i95 != 0) {
                                    i90 += (i95 >> 24) & 255;
                                    i91 += (i95 >> 16) & 255;
                                    i92 += (i95 >> 8) & 255;
                                    i93 += i95 & 255;
                                    i94++;
                                }
                                i89++;
                                i69 = i12;
                            }
                            int i96 = i86 + i80;
                            for (int i97 = i96; i97 < this.f4626p + i96; i97++) {
                                byte[] bArr9 = this.f4621i;
                                if (i97 >= bArr9.length || i97 >= i83) {
                                    break;
                                }
                                int i98 = this.f4615a[bArr9[i97] & 255];
                                if (i98 != 0) {
                                    i90 += (i98 >> 24) & 255;
                                    i91 += (i98 >> 16) & 255;
                                    i92 += (i98 >> 8) & 255;
                                    i93 += i98 & 255;
                                    i94++;
                                }
                            }
                            int i99 = i94 == 0 ? 0 : ((i90 / i94) << 24) | ((i91 / i94) << 16) | ((i92 / i94) << 8) | (i93 / i94);
                            if (i99 != 0) {
                                iArr3[i84] = i99;
                            } else if (z4 && bool2 == null) {
                                bool2 = Boolean.TRUE;
                            }
                            i80 += i63;
                            i84++;
                            i78 = i85;
                            i67 = i87;
                            i68 = i88;
                            i69 = i12;
                        }
                    }
                    i9 = i67;
                    i10 = i68;
                    i11 = i69;
                } else {
                    i6 = i5;
                    i7 = i65;
                    i8 = i66;
                    i9 = i67;
                    i10 = i68;
                    i11 = i69;
                    bool2 = bool;
                }
                i70++;
                i64 = i3;
                i71 = i6;
                i65 = i7;
                i66 = i8;
                i67 = i9;
                i68 = i10;
                i69 = i11;
            }
            if (this.f4629s == null) {
                this.f4629s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr5 = this.f4622j;
            int i100 = bVar.f4596d;
            int i101 = bVar.f4595b;
            int i102 = bVar.c;
            int i103 = bVar.f4594a;
            boolean z6 = this.f4623k == 0;
            int i104 = this.f4628r;
            byte[] bArr10 = this.f4621i;
            int[] iArr6 = this.f4615a;
            byte b6 = -1;
            for (int i105 = 0; i105 < i100; i105++) {
                int i106 = (i105 + i101) * i104;
                int i107 = i106 + i103;
                int i108 = i107 + i102;
                int i109 = i106 + i104;
                if (i109 < i108) {
                    i108 = i109;
                }
                int i110 = bVar.c * i105;
                while (true) {
                    int i111 = i100;
                    if (i107 < i108) {
                        byte b7 = bArr10[i110];
                        int i112 = i101;
                        int i113 = b7 & 255;
                        if (i113 != b6) {
                            int i114 = iArr6[i113];
                            if (i114 != 0) {
                                iArr5[i107] = i114;
                            } else {
                                b6 = b7;
                            }
                        }
                        i110++;
                        i107++;
                        i100 = i111;
                        i101 = i112;
                    }
                }
            }
            this.f4629s = Boolean.valueOf(this.f4629s == null && z6 && b6 != -1);
        }
        if (this.f4625n && ((i13 = bVar.g) == 0 || i13 == 1)) {
            if (this.f4624m == null) {
                this.f4624m = h();
            }
            Bitmap bitmap3 = this.f4624m;
            int i115 = this.f4628r;
            bitmap3.setPixels(iArr, 0, i115, 0, 0, i115, this.f4627q);
        }
        Bitmap bitmapH = h();
        int i116 = this.f4628r;
        bitmapH.setPixels(iArr, 0, i116, 0, 0, i116, this.f4627q);
        return bitmapH;
    }
}
