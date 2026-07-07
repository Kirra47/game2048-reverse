package t0;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public class x implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f3948a;

    public x(View view) {
        this.f3948a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof x) && ((x) obj).f3948a.equals(this.f3948a);
    }

    public int hashCode() {
        return this.f3948a.hashCode();
    }
}
