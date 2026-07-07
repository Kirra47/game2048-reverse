package androidx.lifecycle;

import androidx.lifecycle.d;
import androidx.savedstate.a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class SavedStateHandleController implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1138a;

    /* JADX INFO: renamed from: androidx.lifecycle.SavedStateHandleController$1, reason: invalid class name */
    class AnonymousClass1 implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f1139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.savedstate.a f1140b;

        @Override // androidx.lifecycle.e
        public void b(g gVar, d.b bVar) {
            if (bVar == d.b.ON_START) {
                h hVar = (h) this.f1139a;
                hVar.c("removeObserver");
                hVar.f1155a.e(this);
                this.f1140b.c(a.class);
            }
        }
    }

    public static final class a implements a.InterfaceC0011a {
        @Override // androidx.savedstate.a.InterfaceC0011a
        public void a(androidx.savedstate.c cVar) {
            Object obj;
            boolean z4;
            if (!(cVar instanceof t)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            s sVarH = ((t) cVar).h();
            androidx.savedstate.a aVarC = cVar.c();
            Objects.requireNonNull(sVarH);
            Iterator it = new HashSet(sVarH.f1166a.keySet()).iterator();
            while (it.hasNext()) {
                o oVar = sVarH.f1166a.get((String) it.next());
                d dVarA = cVar.a();
                Map<String, Object> map = oVar.f1165a;
                if (map == null) {
                    obj = null;
                } else {
                    synchronized (map) {
                        obj = oVar.f1165a.get("androidx.lifecycle.savedstate.vm.tag");
                    }
                }
                SavedStateHandleController savedStateHandleController = (SavedStateHandleController) obj;
                if (savedStateHandleController != null && !(z4 = savedStateHandleController.f1138a)) {
                    if (z4) {
                        throw new IllegalStateException("Already attached to lifecycleOwner");
                    }
                    savedStateHandleController.f1138a = true;
                    dVarA.a(savedStateHandleController);
                    throw null;
                }
            }
            if (new HashSet(sVarH.f1166a.keySet()).isEmpty()) {
                return;
            }
            aVarC.c(a.class);
        }
    }

    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        if (bVar == d.b.ON_DESTROY) {
            this.f1138a = false;
            h hVar = (h) gVar.a();
            hVar.c("removeObserver");
            hVar.f1155a.e(this);
        }
    }
}
