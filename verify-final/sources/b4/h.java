package b4;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import x3.q;

/* JADX INFO: loaded from: classes.dex */
public final class h extends s3.c implements r3.a<List<? extends X509Certificate>> {
    public final /* synthetic */ i g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(0);
        this.g = iVar;
    }

    @Override // r3.a
    public List<? extends X509Certificate> b() {
        q qVar = this.g.f1690d;
        s.d.x(qVar);
        List<Certificate> listC = qVar.c();
        ArrayList arrayList = new ArrayList(n3.d.h0(listC, 10));
        for (Certificate certificate : listC) {
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
