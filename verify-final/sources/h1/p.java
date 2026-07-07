package h1;

import b1.c;
import h1.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class p<Model, Data> implements m<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<m<Model, Data>> f3122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f0.c<List<Throwable>> f3123b;

    public static class a<Data> implements b1.c<Data>, c.a<Data> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List<b1.c<Data>> f3124f;
        public final f0.c<List<Throwable>> g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f3125h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public x0.f f3126i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public c.a<? super Data> f3127j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public List<Throwable> f3128k;

        public a(List<b1.c<Data>> list, f0.c<List<Throwable>> cVar) {
            this.g = cVar;
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Must not be empty.");
            }
            this.f3124f = list;
            this.f3125h = 0;
        }

        @Override // b1.c
        public Class<Data> a() {
            return this.f3124f.get(0).a();
        }

        @Override // b1.c
        public void b() {
            List<Throwable> list = this.f3128k;
            if (list != null) {
                this.g.a(list);
            }
            this.f3128k = null;
            Iterator<b1.c<Data>> it = this.f3124f.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        @Override // b1.c
        public void c(x0.f fVar, c.a<? super Data> aVar) {
            this.f3126i = fVar;
            this.f3127j = aVar;
            this.f3128k = this.g.b();
            this.f3124f.get(this.f3125h).c(fVar, this);
        }

        @Override // b1.c
        public void cancel() {
            Iterator<b1.c<Data>> it = this.f3124f.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
        }

        @Override // b1.c
        public a1.a d() {
            return this.f3124f.get(0).d();
        }

        @Override // b1.c.a
        public void e(Exception exc) {
            List<Throwable> list = this.f3128k;
            Objects.requireNonNull(list, "Argument must not be null");
            list.add(exc);
            g();
        }

        @Override // b1.c.a
        public void f(Data data) {
            if (data != null) {
                this.f3127j.f(data);
            } else {
                g();
            }
        }

        public final void g() {
            if (this.f3125h < this.f3124f.size() - 1) {
                this.f3125h++;
                c(this.f3126i, this.f3127j);
            } else {
                Objects.requireNonNull(this.f3128k, "Argument must not be null");
                this.f3127j.e(new d1.p("Fetch failed", new ArrayList(this.f3128k)));
            }
        }
    }

    public p(List<m<Model, Data>> list, f0.c<List<Throwable>> cVar) {
        this.f3122a = list;
        this.f3123b = cVar;
    }

    @Override // h1.m
    public m.a<Data> a(Model model, int i3, int i5, a1.j jVar) {
        m.a<Data> aVarA;
        int size = this.f3122a.size();
        ArrayList arrayList = new ArrayList(size);
        a1.h hVar = null;
        for (int i6 = 0; i6 < size; i6++) {
            m<Model, Data> mVar = this.f3122a.get(i6);
            if (mVar.b(model) && (aVarA = mVar.a(model, i3, i5, jVar)) != null) {
                hVar = aVarA.f3116a;
                arrayList.add(aVarA.c);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new m.a<>(hVar, new a(arrayList, this.f3123b));
    }

    @Override // h1.m
    public boolean b(Model model) {
        Iterator<m<Model, Data>> it = this.f3122a.iterator();
        while (it.hasNext()) {
            if (it.next().b(model)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("MultiModelLoader{modelLoaders=");
        sbL.append(Arrays.toString(this.f3122a.toArray()));
        sbL.append('}');
        return sbL.toString();
    }
}
