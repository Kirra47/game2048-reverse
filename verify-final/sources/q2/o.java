package q2;

import android.annotation.SuppressLint;
import android.widget.ImageButton;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class o extends ImageButton {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3755f;

    public final void b(int i3, boolean z4) {
        super.setVisibility(i3);
        if (z4) {
            this.f3755f = i3;
        }
    }

    public final int getUserSetVisibility() {
        return this.f3755f;
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        this.f3755f = i3;
    }
}
