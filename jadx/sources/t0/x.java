package t0;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public class x implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f3934a;

    public x(View view) {
        this.f3934a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof x) && ((x) obj).f3934a.equals(this.f3934a);
    }

    public int hashCode() {
        return this.f3934a.hashCode();
    }
}
