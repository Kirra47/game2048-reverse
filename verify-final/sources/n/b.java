package n;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class b extends f<Object, Object> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f3435d;

    public b(c cVar) {
        this.f3435d = cVar;
    }

    @Override // n.f
    public void a() {
        this.f3435d.clear();
    }

    @Override // n.f
    public Object b(int i3, int i5) {
        return this.f3435d.g[i3];
    }

    @Override // n.f
    public Map<Object, Object> c() {
        throw new UnsupportedOperationException("not a map");
    }

    @Override // n.f
    public int d() {
        return this.f3435d.f3441h;
    }

    @Override // n.f
    public int e(Object obj) {
        return this.f3435d.indexOf(obj);
    }

    @Override // n.f
    public int f(Object obj) {
        return this.f3435d.indexOf(obj);
    }

    @Override // n.f
    public void g(Object obj, Object obj2) {
        this.f3435d.add(obj);
    }

    @Override // n.f
    public void h(int i3) {
        this.f3435d.e(i3);
    }

    @Override // n.f
    public Object i(int i3, Object obj) {
        throw new UnsupportedOperationException("not a map");
    }
}
