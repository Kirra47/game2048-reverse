package n3;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class g implements v3.c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable f3481a;

    public g(Iterable iterable) {
        this.f3481a = iterable;
    }

    @Override // v3.c
    public Iterator<Object> iterator() {
        return this.f3481a.iterator();
    }
}
