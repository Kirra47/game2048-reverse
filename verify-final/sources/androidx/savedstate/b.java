package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import androidx.savedstate.a;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f1491b = new a();

    public b(c cVar) {
        this.f1490a = cVar;
    }

    public void a(Bundle bundle) {
        d dVarA = this.f1490a.a();
        if (((h) dVarA).f1156b != d.c.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        dVarA.a(new Recreator(this.f1490a));
        final a aVar = this.f1491b;
        if (aVar.c) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            aVar.f1487b = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        dVarA.a(new e() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // androidx.lifecycle.e
            public void b(g gVar, d.b bVar) {
                a aVar2;
                boolean z4;
                if (bVar == d.b.ON_START) {
                    aVar2 = aVar;
                    z4 = true;
                } else {
                    if (bVar != d.b.ON_STOP) {
                        return;
                    }
                    aVar2 = aVar;
                    z4 = false;
                }
                aVar2.f1489e = z4;
            }
        });
        aVar.c = true;
    }

    public void b(Bundle bundle) {
        a aVar = this.f1491b;
        Objects.requireNonNull(aVar);
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = aVar.f1487b;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        k.b<String, a.b>.d dVarB = aVar.f1486a.b();
        while (dVarB.hasNext()) {
            Map.Entry entry = (Map.Entry) dVarB.next();
            bundle2.putBundle((String) entry.getKey(), ((a.b) entry.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
