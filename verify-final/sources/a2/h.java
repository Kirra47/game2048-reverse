package a2;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f50a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f51b;
    public TimeInterpolator c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f53e;

    public h(long j3, long j5) {
        this.f50a = 0L;
        this.f51b = 300L;
        this.c = null;
        this.f52d = 0;
        this.f53e = 1;
        this.f50a = j3;
        this.f51b = j5;
    }

    public h(long j3, long j5, TimeInterpolator timeInterpolator) {
        this.f50a = 0L;
        this.f51b = 300L;
        this.c = null;
        this.f52d = 0;
        this.f53e = 1;
        this.f50a = j3;
        this.f51b = j5;
        this.c = timeInterpolator;
    }

    public void a(Animator animator) {
        animator.setStartDelay(this.f50a);
        animator.setDuration(this.f51b);
        animator.setInterpolator(b());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(this.f52d);
            valueAnimator.setRepeatMode(this.f53e);
        }
    }

    public TimeInterpolator b() {
        TimeInterpolator timeInterpolator = this.c;
        return timeInterpolator != null ? timeInterpolator : a.f39b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f50a == hVar.f50a && this.f51b == hVar.f51b && this.f52d == hVar.f52d && this.f53e == hVar.f53e) {
            return b().getClass().equals(hVar.b().getClass());
        }
        return false;
    }

    public int hashCode() {
        long j3 = this.f50a;
        long j5 = this.f51b;
        return ((((b().getClass().hashCode() + (((((int) (j3 ^ (j3 >>> 32))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31)) * 31) + this.f52d) * 31) + this.f53e;
    }

    public String toString() {
        return '\n' + h.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + this.f50a + " duration: " + this.f51b + " interpolator: " + b().getClass() + " repeatCount: " + this.f52d + " repeatMode: " + this.f53e + "}\n";
    }
}
