package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.savedstate.Recreator;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f1487b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Recreator.a f1488d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k.b<String, b> f1486a = new k.b<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1489e = true;

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public interface InterfaceC0011a {
        void a(c cVar);
    }

    public interface b {
        Bundle a();
    }

    public Bundle a(String str) {
        if (!this.c) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f1487b;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f1487b.remove(str);
        if (this.f1487b.isEmpty()) {
            this.f1487b = null;
        }
        return bundle2;
    }

    public void b(String str, b bVar) {
        if (this.f1486a.d(str, bVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void c(Class<? extends InterfaceC0011a> cls) {
        if (!this.f1489e) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.f1488d == null) {
            this.f1488d = new Recreator.a(this);
        }
        try {
            cls.getDeclaredConstructor(new Class[0]);
            Recreator.a aVar = this.f1488d;
            aVar.f1484a.add(cls.getName());
        } catch (NoSuchMethodException e5) {
            StringBuilder sbL = androidx.activity.result.a.l("Class");
            sbL.append(cls.getSimpleName());
            sbL.append(" must have default constructor in order to be automatically recreated");
            throw new IllegalArgumentException(sbL.toString(), e5);
        }
    }
}
