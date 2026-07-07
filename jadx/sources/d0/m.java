package d0;

import android.os.Process;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class m implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2422b;

    public static class a extends Thread {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f2423f;

        public a(Runnable runnable, String str, int i3) {
            super(runnable, str);
            this.f2423f = i3;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Process.setThreadPriority(this.f2423f);
            super.run();
        }
    }

    public m(String str, int i3) {
        this.f2421a = str;
        this.f2422b = i3;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        return new a(runnable, this.f2421a, this.f2422b);
    }
}
