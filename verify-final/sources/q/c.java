package q;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r.o;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3607b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f3608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f3609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f3610f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p.h f3612i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashSet<c> f3606a = null;
    public int g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3611h = -1;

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
        this.f3608d = dVar;
        this.f3609e = aVar;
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
            a aVar4 = cVar.f3609e;
            a aVar5 = this.f3609e;
            if (aVar4 == aVar5) {
                z5 = aVar5 != aVar3 || (cVar.f3608d.f3649y && this.f3608d.f3649y);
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
                        if (!(cVar.f3608d instanceof f)) {
                            z5 = z6;
                            break;
                        } else if (z6 || aVar4 == aVar2) {
                        }
                        break;
                    case TOP:
                    case BOTTOM:
                        z5 = aVar4 == a.TOP || aVar4 == a.BOTTOM;
                        if (cVar.f3608d instanceof f) {
                            if (z5 || aVar4 == aVar) {
                            }
                        }
                        break;
                    case CENTER:
                        if (aVar4 == aVar3 || aVar4 == aVar2 || aVar4 == aVar) {
                        }
                        break;
                    default:
                        throw new AssertionError(this.f3609e.name());
                }
            }
            if (!z5) {
                return false;
            }
        }
        this.f3610f = cVar;
        if (cVar.f3606a == null) {
            cVar.f3606a = new HashSet<>();
        }
        HashSet<c> hashSet = this.f3610f.f3606a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i3 > 0) {
            this.g = i3;
        } else {
            this.g = 0;
        }
        this.f3611h = i5;
        return true;
    }

    public void b(int i3, ArrayList<o> arrayList, o oVar) {
        HashSet<c> hashSet = this.f3606a;
        if (hashSet != null) {
            Iterator<c> it = hashSet.iterator();
            while (it.hasNext()) {
                r.i.a(it.next().f3608d, i3, arrayList, oVar);
            }
        }
    }

    public int c() {
        if (this.c) {
            return this.f3607b;
        }
        return 0;
    }

    public int d() {
        c cVar;
        if (this.f3608d.f3624c0 == 8) {
            return 0;
        }
        int i3 = this.f3611h;
        return (i3 <= -1 || (cVar = this.f3610f) == null || cVar.f3608d.f3624c0 != 8) ? this.g : i3;
    }

    public boolean e() {
        c cVar;
        HashSet<c> hashSet = this.f3606a;
        if (hashSet == null) {
            return false;
        }
        for (c cVar2 : hashSet) {
            switch (cVar2.f3609e) {
                case NONE:
                case BASELINE:
                case CENTER:
                case CENTER_X:
                case CENTER_Y:
                    cVar = null;
                    break;
                case LEFT:
                    cVar = cVar2.f3608d.F;
                    break;
                case TOP:
                    cVar = cVar2.f3608d.G;
                    break;
                case RIGHT:
                    cVar = cVar2.f3608d.D;
                    break;
                case BOTTOM:
                    cVar = cVar2.f3608d.E;
                    break;
                default:
                    throw new AssertionError(cVar2.f3609e.name());
            }
            if (cVar.g()) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        HashSet<c> hashSet = this.f3606a;
        return hashSet != null && hashSet.size() > 0;
    }

    public boolean g() {
        return this.f3610f != null;
    }

    public void h() {
        HashSet<c> hashSet;
        c cVar = this.f3610f;
        if (cVar != null && (hashSet = cVar.f3606a) != null) {
            hashSet.remove(this);
            if (this.f3610f.f3606a.size() == 0) {
                this.f3610f.f3606a = null;
            }
        }
        this.f3606a = null;
        this.f3610f = null;
        this.g = 0;
        this.f3611h = -1;
        this.c = false;
        this.f3607b = 0;
    }

    public void i() {
        p.h hVar = this.f3612i;
        if (hVar == null) {
            this.f3612i = new p.h(1);
        } else {
            hVar.c();
        }
    }

    public void j(int i3) {
        this.f3607b = i3;
        this.c = true;
    }

    public String toString() {
        return this.f3608d.f3626d0 + ":" + this.f3609e.toString();
    }
}
