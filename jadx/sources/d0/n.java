package d0;

import android.os.Handler;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public class n<T> implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Callable<T> f2424f;
    public f0.a<T> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f2425h;

    public class a implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ f0.a f2426f;
        public final /* synthetic */ Object g;

        public a(n nVar, f0.a aVar, Object obj) {
            this.f2426f = aVar;
            this.g = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            this.f2426f.a(this.g);
        }
    }

    public n(Handler handler, Callable<T> callable, f0.a<T> aVar) {
        this.f2424f = callable;
        this.g = aVar;
        this.f2425h = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        T tCall;
        try {
            tCall = this.f2424f.call();
        } catch (Exception unused) {
            tCall = null;
        }
        this.f2425h.post(new a(this, this.g, tCall));
    }
}
