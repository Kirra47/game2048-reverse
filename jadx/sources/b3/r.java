package b3;

import android.widget.ProgressBar;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.snackbar.Snackbar;
import com.magicalstory.game2048.ourAppsActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1625f;
    public final /* synthetic */ ourAppsActivity.b g;

    public /* synthetic */ r(ourAppsActivity.b bVar, int i3) {
        this.f1625f = i3;
        this.g = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1625f) {
            case 0:
                ourAppsActivity.b bVar = this.g;
                Snackbar.j((ViewPager) ourAppsActivity.this.f2257s.f1734h, "获取作品集失败", -1).k();
                ((ProgressBar) ourAppsActivity.this.f2257s.g).setVisibility(4);
                break;
            default:
                ourAppsActivity.b bVar2 = this.g;
                Snackbar.j((ViewPager) ourAppsActivity.this.f2257s.f1734h, "获取作品集失败", -1).k();
                ((ProgressBar) ourAppsActivity.this.f2257s.g).setVisibility(4);
                break;
        }
    }
}
