package b1;

import b1.d;
import java.io.InputStream;
import k1.o;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d<InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f1544a;

    public static final class a implements d.a<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e1.b f1545a;

        public a(e1.b bVar) {
            this.f1545a = bVar;
        }

        @Override // b1.d.a
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // b1.d.a
        public d<InputStream> b(InputStream inputStream) {
            return new i(inputStream, this.f1545a);
        }
    }

    public i(InputStream inputStream, e1.b bVar) {
        o oVar = new o(inputStream, bVar);
        this.f1544a = oVar;
        oVar.mark(5242880);
    }

    @Override // b1.d
    public InputStream a() {
        this.f1544a.reset();
        return this.f1544a;
    }

    @Override // b1.d
    public void b() {
        this.f1544a.z();
    }
}
