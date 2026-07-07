package x3;

import b4.e;
import com.magicalstory.game2048.b;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ExecutorService f4368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<e.a> f4369b = new ArrayDeque<>();
    public final ArrayDeque<e.a> c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayDeque<b4.e> f4370d = new ArrayDeque<>();

    public final void a(e.a aVar) {
        aVar.f1669f.decrementAndGet();
        ArrayDeque<e.a> arrayDeque = this.c;
        synchronized (this) {
            if (!arrayDeque.remove(aVar)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        b();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        int size;
        int size2;
        int i3;
        ExecutorService executorService;
        byte[] bArr = y3.c.f4554a;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<e.a> it = this.f4369b.iterator();
            s.d.y(it, "readyAsyncCalls.iterator()");
            while (it.hasNext()) {
                e.a next = it.next();
                if (this.c.size() >= 64) {
                    break;
                }
                if (next.f1669f.get() < 5) {
                    it.remove();
                    next.f1669f.incrementAndGet();
                    arrayList.add(next);
                    this.c.add(next);
                }
            }
            synchronized (this) {
                size = this.c.size() + this.f4370d.size();
            }
            size2 = arrayList.size();
            for (i3 = 0; i3 < size2; i3++) {
                e.a aVar = (e.a) arrayList.get(i3);
                synchronized (this) {
                    if (this.f4368a == null) {
                        TimeUnit timeUnit = TimeUnit.SECONDS;
                        SynchronousQueue synchronousQueue = new SynchronousQueue();
                        String str = y3.c.g + " Dispatcher";
                        s.d.z(str, "name");
                        this.f4368a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new y3.b(str, false));
                    }
                    executorService = this.f4368a;
                    s.d.x(executorService);
                }
                Objects.requireNonNull(aVar);
                m mVar = b4.e.this.f1667u.f4397f;
                byte[] bArr2 = y3.c.f4554a;
                try {
                    try {
                        executorService.execute(aVar);
                    } catch (RejectedExecutionException e5) {
                        InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                        interruptedIOException.initCause(e5);
                        b4.e.this.h(interruptedIOException);
                        ((b.C0026b) aVar.g).f2256a.a(b4.e.this, interruptedIOException);
                        b4.e.this.f1667u.f4397f.a(aVar);
                    }
                } catch (Throwable th) {
                    b4.e.this.f1667u.f4397f.a(aVar);
                    throw th;
                }
            }
            return z;
        }
        boolean z4 = size > 0;
        size2 = arrayList.size();
        while (i3 < size2) {
        }
        return z4;
    }
}
