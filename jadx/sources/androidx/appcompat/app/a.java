package androidx.appcompat.app;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class a implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AlertController f141f;
    public final /* synthetic */ AlertController.b g;

    public a(AlertController.b bVar, AlertController alertController) {
        this.g = bVar;
        this.f141f = alertController;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        this.g.o.onClick(this.f141f.f106b, i3);
        if (this.g.f138p) {
            return;
        }
        this.f141f.f106b.dismiss();
    }
}
