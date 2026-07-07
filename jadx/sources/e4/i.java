package e4;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f2728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2729f;
    public final /* synthetic */ List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f2730h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, boolean z4, String str2, boolean z5, f fVar, int i3, List list, boolean z6) {
        super(str2, z5);
        this.f2728e = fVar;
        this.f2729f = i3;
        this.g = list;
        this.f2730h = z6;
    }

    @Override // a4.a
    public long a() {
        boolean zC = this.f2728e.f2693q.c(this.f2729f, this.g, this.f2730h);
        if (zC) {
            try {
                this.f2728e.E.E(this.f2729f, b.CANCEL);
            } catch (IOException unused) {
                return -1L;
            }
        }
        if (!zC && !this.f2730h) {
            return -1L;
        }
        synchronized (this.f2728e) {
            this.f2728e.G.remove(Integer.valueOf(this.f2729f));
        }
        return -1L;
    }
}
