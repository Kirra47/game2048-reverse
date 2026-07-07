package d1;

import android.util.Log;
import d1.h;
import h1.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import x0.g;

/* JADX INFO: loaded from: classes.dex */
public class i<DataType, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<DataType> f2481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends a1.k<DataType, ResourceType>> f2482b;
    public final p1.b<ResourceType, Transcode> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0.c<List<Throwable>> f2483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2484e;

    public interface a<ResourceType> {
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends a1.k<DataType, ResourceType>> list, p1.b<ResourceType, Transcode> bVar, f0.c<List<Throwable>> cVar) {
        this.f2481a = cls;
        this.f2482b = list;
        this.c = bVar;
        this.f2483d = cVar;
        StringBuilder sbL = androidx.activity.result.a.l("Failed DecodePath{");
        sbL.append(cls.getSimpleName());
        sbL.append("->");
        sbL.append(cls2.getSimpleName());
        sbL.append("->");
        sbL.append(cls3.getSimpleName());
        sbL.append("}");
        this.f2484e = sbL.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public t<Transcode> a(b1.d<DataType> dVar, int i3, int i5, a1.j jVar, a<ResourceType> aVar) {
        t<ResourceType> tVarB;
        a1.m mVar;
        a1.c cVarG;
        a1.h dVar2;
        List<Throwable> listB = this.f2483d.b();
        Objects.requireNonNull(listB, "Argument must not be null");
        List<Throwable> list = listB;
        try {
            t<ResourceType> tVarB2 = b(dVar, i3, i5, jVar, list);
            this.f2483d.a(list);
            h.b bVar = (h.b) aVar;
            h hVar = h.this;
            a1.a aVar2 = bVar.f2475a;
            Objects.requireNonNull(hVar);
            Class<?> cls = tVarB2.c().getClass();
            a1.l lVarA = null;
            if (aVar2 != a1.a.RESOURCE_DISK_CACHE) {
                a1.m mVarF = hVar.f2459f.f(cls);
                mVar = mVarF;
                tVarB = mVarF.b(hVar.f2464m, tVarB2, hVar.f2467q, hVar.f2468r);
            } else {
                tVarB = tVarB2;
                mVar = null;
            }
            if (!tVarB2.equals(tVarB)) {
                tVarB2.a();
            }
            boolean z4 = false;
            if (hVar.f2459f.c.f4245b.f4255d.a(tVarB.e()) != null) {
                lVarA = hVar.f2459f.c.f4245b.f4255d.a(tVarB.e());
                if (lVarA == null) {
                    throw new g.d(tVarB.e());
                }
                cVarG = lVarA.g(hVar.t);
            } else {
                cVarG = a1.c.NONE;
            }
            a1.l lVar = lVarA;
            g<R> gVar = hVar.f2459f;
            a1.h hVar2 = hVar.B;
            List<m.a<?>> listC = gVar.c();
            int size = listC.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    break;
                }
                if (listC.get(i6).f3102a.equals(hVar2)) {
                    z4 = true;
                    break;
                }
                i6++;
            }
            Object obj = tVarB;
            if (hVar.f2469s.d(!z4, aVar2, cVarG)) {
                if (lVar == null) {
                    throw new g.d(tVarB.c().getClass());
                }
                int iOrdinal = cVarG.ordinal();
                if (iOrdinal == 0) {
                    dVar2 = new d(hVar.B, hVar.f2465n);
                } else {
                    if (iOrdinal != 1) {
                        throw new IllegalArgumentException("Unknown strategy: " + cVarG);
                    }
                    dVar2 = new v(hVar.f2459f.c.f4244a, hVar.B, hVar.f2465n, hVar.f2467q, hVar.f2468r, mVar, cls, hVar.t);
                }
                s<Z> sVarB = s.b(tVarB);
                h.c<?> cVar = hVar.f2463k;
                cVar.f2477a = dVar2;
                cVar.f2478b = lVar;
                cVar.c = sVarB;
                obj = sVarB;
            }
            return this.c.f(obj, jVar);
        } catch (Throwable th) {
            this.f2483d.a(list);
            throw th;
        }
    }

    public final t<ResourceType> b(b1.d<DataType> dVar, int i3, int i5, a1.j jVar, List<Throwable> list) throws p {
        int size = this.f2482b.size();
        t<ResourceType> tVarA = null;
        for (int i6 = 0; i6 < size; i6++) {
            a1.k<DataType, ResourceType> kVar = this.f2482b.get(i6);
            try {
                if (kVar.b(dVar.a(), jVar)) {
                    tVarA = kVar.a(dVar.a(), i3, i5, jVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e5) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + kVar, e5);
                }
                list.add(e5);
            }
            if (tVarA != null) {
                break;
            }
        }
        if (tVarA != null) {
            return tVarA;
        }
        throw new p(this.f2484e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("DecodePath{ dataClass=");
        sbL.append(this.f2481a);
        sbL.append(", decoders=");
        sbL.append(this.f2482b);
        sbL.append(", transcoder=");
        sbL.append(this.c);
        sbL.append('}');
        return sbL.toString();
    }
}
