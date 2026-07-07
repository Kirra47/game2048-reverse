package m3;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class d<T> implements b<T>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r3.a<? extends T> f3430f;
    public volatile Object g = s.d.g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f3431h = this;

    public d(r3.a aVar, Object obj, int i3) {
        this.f3430f = aVar;
    }

    @Override // m3.b
    public T getValue() {
        T tB;
        T t = (T) this.g;
        s.d dVar = s.d.g;
        if (t != dVar) {
            return t;
        }
        synchronized (this.f3431h) {
            tB = (T) this.g;
            if (tB == dVar) {
                r3.a<? extends T> aVar = this.f3430f;
                s.d.x(aVar);
                tB = aVar.b();
                this.g = tB;
                this.f3430f = null;
            }
        }
        return tB;
    }

    public String toString() {
        return this.g != s.d.g ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
