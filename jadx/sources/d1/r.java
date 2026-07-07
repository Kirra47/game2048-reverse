package d1;

import d1.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class r<Data, ResourceType, Transcode> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0.c<List<Throwable>> f2539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<? extends i<Data, ResourceType, Transcode>> f2540b;
    public final String c;

    public r(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<i<Data, ResourceType, Transcode>> list, f0.c<List<Throwable>> cVar) {
        this.f2539a = cVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f2540b = list;
        StringBuilder sbL = androidx.activity.result.a.l("Failed LoadPath{");
        sbL.append(cls.getSimpleName());
        sbL.append("->");
        sbL.append(cls2.getSimpleName());
        sbL.append("->");
        sbL.append(cls3.getSimpleName());
        sbL.append("}");
        this.c = sbL.toString();
    }

    public t<Transcode> a(b1.d<Data> dVar, a1.j jVar, int i3, int i5, i.a<ResourceType> aVar) {
        List<Throwable> listB = this.f2539a.b();
        Objects.requireNonNull(listB, "Argument must not be null");
        List<Throwable> list = listB;
        try {
            int size = this.f2540b.size();
            t<Transcode> tVarA = null;
            for (int i6 = 0; i6 < size; i6++) {
                try {
                    tVarA = this.f2540b.get(i6).a(dVar, i3, i5, jVar, aVar);
                } catch (p e5) {
                    list.add(e5);
                }
                if (tVarA != null) {
                    break;
                }
            }
            if (tVarA != null) {
                return tVarA;
            }
            throw new p(this.c, new ArrayList(list));
        } finally {
            this.f2539a.a(list);
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("LoadPath{decodePaths=");
        sbL.append(Arrays.toString(this.f2540b.toArray()));
        sbL.append('}');
        return sbL.toString();
    }
}
