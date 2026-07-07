package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public class l0 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f540f;

    public l0(m0 m0Var) {
        this.f540f = m0Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long j3) {
        h0 h0Var;
        if (i3 == -1 || (h0Var = this.f540f.f544h) == null) {
            return;
        }
        h0Var.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView<?> adapterView) {
    }
}
