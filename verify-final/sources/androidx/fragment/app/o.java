package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class o implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f1038a;

    public o(p pVar) {
        this.f1038a = pVar;
    }

    @Override // a.b
    public void a(Context context) {
        x<?> xVar = this.f1038a.f1048m.f1096a;
        xVar.f1102i.b(xVar, xVar, null);
        Bundle bundleA = this.f1038a.f74i.f1491b.a("android:support:fragments");
        if (bundleA != null) {
            Parcelable parcelable = bundleA.getParcelable("android:support:fragments");
            x<?> xVar2 = this.f1038a.f1048m.f1096a;
            if (!(xVar2 instanceof androidx.lifecycle.t)) {
                throw new IllegalStateException("Your FragmentHostCallback must implement ViewModelStoreOwner to call restoreSaveState(). Call restoreAllState()  if you're still using retainNestedNonConfig().");
            }
            xVar2.f1102i.Z(parcelable);
        }
    }
}
