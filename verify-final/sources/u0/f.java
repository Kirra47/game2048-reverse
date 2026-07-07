package u0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import z.c;

/* JADX INFO: loaded from: classes.dex */
public class f extends u0.e {
    public static final PorterDuff.Mode o = PorterDuff.Mode.SRC_IN;
    public h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuffColorFilter f4008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorFilter f4009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4011k;
    public final float[] l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Matrix f4012m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Rect f4013n;

    public static class b extends AbstractC0085f {
        public b() {
        }

        public b(b bVar) {
            super(bVar);
        }
    }

    public static class c extends AbstractC0085f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int[] f4014e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public y.b f4015f;
        public float g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public y.b f4016h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f4017i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f4018j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f4019k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f4020m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public Paint.Cap f4021n;
        public Paint.Join o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public float f4022p;

        public c() {
            this.g = 0.0f;
            this.f4017i = 1.0f;
            this.f4018j = 1.0f;
            this.f4019k = 0.0f;
            this.l = 1.0f;
            this.f4020m = 0.0f;
            this.f4021n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.f4022p = 4.0f;
        }

        public c(c cVar) {
            super(cVar);
            this.g = 0.0f;
            this.f4017i = 1.0f;
            this.f4018j = 1.0f;
            this.f4019k = 0.0f;
            this.l = 1.0f;
            this.f4020m = 0.0f;
            this.f4021n = Paint.Cap.BUTT;
            this.o = Paint.Join.MITER;
            this.f4022p = 4.0f;
            this.f4014e = cVar.f4014e;
            this.f4015f = cVar.f4015f;
            this.g = cVar.g;
            this.f4017i = cVar.f4017i;
            this.f4016h = cVar.f4016h;
            this.c = cVar.c;
            this.f4018j = cVar.f4018j;
            this.f4019k = cVar.f4019k;
            this.l = cVar.l;
            this.f4020m = cVar.f4020m;
            this.f4021n = cVar.f4021n;
            this.o = cVar.o;
            this.f4022p = cVar.f4022p;
        }

        @Override // u0.f.e
        public boolean a() {
            return this.f4016h.c() || this.f4015f.c();
        }

        @Override // u0.f.e
        public boolean b(int[] iArr) {
            return this.f4015f.d(iArr) | this.f4016h.d(iArr);
        }

        public float getFillAlpha() {
            return this.f4018j;
        }

        public int getFillColor() {
            return this.f4016h.c;
        }

        public float getStrokeAlpha() {
            return this.f4017i;
        }

        public int getStrokeColor() {
            return this.f4015f.c;
        }

        public float getStrokeWidth() {
            return this.g;
        }

        public float getTrimPathEnd() {
            return this.l;
        }

        public float getTrimPathOffset() {
            return this.f4020m;
        }

        public float getTrimPathStart() {
            return this.f4019k;
        }

        public void setFillAlpha(float f5) {
            this.f4018j = f5;
        }

        public void setFillColor(int i3) {
            this.f4016h.c = i3;
        }

        public void setStrokeAlpha(float f5) {
            this.f4017i = f5;
        }

        public void setStrokeColor(int i3) {
            this.f4015f.c = i3;
        }

        public void setStrokeWidth(float f5) {
            this.g = f5;
        }

        public void setTrimPathEnd(float f5) {
            this.l = f5;
        }

        public void setTrimPathOffset(float f5) {
            this.f4020m = f5;
        }

        public void setTrimPathStart(float f5) {
            this.f4019k = f5;
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f4023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList<e> f4024b;
        public float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f4025d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f4026e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f4027f;
        public float g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f4028h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f4029i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Matrix f4030j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f4031k;
        public int[] l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f4032m;

        public d() {
            super(null);
            this.f4023a = new Matrix();
            this.f4024b = new ArrayList<>();
            this.c = 0.0f;
            this.f4025d = 0.0f;
            this.f4026e = 0.0f;
            this.f4027f = 1.0f;
            this.g = 1.0f;
            this.f4028h = 0.0f;
            this.f4029i = 0.0f;
            this.f4030j = new Matrix();
            this.f4032m = null;
        }

        public d(d dVar, n.a<String, Object> aVar) {
            AbstractC0085f bVar;
            super(null);
            this.f4023a = new Matrix();
            this.f4024b = new ArrayList<>();
            this.c = 0.0f;
            this.f4025d = 0.0f;
            this.f4026e = 0.0f;
            this.f4027f = 1.0f;
            this.g = 1.0f;
            this.f4028h = 0.0f;
            this.f4029i = 0.0f;
            Matrix matrix = new Matrix();
            this.f4030j = matrix;
            this.f4032m = null;
            this.c = dVar.c;
            this.f4025d = dVar.f4025d;
            this.f4026e = dVar.f4026e;
            this.f4027f = dVar.f4027f;
            this.g = dVar.g;
            this.f4028h = dVar.f4028h;
            this.f4029i = dVar.f4029i;
            this.l = dVar.l;
            String str = dVar.f4032m;
            this.f4032m = str;
            this.f4031k = dVar.f4031k;
            if (str != null) {
                aVar.put(str, this);
            }
            matrix.set(dVar.f4030j);
            ArrayList<e> arrayList = dVar.f4024b;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                e eVar = arrayList.get(i3);
                if (eVar instanceof d) {
                    this.f4024b.add(new d((d) eVar, aVar));
                } else {
                    if (eVar instanceof c) {
                        bVar = new c((c) eVar);
                    } else {
                        if (!(eVar instanceof b)) {
                            throw new IllegalStateException("Unknown object in the tree!");
                        }
                        bVar = new b((b) eVar);
                    }
                    this.f4024b.add(bVar);
                    String str2 = bVar.f4034b;
                    if (str2 != null) {
                        aVar.put(str2, bVar);
                    }
                }
            }
        }

        @Override // u0.f.e
        public boolean a() {
            for (int i3 = 0; i3 < this.f4024b.size(); i3++) {
                if (this.f4024b.get(i3).a()) {
                    return true;
                }
            }
            return false;
        }

        @Override // u0.f.e
        public boolean b(int[] iArr) {
            boolean zB = false;
            for (int i3 = 0; i3 < this.f4024b.size(); i3++) {
                zB |= this.f4024b.get(i3).b(iArr);
            }
            return zB;
        }

        public final void c() {
            this.f4030j.reset();
            this.f4030j.postTranslate(-this.f4025d, -this.f4026e);
            this.f4030j.postScale(this.f4027f, this.g);
            this.f4030j.postRotate(this.c, 0.0f, 0.0f);
            this.f4030j.postTranslate(this.f4028h + this.f4025d, this.f4029i + this.f4026e);
        }

        public String getGroupName() {
            return this.f4032m;
        }

        public Matrix getLocalMatrix() {
            return this.f4030j;
        }

        public float getPivotX() {
            return this.f4025d;
        }

        public float getPivotY() {
            return this.f4026e;
        }

        public float getRotation() {
            return this.c;
        }

        public float getScaleX() {
            return this.f4027f;
        }

        public float getScaleY() {
            return this.g;
        }

        public float getTranslateX() {
            return this.f4028h;
        }

        public float getTranslateY() {
            return this.f4029i;
        }

        public void setPivotX(float f5) {
            if (f5 != this.f4025d) {
                this.f4025d = f5;
                c();
            }
        }

        public void setPivotY(float f5) {
            if (f5 != this.f4026e) {
                this.f4026e = f5;
                c();
            }
        }

        public void setRotation(float f5) {
            if (f5 != this.c) {
                this.c = f5;
                c();
            }
        }

        public void setScaleX(float f5) {
            if (f5 != this.f4027f) {
                this.f4027f = f5;
                c();
            }
        }

        public void setScaleY(float f5) {
            if (f5 != this.g) {
                this.g = f5;
                c();
            }
        }

        public void setTranslateX(float f5) {
            if (f5 != this.f4028h) {
                this.f4028h = f5;
                c();
            }
        }

        public void setTranslateY(float f5) {
            if (f5 != this.f4029i) {
                this.f4029i = f5;
                c();
            }
        }
    }

    public static abstract class e {
        public e() {
        }

        public e(a aVar) {
        }

        public boolean a() {
            return false;
        }

        public boolean b(int[] iArr) {
            return false;
        }
    }

    /* JADX INFO: renamed from: u0.f$f, reason: collision with other inner class name */
    public static abstract class AbstractC0085f extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.a[] f4033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4034b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4035d;

        public AbstractC0085f() {
            super(null);
            this.f4033a = null;
            this.c = 0;
        }

        public AbstractC0085f(AbstractC0085f abstractC0085f) {
            super(null);
            this.f4033a = null;
            this.c = 0;
            this.f4034b = abstractC0085f.f4034b;
            this.f4035d = abstractC0085f.f4035d;
            this.f4033a = z.c.e(abstractC0085f.f4033a);
        }

        public c.a[] getPathData() {
            return this.f4033a;
        }

        public String getPathName() {
            return this.f4034b;
        }

        public void setPathData(c.a[] aVarArr) {
            if (!z.c.a(this.f4033a, aVarArr)) {
                this.f4033a = z.c.e(aVarArr);
                return;
            }
            c.a[] aVarArr2 = this.f4033a;
            for (int i3 = 0; i3 < aVarArr.length; i3++) {
                aVarArr2[i3].f4577a = aVarArr[i3].f4577a;
                for (int i5 = 0; i5 < aVarArr[i3].f4578b.length; i5++) {
                    aVarArr2[i3].f4578b[i5] = aVarArr[i3].f4578b[i5];
                }
            }
        }
    }

    public static class g {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final Matrix f4036q = new Matrix();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Path f4037a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f4038b;
        public final Matrix c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Paint f4039d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Paint f4040e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public PathMeasure f4041f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final d f4042h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f4043i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f4044j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f4045k;
        public float l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f4046m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f4047n;
        public Boolean o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final n.a<String, Object> f4048p;

        public g() {
            this.c = new Matrix();
            this.f4043i = 0.0f;
            this.f4044j = 0.0f;
            this.f4045k = 0.0f;
            this.l = 0.0f;
            this.f4046m = 255;
            this.f4047n = null;
            this.o = null;
            this.f4048p = new n.a<>();
            this.f4042h = new d();
            this.f4037a = new Path();
            this.f4038b = new Path();
        }

        public g(g gVar) {
            this.c = new Matrix();
            this.f4043i = 0.0f;
            this.f4044j = 0.0f;
            this.f4045k = 0.0f;
            this.l = 0.0f;
            this.f4046m = 255;
            this.f4047n = null;
            this.o = null;
            n.a<String, Object> aVar = new n.a<>();
            this.f4048p = aVar;
            this.f4042h = new d(gVar.f4042h, aVar);
            this.f4037a = new Path(gVar.f4037a);
            this.f4038b = new Path(gVar.f4038b);
            this.f4043i = gVar.f4043i;
            this.f4044j = gVar.f4044j;
            this.f4045k = gVar.f4045k;
            this.l = gVar.l;
            this.g = gVar.g;
            this.f4046m = gVar.f4046m;
            this.f4047n = gVar.f4047n;
            String str = gVar.f4047n;
            if (str != null) {
                aVar.put(str, this);
            }
            this.o = gVar.o;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r11v0 */
        /* JADX WARN: Type inference failed for: r11v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r11v18 */
        public final void a(d dVar, Matrix matrix, Canvas canvas, int i3, int i5, ColorFilter colorFilter) {
            g gVar;
            g gVar2 = this;
            dVar.f4023a.set(matrix);
            dVar.f4023a.preConcat(dVar.f4030j);
            canvas.save();
            ?? r11 = 0;
            int i6 = 0;
            while (i6 < dVar.f4024b.size()) {
                e eVar = dVar.f4024b.get(i6);
                if (eVar instanceof d) {
                    a((d) eVar, dVar.f4023a, canvas, i3, i5, colorFilter);
                } else {
                    if (eVar instanceof AbstractC0085f) {
                        AbstractC0085f abstractC0085f = (AbstractC0085f) eVar;
                        float f5 = i3 / gVar2.f4045k;
                        float f6 = i5 / gVar2.l;
                        float fMin = Math.min(f5, f6);
                        Matrix matrix2 = dVar.f4023a;
                        gVar2.c.set(matrix2);
                        gVar2.c.postScale(f5, f6);
                        float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                        matrix2.mapVectors(fArr);
                        float fHypot = (float) Math.hypot(fArr[r11], fArr[1]);
                        float fHypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                        float f7 = (fArr[r11] * fArr[3]) - (fArr[1] * fArr[2]);
                        float fMax = Math.max(fHypot, fHypot2);
                        float fAbs = fMax > 0.0f ? Math.abs(f7) / fMax : 0.0f;
                        if (fAbs == 0.0f) {
                            gVar = this;
                        } else {
                            gVar = this;
                            Path path = gVar.f4037a;
                            Objects.requireNonNull(abstractC0085f);
                            path.reset();
                            c.a[] aVarArr = abstractC0085f.f4033a;
                            if (aVarArr != null) {
                                c.a.b(aVarArr, path);
                            }
                            Path path2 = gVar.f4037a;
                            gVar.f4038b.reset();
                            if (abstractC0085f instanceof b) {
                                gVar.f4038b.setFillType(abstractC0085f.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                gVar.f4038b.addPath(path2, gVar.c);
                                canvas.clipPath(gVar.f4038b);
                            } else {
                                c cVar = (c) abstractC0085f;
                                float f8 = cVar.f4019k;
                                if (f8 != 0.0f || cVar.l != 1.0f) {
                                    float f9 = cVar.f4020m;
                                    float f10 = (f8 + f9) % 1.0f;
                                    float f11 = (cVar.l + f9) % 1.0f;
                                    if (gVar.f4041f == null) {
                                        gVar.f4041f = new PathMeasure();
                                    }
                                    gVar.f4041f.setPath(gVar.f4037a, r11);
                                    float length = gVar.f4041f.getLength();
                                    float f12 = f10 * length;
                                    float f13 = f11 * length;
                                    path2.reset();
                                    if (f12 > f13) {
                                        gVar.f4041f.getSegment(f12, length, path2, true);
                                        gVar.f4041f.getSegment(0.0f, f13, path2, true);
                                    } else {
                                        gVar.f4041f.getSegment(f12, f13, path2, true);
                                    }
                                    path2.rLineTo(0.0f, 0.0f);
                                }
                                gVar.f4038b.addPath(path2, gVar.c);
                                y.b bVar = cVar.f4016h;
                                if (bVar.b() || bVar.c != 0) {
                                    y.b bVar2 = cVar.f4016h;
                                    if (gVar.f4040e == null) {
                                        Paint paint = new Paint(1);
                                        gVar.f4040e = paint;
                                        paint.setStyle(Paint.Style.FILL);
                                    }
                                    Paint paint2 = gVar.f4040e;
                                    if (bVar2.b()) {
                                        Shader shader = bVar2.f4482a;
                                        shader.setLocalMatrix(gVar.c);
                                        paint2.setShader(shader);
                                        paint2.setAlpha(Math.round(cVar.f4018j * 255.0f));
                                    } else {
                                        paint2.setShader(null);
                                        paint2.setAlpha(255);
                                        int i7 = bVar2.c;
                                        float f14 = cVar.f4018j;
                                        PorterDuff.Mode mode = f.o;
                                        paint2.setColor((i7 & 16777215) | (((int) (Color.alpha(i7) * f14)) << 24));
                                    }
                                    paint2.setColorFilter(colorFilter);
                                    gVar.f4038b.setFillType(cVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    canvas.drawPath(gVar.f4038b, paint2);
                                }
                                y.b bVar3 = cVar.f4015f;
                                if (bVar3.b() || bVar3.c != 0) {
                                    y.b bVar4 = cVar.f4015f;
                                    if (gVar.f4039d == null) {
                                        Paint paint3 = new Paint(1);
                                        gVar.f4039d = paint3;
                                        paint3.setStyle(Paint.Style.STROKE);
                                    }
                                    Paint paint4 = gVar.f4039d;
                                    Paint.Join join = cVar.o;
                                    if (join != null) {
                                        paint4.setStrokeJoin(join);
                                    }
                                    Paint.Cap cap = cVar.f4021n;
                                    if (cap != null) {
                                        paint4.setStrokeCap(cap);
                                    }
                                    paint4.setStrokeMiter(cVar.f4022p);
                                    if (bVar4.b()) {
                                        Shader shader2 = bVar4.f4482a;
                                        shader2.setLocalMatrix(gVar.c);
                                        paint4.setShader(shader2);
                                        paint4.setAlpha(Math.round(cVar.f4017i * 255.0f));
                                    } else {
                                        paint4.setShader(null);
                                        paint4.setAlpha(255);
                                        int i8 = bVar4.c;
                                        float f15 = cVar.f4017i;
                                        PorterDuff.Mode mode2 = f.o;
                                        paint4.setColor((i8 & 16777215) | (((int) (Color.alpha(i8) * f15)) << 24));
                                    }
                                    paint4.setColorFilter(colorFilter);
                                    paint4.setStrokeWidth(cVar.g * fAbs * fMin);
                                    canvas.drawPath(gVar.f4038b, paint4);
                                }
                            }
                        }
                    }
                    i6++;
                    gVar2 = gVar;
                    r11 = 0;
                }
                gVar = gVar2;
                i6++;
                gVar2 = gVar;
                r11 = 0;
            }
            canvas.restore();
        }

        public float getAlpha() {
            return getRootAlpha() / 255.0f;
        }

        public int getRootAlpha() {
            return this.f4046m;
        }

        public void setAlpha(float f5) {
            setRootAlpha((int) (f5 * 255.0f));
        }

        public void setRootAlpha(int i3) {
            this.f4046m = i3;
        }
    }

    public static class h extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public g f4050b;
        public ColorStateList c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public PorterDuff.Mode f4051d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4052e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Bitmap f4053f;
        public ColorStateList g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public PorterDuff.Mode f4054h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4055i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4056j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f4057k;
        public Paint l;

        public h() {
            this.c = null;
            this.f4051d = f.o;
            this.f4050b = new g();
        }

        public h(h hVar) {
            this.c = null;
            this.f4051d = f.o;
            if (hVar != null) {
                this.f4049a = hVar.f4049a;
                g gVar = new g(hVar.f4050b);
                this.f4050b = gVar;
                if (hVar.f4050b.f4040e != null) {
                    gVar.f4040e = new Paint(hVar.f4050b.f4040e);
                }
                if (hVar.f4050b.f4039d != null) {
                    this.f4050b.f4039d = new Paint(hVar.f4050b.f4039d);
                }
                this.c = hVar.c;
                this.f4051d = hVar.f4051d;
                this.f4052e = hVar.f4052e;
            }
        }

        public boolean a() {
            g gVar = this.f4050b;
            if (gVar.o == null) {
                gVar.o = Boolean.valueOf(gVar.f4042h.a());
            }
            return gVar.o.booleanValue();
        }

        public void b(int i3, int i5) {
            this.f4053f.eraseColor(0);
            Canvas canvas = new Canvas(this.f4053f);
            g gVar = this.f4050b;
            gVar.a(gVar.f4042h, g.f4036q, canvas, i3, i5, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4049a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new f(this);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new f(this);
        }
    }

    public static class i extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f4058a;

        public i(Drawable.ConstantState constantState) {
            this.f4058a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f4058a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f4058a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            f fVar = new f();
            fVar.f4007f = (VectorDrawable) this.f4058a.newDrawable();
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            f fVar = new f();
            fVar.f4007f = (VectorDrawable) this.f4058a.newDrawable(resources);
            return fVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            f fVar = new f();
            fVar.f4007f = (VectorDrawable) this.f4058a.newDrawable(resources, theme);
            return fVar;
        }
    }

    public f() {
        this.f4011k = true;
        this.l = new float[9];
        this.f4012m = new Matrix();
        this.f4013n = new Rect();
        this.g = new h();
    }

    public f(h hVar) {
        this.f4011k = true;
        this.l = new float[9];
        this.f4012m = new Matrix();
        this.f4013n = new Rect();
        this.g = hVar;
        this.f4008h = b(hVar.c, hVar.f4051d);
    }

    public static f a(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        f fVar = new f();
        fVar.inflate(resources, xmlPullParser, attributeSet, theme);
        return fVar;
    }

    public PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f4007f;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d5  */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        copyBounds(this.f4013n);
        if (this.f4013n.width() <= 0 || this.f4013n.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f4009i;
        if (colorFilter == null) {
            colorFilter = this.f4008h;
        }
        canvas.getMatrix(this.f4012m);
        this.f4012m.getValues(this.l);
        float fAbs = Math.abs(this.l[0]);
        float fAbs2 = Math.abs(this.l[4]);
        float fAbs3 = Math.abs(this.l[1]);
        float fAbs4 = Math.abs(this.l[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iMin = Math.min(2048, (int) (this.f4013n.width() * fAbs));
        int iMin2 = Math.min(2048, (int) (this.f4013n.height() * fAbs2));
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        Rect rect = this.f4013n;
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && a0.a.b(this) == 1) {
            canvas.translate(this.f4013n.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        this.f4013n.offsetTo(0, 0);
        h hVar = this.g;
        Bitmap bitmap = hVar.f4053f;
        if (bitmap == null) {
            hVar.f4053f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            hVar.f4057k = true;
        } else {
            if (!(iMin == bitmap.getWidth() && iMin2 == hVar.f4053f.getHeight())) {
            }
        }
        if (this.f4011k) {
            h hVar2 = this.g;
            if (!(!hVar2.f4057k && hVar2.g == hVar2.c && hVar2.f4054h == hVar2.f4051d && hVar2.f4056j == hVar2.f4052e && hVar2.f4055i == hVar2.f4050b.getRootAlpha())) {
                this.g.b(iMin, iMin2);
                h hVar3 = this.g;
                hVar3.g = hVar3.c;
                hVar3.f4054h = hVar3.f4051d;
                hVar3.f4055i = hVar3.f4050b.getRootAlpha();
                hVar3.f4056j = hVar3.f4052e;
                hVar3.f4057k = false;
            }
        } else {
            this.g.b(iMin, iMin2);
        }
        h hVar4 = this.g;
        Rect rect2 = this.f4013n;
        if ((hVar4.f4050b.getRootAlpha() < 255) || colorFilter != null) {
            if (hVar4.l == null) {
                Paint paint2 = new Paint();
                hVar4.l = paint2;
                paint2.setFilterBitmap(true);
            }
            hVar4.l.setAlpha(hVar4.f4050b.getRootAlpha());
            hVar4.l.setColorFilter(colorFilter);
            paint = hVar4.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(hVar4.f4053f, (Rect) null, rect2, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.getAlpha() : this.g.f4050b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.g.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.getColorFilter() : this.f4009i;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f4007f != null && Build.VERSION.SDK_INT >= 24) {
            return new i(this.f4007f.getConstantState());
        }
        this.g.f4049a = getChangingConfigurations();
        return this.g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.g.f4050b.f4044j;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.g.f4050b.f4043i;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        ColorStateList colorStateListA;
        g gVar;
        int i3;
        ArrayDeque arrayDeque;
        g gVar2;
        d dVar;
        c cVar;
        TypedArray typedArray;
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        h hVar = this.g;
        hVar.f4050b = new g();
        TypedArray typedArrayD = y.g.d(resources, theme, attributeSet, u0.a.f3987a);
        h hVar2 = this.g;
        g gVar3 = hVar2.f4050b;
        int i5 = !y.g.c(xmlPullParser, "tintMode") ? -1 : typedArrayD.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        hVar2.f4051d = mode;
        int i7 = 1;
        if (y.g.c(xmlPullParser, "tint")) {
            TypedValue typedValue = new TypedValue();
            typedArrayD.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i8 < 28 || i8 > 31) {
                Resources resources2 = typedArrayD.getResources();
                try {
                    colorStateListA = y.a.a(resources2, resources2.getXml(typedArrayD.getResourceId(1, 0)), theme);
                } catch (Exception e5) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e5);
                    colorStateListA = null;
                }
            } else {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            }
        } else {
            colorStateListA = null;
        }
        if (colorStateListA != null) {
            hVar2.c = colorStateListA;
        }
        boolean z4 = hVar2.f4052e;
        if (y.g.c(xmlPullParser, "autoMirrored")) {
            z4 = typedArrayD.getBoolean(5, z4);
        }
        hVar2.f4052e = z4;
        float f5 = gVar3.f4045k;
        if (y.g.c(xmlPullParser, "viewportWidth")) {
            f5 = typedArrayD.getFloat(7, f5);
        }
        gVar3.f4045k = f5;
        float f6 = gVar3.l;
        if (y.g.c(xmlPullParser, "viewportHeight")) {
            f6 = typedArrayD.getFloat(8, f6);
        }
        gVar3.l = f6;
        if (gVar3.f4045k <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f6 <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        gVar3.f4043i = typedArrayD.getDimension(3, gVar3.f4043i);
        float dimension = typedArrayD.getDimension(2, gVar3.f4044j);
        gVar3.f4044j = dimension;
        if (gVar3.f4043i <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(typedArrayD.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = gVar3.getAlpha();
        if (y.g.c(xmlPullParser, "alpha")) {
            alpha = typedArrayD.getFloat(4, alpha);
        }
        gVar3.setAlpha(alpha);
        String string = typedArrayD.getString(0);
        if (string != null) {
            gVar3.f4047n = string;
            gVar3.f4048p.put(string, gVar3);
        }
        typedArrayD.recycle();
        hVar.f4049a = getChangingConfigurations();
        hVar.f4057k = true;
        h hVar3 = this.g;
        g gVar4 = hVar3.f4050b;
        ArrayDeque arrayDeque2 = new ArrayDeque();
        arrayDeque2.push(gVar4.f4042h);
        int eventType = xmlPullParser.getEventType();
        boolean z5 = true;
        for (int depth = xmlPullParser.getDepth() + 1; eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != i6); depth = i3) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                d dVar2 = (d) arrayDeque2.peek();
                if ("path".equals(name)) {
                    c cVar2 = new c();
                    TypedArray typedArrayD2 = y.g.d(resources, theme, attributeSet, u0.a.c);
                    cVar2.f4014e = null;
                    if (y.g.c(xmlPullParser, "pathData")) {
                        String string2 = typedArrayD2.getString(0);
                        if (string2 != null) {
                            cVar2.f4034b = string2;
                        }
                        String string3 = typedArrayD2.getString(2);
                        if (string3 != null) {
                            cVar2.f4033a = z.c.c(string3);
                        }
                        arrayDeque = arrayDeque2;
                        gVar2 = gVar4;
                        i3 = depth;
                        dVar = dVar2;
                        cVar = cVar2;
                        cVar.f4016h = y.g.a(typedArrayD2, xmlPullParser, theme, "fillColor", 1, 0);
                        float f7 = cVar.f4018j;
                        if (y.g.c(xmlPullParser, "fillAlpha")) {
                            f7 = typedArrayD2.getFloat(12, f7);
                        }
                        cVar.f4018j = f7;
                        int i9 = !y.g.c(xmlPullParser, "strokeLineCap") ? -1 : typedArrayD2.getInt(8, -1);
                        Paint.Cap cap = cVar.f4021n;
                        if (i9 == 0) {
                            cap = Paint.Cap.BUTT;
                        } else if (i9 == 1) {
                            cap = Paint.Cap.ROUND;
                        } else if (i9 == 2) {
                            cap = Paint.Cap.SQUARE;
                        }
                        cVar.f4021n = cap;
                        int i10 = !y.g.c(xmlPullParser, "strokeLineJoin") ? -1 : typedArrayD2.getInt(9, -1);
                        Paint.Join join = cVar.o;
                        if (i10 == 0) {
                            join = Paint.Join.MITER;
                        } else if (i10 == 1) {
                            join = Paint.Join.ROUND;
                        } else if (i10 == 2) {
                            join = Paint.Join.BEVEL;
                        }
                        cVar.o = join;
                        float f8 = cVar.f4022p;
                        if (y.g.c(xmlPullParser, "strokeMiterLimit")) {
                            f8 = typedArrayD2.getFloat(10, f8);
                        }
                        cVar.f4022p = f8;
                        typedArray = typedArrayD2;
                        cVar.f4015f = y.g.a(typedArrayD2, xmlPullParser, theme, "strokeColor", 3, 0);
                        float f9 = cVar.f4017i;
                        if (y.g.c(xmlPullParser, "strokeAlpha")) {
                            f9 = typedArray.getFloat(11, f9);
                        }
                        cVar.f4017i = f9;
                        float f10 = cVar.g;
                        if (y.g.c(xmlPullParser, "strokeWidth")) {
                            f10 = typedArray.getFloat(4, f10);
                        }
                        cVar.g = f10;
                        float f11 = cVar.l;
                        if (y.g.c(xmlPullParser, "trimPathEnd")) {
                            f11 = typedArray.getFloat(6, f11);
                        }
                        cVar.l = f11;
                        float f12 = cVar.f4020m;
                        if (y.g.c(xmlPullParser, "trimPathOffset")) {
                            f12 = typedArray.getFloat(7, f12);
                        }
                        cVar.f4020m = f12;
                        float f13 = cVar.f4019k;
                        if (y.g.c(xmlPullParser, "trimPathStart")) {
                            f13 = typedArray.getFloat(5, f13);
                        }
                        cVar.f4019k = f13;
                        int i11 = cVar.c;
                        if (y.g.c(xmlPullParser, "fillType")) {
                            i11 = typedArray.getInt(13, i11);
                        }
                        cVar.c = i11;
                    } else {
                        arrayDeque = arrayDeque2;
                        gVar2 = gVar4;
                        typedArray = typedArrayD2;
                        cVar = cVar2;
                        i3 = depth;
                        dVar = dVar2;
                    }
                    typedArray.recycle();
                    dVar.f4024b.add(cVar);
                    if (cVar.getPathName() != null) {
                        gVar = gVar2;
                        gVar.f4048p.put(cVar.getPathName(), cVar);
                    } else {
                        gVar = gVar2;
                    }
                    hVar3.f4049a |= cVar.f4035d;
                    arrayDeque2 = arrayDeque;
                    z5 = false;
                } else {
                    ArrayDeque arrayDeque3 = arrayDeque2;
                    gVar = gVar4;
                    i3 = depth;
                    if ("clip-path".equals(name)) {
                        b bVar = new b();
                        if (y.g.c(xmlPullParser, "pathData")) {
                            TypedArray typedArrayD3 = y.g.d(resources, theme, attributeSet, u0.a.f3989d);
                            String string4 = typedArrayD3.getString(0);
                            if (string4 != null) {
                                bVar.f4034b = string4;
                            }
                            String string5 = typedArrayD3.getString(1);
                            if (string5 != null) {
                                bVar.f4033a = z.c.c(string5);
                            }
                            bVar.c = !y.g.c(xmlPullParser, "fillType") ? 0 : typedArrayD3.getInt(2, 0);
                            typedArrayD3.recycle();
                        }
                        dVar2.f4024b.add(bVar);
                        if (bVar.getPathName() != null) {
                            gVar.f4048p.put(bVar.getPathName(), bVar);
                        }
                        hVar3.f4049a = bVar.f4035d | hVar3.f4049a;
                    } else if ("group".equals(name)) {
                        d dVar3 = new d();
                        TypedArray typedArrayD4 = y.g.d(resources, theme, attributeSet, u0.a.f3988b);
                        dVar3.l = null;
                        float f14 = dVar3.c;
                        if (y.g.c(xmlPullParser, "rotation")) {
                            f14 = typedArrayD4.getFloat(5, f14);
                        }
                        dVar3.c = f14;
                        dVar3.f4025d = typedArrayD4.getFloat(1, dVar3.f4025d);
                        dVar3.f4026e = typedArrayD4.getFloat(2, dVar3.f4026e);
                        float f15 = dVar3.f4027f;
                        if (y.g.c(xmlPullParser, "scaleX")) {
                            f15 = typedArrayD4.getFloat(3, f15);
                        }
                        dVar3.f4027f = f15;
                        float f16 = dVar3.g;
                        if (y.g.c(xmlPullParser, "scaleY")) {
                            f16 = typedArrayD4.getFloat(4, f16);
                        }
                        dVar3.g = f16;
                        float f17 = dVar3.f4028h;
                        if (y.g.c(xmlPullParser, "translateX")) {
                            f17 = typedArrayD4.getFloat(6, f17);
                        }
                        dVar3.f4028h = f17;
                        float f18 = dVar3.f4029i;
                        if (y.g.c(xmlPullParser, "translateY")) {
                            f18 = typedArrayD4.getFloat(7, f18);
                        }
                        dVar3.f4029i = f18;
                        String string6 = typedArrayD4.getString(0);
                        if (string6 != null) {
                            dVar3.f4032m = string6;
                        }
                        dVar3.c();
                        typedArrayD4.recycle();
                        dVar2.f4024b.add(dVar3);
                        arrayDeque2 = arrayDeque3;
                        arrayDeque2.push(dVar3);
                        if (dVar3.getGroupName() != null) {
                            gVar.f4048p.put(dVar3.getGroupName(), dVar3);
                        }
                        hVar3.f4049a = dVar3.f4031k | hVar3.f4049a;
                    }
                    arrayDeque2 = arrayDeque3;
                }
            } else {
                gVar = gVar4;
                i3 = depth;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque2.pop();
                }
            }
            eventType = xmlPullParser.next();
            i6 = 3;
            i7 = 1;
            gVar4 = gVar;
        }
        if (z5) {
            throw new XmlPullParserException("no path defined");
        }
        this.f4008h = b(hVar.c, hVar.f4051d);
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.isAutoMirrored() : this.g.f4052e;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        h hVar;
        ColorStateList colorStateList;
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.isStateful() : super.isStateful() || ((hVar = this.g) != null && (hVar.a() || ((colorStateList = this.g.c) != null && colorStateList.isStateful())));
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f4010j && super.mutate() == this) {
            this.g = new h(this.g);
            this.f4010j = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        boolean z4 = false;
        h hVar = this.g;
        ColorStateList colorStateList = hVar.c;
        if (colorStateList != null && (mode = hVar.f4051d) != null) {
            this.f4008h = b(colorStateList, mode);
            invalidateSelf();
            z4 = true;
        }
        if (hVar.a()) {
            boolean zB = hVar.f4050b.f4042h.b(iArr);
            hVar.f4057k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z4;
    }

    @Override // android.graphics.drawable.Drawable
    public void scheduleSelf(Runnable runnable, long j3) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j3);
        } else {
            super.scheduleSelf(runnable, j3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else if (this.g.f4050b.getRootAlpha() != i3) {
            this.g.f4050b.setRootAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z4) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.setAutoMirrored(z4);
        } else {
            this.g.f4052e = z4;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f4009i = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            a0.a.d(drawable, i3);
        } else {
            setTintList(ColorStateList.valueOf(i3));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            a0.a.e(drawable, colorStateList);
            return;
        }
        h hVar = this.g;
        if (hVar.c != colorStateList) {
            hVar.c = colorStateList;
            this.f4008h = b(colorStateList, hVar.f4051d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            a0.a.f(drawable, mode);
            return;
        }
        h hVar = this.g;
        if (hVar.f4051d != mode) {
            hVar.f4051d = mode;
            this.f4008h = b(hVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        Drawable drawable = this.f4007f;
        return drawable != null ? drawable.setVisible(z4, z5) : super.setVisible(z4, z5);
    }

    @Override // android.graphics.drawable.Drawable
    public void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f4007f;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }
}
