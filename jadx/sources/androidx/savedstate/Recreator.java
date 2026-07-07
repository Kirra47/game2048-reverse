package androidx.savedstate;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.lifecycle.d;
import androidx.lifecycle.e;
import androidx.lifecycle.g;
import androidx.lifecycle.h;
import androidx.savedstate.a;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
final class Recreator implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1483a;

    public static final class a implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f1484a = new HashSet();

        public a(androidx.savedstate.a aVar) {
            aVar.b("androidx.savedstate.Restarter", this);
        }

        @Override // androidx.savedstate.a.b
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.f1484a));
            return bundle;
        }
    }

    public Recreator(c cVar) {
        this.f1483a = cVar;
    }

    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        if (bVar != d.b.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        h hVar = (h) gVar.a();
        hVar.c("removeObserver");
        hVar.f1155a.e(this);
        Bundle bundleA = this.f1483a.c().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        for (String str : stringArrayList) {
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(a.InterfaceC0011a.class);
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(new Class[0]);
                    declaredConstructor.setAccessible(true);
                    try {
                        ((a.InterfaceC0011a) declaredConstructor.newInstance(new Object[0])).a(this.f1483a);
                    } catch (Exception e5) {
                        throw new RuntimeException(androidx.activity.result.a.i("Failed to instantiate ", str), e5);
                    }
                } catch (NoSuchMethodException e6) {
                    StringBuilder sbL = androidx.activity.result.a.l("Class");
                    sbL.append(clsAsSubclass.getSimpleName());
                    sbL.append(" must have default constructor in order to be automatically recreated");
                    throw new IllegalStateException(sbL.toString(), e6);
                }
            } catch (ClassNotFoundException e7) {
                throw new RuntimeException(androidx.activity.result.a.j("Class ", str, " wasn't found"), e7);
            }
        }
    }
}
