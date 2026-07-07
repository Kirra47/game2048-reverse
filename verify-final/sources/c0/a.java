package c0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0012a f1717b;
    public boolean c;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0012a {
        void a();
    }

    public void a() {
        synchronized (this) {
            if (this.f1716a) {
                return;
            }
            this.f1716a = true;
            this.c = true;
            InterfaceC0012a interfaceC0012a = this.f1717b;
            if (interfaceC0012a != null) {
                try {
                    interfaceC0012a.a();
                } catch (Throwable th) {
                    synchronized (this) {
                        this.c = false;
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                this.c = false;
                notifyAll();
            }
        }
    }

    public void b(InterfaceC0012a interfaceC0012a) {
        synchronized (this) {
            while (this.c) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                }
            }
            if (this.f1717b == interfaceC0012a) {
                return;
            }
            this.f1717b = interfaceC0012a;
            if (this.f1716a) {
                interfaceC0012a.a();
            }
        }
    }
}
