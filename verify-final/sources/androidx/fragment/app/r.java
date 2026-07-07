package androidx.fragment.app;

import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.fragment.app.a0;
import androidx.fragment.app.p0;

/* JADX INFO: loaded from: classes.dex */
public class r implements Animation.AnimationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f1071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ m f1072b;
    public final /* synthetic */ p0.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0.a f1073d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.this.f1072b.i() != null) {
                r.this.f1072b.Y(null);
                r rVar = r.this;
                ((a0.d) rVar.c).a(rVar.f1072b, rVar.f1073d);
            }
        }
    }

    public r(ViewGroup viewGroup, m mVar, p0.a aVar, c0.a aVar2) {
        this.f1071a = viewGroup;
        this.f1072b = mVar;
        this.c = aVar;
        this.f1073d = aVar2;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.f1071a.post(new a());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
