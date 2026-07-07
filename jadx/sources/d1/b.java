package d1;

import android.os.Process;
import d1.a;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f2434f;

    public b(a aVar) {
        this.f2434f = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        a aVar = this.f2434f;
        Objects.requireNonNull(aVar);
        while (true) {
            try {
                aVar.f2428b.obtainMessage(1, (a.b) aVar.f2430e.remove()).sendToTarget();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
