package i1;

import a1.i;
import a1.j;
import b1.h;
import h1.f;
import h1.l;
import h1.m;
import h1.n;
import h1.q;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements m<f, InputStream> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i<Integer> f3180b = i.a("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<f, f> f3181a;

    /* JADX INFO: renamed from: i1.a$a, reason: collision with other inner class name */
    public static class C0059a implements n<f, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l<f, f> f3182a = new l<>(500);

        @Override // h1.n
        public m<f, InputStream> b(q qVar) {
            return new a(this.f3182a);
        }
    }

    public a(l<f, f> lVar) {
        this.f3181a = lVar;
    }

    @Override // h1.m
    public m.a<InputStream> a(f fVar, int i3, int i5, j jVar) {
        f fVar2 = fVar;
        l<f, f> lVar = this.f3181a;
        if (lVar != null) {
            l.b<f> bVarA = l.b.a(fVar2, 0, 0);
            f fVarA = lVar.f3098a.a(bVarA);
            bVarA.b();
            f fVar3 = fVarA;
            if (fVar3 == null) {
                l<f, f> lVar2 = this.f3181a;
                Objects.requireNonNull(lVar2);
                lVar2.f3098a.d(l.b.a(fVar2, 0, 0), fVar2);
            } else {
                fVar2 = fVar3;
            }
        }
        return new m.a<>(fVar2, new h(fVar2, ((Integer) jVar.c(f3180b)).intValue()));
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(f fVar) {
        return true;
    }
}
