package t1;

import a1.h;
import a1.m;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import d1.j;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import k1.i;
import k1.l;

/* JADX INFO: loaded from: classes.dex */
public class d implements Cloneable {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean E;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3935f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f3938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3939k;
    public Drawable l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3940m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3944r;
    public Drawable t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3946u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3949y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Resources.Theme f3950z;
    public float g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f3936h = j.c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x0.f f3937i = x0.f.NORMAL;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3941n = true;
    public int o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3942p = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public h f3943q = w1.a.f4202b;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3945s = true;
    public a1.j v = new a1.j();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Class<?>, m<?>> f3947w = new HashMap();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Class<?> f3948x = Object.class;
    public boolean D = true;

    public static boolean f(int i3, int i5) {
        return (i3 & i5) != 0;
    }

    public d a(d dVar) {
        if (this.A) {
            return clone().a(dVar);
        }
        if (f(dVar.f3935f, 2)) {
            this.g = dVar.g;
        }
        if (f(dVar.f3935f, 262144)) {
            this.B = dVar.B;
        }
        if (f(dVar.f3935f, 1048576)) {
            this.E = dVar.E;
        }
        if (f(dVar.f3935f, 4)) {
            this.f3936h = dVar.f3936h;
        }
        if (f(dVar.f3935f, 8)) {
            this.f3937i = dVar.f3937i;
        }
        if (f(dVar.f3935f, 16)) {
            this.f3938j = dVar.f3938j;
        }
        if (f(dVar.f3935f, 32)) {
            this.f3939k = dVar.f3939k;
        }
        if (f(dVar.f3935f, 64)) {
            this.l = dVar.l;
        }
        if (f(dVar.f3935f, 128)) {
            this.f3940m = dVar.f3940m;
        }
        if (f(dVar.f3935f, 256)) {
            this.f3941n = dVar.f3941n;
        }
        if (f(dVar.f3935f, 512)) {
            this.f3942p = dVar.f3942p;
            this.o = dVar.o;
        }
        if (f(dVar.f3935f, 1024)) {
            this.f3943q = dVar.f3943q;
        }
        if (f(dVar.f3935f, 4096)) {
            this.f3948x = dVar.f3948x;
        }
        if (f(dVar.f3935f, 8192)) {
            this.t = dVar.t;
        }
        if (f(dVar.f3935f, 16384)) {
            this.f3946u = dVar.f3946u;
        }
        if (f(dVar.f3935f, 32768)) {
            this.f3950z = dVar.f3950z;
        }
        if (f(dVar.f3935f, 65536)) {
            this.f3945s = dVar.f3945s;
        }
        if (f(dVar.f3935f, 131072)) {
            this.f3944r = dVar.f3944r;
        }
        if (f(dVar.f3935f, 2048)) {
            this.f3947w.putAll(dVar.f3947w);
            this.D = dVar.D;
        }
        if (f(dVar.f3935f, 524288)) {
            this.C = dVar.C;
        }
        if (!this.f3945s) {
            this.f3947w.clear();
            int i3 = this.f3935f & (-2049);
            this.f3935f = i3;
            this.f3944r = false;
            this.f3935f = i3 & (-131073);
            this.D = true;
        }
        this.f3935f |= dVar.f3935f;
        this.v.d(dVar.v);
        j();
        return this;
    }

    public d b() {
        if (this.f3949y && !this.A) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.A = true;
        this.f3949y = true;
        return this;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            d dVar = (d) super.clone();
            a1.j jVar = new a1.j();
            dVar.v = jVar;
            jVar.d(this.v);
            HashMap map = new HashMap();
            dVar.f3947w = map;
            map.putAll(this.f3947w);
            dVar.f3949y = false;
            dVar.A = false;
            return dVar;
        } catch (CloneNotSupportedException e5) {
            throw new RuntimeException(e5);
        }
    }

    public d d(Class<?> cls) {
        if (this.A) {
            return clone().d(cls);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        this.f3948x = cls;
        this.f3935f |= 4096;
        j();
        return this;
    }

    public d e(j jVar) {
        if (this.A) {
            return clone().e(jVar);
        }
        Objects.requireNonNull(jVar, "Argument must not be null");
        this.f3936h = jVar;
        this.f3935f |= 4;
        j();
        return this;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(dVar.g, this.g) == 0 && this.f3939k == dVar.f3939k && x1.h.b(this.f3938j, dVar.f3938j) && this.f3940m == dVar.f3940m && x1.h.b(this.l, dVar.l) && this.f3946u == dVar.f3946u && x1.h.b(this.t, dVar.t) && this.f3941n == dVar.f3941n && this.o == dVar.o && this.f3942p == dVar.f3942p && this.f3944r == dVar.f3944r && this.f3945s == dVar.f3945s && this.B == dVar.B && this.C == dVar.C && this.f3936h.equals(dVar.f3936h) && this.f3937i == dVar.f3937i && this.v.equals(dVar.v) && this.f3947w.equals(dVar.f3947w) && this.f3948x.equals(dVar.f3948x) && x1.h.b(this.f3943q, dVar.f3943q) && x1.h.b(this.f3950z, dVar.f3950z);
    }

    public final d g(i iVar, m<Bitmap> mVar) {
        if (this.A) {
            return clone().g(iVar, mVar);
        }
        a1.i<i> iVar2 = k1.j.g;
        Objects.requireNonNull(iVar, "Argument must not be null");
        k(iVar2, iVar);
        return n(mVar, false);
    }

    public d h(int i3, int i5) {
        if (this.A) {
            return clone().h(i3, i5);
        }
        this.f3942p = i3;
        this.o = i5;
        this.f3935f |= 512;
        j();
        return this;
    }

    public int hashCode() {
        float f5 = this.g;
        char[] cArr = x1.h.f4296a;
        return x1.h.f(this.f3950z, x1.h.f(this.f3943q, x1.h.f(this.f3948x, x1.h.f(this.f3947w, x1.h.f(this.v, x1.h.f(this.f3937i, x1.h.f(this.f3936h, (((((((((((((x1.h.f(this.t, (x1.h.f(this.l, (x1.h.f(this.f3938j, ((Float.floatToIntBits(f5) + 527) * 31) + this.f3939k) * 31) + this.f3940m) * 31) + this.f3946u) * 31) + (this.f3941n ? 1 : 0)) * 31) + this.o) * 31) + this.f3942p) * 31) + (this.f3944r ? 1 : 0)) * 31) + (this.f3945s ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0))))))));
    }

    public d i(x0.f fVar) {
        if (this.A) {
            return clone().i(fVar);
        }
        Objects.requireNonNull(fVar, "Argument must not be null");
        this.f3937i = fVar;
        this.f3935f |= 8;
        j();
        return this;
    }

    public final d j() {
        if (this.f3949y) {
            throw new IllegalStateException("You cannot modify locked RequestOptions, consider clone()");
        }
        return this;
    }

    public <T> d k(a1.i<T> iVar, T t) {
        if (this.A) {
            return clone().k(iVar, t);
        }
        Objects.requireNonNull(iVar, "Argument must not be null");
        Objects.requireNonNull(t, "Argument must not be null");
        this.v.f37b.put(iVar, t);
        j();
        return this;
    }

    public d l(h hVar) {
        if (this.A) {
            return clone().l(hVar);
        }
        Objects.requireNonNull(hVar, "Argument must not be null");
        this.f3943q = hVar;
        this.f3935f |= 1024;
        j();
        return this;
    }

    public d m(boolean z4) {
        if (this.A) {
            return clone().m(true);
        }
        this.f3941n = !z4;
        this.f3935f |= 256;
        j();
        return this;
    }

    public final d n(m<Bitmap> mVar, boolean z4) {
        if (this.A) {
            return clone().n(mVar, z4);
        }
        l lVar = new l(mVar, z4);
        o(Bitmap.class, mVar, z4);
        o(Drawable.class, lVar, z4);
        o(BitmapDrawable.class, lVar, z4);
        o(o1.c.class, new o1.d(mVar), z4);
        j();
        return this;
    }

    public final <T> d o(Class<T> cls, m<T> mVar, boolean z4) {
        if (this.A) {
            return clone().o(cls, mVar, z4);
        }
        Objects.requireNonNull(cls, "Argument must not be null");
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.f3947w.put(cls, mVar);
        int i3 = this.f3935f | 2048;
        this.f3935f = i3;
        this.f3945s = true;
        int i5 = i3 | 65536;
        this.f3935f = i5;
        this.D = false;
        if (z4) {
            this.f3935f = i5 | 131072;
            this.f3944r = true;
        }
        j();
        return this;
    }

    public d p(boolean z4) {
        if (this.A) {
            return clone().p(z4);
        }
        this.E = z4;
        this.f3935f |= 1048576;
        j();
        return this;
    }
}
