package v2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;
import v2.l;

/* JADX INFO: loaded from: classes.dex */
public class k extends l.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f4176b;
    public final /* synthetic */ Matrix c;

    public k(l lVar, List list, Matrix matrix) {
        this.f4176b = list;
        this.c = matrix;
    }

    @Override // v2.l.f
    public void a(Matrix matrix, u2.a aVar, int i3, Canvas canvas) {
        Iterator it = this.f4176b.iterator();
        while (it.hasNext()) {
            ((l.f) it.next()).a(this.c, aVar, i3, canvas);
        }
    }
}
