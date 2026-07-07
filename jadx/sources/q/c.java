package q;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.o;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3593b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f3594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f3595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3596f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p.h f3598i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<c> f3592a = null;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3597h = -1;

    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public c(d dVar, a aVar) {
        this.f3594d = dVar;
        this.f3595e = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(c cVar, int i3, int i5, boolean z4) {
        boolean z5;
        if (cVar == null) {
            h();
            return true;
        }
        if (!z4) {
            a aVar = a.CENTER_Y;
            a aVar2 = a.CENTER_X;
            a aVar3 = a.BASELINE;
            a aVar4 = cVar.f3595e;
            a aVar5 = this.f3595e;
            if (aVar4 == aVar5) {
                z5 = aVar5 != aVar3 || (cVar.f3594d.f3635y && this.f3594d.f3635y);
            } else {
                switch (aVar5) {
                    case NONE:
                    case BASELINE:
                    case CENTER_X:
                    case CENTER_Y:
                        break;
                    case LEFT:
                    case RIGHT:
                        boolean z6 = aVar4 == a.LEFT || aVar4 == a.RIGHT;
                        if (!(cVar.f3594d instanceof f)) {
                            z5 = z6;
                            break;
                        } else if (z6 || aVar4 == aVar2) {
                        }
                        break;
                    case TOP:
                    case BOTTOM:
                        z5 = aVar4 == a.TOP || aVar4 == a.BOTTOM;
                        if (cVar.f3594d instanceof f) {
                            if (z5 || aVar4 == aVar) {
                            }
                        }
                        break;
                    case CENTER:
                        if (aVar4 == aVar3 || aVar4 == aVar2 || aVar4 == aVar) {
                        }
                        break;
                    default:
                        throw new AssertionError(this.f3595e.name());
                }
            }
            if (!z5) {
                return false;
            }
        }
        this.f3596f = cVar;
        if (cVar.f3592a == null) {
            cVar.f3592a = new HashSet<>();
        }
        HashSet<c> hashSet = this.f3596f.f3592a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i3 > 0) {
            this.g = i3;
        } else {
            this.g = 0;
        }
        this.f3597h = i5;
        return true;
    }

    public void b(int i3, ArrayList<o> arrayList, o oVar) {
        HashSet<c> hashSet = this.f3592a;
        if (hashSet != null) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                r.i.a(it.next().f3594d, i3, arrayList, oVar);
            }
        }
    }

    public int c() {
        if (this.c) {
            return this.f3593b;
        }
        return 0;
    }

    public int d() {
        c cVar;
        if (this.f3594d.f3610c0 == 8) {
            return 0;
        }
        int i3 = this.f3597h;
        return (i3 <= -1 || (cVar = this.f3596f) == null || cVar.f3594d.f3610c0 != 8) ? this.g : i3;
    }

    public boolean e() {
        c cVar;
        HashSet<c> hashSet = this.f3592a;
        if (hashSet == null) {
            return false;
        }
        for (c cVar2 : hashSet) {
            switch (cVar2.f3595e) {
                case NONE:
                case BASELINE:
                case CENTER:
                case CENTER_X:
                case CENTER_Y:
                    cVar = null;
                    break;
                case LEFT:
                    cVar = cVar2.f3594d.F;
                    break;
                case TOP:
                    cVar = cVar2.f3594d.G;
                    break;
                case RIGHT:
                    cVar = cVar2.f3594d.D;
                    break;
                case BOTTOM:
                    cVar = cVar2.f3594d.E;
                    break;
                default:
                    throw new AssertionError(cVar2.f3595e.name());
            }
            if (cVar.g()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        HashSet<c> hashSet = this.f3592a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean g() {
        return this.f3596f != null;
    }

    public void h() {
        HashSet<c> hashSet;
        c cVar = this.f3596f;
        if (cVar != null && (hashSet = cVar.f3592a) != null) {
            hashSet.remove(this);
            if (this.f3596f.f3592a.size() == 0) {
                this.f3596f.f3592a = null;
            }
        }
        this.f3592a = null;
        this.f3596f = null;
        this.g = 0;
        this.f3597h = -1;
        this.c = false;
        this.f3593b = 0;
    }

    public void i() {
        p.h hVar = this.f3598i;
        if (hVar == null) {
            this.f3598i = new p.h(1);
        } else {
            hVar.c();
        }
    }

    public void j(int i3) {
        this.f3593b = i3;
        this.c = true;
    }

    public String toString() {
        return this.f3594d.f3612d0 + ":" + this.f3595e.toString();
    }
}
