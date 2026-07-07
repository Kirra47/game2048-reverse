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
    public float f4163a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f4164b;

    @Deprecated
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f4165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public float f4166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public float f4167f;
    public final List<e> g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List<f> f4168h = new ArrayList();

    public static class a extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c f4169b;

        public a(c cVar) {
            this.f4169b = cVar;
        }

        @Override // v2.l.f
        public void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas) {
            c cVar = this.f4169b;
            float f5 = cVar.f4176f;
            float f6 = cVar.g;
            c cVar2 = this.f4169b;
            RectF rectF = new RectF(cVar2.f4173b, cVar2.c, cVar2.f4174d, cVar2.f4175e);
            boolean z4 = f6 < 0.0f;
            Path path = aVar.g;
            if (z4) {
                int[] iArr = u2.a.f4056k;
                iArr[0] = 0;
                iArr[1] = aVar.f4061f;
                iArr[2] = aVar.f4060e;
                iArr[3] = aVar.f4059d;
            } else {
                path.rewind();
                path.moveTo(rectF.centerX(), rectF.centerY());
                path.arcTo(rectF, f5, f6);
                path.close();
                float f7 = -i3;
                rectF.inset(f7, f7);
                int[] iArr2 = u2.a.f4056k;
                iArr2[0] = 0;
                iArr2[1] = aVar.f4059d;
                iArr2[2] = aVar.f4060e;
                iArr2[3] = aVar.f4061f;
            }
            float fWidth = rectF.width() / 2.0f;
            if (fWidth <= 0.0f) {
                return;
            }
            float f8 = 1.0f - (i3 / fWidth);
            float[] fArr = u2.a.l;
            fArr[1] = f8;
            fArr[2] = ((1.0f - f8) / 2.0f) + f8;
            aVar.f4058b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, u2.a.f4056k, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            if (!z4) {
                canvas.clipPath(path, Region.Op.DIFFERENCE);
                canvas.drawPath(path, aVar.f4062h);
            }
            canvas.drawArc(rectF, f5, f6, true, aVar.f4058b);
            canvas.restore();
        }
    }

    public static class b extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f4170b;
        public final float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f4171d;

        public b(d dVar, float f5, float f6) {
            this.f4170b = dVar;
            this.c = f5;
            this.f4171d = f6;
        }

        @Override // v2.l.f
        public void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas) {
            d dVar = this.f4170b;
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(dVar.c - this.f4171d, dVar.f4177b - this.c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.c, this.f4171d);
            matrix2.preRotate(b());
            Objects.requireNonNull(aVar);
            rectF.bottom += i3;
            rectF.offset(0.0f, -i3);
            int[] iArr = u2.a.f4054i;
            iArr[0] = aVar.f4061f;
            iArr[1] = aVar.f4060e;
            iArr[2] = aVar.f4059d;
            Paint paint = aVar.c;
            float f5 = rectF.left;
            paint.setShader(new LinearGradient(f5, rectF.top, f5, rectF.bottom, iArr, u2.a.f4055j, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix2);
            canvas.drawRect(rectF, aVar.c);
            canvas.restore();
        }

        public float b() {
            d dVar = this.f4170b;
            return (float) Math.toDegrees(Math.atan((dVar.c - this.f4171d) / (dVar.f4177b - this.c)));
        }
    }

    public static class c extends e {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final RectF f4172h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f4173b;

        @Deprecated
        public float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f4174d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Deprecated
        public float f4175e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Deprecated
        public float f4176f;

        @Deprecated
        public float g;

        public c(float f5, float f6, float f7, float f8) {
            this.f4173b = f5;
            this.c = f6;
            this.f4174d = f7;
            this.f4175e = f8;
        }

        @Override // v2.l.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f4178a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f4172h;
            rectF.set(this.f4173b, this.c, this.f4174d, this.f4175e);
            path.arcTo(rectF, this.f4176f, this.g, false);
            path.transform(matrix);
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f4177b;
        public float c;

        @Override // v2.l.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f4178a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f4177b, this.c);
            path.transform(matrix);
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Matrix f4178a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Matrix f4179a = new Matrix();

        public abstract void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas);
    }

    public l() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public void a(float f5, float f6, float f7, float f8, float f9, float f10) {
        c cVar = new c(f5, f6, f7, f8);
        cVar.f4176f = f9;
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
        this.f4168h.add(aVar);
        this.f4166e = f12;
        double d5 = f11;
        this.c = (((f7 - f5) / 2.0f) * ((float) Math.cos(Math.toRadians(d5)))) + ((f5 + f7) * 0.5f);
        this.f4165d = (((f8 - f6) / 2.0f) * ((float) Math.sin(Math.toRadians(d5)))) + ((f6 + f8) * 0.5f);
    }

    public final void b(float f5) {
        float f6 = this.f4166e;
        if (f6 == f5) {
            return;
        }
        float f7 = ((f5 - f6) + 360.0f) % 360.0f;
        if (f7 > 180.0f) {
            return;
        }
        float f8 = this.c;
        float f9 = this.f4165d;
        c cVar = new c(f8, f9, f8, f9);
        cVar.f4176f = this.f4166e;
        cVar.g = f7;
        this.f4168h.add(new a(cVar));
        this.f4166e = f5;
    }

    public void c(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.g.get(i3).a(matrix, path);
        }
    }

    public void d(float f5, float f6) {
        d dVar = new d();
        dVar.f4177b = f5;
        dVar.c = f6;
        this.g.add(dVar);
        b bVar = new b(dVar, this.c, this.f4165d);
        float fB = bVar.b() + 270.0f;
        float fB2 = bVar.b() + 270.0f;
        b(fB);
        this.f4168h.add(bVar);
        this.f4166e = fB2;
        this.c = f5;
        this.f4165d = f6;
    }

    public void e(float f5, float f6, float f7, float f8) {
        this.f4163a = f5;
        this.f4164b = f6;
        this.c = f5;
        this.f4165d = f6;
        this.f4166e = f7;
        this.f4167f = (f7 + f8) % 360.0f;
        this.g.clear();
        this.f4168h.clear();
    }
}
