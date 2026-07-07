package e4;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f2724e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2725f;
    public final /* synthetic */ j4.e g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f2727i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, boolean z4, String str2, boolean z5, f fVar, int i3, j4.e eVar, int i5, boolean z6) {
        super(str2, z5);
        this.f2724e = fVar;
        this.f2725f = i3;
        this.g = eVar;
        this.f2726h = i5;
        this.f2727i = z6;
    }

    @Override // a4.a
    public long a() {
        try {
            boolean zA = this.f2724e.f2693q.a(this.f2725f, this.g, this.f2726h, this.f2727i);
            if (zA) {
                this.f2724e.E.E(this.f2725f, b.CANCEL);
            }
            if (!zA && !this.f2727i) {
                return -1L;
            }
            synchronized (this.f2724e) {
                this.f2724e.G.remove(Integer.valueOf(this.f2725f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
