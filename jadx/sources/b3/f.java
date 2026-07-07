package b3;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.magicalstory.game2048.HealthSignInStarAnimView;
import com.magicalstory.game2048.ourAppsActivity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1577b;

    public /* synthetic */ f(Object obj, int i3) {
        this.f1576a = i3;
        this.f1577b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f1576a) {
            case 0:
                View view = (View) this.f1577b;
                int i3 = HealthSignInStarAnimView.f2232q;
                PointF pointF = (PointF) valueAnimator.getAnimatedValue();
                view.setX(pointF.x);
                view.setY(pointF.y);
                break;
            default:
                ourAppsActivity.a aVar = (ourAppsActivity.a) this.f1577b;
                ((ConstraintLayout) ourAppsActivity.this.f2257s.f1731d).setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                p.a(ourAppsActivity.this, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
