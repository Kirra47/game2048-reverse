package androidx.appcompat.widget;

import android.R;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class a1 implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i.a f415f;
    public final /* synthetic */ b1 g;

    public a1(b1 b1Var) {
        this.g = b1Var;
        this.f415f = new i.a(b1Var.f421a.getContext(), 0, R.id.home, 0, b1Var.f427i);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b1 b1Var = this.g;
        Window.Callback callback = b1Var.l;
        if (callback == null || !b1Var.f430m) {
            return;
        }
        callback.onMenuItemSelected(0, this.f415f);
    }
}
