package d0;

import d0.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i implements f0.a<j.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f2423a;

    public i(String str) {
        this.f2423a = str;
    }

    @Override // f0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void a(j.a aVar) {
        synchronized (j.c) {
            n.g<String, ArrayList<f0.a<j.a>>> gVar = j.f2426d;
            ArrayList<f0.a<j.a>> arrayList = gVar.get(this.f2423a);
            if (arrayList == null) {
                return;
            }
            gVar.remove(this.f2423a);
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList.get(i3).a(aVar);
            }
        }
    }
}
