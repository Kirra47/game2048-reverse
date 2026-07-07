package q2;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public class a extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f3695d;

    public a(CheckableImageButton checkableImageButton) {
        this.f3695d = checkableImageButton;
    }

    @Override // g0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f2921a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f3695d.isChecked());
    }

    @Override // g0.a
    public void d(View view, h0.b bVar) {
        this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
        bVar.f3068a.setCheckable(this.f3695d.f2059i);
        bVar.f3068a.setChecked(this.f3695d.isChecked());
    }
}
