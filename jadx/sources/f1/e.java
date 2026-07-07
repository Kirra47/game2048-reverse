package f1;

import android.util.Log;
import f1.a;
import f1.c;
import java.io.File;
import java.io.IOException;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f2838b;
    public final long c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public y0.a f2840e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f2839d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f2837a = new k();

    @Deprecated
    public e(File file, long j3) {
        this.f2838b = file;
        this.c = j3;
    }

    @Override // f1.a
    public File a(a1.h hVar) {
        String strA = this.f2837a.a(hVar);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strA + " for for Key: " + hVar);
        }
        try {
            a.e eVarC = c().C(strA);
            if (eVarC != null) {
                return eVarC.f4506a[0];
            }
            return null;
        } catch (IOException e5) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e5);
            return null;
        }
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
    @Override // f1.a
    public void b(a1.h hVar, a.b bVar) {
        c.a aVarPoll;
        boolean z4;
        String strA = this.f2837a.a(hVar);
        c cVar = this.f2839d;
        synchronized (cVar) {
            aVarPoll = cVar.f2830a.get(strA);
            if (aVarPoll == null) {
                c.b bVar2 = cVar.f2831b;
                synchronized (bVar2.f2834a) {
                    aVarPoll = bVar2.f2834a.poll();
                }
                if (aVarPoll == null) {
                    aVarPoll = new c.a();
                }
                cVar.f2830a.put(strA, aVarPoll);
            }
            aVarPoll.f2833b++;
        }
        aVarPoll.f2832a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strA + " for for Key: " + hVar);
            }
            try {
                y0.a aVarC = c();
                if (aVarC.C(strA) == null) {
                    a.c cVarB = aVarC.B(strA);
                    if (cVarB == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: " + strA);
                    }
                    try {
                        d1.e eVar = (d1.e) bVar;
                        if (eVar.f2443a.l(eVar.f2444b, cVarB.b(0), eVar.c)) {
                            y0.a.y(y0.a.this, cVarB, true);
                            cVarB.c = true;
                        }
                        if (!z4) {
                            try {
                                cVarB.a();
                            } catch (IOException unused) {
                            }
                        }
                    } finally {
                        if (!cVarB.c) {
                            try {
                                cVarB.a();
                            } catch (IOException unused2) {
                            }
                        }
                    }
                }
            } catch (IOException e5) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e5);
                }
            }
        } finally {
            this.f2839d.a(strA);
        }
    }

    public final synchronized y0.a c() {
        if (this.f2840e == null) {
            this.f2840e = y0.a.E(this.f2838b, 1, 1, this.c);
        }
        return this.f2840e;
    }
}
