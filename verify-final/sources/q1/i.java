package q1;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class i extends Fragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q1.a f3677f;
    public final k g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set<i> f3678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public x0.i f3679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i f3680j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Fragment f3681k;

    public class a implements k {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + i.this + "}";
        }
    }

    public i() {
        q1.a aVar = new q1.a();
        this.g = new a();
        this.f3678h = new HashSet();
        this.f3677f = aVar;
    }

    public final void a(Activity activity) {
        b();
        i iVarC = x0.c.b(activity).f4245k.c(activity.getFragmentManager(), null);
        this.f3680j = iVarC;
        if (equals(iVarC)) {
            return;
        }
        this.f3680j.f3678h.add(this);
    }

    public final void b() {
        i iVar = this.f3680j;
        if (iVar != null) {
            iVar.f3678h.remove(this);
            this.f3680j = null;
        }
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e5) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e5);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f3677f.a();
        b();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        b();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f3677f.b();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f3677f.c();
    }

    @Override // android.app.Fragment
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f3681k;
        }
        sb.append(parentFragment);
        sb.append("}");
        return sb.toString();
    }
}
