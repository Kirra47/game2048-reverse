package f3;

import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.m;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f2885b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m3.b f2884a = s.d.Q(g.g);
    public final m3.b c = s.d.Q(c.g);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m3.b f2886d = s.d.Q(i.g);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m3.b f2887e = s.d.Q(f.g);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m3.b f2888f = s.d.Q(C0041b.g);
    public final m3.b g = s.d.Q(d.g);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m3.b f2889h = s.d.Q(h.g);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m3.b f2890i = s.d.Q(e.g);

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f2891a = new b(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f2892b = null;
    }

    /* JADX INFO: renamed from: f3.b$b, reason: collision with other inner class name */
    public static final class C0041b extends s3.c implements r3.a<n.a<String, Boolean>> {
        public static final C0041b g = new C0041b();

        public C0041b() {
            super(0);
        }

        @Override // r3.a
        public n.a<String, Boolean> b() {
            return new n.a<>();
        }
    }

    public static final class c extends s3.c implements r3.a<Field> {
        public static final c g = new c();

        public c() {
            super(0);
        }

        @Override // r3.a
        public Field b() throws NoSuchFieldException {
            Field declaredField = m.class.getDeclaredField("J");
            declaredField.setAccessible(true);
            return declaredField;
        }
    }

    public static final class d extends s3.c implements r3.a<n.a<String, Boolean>> {
        public static final d g = new d();

        public d() {
            super(0);
        }

        @Override // r3.a
        public n.a<String, Boolean> b() {
            return new n.a<>();
        }
    }

    public static final class e extends s3.c implements r3.a<n.a<String, g3.b>> {
        public static final e g = new e();

        public e() {
            super(0);
        }

        @Override // r3.a
        public n.a<String, g3.b> b() {
            return new n.a<>();
        }
    }

    public static final class f extends s3.c implements r3.a<n.a<String, Boolean>> {
        public static final f g = new f();

        public f() {
            super(0);
        }

        @Override // r3.a
        public n.a<String, Boolean> b() {
            return new n.a<>();
        }
    }

    public static final class g extends s3.c implements r3.a<k3.c> {
        public static final g g = new g();

        public g() {
            super(0);
        }

        @Override // r3.a
        public k3.c b() {
            return !TextUtils.isEmpty(s.d.L("ro.miui.ui.version.name")) ? new k3.b(2) : !TextUtils.isEmpty(s.d.L("ro.build.version.emui")) ? new k3.b(0) : !TextUtils.isEmpty(s.d.L("ro.vivo.os.version")) ? new k3.b(1) : new k3.b(3);
        }
    }

    public static final class h extends s3.c implements r3.a<n.a<String, g3.b>> {
        public static final h g = new h();

        public h() {
            super(0);
        }

        @Override // r3.a
        public n.a<String, g3.b> b() {
            return new n.a<>();
        }
    }

    public static final class i extends s3.c implements r3.a<n.a<String, Boolean>> {
        public static final i g = new i();

        public i() {
            super(0);
        }

        @Override // r3.a
        public n.a<String, Boolean> b() {
            return new n.a<>();
        }
    }

    public b() {
    }

    public b(v2.e eVar) {
    }

    public final Map<String, Boolean> a() {
        return (Map) this.f2888f.getValue();
    }

    public final Context b() {
        Context context = this.f2885b;
        if (context != null) {
            return context;
        }
        s.d.f0("context");
        throw null;
    }

    public final boolean c(androidx.lifecycle.g gVar) {
        Boolean bool = d().get(String.valueOf(gVar.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final Map<String, Boolean> d() {
        return (Map) this.g.getValue();
    }

    public final Map<String, g3.b> e() {
        return (Map) this.f2890i.getValue();
    }

    public final Map<String, Boolean> f() {
        return (Map) this.f2887e.getValue();
    }

    public final g3.b g(androidx.lifecycle.g gVar) {
        g3.b bVar = e().get(String.valueOf(gVar.hashCode()));
        if (bVar != null) {
            return bVar;
        }
        g3.b bVar2 = new g3.b();
        bVar2.f2993b.a();
        bVar2.f2994d.a();
        bVar2.f2992a = true;
        bVar2.c = false;
        return bVar2;
    }

    public final boolean h(androidx.lifecycle.g gVar) {
        Boolean bool = f().get(String.valueOf(gVar.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final k3.c i() {
        return (k3.c) this.f2884a.getValue();
    }

    public final Map<String, g3.b> j() {
        return (Map) this.f2889h.getValue();
    }

    public final Map<String, Boolean> k() {
        return (Map) this.f2886d.getValue();
    }

    public final g3.b l(androidx.lifecycle.g gVar) {
        g3.b bVar = j().get(String.valueOf(gVar.hashCode()));
        if (bVar != null) {
            return bVar;
        }
        g3.b bVar2 = new g3.b();
        bVar2.f2993b.a();
        bVar2.f2994d.a();
        bVar2.f2992a = true;
        bVar2.c = false;
        return bVar2;
    }

    public final boolean m(androidx.lifecycle.g gVar) {
        Boolean bool = k().get(String.valueOf(gVar.hashCode()));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void n(androidx.lifecycle.g gVar) {
        d().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }

    public final void o(androidx.lifecycle.g gVar, g3.b bVar) {
        e().put(String.valueOf(gVar.hashCode()), bVar);
    }

    public final void p(androidx.lifecycle.g gVar) {
        f().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }

    public final void q(androidx.lifecycle.g gVar, g3.b bVar) {
        j().put(String.valueOf(gVar.hashCode()), bVar);
    }

    public final void r(androidx.lifecycle.g gVar) {
        k().put(String.valueOf(gVar.hashCode()), Boolean.TRUE);
    }
}
