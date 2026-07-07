package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class u extends SeekBar {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final v f603f;

    public u(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.seekBarStyle);
        u0.a(this, getContext());
        v vVar = new v(this);
        this.f603f = vVar;
        vVar.a(attributeSet, R.attr.seekBarStyle);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        v vVar = this.f603f;
        Drawable drawable = vVar.f610e;
        if (drawable != null && drawable.isStateful() && drawable.setState(vVar.f609d.getDrawableState())) {
            vVar.f609d.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f603f.f610e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f603f.d(canvas);
    }
}
