package v2;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f4177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f4178b;

    @Deprecated
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f4179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f4180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f4181f;
    public final List<e> g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<f> f4182h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f4183b;

        public a(c cVar) {
            this.f4183b = cVar;
        }

        @Override // v2.l.f
        public void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas) {
            c cVar = this.f4183b;
            float f5 = cVar.f4190f;
            float f6 = cVar.g;
            c cVar2 = this.f4183b;
            RectF rectF = new RectF(cVar2.f4187b, cVar2.c, cVar2.f4188d, cVar2.f4189e);
            boolean z4 = f6 < 0.0f;
            Path path = aVar.g;
            if (z4) {
                int[] iArr = u2.a.f4070k;
                iArr[0] = 0;
                iArr[1] = aVar.f4075f;
                iArr[2] = aVar.f4074e;
                iArr[3] = aVar.f4073d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f5, f6);
                path.close();
                float f7 = -i3;
                rectF.inset(f7, f7);
                int[] iArr2 = u2.a.f4070k;
                iArr2[0] = 0;
                iArr2[1] = aVar.f4073d;
                iArr2[2] = aVar.f4074e;
                iArr2[3] = aVar.f4075f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f8 = 1.0f - (i3 / fWidth);
            float[] fArr = u2.a.l;
            fArr[1] = f8;
            fArr[2] = ((1.0f - f8) / 2.0f) + f8;
            aVar.f4072b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, u2.a.f4070k, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z4) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f4076h);
            }
            canvas.drawArc(rectF, f5, f6, true, aVar.f4072b);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f4184b;
        public final float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f4185d;

        public b(d dVar, float f5, float f6) {
            this.f4184b = dVar;
            this.c = f5;
            this.f4185d = f6;
        }

        @Override // v2.l.f
        public void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas) {
            d dVar = this.f4184b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.c - this.f4185d, dVar.f4191b - this.c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.c, this.f4185d);
            matrix2.preRotate(b());
            Objects.requireNonNull(aVar);
            rectF.bottom += i3;
            rectF.offset(0.0f, -i3);
            int[] iArr = u2.a.f4068i;
            iArr[0] = aVar.f4075f;
            iArr[1] = aVar.f4074e;
            iArr[2] = aVar.f4073d;
            Paint paint = aVar.c;
            float f5 = rectF.left;
            paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, u2.a.f4069j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.c);
            canvas.restore();
        }

        public float b() {
            d dVar = this.f4184b;
            return (float) Math.toDegrees(Math.atan((dVar.c - this.f4185d) / (dVar.f4191b - this.c)));
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f4186h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f4187b;

        @Deprecated
        public float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f4188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f4189e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f4190f;

        @Deprecated
        public float g;

        public c(float f5, float f6, float f7, float f8) {
            this.f4187b = f5;
            this.c = f6;
            this.f4188d = f7;
            this.f4189e = f8;
        }

        @Override // v2.l.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f4192a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f4186h;
            rectF.set(this.f4187b, this.c, this.f4188d, this.f4189e);
            path.arcTo(rectF, this.f4190f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4191b;
        public float c;

        @Override // v2.l.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f4192a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f4191b, this.c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f4192a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f4193a = new Matrix();

        public abstract void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas);
    }

    public l() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public void a(float f5, float f6, float f7, float f8, float f9, float f10) {
        c cVar = new c(f5, f6, f7, f8);
        cVar.f4190f = f9;
        cVar.g = f10;
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f11 = f9 + f10;
        boolean z4 = f10 < 0.0f;
        if (z4) {
            f9 = (f9 + 180.0f) % 360.0f;
        }
        float f12 = z4 ? (180.0f + f11) % 360.0f : f11;
        b(f9);
        this.f4182h.add(aVar);
        this.f4180e = f12;
        double d5 = f11;
        this.c = (((f7 - f5) / 2.0f) * ((float) Math.cos(Math.toRadians(d5)))) + ((f5 + f7) * 0.5f);
        this.f4179d = (((f8 - f6) / 2.0f) * ((float) Math.sin(Math.toRadians(d5)))) + ((f6 + f8) * 0.5f);
    }

    public final void b(float f5) {
        float f6 = this.f4180e;
        if (f6 == f5) {
            return;
        }
        float f7 = ((f5 - f6) + 360.0f) % 360.0f;
        if (f7 > 180.0f) {
            return;
        }
        float f8 = this.c;
        float f9 = this.f4179d;
        c cVar = new c(f8, f9, f8, f9);
        cVar.f4190f = this.f4180e;
        cVar.g = f7;
        this.f4182h.add(new a(cVar));
        this.f4180e = f5;
    }

    public void c(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.g.get(i3).a(matrix, path);
        }
    }

    public void d(float f5, float f6) {
        d dVar = new d();
        dVar.f4191b = f5;
        dVar.c = f6;
        this.g.add(dVar);
        b bVar = new b(dVar, this.c, this.f4179d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f4182h.add(bVar);
        this.f4180e = fB2;
        this.c = f5;
        this.f4179d = f6;
    }

    public void e(float f5, float f6, float f7, float f8) {
        this.f4177a = f5;
        this.f4178b = f6;
        this.c = f5;
        this.f4179d = f6;
        this.f4180e = f7;
        this.f4181f = (f7 + f8) % 360.0f;
        this.g.clear();
        this.f4182h.clear();
    }
}
