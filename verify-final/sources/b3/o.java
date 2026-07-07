package b3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.h0;
import com.magicalstory.game2048.R;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class o extends View {
    public static final String U = o.class.getSimpleName();
    public float A;
    public int B;
    public float C;
    public float D;
    public int E;
    public int F;
    public int G;
    public Drawable H;
    public Drawable I;
    public Drawable J;
    public Bitmap K;
    public BitmapDrawable L;
    public BitmapDrawable M;
    public BitmapDrawable N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BitmapDrawable[] f1615f;
    public final n g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f1616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1619k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1620m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1621n;
    public int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1622p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1623q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1624r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1625s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1626u;
    public long v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f1627w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f1628x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public float f1629y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f1630z;

    public o(Context context) {
        super(context);
        this.f1615f = new BitmapDrawable[21];
        Paint paint = new Paint();
        this.f1616h = paint;
        this.f1617i = false;
        this.t = true;
        this.v = System.nanoTime();
        this.B = 0;
        this.C = 0.0f;
        this.D = 0.0f;
        this.E = 0;
        this.K = null;
        Resources resources = context.getResources();
        this.g = new n(context, this);
        try {
            this.H = resources.getDrawable(R.drawable.background_main);
            this.I = resources.getDrawable(R.drawable.light_up_view);
            this.J = resources.getDrawable(R.drawable.hide_view);
            setBackgroundColor(resources.getColor(R.color.background));
            paint.setTypeface(Typeface.createFromAsset(resources.getAssets(), "ClearSans-Bold.ttf"));
            paint.setAntiAlias(true);
        } catch (Exception e5) {
            Log.e(U, "Error getting assets?", e5);
        }
        setOnTouchListener(new i(this, context));
        this.g.i();
    }

    private int[] getCellRectangleIds() {
        int[] iArr = new int[21];
        iArr[0] = R.drawable.cell_rectangle;
        iArr[1] = R.drawable.cell_rectangle_2;
        iArr[2] = R.drawable.cell_rectangle_4;
        iArr[3] = R.drawable.cell_rectangle_8;
        iArr[4] = R.drawable.cell_rectangle_16;
        iArr[5] = R.drawable.cell_rectangle_32;
        iArr[6] = R.drawable.cell_rectangle_64;
        iArr[7] = R.drawable.cell_rectangle_128;
        iArr[8] = R.drawable.cell_rectangle_256;
        iArr[9] = R.drawable.cell_rectangle_512;
        iArr[10] = R.drawable.cell_rectangle_1024;
        iArr[11] = R.drawable.cell_rectangle_2048;
        for (int i3 = 12; i3 < 21; i3++) {
            iArr[i3] = R.drawable.cell_rectangle_4096;
        }
        return iArr;
    }

    public final int a() {
        return (int) ((this.f1616h.ascent() + this.f1616h.descent()) / 2.0f);
    }

    public final void b(Canvas canvas, boolean z4, boolean z5) {
        int i3 = this.l - this.f1618j;
        int i5 = this.f1620m - this.f1619k;
        int i6 = i3 / 2;
        int i7 = i5 / 2;
        if (!z4) {
            this.J.setAlpha(127);
            Drawable drawable = this.J;
            drawable.setBounds(0, 0, i3, i5);
            drawable.draw(canvas);
            this.J.setAlpha(255);
            this.f1616h.setColor(getResources().getColor(R.color.text_black));
            this.f1616h.setAlpha(255);
            this.f1616h.setTextSize(this.A);
            this.f1616h.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(getResources().getString(R.string.game_over), i6, i7 - a(), this.f1616h);
            return;
        }
        this.I.setAlpha(127);
        Drawable drawable2 = this.I;
        drawable2.setBounds(0, 0, i3, i5);
        drawable2.draw(canvas);
        this.I.setAlpha(255);
        this.f1616h.setColor(getResources().getColor(R.color.text_white));
        this.f1616h.setAlpha(255);
        this.f1616h.setTextSize(this.A);
        this.f1616h.setTextAlign(Paint.Align.CENTER);
        int iA = i7 - a();
        MMKV.b().a("win", true);
        float f5 = i6;
        canvas.drawText(getResources().getString(R.string.you_win), f5, iA, this.f1616h);
        this.f1616h.setTextSize(this.f1628x);
        canvas.drawText(getResources().getString(z5 ? R.string.go_on : R.string.for_now), f5, ((this.F * 2) + iA) - (a() * 2), this.f1616h);
    }

    public final void c(Canvas canvas, boolean z4) {
        Drawable drawable = z4 ? this.I : this.H;
        int i3 = this.o;
        int i5 = this.f1621n;
        int i6 = this.f1625s;
        drawable.setBounds(i3, i5, i3 + i6, i6 + i5);
        drawable.draw(canvas);
        Drawable drawable2 = getResources().getDrawable(R.drawable.ic_action_refresh);
        int i7 = this.o;
        int i8 = this.G;
        int i9 = this.f1621n;
        int i10 = this.f1625s;
        drawable2.setBounds(i7 + i8, i9 + i8, (i7 + i10) - i8, (i9 + i10) - i8);
        drawable2.draw(canvas);
    }

    public void d() {
        this.v = System.nanoTime();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        BitmapDrawable bitmapDrawable;
        int i3;
        int i5;
        Canvas canvas2;
        ArrayList<a> arrayList;
        q qVar;
        int i6;
        Canvas canvas3;
        BitmapDrawable bitmapDrawable2;
        Canvas canvas4 = canvas;
        canvas4.drawBitmap(this.K, 0.0f, 0.0f, this.f1616h);
        this.f1616h.setTextSize(this.f1628x);
        this.f1616h.setTextAlign(Paint.Align.CENTER);
        Paint paint = this.f1616h;
        StringBuilder sbL = androidx.activity.result.a.l("");
        sbL.append(this.g.f1604j);
        int iMeasureText = (int) paint.measureText(sbL.toString());
        Paint paint2 = this.f1616h;
        StringBuilder sbL2 = androidx.activity.result.a.l("");
        sbL2.append(this.g.f1603i);
        int iMeasureText2 = (int) paint2.measureText(sbL2.toString());
        int iMax = (this.F * 2) + Math.max(this.S, iMeasureText);
        int iMax2 = Math.max(this.T, iMeasureText2);
        int i7 = this.F;
        int i8 = (i7 * 2) + iMax2;
        int i9 = iMax / 2;
        int i10 = i8 / 2;
        int i11 = this.l;
        int i12 = i11 - iMax;
        int i13 = i12 - i7;
        int i14 = i13 - i8;
        this.H.setBounds(i12, this.O, i11, this.R);
        this.H.draw(canvas4);
        this.f1616h.setTextSize(this.f1627w);
        this.f1616h.setColor(getResources().getColor(R.color.text_brown));
        float f5 = i12 + i9;
        canvas4.drawText(getResources().getString(R.string.high_score), f5, this.P, this.f1616h);
        this.f1616h.setTextSize(this.f1628x);
        this.f1616h.setColor(getResources().getColor(R.color.text_white));
        canvas4.drawText(String.valueOf(this.g.f1604j), f5, this.Q, this.f1616h);
        this.H.setBounds(i14, this.O, i13, this.R);
        this.H.draw(canvas4);
        this.f1616h.setTextSize(this.f1627w);
        this.f1616h.setColor(getResources().getColor(R.color.text_brown));
        float f6 = i14 + i10;
        canvas4.drawText(getResources().getString(R.string.score), f6, this.P, this.f1616h);
        this.f1616h.setTextSize(this.f1628x);
        this.f1616h.setColor(getResources().getColor(R.color.text_white));
        canvas4.drawText(String.valueOf(this.g.f1603i), f6, this.Q, this.f1616h);
        if (!this.g.g() && !this.g.g.b()) {
            c(canvas4, true);
        }
        this.f1616h.setTextSize(this.C);
        this.f1616h.setTextAlign(Paint.Align.CENTER);
        int i15 = 0;
        while (true) {
            Objects.requireNonNull(this.g);
            int i16 = 4;
            int i17 = -1;
            if (i15 >= 4) {
                Canvas canvas5 = canvas4;
                double dA = 1.0d;
                if (!this.g.g()) {
                    this.f1617i = false;
                    for (a aVar : this.g.g.f1569a) {
                        if (aVar.f1566d == 0) {
                            dA = aVar.a();
                        }
                    }
                    if (!this.g.e()) {
                        bitmapDrawable = this.g.d() ? this.L : null;
                    } else if (this.g.b()) {
                        this.f1617i = true;
                        bitmapDrawable = this.M;
                    } else {
                        bitmapDrawable = this.N;
                    }
                    if (bitmapDrawable != null) {
                        bitmapDrawable.setBounds(this.f1618j, this.f1619k, this.l, this.f1620m);
                        bitmapDrawable.setAlpha((int) (dA * 255.0d));
                        bitmapDrawable.draw(canvas5);
                    }
                }
                if (!this.g.b()) {
                    this.f1616h.setTextAlign(Paint.Align.LEFT);
                    this.f1616h.setTextSize(this.f1628x);
                    this.f1616h.setColor(getResources().getColor(R.color.text_black));
                    canvas5.drawText(getResources().getString(R.string.endless), this.f1618j, this.f1621n - (a() * 2), this.f1616h);
                }
                if (!this.g.g.b()) {
                    if (this.g.g() || !this.t) {
                        return;
                    }
                    invalidate();
                    this.t = false;
                    return;
                }
                invalidate(this.f1618j, this.f1619k, this.l, this.f1620m);
                long jNanoTime = System.nanoTime();
                b bVar = this.g.g;
                long j3 = jNanoTime - this.v;
                Objects.requireNonNull(bVar);
                ArrayList<a> arrayList2 = new ArrayList();
                for (a aVar2 : bVar.f1569a) {
                    long j5 = aVar2.g + j3;
                    aVar2.g = j5;
                    if (aVar2.f1567e + aVar2.f1568f < j5) {
                        arrayList2.add(aVar2);
                        bVar.c--;
                    }
                }
                ArrayList<a>[][] arrayListArr = bVar.f1570b;
                int length = arrayListArr.length;
                for (int i18 = 0; i18 < length; i18++) {
                    ArrayList<a>[] arrayListArr2 = arrayListArr[i18];
                    int length2 = arrayListArr2.length;
                    for (int i19 = 0; i19 < length2; i19++) {
                        for (a aVar3 : arrayListArr2[i19]) {
                            ArrayList<a>[][] arrayListArr3 = arrayListArr;
                            int i20 = length;
                            long j6 = aVar3.g + j3;
                            aVar3.g = j6;
                            long j7 = j3;
                            ArrayList<a>[] arrayListArr4 = arrayListArr2;
                            int i21 = length2;
                            if (aVar3.f1567e + aVar3.f1568f < j6) {
                                arrayList2.add(aVar3);
                                bVar.c--;
                            }
                            arrayListArr2 = arrayListArr4;
                            arrayListArr = arrayListArr3;
                            length = i20;
                            j3 = j7;
                            length2 = i21;
                        }
                    }
                }
                for (a aVar4 : arrayList2) {
                    int i22 = aVar4.f1574a;
                    ((i22 == -1 && aVar4.f1575b == -1) ? bVar.f1569a : bVar.f1570b[i22][aVar4.f1575b]).remove(aVar4);
                }
                this.v = jNanoTime;
                return;
            }
            int i23 = 0;
            while (true) {
                Objects.requireNonNull(this.g);
                if (i23 < i16) {
                    int i24 = this.f1618j;
                    int i25 = this.E;
                    int i26 = this.B;
                    int i27 = i26 + i25;
                    int i28 = (i27 * i15) + i24 + i25;
                    int i29 = i28 + i26;
                    int i30 = (i27 * i23) + this.f1619k + i25;
                    int i31 = i26 + i30;
                    h0 h0Var = this.g.f1601f;
                    q qVar2 = h0Var.o(i15, i23) ? ((q[][]) h0Var.f951f)[i15][i23] : null;
                    if (qVar2 != null) {
                        int i32 = qVar2.c;
                        if (i32 <= 0) {
                            throw new IllegalArgumentException();
                        }
                        int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(i32);
                        ArrayList<a> arrayList3 = this.g.g.f1570b[i15][i23];
                        int size = arrayList3.size() - 1;
                        boolean z4 = false;
                        while (size >= 0) {
                            a aVar5 = arrayList3.get(size);
                            int i33 = aVar5.f1566d;
                            if (i33 == i17) {
                                z4 = true;
                            }
                            int i34 = i23;
                            int i35 = size;
                            boolean z5 = z4;
                            if (aVar5.g >= aVar5.f1568f) {
                                if (i33 == -1) {
                                    float fA = (float) aVar5.a();
                                    this.f1616h.setTextSize(this.C * fA);
                                    float f7 = (1.0f - fA) * (this.B / 2);
                                    this.f1615f[iNumberOfLeadingZeros].setBounds((int) (i28 + f7), (int) (i30 + f7), (int) (i29 - f7), (int) (i31 - f7));
                                    bitmapDrawable2 = this.f1615f[iNumberOfLeadingZeros];
                                } else if (i33 == 1) {
                                    double dA2 = aVar5.a();
                                    float f8 = (float) (((((-0.5d) * dA2) * dA2) / 2.0d) + (0.375d * dA2) + 1.0d);
                                    this.f1616h.setTextSize(this.C * f8);
                                    float f9 = (1.0f - f8) * (this.B / 2);
                                    this.f1615f[iNumberOfLeadingZeros].setBounds((int) (i28 + f9), (int) (i30 + f9), (int) (i29 - f9), (int) (i31 - f9));
                                    bitmapDrawable2 = this.f1615f[iNumberOfLeadingZeros];
                                } else {
                                    if (i33 == 0) {
                                        double dA3 = aVar5.a();
                                        int i36 = arrayList3.size() >= 2 ? iNumberOfLeadingZeros - 1 : iNumberOfLeadingZeros;
                                        int[] iArr = aVar5.c;
                                        int i37 = iArr[0];
                                        int i38 = iArr[1];
                                        int i39 = qVar2.f1574a;
                                        arrayList = arrayList3;
                                        int i40 = qVar2.f1575b;
                                        int i41 = i39 - i37;
                                        qVar = qVar2;
                                        int i42 = this.B + this.E;
                                        i6 = i15;
                                        double d5 = dA3 - 1.0d;
                                        int i43 = (int) (((double) (i41 * i42)) * d5 * 1.0d);
                                        int i44 = (int) (((double) ((i40 - i38) * i42)) * d5 * 1.0d);
                                        this.f1615f[i36].setBounds(i28 + i43, i30 + i44, i43 + i29, i44 + i31);
                                        canvas3 = canvas;
                                        this.f1615f[i36].draw(canvas3);
                                    } else {
                                        qVar = qVar2;
                                        arrayList = arrayList3;
                                        i6 = i15;
                                        canvas3 = canvas4;
                                    }
                                    z4 = true;
                                }
                                bitmapDrawable2.draw(canvas4);
                                qVar = qVar2;
                                arrayList = arrayList3;
                                i6 = i15;
                                canvas3 = canvas4;
                                z4 = true;
                            } else {
                                qVar = qVar2;
                                z4 = z5;
                                i6 = i15;
                                arrayList = arrayList3;
                                canvas3 = canvas4;
                            }
                            size = i35 - 1;
                            i17 = -1;
                            canvas4 = canvas3;
                            i15 = i6;
                            i23 = i34;
                            arrayList3 = arrayList;
                            qVar2 = qVar;
                        }
                        i3 = i15;
                        i5 = i23;
                        canvas2 = canvas4;
                        if (!z4) {
                            this.f1615f[iNumberOfLeadingZeros].setBounds(i28, i30, i29, i31);
                            this.f1615f[iNumberOfLeadingZeros].draw(canvas2);
                        }
                    } else {
                        i3 = i15;
                        i5 = i23;
                        canvas2 = canvas4;
                    }
                    i23 = i5 + 1;
                    i16 = 4;
                    i17 = -1;
                    canvas4 = canvas2;
                    i15 = i3;
                }
            }
            i15++;
            canvas4 = canvas4;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i3, int i5, int i6, int i7) {
        Paint paint;
        Resources resources;
        super.onSizeChanged(i3, i5, i6, i7);
        Objects.requireNonNull(this.g);
        Objects.requireNonNull(this.g);
        int iMin = Math.min(i3 / 5, i5 / 7);
        this.B = iMin;
        this.E = iMin / 7;
        int i8 = iMin / 2;
        int i9 = (i5 / 2) + i8;
        this.f1625s = i8;
        Objects.requireNonNull(this.g);
        Objects.requireNonNull(this.g);
        double d5 = i3 / 2;
        int i10 = this.B;
        int i11 = this.E;
        double d6 = 2.0d;
        double d7 = ((double) (i10 + i11)) * 2.0d;
        double d8 = i11 / 2;
        int i12 = (int) ((d5 - d7) - d8);
        this.f1618j = i12;
        int i13 = (int) (d5 + d7 + d8);
        this.l = i13;
        double d9 = i9;
        this.f1619k = (int) ((d9 - d7) - d8);
        this.f1620m = (int) (d7 + d9 + d8);
        float f5 = i13 - i12;
        this.f1616h.setTextSize(i10);
        this.C = (r4 * r4) / Math.max(this.B, this.f1616h.measureText("0000"));
        this.f1616h.setTextAlign(Paint.Align.CENTER);
        this.f1616h.setTextSize(1000.0f);
        this.f1630z = Math.min((f5 / this.f1616h.measureText(getResources().getString(R.string.instructions))) * 1000.0f, this.C / 1.5f);
        this.A = Math.min(Math.min(((f5 - (this.E * 2)) / this.f1616h.measureText(getResources().getString(R.string.game_over))) * 1000.0f, this.C * 2.0f), ((f5 - (this.E * 2)) / this.f1616h.measureText(getResources().getString(R.string.you_win))) * 1000.0f);
        this.f1616h.setTextSize(this.B);
        float f6 = this.C;
        this.D = f6;
        float f7 = f6 / 3.0f;
        this.f1627w = f7;
        this.f1628x = (int) (((double) f6) / 1.5d);
        this.f1629y = f6 * 2.0f;
        this.F = (int) f7;
        this.G = (int) (f6 / 5.0f);
        this.f1616h.setTextSize(f7);
        int iA = a();
        this.O = (int) (((double) this.f1619k) - (((double) this.B) * 1.5d));
        int i14 = this.F;
        float f8 = this.f1627w / 2.0f;
        this.P = (int) (((r4 + i14) + f8) - iA);
        this.Q = (int) ((this.f1628x / 2.0f) + f8 + r3 + i14);
        this.S = (int) this.f1616h.measureText(getResources().getString(R.string.high_score));
        this.T = (int) this.f1616h.measureText(getResources().getString(R.string.score));
        this.f1616h.setTextSize(this.f1628x);
        int iA2 = (int) ((this.f1628x / 2.0f) + this.Q + a() + this.F);
        this.R = iA2;
        int i15 = (this.f1619k + iA2) / 2;
        int i16 = this.f1625s;
        this.f1621n = i15 - (i16 / 2);
        int i17 = this.l - i16;
        this.o = i17;
        double d10 = ((double) i16) * 1.1d;
        double d11 = this.G;
        int i18 = (int) ((((double) i17) - d10) - d11);
        this.f1622p = i18;
        int i19 = (int) ((((double) i18) - d10) - d11);
        this.f1624r = i19;
        this.f1623q = (int) ((((double) i19) - d10) - d11);
        d();
        Resources resources2 = getResources();
        int[] cellRectangleIds = getCellRectangleIds();
        this.f1616h.setTextAlign(Paint.Align.CENTER);
        int i20 = 1;
        while (true) {
            int length = this.f1615f.length;
            int i21 = R.color.text_black;
            if (i20 >= length) {
                break;
            }
            int iPow = (int) Math.pow(d6, i20);
            this.f1616h.setTextSize(this.D);
            float f9 = this.D;
            float f10 = this.B;
            this.f1616h.setTextSize(((f9 * f10) * 0.9f) / Math.max(f10 * 0.9f, this.f1616h.measureText(String.valueOf(iPow))));
            int i22 = this.B;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i22, i22, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable drawable = resources2.getDrawable(cellRectangleIds[i20]);
            int i23 = this.B;
            drawable.setBounds(0, 0, i23, i23);
            drawable.draw(canvas);
            int iA3 = a();
            if (iPow >= 8) {
                Paint paint2 = this.f1616h;
                resources = getResources();
                paint = paint2;
                i21 = R.color.text_white;
            } else {
                paint = this.f1616h;
                resources = getResources();
            }
            paint.setColor(resources.getColor(i21));
            canvas.drawText("" + iPow, this.B / 2, r9 - iA3, this.f1616h);
            this.f1615f[i20] = new BitmapDrawable(resources2, bitmapCreateBitmap);
            i20++;
            d6 = 2.0d;
        }
        this.K = Bitmap.createBitmap(i3, i5, Bitmap.Config.ARGB_8888);
        Canvas canvas2 = new Canvas(this.K);
        this.f1616h.setTextSize(this.f1629y);
        this.f1616h.setColor(getResources().getColor(R.color.text_black));
        this.f1616h.setTextAlign(Paint.Align.LEFT);
        canvas2.drawText(getResources().getString(R.string.game_header), this.f1618j, this.O - (a() * 2), this.f1616h);
        c(canvas2, false);
        Drawable drawable2 = this.H;
        int i24 = this.f1622p;
        int i25 = this.f1621n;
        int i26 = this.f1625s;
        drawable2.setBounds(i24, i25, i24 + i26, i26 + i25);
        drawable2.draw(canvas2);
        Drawable drawable3 = getResources().getDrawable(R.drawable.ic_action_undo);
        int i27 = this.f1622p;
        int i28 = this.G;
        int i29 = this.f1621n;
        int i30 = this.f1625s;
        drawable3.setBounds(i27 + i28, i29 + i28, (i27 + i30) - i28, (i29 + i30) - i28);
        drawable3.draw(canvas2);
        Drawable drawable4 = this.H;
        int i31 = this.f1623q;
        int i32 = this.f1621n;
        int i33 = this.f1625s;
        drawable4.setBounds(i31, i32, i31 + i33, i33 + i32);
        drawable4.draw(canvas2);
        Drawable drawable5 = getResources().getDrawable(R.drawable.ic_settings);
        int i34 = this.f1623q;
        int i35 = this.G;
        int i36 = this.f1621n;
        int i37 = this.f1625s;
        drawable5.setBounds(i34 + i35, i36 + i35, (i34 + i37) - i35, (i36 + i37) - i35);
        drawable5.draw(canvas2);
        Drawable drawable6 = this.H;
        int i38 = this.f1624r;
        int i39 = this.f1621n;
        int i40 = this.f1625s;
        drawable6.setBounds(i38, i39, i38 + i40, i40 + i39);
        drawable6.draw(canvas2);
        Drawable drawable7 = getResources().getDrawable(R.drawable.ic_store);
        int i41 = this.f1624r;
        int i42 = this.G;
        int i43 = this.f1621n;
        int i44 = this.f1625s;
        drawable7.setBounds(i41 + i42, i43 + i42, (i41 + i44) - i42, (i43 + i44) - i42);
        drawable7.draw(canvas2);
        Drawable drawable8 = this.H;
        drawable8.setBounds(this.f1618j, this.f1619k, this.l, this.f1620m);
        drawable8.draw(canvas2);
        Drawable drawable9 = getResources().getDrawable(R.drawable.cell_rectangle);
        int i45 = 0;
        while (true) {
            Objects.requireNonNull(this.g);
            if (i45 >= 4) {
                break;
            }
            int i46 = 0;
            while (true) {
                Objects.requireNonNull(this.g);
                if (i46 < 4) {
                    int i47 = this.f1618j;
                    int i48 = this.E;
                    int i49 = this.B;
                    int i50 = i49 + i48;
                    int i51 = (i50 * i45) + i47 + i48;
                    int i52 = (i50 * i46) + this.f1619k + i48;
                    drawable9.setBounds(i51, i52, i51 + i49, i49 + i52);
                    drawable9.draw(canvas2);
                    i46++;
                }
            }
            i45++;
        }
        if (this.f1626u) {
            this.f1616h.setTextSize(this.f1630z);
            this.f1616h.setTextAlign(Paint.Align.LEFT);
            canvas2.drawText(getResources().getString(R.string.instructions), this.f1618j, (this.f1620m - (a() * 2)) + this.F, this.f1616h);
        }
        Resources resources3 = getResources();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(this.l - this.f1618j, this.f1620m - this.f1619k, Bitmap.Config.ARGB_8888);
        b(new Canvas(bitmapCreateBitmap2), true, true);
        this.M = new BitmapDrawable(resources3, bitmapCreateBitmap2);
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(this.l - this.f1618j, this.f1620m - this.f1619k, Bitmap.Config.ARGB_8888);
        b(new Canvas(bitmapCreateBitmap3), true, false);
        this.N = new BitmapDrawable(resources3, bitmapCreateBitmap3);
        Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap(this.l - this.f1618j, this.f1620m - this.f1619k, Bitmap.Config.ARGB_8888);
        b(new Canvas(bitmapCreateBitmap4), false, false);
        this.L = new BitmapDrawable(resources3, bitmapCreateBitmap4);
    }
}
