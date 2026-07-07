package b4;

import java.security.cert.Certificate;
import java.util.List;
import x3.q;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s3.c implements r3.a<List<? extends Certificate>> {
    public final /* synthetic */ x3.f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q f1687h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x3.a f1688i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(x3.f fVar, q qVar, x3.a aVar) {
        super(0);
        this.g = fVar;
        this.f1687h = qVar;
        this.f1688i = aVar;
    }

    @Override // r3.a
    public List<? extends Certificate> b() {
        androidx.activity.result.d dVar = this.g.f4344b;
        s.d.x(dVar);
        return dVar.i(this.f1687h.c(), this.f1688i.f4314a.f4397e);
    }
}
