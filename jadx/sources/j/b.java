package j;

import android.os.Looper;
import androidx.activity.result.d;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class b extends d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3195f = new Object();
    public final ExecutorService g = Executors.newFixedThreadPool(4, new a(this));

    public class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f3196a = new AtomicInteger(0);

        public a(b bVar) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format("arch_disk_io_%d", Integer.valueOf(this.f3196a.getAndIncrement())));
            return thread;
        }
    }

    @Override // androidx.activity.result.d
    public boolean m() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
