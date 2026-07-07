package x0;

import a1.k;
import a1.l;
import androidx.appcompat.widget.y;
import b1.d;
import d.r;
import h1.m;
import h1.n;
import h1.o;
import h1.q;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p1.c;
import s1.a;
import s1.c;
import s1.d;
import y1.a;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f4253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s1.a f4254b;
    public final s1.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s1.d f4255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b1.e f4256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p1.c f4257f;
    public final r g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y f4258h = new y(3);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s1.b f4259i = new s1.b();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f0.c<List<Throwable>> f4260j;

    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    public static class c extends a {
        public c(Class<?> cls, Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public c(Object obj) {
            super("Failed to find any ModelLoaders for model: " + obj);
        }
    }

    public static class d extends a {
        public d(Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls);
        }
    }

    public static class e extends a {
        public e(Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public g() {
        a.c cVar = new a.c(new f0.d(20), new y1.b(), new y1.c());
        this.f4260j = cVar;
        this.f4253a = new o(cVar);
        this.f4254b = new s1.a();
        s1.c cVar2 = new s1.c();
        this.c = cVar2;
        this.f4255d = new s1.d();
        this.f4256e = new b1.e();
        this.f4257f = new p1.c();
        this.g = new r(6);
        ArrayList arrayList = new ArrayList(Arrays.asList("Gif", "Bitmap", "BitmapDrawable"));
        arrayList.add(0, "legacy_prepend_all");
        arrayList.add("legacy_append");
        synchronized (cVar2) {
            ArrayList<String> arrayList2 = new ArrayList(cVar2.f3837a);
            cVar2.f3837a.clear();
            cVar2.f3837a.addAll(arrayList);
            for (String str : arrayList2) {
                if (!arrayList.contains(str)) {
                    cVar2.f3837a.add(str);
                }
            }
        }
    }

    public <Data> g a(Class<Data> cls, a1.d<Data> dVar) {
        s1.a aVar = this.f4254b;
        synchronized (aVar) {
            aVar.f3832a.add(new a.C0079a<>(cls, dVar));
        }
        return this;
    }

    public <TResource> g b(Class<TResource> cls, l<TResource> lVar) {
        s1.d dVar = this.f4255d;
        synchronized (dVar) {
            dVar.f3841a.add(new d.a<>(cls, lVar));
        }
        return this;
    }

    public <Model, Data> g c(Class<Model> cls, Class<Data> cls2, n<Model, Data> nVar) {
        o oVar = this.f4253a;
        synchronized (oVar) {
            q qVar = oVar.f3104a;
            synchronized (qVar) {
                q.b<?, ?> bVar = new q.b<>(cls, cls2, nVar);
                List<q.b<?, ?>> list = qVar.f3117a;
                list.add(list.size(), bVar);
            }
            oVar.f3105b.f3106a.clear();
        }
        return this;
    }

    public <Data, TResource> g d(String str, Class<Data> cls, Class<TResource> cls2, k<Data, TResource> kVar) {
        s1.c cVar = this.c;
        synchronized (cVar) {
            cVar.a(str).add(new c.a<>(cls, cls2, kVar));
        }
        return this;
    }

    public List<a1.f> e() {
        List<a1.f> list;
        r rVar = this.g;
        synchronized (rVar) {
            list = (List) rVar.g;
        }
        if (list.isEmpty()) {
            throw new b();
        }
        return list;
    }

    public <Model> List<m<Model, ?>> f(Model model) {
        ArrayList arrayList;
        o oVar = this.f4253a;
        synchronized (oVar) {
            List listA = oVar.a(model.getClass());
            int size = listA.size();
            arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                m mVar = (m) listA.get(i3);
                if (mVar.b(model)) {
                    arrayList.add(mVar);
                }
            }
        }
        if (arrayList.isEmpty()) {
            throw new c(model);
        }
        return arrayList;
    }

    public g g(d.a<?> aVar) {
        b1.e eVar = this.f4256e;
        synchronized (eVar) {
            eVar.f1533a.put(aVar.a(), aVar);
        }
        return this;
    }

    public <TResource, Transcode> g h(Class<TResource> cls, Class<Transcode> cls2, p1.b<TResource, Transcode> bVar) {
        p1.c cVar = this.f4257f;
        synchronized (cVar) {
            cVar.f3568a.add(new c.a<>(cls, cls2, bVar));
        }
        return this;
    }
}
