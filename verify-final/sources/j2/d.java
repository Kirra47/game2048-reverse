package j2;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: loaded from: classes.dex */
public interface d {

    public static class b implements TypeEvaluator<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TypeEvaluator<e> f3247b = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e f3248a = new e(null);

        @Override // android.animation.TypeEvaluator
        public e evaluate(float f5, e eVar, e eVar2) {
            e eVar3 = eVar;
            e eVar4 = eVar2;
            e eVar5 = this.f3248a;
            float fR = s.d.R(eVar3.f3251a, eVar4.f3251a, f5);
            float fR2 = s.d.R(eVar3.f3252b, eVar4.f3252b, f5);
            float fR3 = s.d.R(eVar3.c, eVar4.c, f5);
            eVar5.f3251a = fR;
            eVar5.f3252b = fR2;
            eVar5.c = fR3;
            return this.f3248a;
        }
    }

    public static class c extends Property<d, e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, e> f3249a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* JADX INFO: renamed from: j2.d$d, reason: collision with other inner class name */
    public static class C0061d extends Property<d, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Property<d, Integer> f3250a = new C0061d("circularRevealScrimColor");

        public C0061d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3251a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3252b;
        public float c;

        public e() {
        }

        public e(float f5, float f6, float f7) {
            this.f3251a = f5;
            this.f3252b = f6;
            this.c = f7;
        }

        public e(a aVar) {
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i3);

    void setRevealInfo(e eVar);
}
