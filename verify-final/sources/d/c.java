package d;

import android.view.View;
import androidx.appcompat.app.AlertController;

/* JADX INFO: loaded from: classes.dex */
public class c implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f2295f;
    public final /* synthetic */ View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ AlertController f2296h;

    public c(AlertController alertController, View view, View view2) {
        this.f2296h = alertController;
        this.f2295f = view;
        this.g = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        AlertController.c(this.f2296h.A, this.f2295f, this.g);
    }
}
