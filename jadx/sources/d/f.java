package d;

import android.os.Bundle;
import androidx.savedstate.a;

/* JADX INFO: loaded from: classes.dex */
public class f implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f2287a;

    public f(h hVar) {
        this.f2287a = hVar;
    }

    @Override // androidx.savedstate.a.b
    public Bundle a() {
        Bundle bundle = new Bundle();
        this.f2287a.p().p(bundle);
        return bundle;
    }
}
