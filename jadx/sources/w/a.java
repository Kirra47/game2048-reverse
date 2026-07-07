package w;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class a implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f4184f;

    public a(Activity activity) {
        this.f4184f = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f4184f.isFinishing() || c.b(this.f4184f)) {
            return;
        }
        this.f4184f.recreate();
    }
}
