package f1;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, a> f2844a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2845b = new b();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lock f2846a = new ReentrantLock();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2847b;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Queue<a> f2848a = new ArrayDeque();
    }

    public void a(String str) {
        a aVar;
        synchronized (this) {
            a aVar2 = this.f2844a.get(str);
            Objects.requireNonNull(aVar2, "Argument must not be null");
            aVar = aVar2;
            int i3 = aVar.f2847b;
            if (i3 < 1) {
                throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + aVar.f2847b);
            }
            int i5 = i3 - 1;
            aVar.f2847b = i5;
            if (i5 == 0) {
                a aVarRemove = this.f2844a.remove(str);
                if (!aVarRemove.equals(aVar)) {
                    throw new IllegalStateException("Removed the wrong lock, expected to remove: " + aVar + ", but actually removed: " + aVarRemove + ", safeKey: " + str);
                }
                b bVar = this.f2845b;
                synchronized (bVar.f2848a) {
                    if (bVar.f2848a.size() < 10) {
                        bVar.f2848a.offer(aVarRemove);
                    }
                }
            }
        }
        aVar.f2846a.unlock();
    }
}
