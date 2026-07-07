package androidx.activity;

import android.annotation.SuppressLint;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f86a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<b> f87b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements e, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f88a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f89b;
        public androidx.activity.a c;

        public LifecycleOnBackPressedCancellable(d dVar, b bVar) {
            this.f88a = dVar;
            this.f89b = bVar;
            dVar.a(this);
        }

        @Override // androidx.lifecycle.e
        public void b(g gVar, d.b bVar) {
            if (bVar == d.b.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                b bVar2 = this.f89b;
                onBackPressedDispatcher.f87b.add(bVar2);
                a aVar = onBackPressedDispatcher.new a(bVar2);
                bVar2.f94b.add(aVar);
                this.c = aVar;
                return;
            }
            if (bVar != d.b.ON_STOP) {
                if (bVar == d.b.ON_DESTROY) {
                    cancel();
                }
            } else {
                androidx.activity.a aVar2 = this.c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public void cancel() {
            h hVar = (h) this.f88a;
            hVar.c("removeObserver");
            hVar.f1155a.e(this);
            this.f89b.f94b.remove(this);
            androidx.activity.a aVar = this.c;
            if (aVar != null) {
                aVar.cancel();
                this.c = null;
            }
        }
    }

    public class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f91a;

        public a(b bVar) {
            this.f91a = bVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f87b.remove(this.f91a);
            this.f91a.f94b.remove(this);
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f86a = runnable;
    }

    @SuppressLint({"LambdaLast"})
    public void a(g gVar, b bVar) {
        d dVarA = gVar.a();
        if (((h) dVarA).f1156b == d.c.DESTROYED) {
            return;
        }
        bVar.f94b.add(new LifecycleOnBackPressedCancellable(dVarA, bVar));
    }

    public void b() {
        Iterator<b> itDescendingIterator = this.f87b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.f93a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f86a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
