package e1;

import e1.k;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T extends k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Queue<T> f2618a;

    public c() {
        char[] cArr = x1.h.f4296a;
        this.f2618a = new ArrayDeque(20);
    }

    public abstract T a();

    public T b() {
        T tPoll = this.f2618a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t) {
        if (this.f2618a.size() < 20) {
            this.f2618a.offer(t);
        }
    }
}
