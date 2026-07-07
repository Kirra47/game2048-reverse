package h1;

import b1.c;
import h1.m;

/* JADX INFO: loaded from: classes.dex */
public class t<Model> implements m<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t<?> f3129a = new t<>();

    public static class a<Model> implements n<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a<?> f3130a = new a<>();

        @Deprecated
        public a() {
        }

        @Override // h1.n
        public m<Model, Model> b(q qVar) {
            return t.f3129a;
        }
    }

    public static class b<Model> implements b1.c<Model> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Model f3131f;

        public b(Model model) {
            this.f3131f = model;
        }

        @Override // b1.c
        public Class<Model> a() {
            return (Class<Model>) this.f3131f.getClass();
        }

        @Override // b1.c
        public void b() {
        }

        @Override // b1.c
        public void c(x0.f fVar, c.a<? super Model> aVar) {
            aVar.f(this.f3131f);
        }

        @Override // b1.c
        public void cancel() {
        }

        @Override // b1.c
        public a1.a d() {
            return a1.a.LOCAL;
        }
    }

    @Deprecated
    public t() {
    }

    @Override // h1.m
    public m.a<Model> a(Model model, int i3, int i5, a1.j jVar) {
        return new m.a<>(new w1.b(model), new b(model));
    }

    @Override // h1.m
    public boolean b(Model model) {
        return true;
    }
}
