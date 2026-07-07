package n;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class e<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap<K, V> f3447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3448b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3451f;
    public int g;

    public e(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i3;
        this.f3447a = new LinkedHashMap<>(0, 0.75f, true);
    }

    public final V a(K k5) {
        Objects.requireNonNull(k5, "key == null");
        synchronized (this) {
            V v = this.f3447a.get(k5);
            if (v != null) {
                this.f3451f++;
                return v;
            }
            this.g++;
            return null;
        }
    }

    public final V b(K k5, V v) {
        V vPut;
        if (k5 == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.f3449d++;
            this.f3448b++;
            vPut = this.f3447a.put(k5, v);
            if (vPut != null) {
                this.f3448b--;
            }
        }
        c(this.c);
        return vPut;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(int i3) {
        while (true) {
            synchronized (this) {
                if (this.f3448b >= 0 && (!this.f3447a.isEmpty() || this.f3448b == 0)) {
                    if (this.f3448b <= i3 || this.f3447a.isEmpty()) {
                        break;
                    }
                    Map.Entry<K, V> next = this.f3447a.entrySet().iterator().next();
                    K key = next.getKey();
                    next.getValue();
                    this.f3447a.remove(key);
                    this.f3448b--;
                    this.f3450e++;
                } else {
                    break;
                }
            }
        }
    }

    public final synchronized String toString() {
        int i3;
        int i5;
        i3 = this.f3451f;
        i5 = this.g + i3;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.f3451f), Integer.valueOf(this.g), Integer.valueOf(i5 != 0 ? (i3 * 100) / i5 : 0));
    }
}
