package e1;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Objects;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class h implements e1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g<a, Object> f2625a = new g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f2626b = new b();
    public final Map<Class<?>, NavigableMap<Integer, Integer>> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<Class<?>, e1.a<?>> f2627d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2629f;

    public static final class a implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f2630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2631b;
        public Class<?> c;

        public a(b bVar) {
            this.f2630a = bVar;
        }

        @Override // e1.k
        public void a() {
            this.f2630a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2631b == aVar.f2631b && this.c == aVar.c;
        }

        public int hashCode() {
            int i3 = this.f2631b * 31;
            Class<?> cls = this.c;
            return i3 + (cls != null ? cls.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("Key{size=");
            sbL.append(this.f2631b);
            sbL.append("array=");
            sbL.append(this.c);
            sbL.append('}');
            return sbL.toString();
        }
    }

    public static final class b extends c<a> {
        @Override // e1.c
        public k a() {
            return new a(this);
        }

        public a d(int i3, Class<?> cls) {
            a aVarB = b();
            aVarB.f2631b = i3;
            aVarB.c = cls;
            return aVarB;
        }
    }

    public h(int i3) {
        this.f2628e = i3;
    }

    @Override // e1.b
    public synchronized void a(int i3) {
        if (i3 >= 40) {
            synchronized (this) {
                g(0);
            }
        } else if (i3 >= 20) {
            g(this.f2628e / 2);
        }
    }

    @Override // e1.b
    public synchronized void b() {
        g(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // e1.b
    public synchronized <T> T c(int i3, Class<T> cls) {
        a aVarB;
        aVarB = this.f2626b.b();
        aVarB.f2631b = i3;
        aVarB.c = cls;
        return (T) i(aVarB, cls);
    }

    @Override // e1.b
    public synchronized <T> void d(T t) {
        Class<?> cls = t.getClass();
        e1.a<T> aVarH = h(cls);
        int iB = aVarH.b(t);
        int iC = aVarH.c() * iB;
        int iIntValue = 1;
        if (iC <= this.f2628e / 2) {
            a aVarD = this.f2626b.d(iB, cls);
            this.f2625a.b(aVarD, t);
            NavigableMap<Integer, Integer> navigableMapJ = j(cls);
            Integer num = (Integer) navigableMapJ.get(Integer.valueOf(aVarD.f2631b));
            Integer numValueOf = Integer.valueOf(aVarD.f2631b);
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapJ.put(numValueOf, Integer.valueOf(iIntValue));
            this.f2629f += iC;
            g(this.f2628e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:20:0x0047, B:19:0x003a), top: B:26:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[Catch: all -> 0x004d, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0013, B:7:0x0017, B:13:0x0023, B:18:0x002f, B:20:0x0047, B:19:0x003a), top: B:26:0x0001 }] */
    @Override // e1.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized <T> T e(int i3, Class<T> cls) {
        a aVarD;
        Integer numCeilingKey = j(cls).ceilingKey(Integer.valueOf(i3));
        boolean z4 = true;
        if (numCeilingKey == null) {
            z4 = false;
            if (z4) {
                a aVarB = this.f2626b.b();
                aVarB.f2631b = i3;
                aVarB.c = cls;
                aVarD = aVarB;
            } else {
                aVarD = this.f2626b.d(numCeilingKey.intValue(), cls);
            }
        } else {
            int i5 = this.f2629f;
            if (!(i5 == 0 || this.f2628e / i5 >= 2) && numCeilingKey.intValue() > i3 * 8) {
            }
            if (z4) {
            }
        }
        return (T) i(aVarD, cls);
    }

    public final void f(int i3, Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMapJ = j(cls);
        Integer num = (Integer) navigableMapJ.get(Integer.valueOf(i3));
        if (num == null) {
            throw new NullPointerException("Tried to decrement empty size, size: " + i3 + ", this: " + this);
        }
        int iIntValue = num.intValue();
        Integer numValueOf = Integer.valueOf(i3);
        if (iIntValue == 1) {
            navigableMapJ.remove(numValueOf);
        } else {
            navigableMapJ.put(numValueOf, Integer.valueOf(num.intValue() - 1));
        }
    }

    public final void g(int i3) {
        while (this.f2629f > i3) {
            Object objC = this.f2625a.c();
            Objects.requireNonNull(objC, "Argument must not be null");
            e1.a aVarH = h(objC.getClass());
            this.f2629f -= aVarH.c() * aVarH.b(objC);
            f(aVarH.b(objC), objC.getClass());
            if (Log.isLoggable(aVarH.a(), 2)) {
                String strA = aVarH.a();
                StringBuilder sbL = androidx.activity.result.a.l("evicted: ");
                sbL.append(aVarH.b(objC));
                Log.v(strA, sbL.toString());
            }
        }
    }

    public final <T> e1.a<T> h(Class<T> cls) {
        e1.a<T> fVar = (e1.a) this.f2627d.get(cls);
        if (fVar == null) {
            if (cls.equals(int[].class)) {
                fVar = new f(1);
            } else {
                if (!cls.equals(byte[].class)) {
                    StringBuilder sbL = androidx.activity.result.a.l("No array pool found for: ");
                    sbL.append(cls.getSimpleName());
                    throw new IllegalArgumentException(sbL.toString());
                }
                fVar = new f(0);
            }
            this.f2627d.put(cls, fVar);
        }
        return fVar;
    }

    public final <T> T i(a aVar, Class<T> cls) {
        e1.a<T> aVarH = h(cls);
        T t = (T) this.f2625a.a(aVar);
        if (t != null) {
            this.f2629f -= aVarH.c() * aVarH.b(t);
            f(aVarH.b(t), cls);
        }
        if (t != null) {
            return t;
        }
        if (Log.isLoggable(aVarH.a(), 2)) {
            String strA = aVarH.a();
            StringBuilder sbL = androidx.activity.result.a.l("Allocated ");
            sbL.append(aVar.f2631b);
            sbL.append(" bytes");
            Log.v(strA, sbL.toString());
        }
        return aVarH.newArray(aVar.f2631b);
    }

    public final NavigableMap<Integer, Integer> j(Class<?> cls) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(cls, treeMap);
        return treeMap;
    }
}
