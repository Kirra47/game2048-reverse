package x0;

import android.content.Context;
import android.widget.ImageView;
import d1.k;
import java.util.Map;
import java.util.Objects;
import q1.l;
import y1.a;

/* JADX INFO: loaded from: classes.dex */
public class h<TranscodeType> implements Cloneable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f4275f;
    public final i g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class<TranscodeType> f4276h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t1.d f4277i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e f4278j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t1.d f4279k;
    public j<?, ? super TranscodeType> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f4280m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4281n;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f4283b;

        static {
            int[] iArr = new int[f.values().length];
            f4283b = iArr;
            try {
                iArr[3] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4283b[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4283b[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4283b[0] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ImageView.ScaleType.values().length];
            f4282a = iArr2;
            try {
                iArr2[ImageView.ScaleType.CENTER_CROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4282a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4282a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4282a[ImageView.ScaleType.FIT_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4282a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4282a[ImageView.ScaleType.FIT_XY.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4282a[ImageView.ScaleType.CENTER.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4282a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        new t1.d().e(d1.j.f2500b).i(f.LOW).m(true);
    }

    public h(c cVar, i iVar, Class<TranscodeType> cls, Context context) {
        this.g = iVar;
        this.f4276h = cls;
        this.f4277i = iVar.f4292j;
        this.f4275f = context;
        e eVar = iVar.f4285a.f4242h;
        j jVar = eVar.f4261e.get(cls);
        if (jVar == null) {
            for (Map.Entry<Class<?>, j<?, ?>> entry : eVar.f4261e.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    jVar = (j) entry.getValue();
                }
            }
        }
        this.l = jVar == null ? e.f4257h : jVar;
        this.f4279k = this.f4277i;
        this.f4278j = cVar.f4242h;
    }

    public h<TranscodeType> a(t1.d dVar) {
        Objects.requireNonNull(dVar, "Argument must not be null");
        t1.d dVar2 = this.f4277i;
        t1.d dVarClone = this.f4279k;
        if (dVar2 == dVarClone) {
            dVarClone = dVarClone.clone();
        }
        this.f4279k = dVarClone.a(dVar);
        return this;
    }

    public final t1.a b(u1.f<TranscodeType> fVar, t1.c<TranscodeType> cVar, t1.b bVar, j<?, ? super TranscodeType> jVar, f fVar2, int i3, int i5, t1.d dVar) {
        return d(fVar, cVar, dVar, null, jVar, fVar2, i3, i5);
    }

    public final <Y extends u1.f<TranscodeType>> Y c(Y y4, t1.c<TranscodeType> cVar, t1.d dVar) {
        x1.h.a();
        Objects.requireNonNull(y4, "Argument must not be null");
        if (!this.f4281n) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        dVar.b();
        t1.a aVarB = b(y4, cVar, null, this.l, dVar.f3951i, dVar.f3956p, dVar.o, dVar);
        t1.a aVarG = y4.g();
        t1.f fVar = (t1.f) aVarB;
        if (fVar.m(aVarG)) {
            if (!(!dVar.f3955n && aVarG.e())) {
                fVar.a();
                Objects.requireNonNull(aVarG, "Argument must not be null");
                if (!aVarG.isRunning()) {
                    aVarG.d();
                }
                return y4;
            }
        }
        this.g.l(y4);
        y4.c(aVarB);
        i iVar = this.g;
        iVar.f4289f.f3694a.add(y4);
        l lVar = iVar.f4287d;
        lVar.f3688a.add(aVarB);
        if (lVar.c) {
            lVar.f3689b.add(aVarB);
        } else {
            fVar.d();
        }
        return y4;
    }

    public Object clone() {
        try {
            h hVar = (h) super.clone();
            hVar.f4279k = hVar.f4279k.clone();
            hVar.l = hVar.l.a();
            return hVar;
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t1.a d(u1.f<TranscodeType> fVar, t1.c<TranscodeType> cVar, t1.d dVar, t1.b bVar, j<?, ? super TranscodeType> jVar, f fVar2, int i3, int i5) {
        Context context = this.f4275f;
        e eVar = this.f4278j;
        Object obj = this.f4280m;
        Class<TranscodeType> cls = this.f4276h;
        k kVar = eVar.f4262f;
        Objects.requireNonNull(jVar);
        v1.c cVar2 = v1.a.f4094b;
        t1.f fVar3 = (t1.f) ((a.c) t1.f.F).b();
        if (fVar3 == null) {
            fVar3 = new t1.f();
        }
        fVar3.f3969k = context;
        fVar3.l = eVar;
        fVar3.f3970m = obj;
        fVar3.f3971n = cls;
        fVar3.o = dVar;
        fVar3.f3972p = i3;
        fVar3.f3973q = i5;
        fVar3.f3974r = fVar2;
        fVar3.f3975s = fVar;
        fVar3.f3967i = cVar;
        fVar3.t = null;
        fVar3.f3968j = bVar;
        fVar3.f3976u = kVar;
        fVar3.v = cVar2;
        fVar3.f3980z = 1;
        return fVar3;
    }
}
