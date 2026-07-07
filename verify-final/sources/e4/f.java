package e4;

import e4.n;
import e4.o;
import f4.h;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Closeable {
    public static final s H;
    public static final f I = null;
    public long A;
    public long B;
    public long C;
    public final Socket D;
    public final p E;
    public final d F;
    public final Set<Integer> G;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f2699f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map<Integer, o> f2700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2703k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a4.d f2704m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final a4.c f2705n;
    public final a4.c o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a4.c f2706p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final r f2707q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f2708r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f2709s;
    public long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f2710u;
    public long v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f2711w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final s f2712x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public s f2713y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f2714z;

    public static final class a extends a4.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f2715e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ long f2716f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, f fVar, long j3) {
            super(str2, true);
            this.f2715e = fVar;
            this.f2716f = j3;
        }

        @Override // a4.a
        public long a() {
            f fVar;
            boolean z4;
            synchronized (this.f2715e) {
                fVar = this.f2715e;
                long j3 = fVar.f2709s;
                long j5 = fVar.f2708r;
                if (j3 < j5) {
                    z4 = true;
                } else {
                    fVar.f2708r = j5 + 1;
                    z4 = false;
                }
            }
            if (!z4) {
                fVar.F(false, 1, 0);
                return this.f2716f;
            }
            e4.b bVar = e4.b.PROTOCOL_ERROR;
            fVar.y(bVar, bVar, null);
            return -1L;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Socket f2717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2718b;
        public j4.g c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public j4.f f2719d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f2720e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public r f2721f;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2722h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final a4.d f2723i;

        public b(boolean z4, a4.d dVar) {
            s.d.z(dVar, "taskRunner");
            this.f2722h = z4;
            this.f2723i = dVar;
            this.f2720e = c.f2724a;
            this.f2721f = r.f2795a;
        }
    }

    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f2724a = new a();

        public static final class a extends c {
            @Override // e4.f.c
            public void b(o oVar) {
                s.d.z(oVar, "stream");
                oVar.c(e4.b.REFUSED_STREAM, null);
            }
        }

        public void a(f fVar, s sVar) {
            s.d.z(fVar, "connection");
            s.d.z(sVar, "settings");
        }

        public abstract void b(o oVar);
    }

    public final class d implements n.b, r3.a<m3.g> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final n f2725f;

        public static final class a extends a4.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ o f2726e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ d f2727f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z4, String str2, boolean z5, o oVar, d dVar, o oVar2, int i3, List list, boolean z6) {
                super(str2, z5);
                this.f2726e = oVar;
                this.f2727f = dVar;
            }

            @Override // a4.a
            public long a() {
                try {
                    f.this.g.b(this.f2726e);
                    return -1L;
                } catch (IOException e5) {
                    h.a aVar = f4.h.c;
                    f4.h hVar = f4.h.f2919a;
                    StringBuilder sbL = androidx.activity.result.a.l("Http2Connection.Listener failure for ");
                    sbL.append(f.this.f2701i);
                    hVar.i(sbL.toString(), 4, e5);
                    try {
                        this.f2726e.c(e4.b.PROTOCOL_ERROR, e5);
                        return -1L;
                    } catch (IOException unused) {
                        return -1L;
                    }
                }
            }
        }

        public static final class b extends a4.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ d f2728e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f2729f;
            public final /* synthetic */ int g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, boolean z4, String str2, boolean z5, d dVar, int i3, int i5) {
                super(str2, z5);
                this.f2728e = dVar;
                this.f2729f = i3;
                this.g = i5;
            }

            @Override // a4.a
            public long a() {
                f.this.F(true, this.f2729f, this.g);
                return -1L;
            }
        }

        public static final class c extends a4.a {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ d f2730e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ boolean f2731f;
            public final /* synthetic */ s g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z4, String str2, boolean z5, d dVar, boolean z6, s sVar) {
                super(str2, z5);
                this.f2730e = dVar;
                this.f2731f = z6;
                this.g = sVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, e4.s] */
            /* JADX WARN: Type inference failed for: r3v15 */
            /* JADX WARN: Type inference failed for: r3v16 */
            @Override // a4.a
            public long a() throws Throwable {
                p pVar;
                f fVar;
                ?? r32;
                T t;
                d dVar = this.f2730e;
                boolean z4 = this.f2731f;
                s sVar = this.g;
                Objects.requireNonNull(dVar);
                s.d.z(sVar, "settings");
                s3.d dVar2 = new s3.d();
                s3.e eVar = new s3.e();
                s3.e eVar2 = new s3.e();
                p pVar2 = f.this.E;
                synchronized (pVar2) {
                    try {
                        f fVar2 = f.this;
                        try {
                            synchronized (fVar2) {
                                try {
                                    s sVar2 = f.this.f2713y;
                                    if (z4) {
                                        r32 = sVar;
                                    } else {
                                        s sVar3 = new s();
                                        sVar3.b(sVar2);
                                        sVar3.b(sVar);
                                        r32 = sVar3;
                                    }
                                    eVar2.f3878f = r32;
                                    long jA = ((long) r32.a()) - ((long) sVar2.a());
                                    dVar2.f3877f = jA;
                                    if (jA == 0 || f.this.f2700h.isEmpty()) {
                                        t = 0;
                                    } else {
                                        Object[] array = f.this.f2700h.values().toArray(new o[0]);
                                        if (array == null) {
                                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                                        }
                                        t = (o[]) array;
                                    }
                                    eVar.f3878f = t;
                                    f fVar3 = f.this;
                                    s sVar4 = (s) eVar2.f3878f;
                                    Objects.requireNonNull(fVar3);
                                    s.d.z(sVar4, "<set-?>");
                                    fVar3.f2713y = sVar4;
                                    a4.c cVar = f.this.f2706p;
                                    String str = f.this.f2701i + " onSettings";
                                    fVar = fVar2;
                                    pVar = pVar2;
                                    try {
                                        cVar.c(new g(str, true, str, true, dVar, eVar2, z4, sVar, dVar2, eVar), 0L);
                                        try {
                                            f.this.E.y((s) eVar2.f3878f);
                                        } catch (IOException e5) {
                                            f fVar4 = f.this;
                                            e4.b bVar = e4.b.PROTOCOL_ERROR;
                                            fVar4.y(bVar, bVar, e5);
                                        }
                                        o[] oVarArr = (o[]) eVar.f3878f;
                                        if (oVarArr == null) {
                                            return -1L;
                                        }
                                        s.d.x(oVarArr);
                                        for (o oVar : oVarArr) {
                                            synchronized (oVar) {
                                                long j3 = dVar2.f3877f;
                                                oVar.f2768d += j3;
                                                if (j3 > 0) {
                                                    oVar.notifyAll();
                                                }
                                            }
                                        }
                                        return -1L;
                                    } catch (Throwable th) {
                                        th = th;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    fVar = fVar2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        pVar = pVar2;
                    }
                }
            }
        }

        public d(n nVar) {
            this.f2725f = nVar;
        }

        @Override // e4.n.b
        public void a(boolean z4, int i3, int i5, List<e4.c> list) {
            if (f.this.A(i3)) {
                f fVar = f.this;
                Objects.requireNonNull(fVar);
                a4.c cVar = fVar.o;
                String str = fVar.f2701i + '[' + i3 + "] onHeaders";
                cVar.c(new i(str, true, str, true, fVar, i3, list, z4), 0L);
                return;
            }
            synchronized (f.this) {
                o oVarZ = f.this.z(i3);
                if (oVarZ != null) {
                    oVarZ.j(y3.c.v(list), z4);
                    return;
                }
                f fVar2 = f.this;
                if (fVar2.l) {
                    return;
                }
                if (i3 <= fVar2.f2702j) {
                    return;
                }
                if (i3 % 2 == fVar2.f2703k % 2) {
                    return;
                }
                o oVar = new o(i3, f.this, false, z4, y3.c.v(list));
                f fVar3 = f.this;
                fVar3.f2702j = i3;
                fVar3.f2700h.put(Integer.valueOf(i3), oVar);
                a4.c cVarF = f.this.f2704m.f();
                String str2 = f.this.f2701i + '[' + i3 + "] onStream";
                cVarF.c(new a(str2, true, str2, true, oVar, this, oVarZ, i3, list, z4), 0L);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [e4.b] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v6, types: [m3.g] */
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
        @Override // r3.a
        public m3.g b() throws Throwable {
            Throwable th;
            e4.b bVar;
            e4.b bVar2 = e4.b.INTERNAL_ERROR;
            IOException e5 = null;
            try {
                try {
                    this.f2725f.A(this);
                    while (this.f2725f.z(false, this)) {
                    }
                    e4.b bVar3 = e4.b.NO_ERROR;
                    try {
                        f.this.y(bVar3, e4.b.CANCEL, null);
                        bVar = bVar3;
                    } catch (IOException e6) {
                        e5 = e6;
                        e4.b bVar4 = e4.b.PROTOCOL_ERROR;
                        f fVar = f.this;
                        fVar.y(bVar4, bVar4, e5);
                        bVar = fVar;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    f.this.y(bVar, bVar2, e5);
                    y3.c.d(this.f2725f);
                    throw th;
                }
            } catch (IOException e7) {
                e5 = e7;
            } catch (Throwable th3) {
                th = th3;
                bVar = bVar2;
                f.this.y(bVar, bVar2, e5);
                y3.c.d(this.f2725f);
                throw th;
            }
            y3.c.d(this.f2725f);
            bVar2 = m3.g.f3432a;
            return bVar2;
        }

        @Override // e4.n.b
        public void d() {
        }

        @Override // e4.n.b
        public void e(int i3, long j3) {
            Object obj;
            if (i3 == 0) {
                f fVar = f.this;
                synchronized (fVar) {
                    f fVar2 = f.this;
                    fVar2.C += j3;
                    fVar2.notifyAll();
                    obj = fVar;
                }
            } else {
                o oVarZ = f.this.z(i3);
                if (oVarZ == null) {
                    return;
                }
                synchronized (oVarZ) {
                    oVarZ.f2768d += j3;
                    obj = oVarZ;
                    if (j3 > 0) {
                        oVarZ.notifyAll();
                        obj = oVarZ;
                    }
                }
            }
        }

        @Override // e4.n.b
        public void f(int i3, e4.b bVar, j4.h hVar) {
            int i5;
            o[] oVarArr;
            s.d.z(hVar, "debugData");
            hVar.c();
            synchronized (f.this) {
                Object[] array = f.this.f2700h.values().toArray(new o[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                oVarArr = (o[]) array;
                f.this.l = true;
            }
            for (o oVar : oVarArr) {
                if (oVar.f2775m > i3 && oVar.h()) {
                    oVar.k(e4.b.REFUSED_STREAM);
                    f.this.B(oVar.f2775m);
                }
            }
        }

        @Override // e4.n.b
        public void g(int i3, int i5, List<e4.c> list) {
            f fVar = f.this;
            Objects.requireNonNull(fVar);
            synchronized (fVar) {
                if (fVar.G.contains(Integer.valueOf(i5))) {
                    fVar.G(i5, e4.b.PROTOCOL_ERROR);
                    return;
                }
                fVar.G.add(Integer.valueOf(i5));
                a4.c cVar = fVar.o;
                String str = fVar.f2701i + '[' + i5 + "] onRequest";
                cVar.c(new j(str, true, str, true, fVar, i5, list), 0L);
            }
        }

        @Override // e4.n.b
        public void h(boolean z4, int i3, int i5) {
            if (!z4) {
                a4.c cVar = f.this.f2705n;
                String str = f.this.f2701i + " ping";
                cVar.c(new b(str, true, str, true, this, i3, i5), 0L);
                return;
            }
            synchronized (f.this) {
                if (i3 == 1) {
                    f.this.f2709s++;
                } else if (i3 == 2) {
                    f.this.f2710u++;
                } else if (i3 == 3) {
                    f fVar = f.this;
                    fVar.v++;
                    fVar.notifyAll();
                }
            }
        }

        @Override // e4.n.b
        public void j(int i3, int i5, int i6, boolean z4) {
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00e2, code lost:
        
            throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.Object");
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00f9, code lost:
        
            if (r18 == false) goto L72;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00fb, code lost:
        
            r3.j(y3.c.f4569b, true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0100, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:?, code lost:
        
            return;
         */
        @Override // e4.n.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void k(boolean z4, int i3, j4.g gVar, int i5) throws EOFException {
            boolean z5;
            boolean z6;
            long j3;
            s.d.z(gVar, "source");
            if (!f.this.A(i3)) {
                o oVarZ = f.this.z(i3);
                if (oVarZ != null) {
                    byte[] bArr = y3.c.f4568a;
                    o.b bVar = oVarZ.g;
                    long j5 = i5;
                    Objects.requireNonNull(bVar);
                    while (true) {
                        boolean z7 = true;
                        if (j5 <= 0) {
                            break;
                        }
                        synchronized (o.this) {
                            z5 = bVar.f2783j;
                            z6 = bVar.g.g + j5 > bVar.f2782i;
                        }
                        if (z6) {
                            gVar.a(j5);
                            o.this.e(e4.b.FLOW_CONTROL_ERROR);
                            break;
                        }
                        if (z5) {
                            gVar.a(j5);
                            break;
                        }
                        long jG = gVar.g(bVar.f2780f, j5);
                        if (jG == -1) {
                            throw new EOFException();
                        }
                        j5 -= jG;
                        synchronized (o.this) {
                            if (bVar.f2781h) {
                                j4.e eVar = bVar.f2780f;
                                j3 = eVar.g;
                                eVar.a(j3);
                            } else {
                                j4.e eVar2 = bVar.g;
                                if (eVar2.g != 0) {
                                    z7 = false;
                                }
                                eVar2.L(bVar.f2780f);
                                if (z7) {
                                    o oVar = o.this;
                                    if (oVar == null) {
                                        break;
                                    } else {
                                        oVar.notifyAll();
                                    }
                                }
                                j3 = 0;
                            }
                        }
                        if (j3 > 0) {
                            bVar.y(j3);
                        }
                    }
                } else {
                    f.this.G(i3, e4.b.PROTOCOL_ERROR);
                    long j6 = i5;
                    f.this.D(j6);
                    gVar.a(j6);
                }
            } else {
                f fVar = f.this;
                Objects.requireNonNull(fVar);
                j4.e eVar3 = new j4.e();
                long j7 = i5;
                gVar.p(j7);
                gVar.g(eVar3, j7);
                a4.c cVar = fVar.o;
                String str = fVar.f2701i + '[' + i3 + "] onData";
                cVar.c(new h(str, true, str, true, fVar, i3, eVar3, i5, z4), 0L);
            }
        }

        @Override // e4.n.b
        public void l(int i3, e4.b bVar) {
            if (!f.this.A(i3)) {
                o oVarB = f.this.B(i3);
                if (oVarB != null) {
                    oVarB.k(bVar);
                    return;
                }
                return;
            }
            f fVar = f.this;
            Objects.requireNonNull(fVar);
            a4.c cVar = fVar.o;
            String str = fVar.f2701i + '[' + i3 + "] onReset";
            cVar.c(new k(str, true, str, true, fVar, i3, bVar), 0L);
        }

        @Override // e4.n.b
        public void n(boolean z4, s sVar) {
            a4.c cVar = f.this.f2705n;
            String str = f.this.f2701i + " applyAndAckSettings";
            cVar.c(new c(str, true, str, true, this, z4, sVar), 0L);
        }
    }

    public static final class e extends a4.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f2732e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f2733f;
        public final /* synthetic */ e4.b g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, boolean z4, String str2, boolean z5, f fVar, int i3, e4.b bVar) {
            super(str2, z5);
            this.f2732e = fVar;
            this.f2733f = i3;
            this.g = bVar;
        }

        @Override // a4.a
        public long a() {
            try {
                f fVar = this.f2732e;
                int i3 = this.f2733f;
                e4.b bVar = this.g;
                Objects.requireNonNull(fVar);
                s.d.z(bVar, "statusCode");
                fVar.E.E(i3, bVar);
                return -1L;
            } catch (IOException e5) {
                f fVar2 = this.f2732e;
                e4.b bVar2 = e4.b.PROTOCOL_ERROR;
                fVar2.y(bVar2, bVar2, e5);
                return -1L;
            }
        }
    }

    /* JADX INFO: renamed from: e4.f$f, reason: collision with other inner class name */
    public static final class C0037f extends a4.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ f f2734e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ int f2735f;
        public final /* synthetic */ long g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0037f(String str, boolean z4, String str2, boolean z5, f fVar, int i3, long j3) {
            super(str2, z5);
            this.f2734e = fVar;
            this.f2735f = i3;
            this.g = j3;
        }

        @Override // a4.a
        public long a() {
            try {
                this.f2734e.E.F(this.f2735f, this.g);
                return -1L;
            } catch (IOException e5) {
                f fVar = this.f2734e;
                e4.b bVar = e4.b.PROTOCOL_ERROR;
                fVar.y(bVar, bVar, e5);
                return -1L;
            }
        }
    }

    static {
        s sVar = new s();
        sVar.c(7, 65535);
        sVar.c(5, 16384);
        H = sVar;
    }

    public f(b bVar) {
        boolean z4 = bVar.f2722h;
        this.f2699f = z4;
        this.g = bVar.f2720e;
        this.f2700h = new LinkedHashMap();
        String str = bVar.f2718b;
        if (str == null) {
            s.d.f0("connectionName");
            throw null;
        }
        this.f2701i = str;
        this.f2703k = bVar.f2722h ? 3 : 2;
        a4.d dVar = bVar.f2723i;
        this.f2704m = dVar;
        a4.c cVarF = dVar.f();
        this.f2705n = cVarF;
        this.o = dVar.f();
        this.f2706p = dVar.f();
        this.f2707q = bVar.f2721f;
        s sVar = new s();
        if (bVar.f2722h) {
            sVar.c(7, 16777216);
        }
        this.f2712x = sVar;
        this.f2713y = H;
        this.C = r3.a();
        Socket socket = bVar.f2717a;
        if (socket == null) {
            s.d.f0("socket");
            throw null;
        }
        this.D = socket;
        j4.f fVar = bVar.f2719d;
        if (fVar == null) {
            s.d.f0("sink");
            throw null;
        }
        this.E = new p(fVar, z4);
        j4.g gVar = bVar.c;
        if (gVar == null) {
            s.d.f0("source");
            throw null;
        }
        this.F = new d(new n(gVar, z4));
        this.G = new LinkedHashSet();
        int i3 = bVar.g;
        if (i3 != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i3);
            String strI = androidx.activity.result.a.i(str, " ping");
            cVarF.c(new a(strI, strI, this, nanos), nanos);
        }
    }

    public final boolean A(int i3) {
        return i3 != 0 && (i3 & 1) == 0;
    }

    public final synchronized o B(int i3) {
        o oVarRemove;
        oVarRemove = this.f2700h.remove(Integer.valueOf(i3));
        notifyAll();
        return oVarRemove;
    }

    public final void C(e4.b bVar) {
        synchronized (this.E) {
            synchronized (this) {
                if (this.l) {
                    return;
                }
                this.l = true;
                this.E.B(this.f2702j, bVar, y3.c.f4568a);
            }
        }
    }

    public final synchronized void D(long j3) {
        long j5 = this.f2714z + j3;
        this.f2714z = j5;
        long j6 = j5 - this.A;
        if (j6 >= this.f2712x.a() / 2) {
            H(0, j6);
            this.A += j6;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        r3 = java.lang.Math.min((int) java.lang.Math.min(r12, r5 - r3), r8.E.g);
        r6 = r3;
        r8.B += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(int i3, boolean z4, j4.e eVar, long j3) {
        int iMin;
        long j5;
        if (j3 == 0) {
            this.E.z(z4, i3, eVar, 0);
            return;
        }
        while (j3 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        long j6 = this.B;
                        long j7 = this.C;
                        if (j6 < j7) {
                            break;
                        } else {
                            if (!this.f2700h.containsKey(Integer.valueOf(i3))) {
                                throw new IOException("stream closed");
                            }
                            wait();
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
            }
            j3 -= j5;
            this.E.z(z4 && j3 == 0, i3, eVar, iMin);
        }
    }

    public final void F(boolean z4, int i3, int i5) {
        try {
            this.E.D(z4, i3, i5);
        } catch (IOException e5) {
            e4.b bVar = e4.b.PROTOCOL_ERROR;
            y(bVar, bVar, e5);
        }
    }

    public final void G(int i3, e4.b bVar) {
        a4.c cVar = this.f2705n;
        String str = this.f2701i + '[' + i3 + "] writeSynReset";
        cVar.c(new e(str, true, str, true, this, i3, bVar), 0L);
    }

    public final void H(int i3, long j3) {
        a4.c cVar = this.f2705n;
        String str = this.f2701i + '[' + i3 + "] windowUpdate";
        cVar.c(new C0037f(str, true, str, true, this, i3, j3), 0L);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        y(e4.b.NO_ERROR, e4.b.CANCEL, null);
    }

    public final void y(e4.b bVar, e4.b bVar2, IOException iOException) {
        int i3;
        byte[] bArr = y3.c.f4568a;
        try {
            C(bVar);
        } catch (IOException unused) {
        }
        o[] oVarArr = null;
        synchronized (this) {
            if (!this.f2700h.isEmpty()) {
                Object[] array = this.f2700h.values().toArray(new o[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                oVarArr = (o[]) array;
                this.f2700h.clear();
            }
        }
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                try {
                    oVar.c(bVar2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.E.close();
        } catch (IOException unused3) {
        }
        try {
            this.D.close();
        } catch (IOException unused4) {
        }
        this.f2705n.e();
        this.o.e();
        this.f2706p.e();
    }

    public final synchronized o z(int i3) {
        return this.f2700h.get(Integer.valueOf(i3));
    }
}
