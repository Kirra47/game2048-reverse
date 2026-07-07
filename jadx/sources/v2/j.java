package v2;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Objects;
import v2.f;
import v2.l;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l[] f4152a = new l[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Matrix[] f4153b = new Matrix[4];
    public final Matrix[] c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PointF f4154d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f4155e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f4156f = new Path();
    public final l g = new l();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f4157h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f4158i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Path f4159j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Path f4160k = new Path();
    public boolean l = true;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f4161a = new j();
    }

    public interface b {
    }

    public j() {
        for (int i3 = 0; i3 < 4; i3++) {
            this.f4152a[i3] = new l();
            this.f4153b[i3] = new Matrix();
            this.c[i3] = new Matrix();
        }
    }

    public void a(i iVar, float f5, RectF rectF, b bVar, Path path) {
        float fCenterX;
        float f6;
        l lVar;
        Matrix matrix;
        Path path2;
        float f7;
        float f8;
        path.rewind();
        this.f4155e.rewind();
        this.f4156f.rewind();
        this.f4156f.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (i3 < 4) {
            c cVar = i3 != 1 ? i3 != 2 ? i3 != 3 ? iVar.f4138f : iVar.f4137e : iVar.f4139h : iVar.g;
            e eVar = i3 != 1 ? i3 != 2 ? i3 != 3 ? iVar.f4135b : iVar.f4134a : iVar.f4136d : iVar.c;
            l lVar2 = this.f4152a[i3];
            Objects.requireNonNull(eVar);
            eVar.B(lVar2, 90.0f, f5, cVar.a(rectF));
            int i5 = i3 + 1;
            float f9 = i5 * 90;
            this.f4153b[i3].reset();
            PointF pointF = this.f4154d;
            if (i3 == 1) {
                f7 = rectF.right;
            } else if (i3 != 2) {
                f7 = i3 != 3 ? rectF.right : rectF.left;
                f8 = rectF.top;
                pointF.set(f7, f8);
                Matrix matrix2 = this.f4153b[i3];
                PointF pointF2 = this.f4154d;
                matrix2.setTranslate(pointF2.x, pointF2.y);
                this.f4153b[i3].preRotate(f9);
                float[] fArr = this.f4157h;
                l[] lVarArr = this.f4152a;
                fArr[0] = lVarArr[i3].c;
                fArr[1] = lVarArr[i3].f4165d;
                this.f4153b[i3].mapPoints(fArr);
                this.c[i3].reset();
                Matrix matrix3 = this.c[i3];
                float[] fArr2 = this.f4157h;
                matrix3.setTranslate(fArr2[0], fArr2[1]);
                this.c[i3].preRotate(f9);
                i3 = i5;
            } else {
                f7 = rectF.left;
            }
            f8 = rectF.bottom;
            pointF.set(f7, f8);
            Matrix matrix22 = this.f4153b[i3];
            PointF pointF22 = this.f4154d;
            matrix22.setTranslate(pointF22.x, pointF22.y);
            this.f4153b[i3].preRotate(f9);
            float[] fArr3 = this.f4157h;
            l[] lVarArr2 = this.f4152a;
            fArr3[0] = lVarArr2[i3].c;
            fArr3[1] = lVarArr2[i3].f4165d;
            this.f4153b[i3].mapPoints(fArr3);
            this.c[i3].reset();
            Matrix matrix32 = this.c[i3];
            float[] fArr22 = this.f4157h;
            matrix32.setTranslate(fArr22[0], fArr22[1]);
            this.c[i3].preRotate(f9);
            i3 = i5;
        }
        int i6 = 0;
        while (i6 < 4) {
            float[] fArr4 = this.f4157h;
            l[] lVarArr3 = this.f4152a;
            fArr4[0] = lVarArr3[i6].f4163a;
            fArr4[1] = lVarArr3[i6].f4164b;
            this.f4153b[i6].mapPoints(fArr4);
            float[] fArr5 = this.f4157h;
            if (i6 == 0) {
                path.moveTo(fArr5[0], fArr5[1]);
            } else {
                path.lineTo(fArr5[0], fArr5[1]);
            }
            this.f4152a[i6].c(this.f4153b[i6], path);
            if (bVar != null) {
                l lVar3 = this.f4152a[i6];
                Matrix matrix4 = this.f4153b[i6];
                f.a aVar = (f.a) bVar;
                BitSet bitSet = f.this.f4102i;
                Objects.requireNonNull(lVar3);
                bitSet.set(i6, false);
                l.f[] fVarArr = f.this.g;
                lVar3.b(lVar3.f4167f);
                fVarArr[i6] = new k(lVar3, new ArrayList(lVar3.f4168h), new Matrix(matrix4));
            }
            int i7 = i6 + 1;
            int i8 = i7 % 4;
            float[] fArr6 = this.f4157h;
            l[] lVarArr4 = this.f4152a;
            fArr6[0] = lVarArr4[i6].c;
            fArr6[1] = lVarArr4[i6].f4165d;
            this.f4153b[i6].mapPoints(fArr6);
            float[] fArr7 = this.f4158i;
            l[] lVarArr5 = this.f4152a;
            fArr7[0] = lVarArr5[i8].f4163a;
            fArr7[1] = lVarArr5[i8].f4164b;
            this.f4153b[i8].mapPoints(fArr7);
            float f10 = this.f4157h[0];
            float[] fArr8 = this.f4158i;
            float fMax = Math.max(((float) Math.hypot(f10 - fArr8[0], r13[1] - fArr8[1])) - 0.001f, 0.0f);
            float[] fArr9 = this.f4157h;
            l[] lVarArr6 = this.f4152a;
            fArr9[0] = lVarArr6[i6].c;
            fArr9[1] = lVarArr6[i6].f4165d;
            this.f4153b[i6].mapPoints(fArr9);
            if (i6 == 1 || i6 == 3) {
                fCenterX = rectF.centerX();
                f6 = this.f4157h[0];
            } else {
                fCenterX = rectF.centerY();
                f6 = this.f4157h[1];
            }
            float fAbs = Math.abs(fCenterX - f6);
            this.g.e(0.0f, 0.0f, 270.0f, 0.0f);
            (i6 != 1 ? i6 != 2 ? i6 != 3 ? iVar.f4141j : iVar.f4140i : iVar.l : iVar.f4142k).D(fMax, fAbs, f5, this.g);
            this.f4159j.reset();
            this.g.c(this.c[i6], this.f4159j);
            if (this.l && (b(this.f4159j, i6) || b(this.f4159j, i8))) {
                Path path3 = this.f4159j;
                path3.op(path3, this.f4156f, Path.Op.DIFFERENCE);
                float[] fArr10 = this.f4157h;
                l lVar4 = this.g;
                fArr10[0] = lVar4.f4163a;
                fArr10[1] = lVar4.f4164b;
                this.c[i6].mapPoints(fArr10);
                Path path4 = this.f4155e;
                float[] fArr11 = this.f4157h;
                path4.moveTo(fArr11[0], fArr11[1]);
                lVar = this.g;
                matrix = this.c[i6];
                path2 = this.f4155e;
            } else {
                lVar = this.g;
                matrix = this.c[i6];
                path2 = path;
            }
            lVar.c(matrix, path2);
            if (bVar != null) {
                l lVar5 = this.g;
                Matrix matrix5 = this.c[i6];
                f.a aVar2 = (f.a) bVar;
                Objects.requireNonNull(lVar5);
                f.this.f4102i.set(i6 + 4, false);
                l.f[] fVarArr2 = f.this.f4101h;
                lVar5.b(lVar5.f4167f);
                fVarArr2[i6] = new k(lVar5, new ArrayList(lVar5.f4168h), new Matrix(matrix5));
            }
            i6 = i7;
        }
        path.close();
        this.f4155e.close();
        if (this.f4155e.isEmpty()) {
            return;
        }
        path.op(this.f4155e, Path.Op.UNION);
    }

    public final boolean b(Path path, int i3) {
        this.f4160k.reset();
        this.f4152a[i3].c(this.f4153b[i3], this.f4160k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f4160k.computeBounds(rectF, true);
        path.op(this.f4160k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }
}
