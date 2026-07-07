package j4;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f3292b;
    public static final AtomicReference<t>[] c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f3293d = new u();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f3291a = new t(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f3292b = iHighestOneBit;
        AtomicReference<t>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i3 = 0; i3 < iHighestOneBit; i3++) {
            atomicReferenceArr[i3] = new AtomicReference<>();
        }
        c = atomicReferenceArr;
    }

    public static final void b(t tVar) {
        AtomicReference<t> atomicReferenceA;
        t tVar2;
        if (!(tVar.f3290f == null && tVar.g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (tVar.f3288d || (tVar2 = (atomicReferenceA = f3293d.a()).get()) == f3291a) {
            return;
        }
        int i3 = tVar2 != null ? tVar2.c : 0;
        if (i3 >= 65536) {
            return;
        }
        tVar.f3290f = tVar2;
        tVar.f3287b = 0;
        tVar.c = i3 + 8192;
        if (atomicReferenceA.compareAndSet(tVar2, tVar)) {
            return;
        }
        tVar.f3290f = null;
    }

    public static final t c() {
        AtomicReference<t> atomicReferenceA = f3293d.a();
        t tVar = f3291a;
        t andSet = atomicReferenceA.getAndSet(tVar);
        if (andSet == tVar) {
            return new t();
        }
        if (andSet == null) {
            atomicReferenceA.set(null);
            return new t();
        }
        atomicReferenceA.set(andSet.f3290f);
        andSet.f3290f = null;
        andSet.c = 0;
        return andSet;
    }

    public final AtomicReference<t> a() {
        Thread threadCurrentThread = Thread.currentThread();
        s.d.y(threadCurrentThread, "Thread.currentThread()");
        return c[(int) (threadCurrentThread.getId() & (((long) f3292b) - 1))];
    }
}
