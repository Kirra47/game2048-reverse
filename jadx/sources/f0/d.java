package f0;

import p.e;

/* JADX INFO: loaded from: classes.dex */
public class d<T> extends e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f2829d;

    public d(int i3) {
        super(i3, 1);
        this.f2829d = new Object();
    }

    @Override // p.e, f0.c
    public boolean a(T t) {
        boolean zA;
        synchronized (this.f2829d) {
            zA = super.a(t);
        }
        return zA;
    }

    @Override // p.e, f0.c
    public T b() {
        T t;
        synchronized (this.f2829d) {
            t = (T) super.b();
        }
        return t;
    }
}
