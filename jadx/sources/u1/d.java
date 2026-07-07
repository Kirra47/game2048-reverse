package u1;

import x1.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<Z> extends a<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4048b = Integer.MIN_VALUE;
    public final int c = Integer.MIN_VALUE;

    @Override // u1.f
    public void b(e eVar) {
    }

    @Override // u1.f
    public final void h(e eVar) {
        if (h.i(this.f4048b, this.c)) {
            ((t1.f) eVar).h(this.f4048b, this.c);
            return;
        }
        StringBuilder sbL = androidx.activity.result.a.l("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ");
        sbL.append(this.f4048b);
        sbL.append(" and height: ");
        sbL.append(this.c);
        sbL.append(", either provide dimensions in the constructor or call override()");
        throw new IllegalArgumentException(sbL.toString());
    }
}
