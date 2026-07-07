package androidx.lifecycle;

import androidx.lifecycle.d;

/* JADX INFO: loaded from: classes.dex */
class FullLifecycleObserverAdapter implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f1121b;

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1122a;

        static {
            int[] iArr = new int[d.b.values().length];
            f1122a = iArr;
            try {
                iArr[d.b.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1122a[d.b.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1122a[d.b.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1122a[d.b.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1122a[d.b.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1122a[d.b.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f1122a[d.b.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(b bVar, e eVar) {
        this.f1120a = bVar;
        this.f1121b = eVar;
    }

    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        switch (a.f1122a[bVar.ordinal()]) {
            case 1:
                this.f1120a.a(gVar);
                break;
            case 2:
                this.f1120a.e(gVar);
                break;
            case 3:
                this.f1120a.onResume(gVar);
                break;
            case 4:
                this.f1120a.c(gVar);
                break;
            case 5:
                this.f1120a.d(gVar);
                break;
            case 6:
                this.f1120a.onDestroy(gVar);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        e eVar = this.f1121b;
        if (eVar != null) {
            eVar.b(gVar, bVar);
        }
    }
}
