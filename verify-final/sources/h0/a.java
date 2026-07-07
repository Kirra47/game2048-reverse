package h0;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ClickableSpan {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3065f;
    public final b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3066h;

    public a(int i3, b bVar, int i5) {
        this.f3065f = i3;
        this.g = bVar;
        this.f3066h = i5;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f3065f);
        b bVar = this.g;
        bVar.f3068a.performAction(this.f3066h, bundle);
    }
}
