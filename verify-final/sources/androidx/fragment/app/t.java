package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.fragment.app.m;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class t {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f1084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f1085b;

        public a(Animator animator) {
            this.f1084a = null;
            this.f1085b = animator;
        }

        public a(Animation animation) {
            this.f1084a = animation;
            this.f1085b = null;
        }
    }

    public static class b extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ViewGroup f1086f;
        public final View g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f1087h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f1088i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f1089j;

        public b(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f1089j = true;
            this.f1086f = viewGroup;
            this.g = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j3, Transformation transformation) {
            this.f1089j = true;
            if (this.f1087h) {
                return !this.f1088i;
            }
            if (!super.getTransformation(j3, transformation)) {
                this.f1087h = true;
                g0.n.a(this.f1086f, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j3, Transformation transformation, float f5) {
            this.f1089j = true;
            if (this.f1087h) {
                return !this.f1088i;
            }
            if (!super.getTransformation(j3, transformation, f5)) {
                this.f1087h = true;
                g0.n.a(this.f1086f, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f1087h || !this.f1089j) {
                this.f1086f.endViewTransition(this.g);
                this.f1088i = true;
            } else {
                this.f1089j = false;
                this.f1086f.post(this);
            }
        }
    }

    public static a a(Context context, m mVar, boolean z4, boolean z5) {
        m.b bVar = mVar.M;
        boolean z6 = false;
        int i3 = bVar == null ? 0 : bVar.f1018h;
        int iU = z5 ? z4 ? mVar.u() : mVar.v() : z4 ? mVar.l() : mVar.o();
        mVar.Z(0, 0, 0, 0);
        ViewGroup viewGroup = mVar.I;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            mVar.I.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = mVar.I;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        if (iU == 0 && i3 != 0) {
            iU = i3 != 4097 ? i3 != 4099 ? i3 != 8194 ? -1 : z4 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z4 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z4 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
        }
        if (iU != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(iU));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iU);
                    if (animationLoadAnimation != null) {
                        return new a(animationLoadAnimation);
                    }
                    z6 = true;
                } catch (Resources.NotFoundException e5) {
                    throw e5;
                } catch (RuntimeException unused) {
                }
            }
            if (!z6) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, iU);
                    if (animatorLoadAnimator != null) {
                        return new a(animatorLoadAnimator);
                    }
                } catch (RuntimeException e6) {
                    if (zEquals) {
                        throw e6;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, iU);
                    if (animationLoadAnimation2 != null) {
                        return new a(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }
}
