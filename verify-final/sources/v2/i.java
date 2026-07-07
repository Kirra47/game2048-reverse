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
    public e f4148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f4149b;
    public e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e f4150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f4151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f4152f;
    public c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f4154i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public e f4155j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f4156k;
    public e l;

    public i() {
        this.f4148a = new h();
        this.f4149b = new h();
        this.c = new h();
        this.f4150d = new h();
        this.f4151e = new v2.a(0.0f);
        this.f4152f = new v2.a(0.0f);
        this.g = new v2.a(0.0f);
        this.f4153h = new v2.a(0.0f);
        this.f4154i = new e();
        this.f4155j = new e();
        this.f4156k = new e();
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
            bVar.f4157a = eVarR;
            b.b(eVarR);
            bVar.f4160e = cVarC2;
            e eVarR2 = e.r(i8);
            bVar.f4158b = eVarR2;
            b.b(eVarR2);
            bVar.f4161f = cVarC3;
            e eVarR3 = e.r(i9);
            bVar.c = eVarR3;
            b.b(eVarR3);
            bVar.g = cVarC4;
            e eVarR4 = e.r(i10);
            bVar.f4159d = eVarR4;
            b.b(eVarR4);
            bVar.f4162h = cVarC5;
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
        boolean z4 = this.l.getClass().equals(e.class) && this.f4155j.getClass().equals(e.class) && this.f4154i.getClass().equals(e.class) && this.f4156k.getClass().equals(e.class);
        float fA = this.f4151e.a(rectF);
        return z4 && ((this.f4152f.a(rectF) > fA ? 1 : (this.f4152f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f4153h.a(rectF) > fA ? 1 : (this.f4153h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f4149b instanceof h) && (this.f4148a instanceof h) && (this.c instanceof h) && (this.f4150d instanceof h));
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
        public e f4157a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f4158b;
        public e c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public e f4159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f4160e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f4161f;
        public c g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public c f4162h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public e f4163i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public e f4164j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public e f4165k;
        public e l;

        public b() {
            this.f4157a = new h();
            this.f4158b = new h();
            this.c = new h();
            this.f4159d = new h();
            this.f4160e = new v2.a(0.0f);
            this.f4161f = new v2.a(0.0f);
            this.g = new v2.a(0.0f);
            this.f4162h = new v2.a(0.0f);
            this.f4163i = new e();
            this.f4164j = new e();
            this.f4165k = new e();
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
            this.f4162h = new v2.a(f5);
            return this;
        }

        public b d(float f5) {
            this.g = new v2.a(f5);
            return this;
        }

        public b e(float f5) {
            this.f4160e = new v2.a(f5);
            return this;
        }

        public b f(float f5) {
            this.f4161f = new v2.a(f5);
            return this;
        }

        public b(i iVar) {
            this.f4157a = new h();
            this.f4158b = new h();
            this.c = new h();
            this.f4159d = new h();
            this.f4160e = new v2.a(0.0f);
            this.f4161f = new v2.a(0.0f);
            this.g = new v2.a(0.0f);
            this.f4162h = new v2.a(0.0f);
            this.f4163i = new e();
            this.f4164j = new e();
            this.f4165k = new e();
            this.l = new e();
            this.f4157a = iVar.f4148a;
            this.f4158b = iVar.f4149b;
            this.c = iVar.c;
            this.f4159d = iVar.f4150d;
            this.f4160e = iVar.f4151e;
            this.f4161f = iVar.f4152f;
            this.g = iVar.g;
            this.f4162h = iVar.f4153h;
            this.f4163i = iVar.f4154i;
            this.f4164j = iVar.f4155j;
            this.f4165k = iVar.f4156k;
            this.l = iVar.l;
        }
    }

    public i(b bVar, a aVar) {
        this.f4148a = bVar.f4157a;
        this.f4149b = bVar.f4158b;
        this.c = bVar.c;
        this.f4150d = bVar.f4159d;
        this.f4151e = bVar.f4160e;
        this.f4152f = bVar.f4161f;
        this.g = bVar.g;
        this.f4153h = bVar.f4162h;
        this.f4154i = bVar.f4163i;
        this.f4155j = bVar.f4164j;
        this.f4156k = bVar.f4165k;
        this.l = bVar.l;
    }
}
