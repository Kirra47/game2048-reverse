package e2;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import h0.d;

/* JADX INFO: loaded from: classes.dex */
public class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f2651b;

    public c(BottomSheetBehavior bottomSheetBehavior, int i3) {
        this.f2651b = bottomSheetBehavior;
        this.f2650a = i3;
    }

    @Override // h0.d
    public boolean a(View view, d.a aVar) {
        this.f2651b.A(this.f2650a);
        return true;
    }
}
