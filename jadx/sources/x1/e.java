package x1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<T, Y> f4291a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4292b;
    public long c;

    public e(long j3) {
        this.f4292b = j3;
    }

    public synchronized Y a(T t) {
        return this.f4291a.get(t);
    }

    public int b(Y y4) {
        return 1;
    }

    public void c(T t, Y y4) {
    }

    public synchronized Y d(T t, Y y4) {
        long jB = b(y4);
        if (jB >= this.f4292b) {
            c(t, y4);
            return null;
        }
        if (y4 != null) {
            this.c += jB;
        }
        Y yPut = this.f4291a.put(t, y4);
        if (yPut != null) {
            this.c -= (long) b(yPut);
            if (!yPut.equals(y4)) {
                c(t, yPut);
            }
        }
        e(this.f4292b);
        return yPut;
    }

    public synchronized void e(long j3) {
        while (this.c > j3) {
            Iterator<Map.Entry<T, Y>> it = this.f4291a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.c -= (long) b(value);
            T key = next.getKey();
            it.remove();
            c(key, value);
        }
    }
}
