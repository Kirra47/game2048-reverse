package v2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f4134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f4135b;
    public e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f4136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f4137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f4138f;
    public c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4139h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f4140i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f4141j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f4142k;
    public e l;

    public i() {
        this.f4134a = new h();
        this.f4135b = new h();
        this.c = new h();
        this.f4136d = new h();
        this.f4137e = new v2.a(0.0f);
        this.f4138f = new v2.a(0.0f);
        this.g = new v2.a(0.0f);
        this.f4139h = new v2.a(0.0f);
        this.f4140i = new e();
        this.f4141j = new e();
        this.f4142k = new e();
        this.l = new e();
    }

    public static b a(Context context, int i3, int i5, c cVar) {
        if (i5 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i3);
            i3 = i5;
            context = contextThemeWrapper;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i3, s.d.Z);
        try {
            int i6 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i7 = typedArrayObtainStyledAttributes.getInt(3, i6);
            int i8 = typedArrayObtainStyledAttributes.getInt(4, i6);
            int i9 = typedArrayObtainStyledAttributes.getInt(2, i6);
            int i10 = typedArrayObtainStyledAttributes.getInt(1, i6);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, cVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            b bVar = new b();
            e eVarR = e.r(i7);
            bVar.f4143a = eVarR;
            b.b(eVarR);
            bVar.f4146e = cVarC2;
            e eVarR2 = e.r(i8);
            bVar.f4144b = eVarR2;
            b.b(eVarR2);
            bVar.f4147f = cVarC3;
            e eVarR3 = e.r(i9);
            bVar.c = eVarR3;
            b.b(eVarR3);
            bVar.g = cVarC4;
            e eVarR4 = e.r(i10);
            bVar.f4145d = eVarR4;
            b.b(eVarR4);
            bVar.f4148h = cVarC5;
            return bVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static b b(Context context, AttributeSet attributeSet, int i3, int i5) {
        v2.a aVar = new v2.a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.T, i3, i5);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i3, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        if (typedValuePeekValue == null) {
            return cVar;
        }
        int i5 = typedValuePeekValue.type;
        return i5 == 5 ? new v2.a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics())) : i5 == 6 ? new g(typedValuePeekValue.getFraction(1.0f, 1.0f)) : cVar;
    }

    public boolean d(RectF rectF) {
        boolean z4 = this.l.getClass().equals(e.class) && this.f4141j.getClass().equals(e.class) && this.f4140i.getClass().equals(e.class) && this.f4142k.getClass().equals(e.class);
        float fA = this.f4137e.a(rectF);
        return z4 && ((this.f4138f.a(rectF) > fA ? 1 : (this.f4138f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f4139h.a(rectF) > fA ? 1 : (this.f4139h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f4135b instanceof h) && (this.f4134a instanceof h) && (this.c instanceof h) && (this.f4136d instanceof h));
    }

    public i e(float f5) {
        b bVar = new b(this);
        bVar.e(f5);
        bVar.f(f5);
        bVar.d(f5);
        bVar.c(f5);
        return bVar.a();
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public e f4143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f4144b;
        public e c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f4145d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f4146e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f4147f;
        public c g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f4148h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public e f4149i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public e f4150j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public e f4151k;
        public e l;

        public b() {
            this.f4143a = new h();
            this.f4144b = new h();
            this.c = new h();
            this.f4145d = new h();
            this.f4146e = new v2.a(0.0f);
            this.f4147f = new v2.a(0.0f);
            this.g = new v2.a(0.0f);
            this.f4148h = new v2.a(0.0f);
            this.f4149i = new e();
            this.f4150j = new e();
            this.f4151k = new e();
            this.l = new e();
        }

        public static float b(e eVar) {
            Object obj;
            if (eVar instanceof h) {
                obj = (h) eVar;
            } else {
                if (!(eVar instanceof d)) {
                    return -1.0f;
                }
                obj = (d) eVar;
            }
            Objects.requireNonNull(obj);
            return -1.0f;
        }

        public i a() {
            return new i(this, null);
        }

        public b c(float f5) {
            this.f4148h = new v2.a(f5);
            return this;
        }

        public b d(float f5) {
            this.g = new v2.a(f5);
            return this;
        }

        public b e(float f5) {
            this.f4146e = new v2.a(f5);
            return this;
        }

        public b f(float f5) {
            this.f4147f = new v2.a(f5);
            return this;
        }

        public b(i iVar) {
            this.f4143a = new h();
            this.f4144b = new h();
            this.c = new h();
            this.f4145d = new h();
            this.f4146e = new v2.a(0.0f);
            this.f4147f = new v2.a(0.0f);
            this.g = new v2.a(0.0f);
            this.f4148h = new v2.a(0.0f);
            this.f4149i = new e();
            this.f4150j = new e();
            this.f4151k = new e();
            this.l = new e();
            this.f4143a = iVar.f4134a;
            this.f4144b = iVar.f4135b;
            this.c = iVar.c;
            this.f4145d = iVar.f4136d;
            this.f4146e = iVar.f4137e;
            this.f4147f = iVar.f4138f;
            this.g = iVar.g;
            this.f4148h = iVar.f4139h;
            this.f4149i = iVar.f4140i;
            this.f4150j = iVar.f4141j;
            this.f4151k = iVar.f4142k;
            this.l = iVar.l;
        }
    }

    public i(b bVar, a aVar) {
        this.f4134a = bVar.f4143a;
        this.f4135b = bVar.f4144b;
        this.c = bVar.c;
        this.f4136d = bVar.f4145d;
        this.f4137e = bVar.f4146e;
        this.f4138f = bVar.f4147f;
        this.g = bVar.g;
        this.f4139h = bVar.f4148h;
        this.f4140i = bVar.f4149i;
        this.f4141j = bVar.f4150j;
        this.f4142k = bVar.f4151k;
        this.l = bVar.l;
    }
}
