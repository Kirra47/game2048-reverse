package x3;

import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p extends s3.c implements r3.a<List<? extends Certificate>> {
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(List list) {
        super(0);
        this.g = list;
    }

    @Override // r3.a
    public List<? extends Certificate> b() {
        return this.g;
    }
}
