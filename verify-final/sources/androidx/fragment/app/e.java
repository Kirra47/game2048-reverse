package androidx.fragment.app;

import android.animation.Animator;
import c0.a;

/* JADX INFO: loaded from: classes.dex */
public class e implements a.InterfaceC0012a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animator f927a;

    public e(c cVar, Animator animator) {
        this.f927a = animator;
    }

    @Override // c0.a.InterfaceC0012a
    public void a() {
        this.f927a.end();
    }
}
