package b3;

import android.widget.ProgressBar;
import androidx.viewpager.widget.ViewPager;
import com.magicalstory.game2048.MainActivity;
import com.magicalstory.game2048.ourAppsActivity;
import com.magicalstory.game2048.ourAppsActivity.c;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1592f;
    public final /* synthetic */ Object g;

    public /* synthetic */ j(Object obj, int i3) {
        this.f1592f = i3;
        this.g = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1592f) {
            case 0:
                ((MainActivity) this.g).t = false;
                break;
            default:
                ourAppsActivity.b.a aVar = (ourAppsActivity.b.a) this.g;
                ((ProgressBar) ourAppsActivity.this.f2257s.g).setVisibility(4);
                ((ViewPager) ourAppsActivity.this.f2257s.f1734h).setAdapter(ourAppsActivity.this.new c());
                break;
        }
    }
}
