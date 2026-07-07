package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class a0 implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f413f;
    public final /* synthetic */ Typeface g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f414h;

    public a0(z zVar, TextView textView, Typeface typeface, int i3) {
        this.f413f = textView;
        this.g = typeface;
        this.f414h = i3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f413f.setTypeface(this.g, this.f414h);
    }
}
