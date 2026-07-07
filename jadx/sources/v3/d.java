package v3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Iterable<Object>, t3.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f4183f;

    public d(c cVar) {
        this.f4183f = cVar;
    }

    @Override // java.lang.Iterable
    public Iterator<Object> iterator() {
        return this.f4183f.iterator();
    }
}
