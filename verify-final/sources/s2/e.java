package s2;

import android.graphics.Typeface;
import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public class e extends androidx.activity.result.d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextPaint f3873f;
    public final /* synthetic */ androidx.activity.result.d g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f3874h;

    public e(d dVar, TextPaint textPaint, androidx.activity.result.d dVar2) {
        this.f3874h = dVar;
        this.f3873f = textPaint;
        this.g = dVar2;
    }

    @Override // androidx.activity.result.d
    public void o(int i3) {
        this.g.o(i3);
    }

    @Override // androidx.activity.result.d
    public void p(Typeface typeface, boolean z4) {
        this.f3874h.d(this.f3873f, typeface);
        this.g.p(typeface, z4);
    }
}
