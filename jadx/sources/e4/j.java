package e4;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a4.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f2731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f2732f;
    public final /* synthetic */ List g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, boolean z4, String str2, boolean z5, f fVar, int i3, List list) {
        super(str2, z5);
        this.f2731e = fVar;
        this.f2732f = i3;
        this.g = list;
    }

    @Override // a4.a
    public long a() {
        if (!this.f2731e.f2693q.b(this.f2732f, this.g)) {
            return -1L;
        }
        try {
            this.f2731e.E.E(this.f2732f, b.CANCEL);
            synchronized (this.f2731e) {
                this.f2731e.G.remove(Integer.valueOf(this.f2732f));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
