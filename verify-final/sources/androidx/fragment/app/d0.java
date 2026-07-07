package androidx.fragment.app;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends androidx.lifecycle.o {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.lifecycle.p f922h = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f925e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, m> f923b = new HashMap<>();
    public final HashMap<String, d0> c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap<String, androidx.lifecycle.s> f924d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f926f = false;
    public boolean g = false;

    public class a implements androidx.lifecycle.p {
        public <T extends androidx.lifecycle.o> T a(Class<T> cls) {
            return new d0(true);
        }
    }

    public d0(boolean z4) {
        this.f925e = z4;
    }

    @Override // androidx.lifecycle.o
    public void a() {
        if (a0.N(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f926f = true;
    }

    public void b(m mVar) {
        if (this.g) {
            if (a0.N(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f923b.remove(mVar.f999j) != null) && a0.N(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + mVar);
        }
    }

    public boolean c(m mVar) {
        if (this.f923b.containsKey(mVar.f999j) && this.f925e) {
            return this.f926f;
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f923b.equals(d0Var.f923b) && this.c.equals(d0Var.c) && this.f924d.equals(d0Var.f924d);
    }

    public int hashCode() {
        return this.f924d.hashCode() + ((this.c.hashCode() + (this.f923b.hashCode() * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<m> it = this.f923b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f924d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
