package d;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f2299f;
    public final /* synthetic */ View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AlertController f2300h;

    public e(AlertController alertController, View view, View view2) {
        this.f2300h = alertController;
        this.f2299f = view;
        this.g = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.f2300h.g, this.f2299f, this.g);
    }
}
