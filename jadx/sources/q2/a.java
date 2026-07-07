package q2;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public class a extends g0.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckableImageButton f3681d;

    public a(CheckableImageButton checkableImageButton) {
        this.f3681d = checkableImageButton;
    }

    @Override // g0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f2907a.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setChecked(this.f3681d.isChecked());
    }

    @Override // g0.a
    public void d(View view, h0.b bVar) {
        this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
        bVar.f3054a.setCheckable(this.f3681d.f2045i);
        bVar.f3054a.setChecked(this.f3681d.isChecked());
    }
}
