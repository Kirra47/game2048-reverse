package y2;

import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class i implements AutoCompleteTextView.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.textfield.b f4537a;

    public i(com.google.android.material.textfield.b bVar) {
        this.f4537a = bVar;
    }

    @Override // android.widget.AutoCompleteTextView.OnDismissListener
    public void onDismiss() {
        com.google.android.material.textfield.b bVar = this.f4537a;
        bVar.f2173i = true;
        bVar.f2175k = System.currentTimeMillis();
        com.google.android.material.textfield.b.f(this.f4537a, false);
    }
}
