package y2;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.m0;

/* JADX INFO: loaded from: classes.dex */
public class m implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n f4547f;

    public m(n nVar) {
        this.f4547f = nVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        Object item;
        n nVar = this.f4547f;
        if (i3 < 0) {
            m0 m0Var = nVar.f4548i;
            item = !m0Var.c() ? null : m0Var.f544h.getSelectedItem();
        } else {
            item = nVar.getAdapter().getItem(i3);
        }
        n.a(this.f4547f, item);
        AdapterView.OnItemClickListener onItemClickListener = this.f4547f.getOnItemClickListener();
        if (onItemClickListener != null) {
            if (view == null || i3 < 0) {
                m0 m0Var2 = this.f4547f.f4548i;
                view = !m0Var2.c() ? null : m0Var2.f544h.getSelectedView();
                m0 m0Var3 = this.f4547f.f4548i;
                i3 = !m0Var3.c() ? -1 : m0Var3.f544h.getSelectedItemPosition();
                m0 m0Var4 = this.f4547f.f4548i;
                j3 = !m0Var4.c() ? Long.MIN_VALUE : m0Var4.f544h.getSelectedItemId();
            }
            onItemClickListener.onItemClick(this.f4547f.f4548i.f544h, view, i3, j3);
        }
        this.f4547f.f4548i.dismiss();
    }
}
