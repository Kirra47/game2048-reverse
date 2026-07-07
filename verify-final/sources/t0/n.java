package t0;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f3931b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, Object> f3930a = new HashMap();
    public final ArrayList<g> c = new ArrayList<>();

    @Deprecated
    public n() {
    }

    public n(View view) {
        this.f3931b = view;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f3931b == nVar.f3931b && this.f3930a.equals(nVar.f3930a);
    }

    public int hashCode() {
        return this.f3930a.hashCode() + (this.f3931b.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("TransitionValues@");
        sbL.append(Integer.toHexString(hashCode()));
        sbL.append(":\n");
        StringBuilder sbA = p.g.a(sbL.toString(), "    view = ");
        sbA.append(this.f3931b);
        sbA.append("\n");
        String strI = androidx.activity.result.a.i(sbA.toString(), "    values:");
        for (String str : this.f3930a.keySet()) {
            strI = strI + "    " + str + ": " + this.f3930a.get(str) + "\n";
        }
        return strI;
    }
}
