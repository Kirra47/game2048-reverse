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
    public final Class<DataType> f2495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends a1.k<DataType, ResourceType>> f2496b;
    public final p1.b<ResourceType, Transcode> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f0.c<List<Throwable>> f2497d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f2498e;

    public interface a<ResourceType> {
    }

    public i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends a1.k<DataType, ResourceType>> list, p1.b<ResourceType, Transcode> bVar, f0.c<List<Throwable>> cVar) {
        this.f2495a = cls;
        this.f2496b = list;
        this.c = bVar;
        this.f2497d = cVar;
        StringBuilder sbL = androidx.activity.result.a.l("Failed DecodePath{");
        sbL.append(cls.getSimpleName());
        sbL.append("->");
        sbL.append(cls2.getSimpleName());
        sbL.append("->");
        sbL.append(cls3.getSimpleName());
        sbL.append("}");
        this.f2498e = sbL.toString();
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
        List<Throwable> listB = this.f2497d.b();
        Objects.requireNonNull(listB, "Argument must not be null");
        List<Throwable> list = listB;
        try {
            t<ResourceType> tVarB2 = b(dVar, i3, i5, jVar, list);
            this.f2497d.a(list);
            h.b bVar = (h.b) aVar;
            h hVar = h.this;
            a1.a aVar2 = bVar.f2489a;
            Objects.requireNonNull(hVar);
            Class<?> cls = tVarB2.c().getClass();
            a1.l lVarA = null;
            if (aVar2 != a1.a.RESOURCE_DISK_CACHE) {
                a1.m mVarF = hVar.f2473f.f(cls);
                mVar = mVarF;
                tVarB = mVarF.b(hVar.f2478m, tVarB2, hVar.f2481q, hVar.f2482r);
            } else {
                tVarB = tVarB2;
                mVar = null;
            }
            if (!tVarB2.equals(tVarB)) {
                tVarB2.a();
            }
            boolean z4 = false;
            if (hVar.f2473f.c.f4259b.f4269d.a(tVarB.e()) != null) {
                lVarA = hVar.f2473f.c.f4259b.f4269d.a(tVarB.e());
                if (lVarA == null) {
                    throw new g.d(tVarB.e());
                }
                cVarG = lVarA.g(hVar.t);
            } else {
                cVarG = a1.c.NONE;
            }
            a1.l lVar = lVarA;
            g<R> gVar = hVar.f2473f;
            a1.h hVar2 = hVar.B;
            List<m.a<?>> listC = gVar.c();
            int size = listC.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    break;
                }
                if (listC.get(i6).f3116a.equals(hVar2)) {
                    z4 = true;
                    break;
                }
                i6++;
            }
            Object obj = tVarB;
            if (hVar.f2483s.d(!z4, aVar2, cVarG)) {
                if (lVar == null) {
                    throw new g.d(tVarB.c().getClass());
                }
                int iOrdinal = cVarG.ordinal();
                if (iOrdinal == 0) {
                    dVar2 = new d(hVar.B, hVar.f2479n);
                } else {
                    if (iOrdinal != 1) {
                        throw new IllegalArgumentException("Unknown strategy: " + cVarG);
                    }
                    dVar2 = new v(hVar.f2473f.c.f4258a, hVar.B, hVar.f2479n, hVar.f2481q, hVar.f2482r, mVar, cls, hVar.t);
                }
                s<Z> sVarB = s.b(tVarB);
                h.c<?> cVar = hVar.f2477k;
                cVar.f2491a = dVar2;
                cVar.f2492b = lVar;
                cVar.c = sVarB;
                obj = sVarB;
            }
            return this.c.f(obj, jVar);
        } catch (Throwable th) {
            this.f2497d.a(list);
            throw th;
        }
    }

    public final t<ResourceType> b(b1.d<DataType> dVar, int i3, int i5, a1.j jVar, List<Throwable> list) throws p {
        int size = this.f2496b.size();
        t<ResourceType> tVarA = null;
        for (int i6 = 0; i6 < size; i6++) {
            a1.k<DataType, ResourceType> kVar = this.f2496b.get(i6);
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
        throw new p(this.f2498e, new ArrayList(list));
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("DecodePath{ dataClass=");
        sbL.append(this.f2495a);
        sbL.append(", decoders=");
        sbL.append(this.f2496b);
        sbL.append(", transcoder=");
        sbL.append(this.c);
        sbL.append('}');
        return sbL.toString();
    }
}
