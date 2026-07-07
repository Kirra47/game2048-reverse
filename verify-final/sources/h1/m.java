package h1;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public interface m<Model, Data> {

    public static class a<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a1.h f3116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<a1.h> f3117b;
        public final b1.c<Data> c;

        public a(a1.h hVar, b1.c<Data> cVar) {
            List<a1.h> listEmptyList = Collections.emptyList();
            Objects.requireNonNull(hVar, "Argument must not be null");
            this.f3116a = hVar;
            Objects.requireNonNull(listEmptyList, "Argument must not be null");
            this.f3117b = listEmptyList;
            Objects.requireNonNull(cVar, "Argument must not be null");
            this.c = cVar;
        }
    }

    a<Data> a(Model model, int i3, int i5, a1.j jVar);

    boolean b(Model model);
}
