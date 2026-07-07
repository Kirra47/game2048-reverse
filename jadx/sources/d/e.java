package d;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class e implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f2285f;
    public final /* synthetic */ View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AlertController f2286h;

    public e(AlertController alertController, View view, View view2) {
        this.f2286h = alertController;
        this.f2285f = view;
        this.g = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.f2286h.g, this.f2285f, this.g);
    }
}
