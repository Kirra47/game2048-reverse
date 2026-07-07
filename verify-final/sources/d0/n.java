package d0;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class n<T> implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Callable<T> f2438f;
    public f0.a<T> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f2439h;

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ f0.a f2440f;
        public final /* synthetic */ Object g;

        public a(n nVar, f0.a aVar, Object obj) {
            this.f2440f = aVar;
            this.g = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            this.f2440f.a(this.g);
        }
    }

    public n(Handler handler, Callable<T> callable, f0.a<T> aVar) {
        this.f2438f = callable;
        this.g = aVar;
        this.f2439h = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        T tCall;
        try {
            tCall = this.f2438f.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f2439h.post(new a(this, this.g, tCall));
    }
}
