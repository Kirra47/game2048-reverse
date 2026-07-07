package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.d;
import androidx.savedstate.a;

/* JADX INFO: loaded from: classes.dex */
public class n implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1032a;

    public n(p pVar) {
        this.f1032a = pVar;
    }

    @Override // androidx.savedstate.a.b
    public Bundle a() {
        Bundle bundle = new Bundle();
        while (p.n(this.f1032a.m(), d.c.CREATED)) {
        }
        this.f1032a.f1049n.d(d.b.ON_STOP);
        Parcelable parcelableA0 = this.f1032a.f1048m.f1096a.f1102i.a0();
        if (parcelableA0 != null) {
            bundle.putParcelable("android:support:fragments", parcelableA0);
        }
        return bundle;
    }
}
