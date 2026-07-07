package e4;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f2742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2743f;
    public final /* synthetic */ List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f2744h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, boolean z4, String str2, boolean z5, f fVar, int i3, List list, boolean z6) {
        super(str2, z5);
        this.f2742e = fVar;
        this.f2743f = i3;
        this.g = list;
        this.f2744h = z6;
    }

    @Override // a4.a
    public long a() {
        boolean zC = this.f2742e.f2707q.c(this.f2743f, this.g, this.f2744h);
        if (zC) {
            try {
                this.f2742e.E.E(this.f2743f, b.CANCEL);
            } catch (IOException unused) {
                return -1L;
            }
        }
        if (!zC && !this.f2744h) {
            return -1L;
        }
        synchronized (this.f2742e) {
            this.f2742e.G.remove(Integer.valueOf(this.f2743f));
        }
        return -1L;
    }
}
