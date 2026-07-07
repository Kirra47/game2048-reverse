package x3;

import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class g extends s3.c implements r3.a<List<? extends X509Certificate>> {
    public final /* synthetic */ f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f4331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f4332i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(f fVar, List list, String str) {
        super(0);
        this.g = fVar;
        this.f4331h = list;
        this.f4332i = str;
    }

    @Override // r3.a
    public List<? extends X509Certificate> b() {
        List<Certificate> listI;
        androidx.activity.result.d dVar = this.g.f4330b;
        if (dVar == null || (listI = dVar.i(this.f4331h, this.f4332i)) == null) {
            listI = this.f4331h;
        }
        ArrayList arrayList = new ArrayList(n3.d.h0(listI, 10));
        for (Certificate certificate : listI) {
            Objects.requireNonNull(certificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }
}
