package e1;

import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class l implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Bitmap.Config[] f2654d = {Bitmap.Config.ARGB_8888, null};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f2655e = {Bitmap.Config.RGB_565};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f2656f = {Bitmap.Config.ARGB_4444};
    public static final Bitmap.Config[] g = {Bitmap.Config.ALPHA_8};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2657a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g<b, Bitmap> f2658b = new g<>();
    public final Map<Bitmap.Config, NavigableMap<Integer, Integer>> c = new HashMap();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2659a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f2659a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2659a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2659a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2659a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f2660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2661b;
        public Bitmap.Config c;

        public b(c cVar) {
            this.f2660a = cVar;
        }

        @Override // e1.k
        public void a() {
            this.f2660a.c(this);
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f2661b == bVar.f2661b && x1.h.b(this.c, bVar.c);
        }

        public int hashCode() {
            int i3 = this.f2661b * 31;
            Bitmap.Config config = this.c;
            return i3 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return l.c(this.f2661b, this.c);
        }
    }

    public static class c extends e1.c<b> {
        @Override // e1.c
        public k a() {
            return new b(this);
        }

        public b d(int i3, Bitmap.Config config) {
            b bVarB = b();
            bVarB.f2661b = i3;
            bVarB.c = config;
            return bVarB;
        }
    }

    public static String c(int i3, Bitmap.Config config) {
        return "[" + i3 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    public Bitmap b(int i3, int i5, Bitmap.Config config) {
        int iC = x1.h.c(i3, i5, config);
        b bVarB = this.f2657a.b();
        bVarB.f2661b = iC;
        bVarB.c = config;
        int i6 = a.f2659a[config.ordinal()];
        int i7 = 0;
        Bitmap.Config[] configArr = i6 != 1 ? i6 != 2 ? i6 != 3 ? i6 != 4 ? new Bitmap.Config[]{config} : g : f2656f : f2655e : f2654d;
        int length = configArr.length;
        while (true) {
            if (i7 >= length) {
                break;
            }
            Bitmap.Config config2 = configArr[i7];
            Integer numCeilingKey = d(config2).ceilingKey(Integer.valueOf(iC));
            if (numCeilingKey == null || numCeilingKey.intValue() > iC * 8) {
                i7++;
            } else if (numCeilingKey.intValue() != iC || config2 == null || !config2.equals(config)) {
                this.f2657a.c(bVarB);
                bVarB = this.f2657a.d(numCeilingKey.intValue(), config2);
            }
        }
        Bitmap bitmapA = this.f2658b.a(bVarB);
        if (bitmapA != null) {
            a(Integer.valueOf(bVarB.f2661b), bitmapA);
            bitmapA.reconfigure(i3, i5, bitmapA.getConfig() != null ? bitmapA.getConfig() : Bitmap.Config.ARGB_8888);
        }
        return bitmapA;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(config, treeMap);
        return treeMap;
    }

    public String e(Bitmap bitmap) {
        return c(x1.h.d(bitmap), bitmap.getConfig());
    }

    public void f(Bitmap bitmap) {
        b bVarD = this.f2657a.d(x1.h.d(bitmap), bitmap.getConfig());
        this.f2658b.b(bVarD, bitmap);
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num = (Integer) navigableMapD.get(Integer.valueOf(bVarD.f2661b));
        navigableMapD.put(Integer.valueOf(bVarD.f2661b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("SizeConfigStrategy{groupedMap=");
        sbL.append(this.f2658b);
        sbL.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.c.entrySet()) {
            sbL.append(entry.getKey());
            sbL.append('[');
            sbL.append(entry.getValue());
            sbL.append("], ");
        }
        if (!this.c.isEmpty()) {
            sbL.replace(sbL.length() - 2, sbL.length(), "");
        }
        sbL.append(")}");
        return sbL.toString();
    }
}
