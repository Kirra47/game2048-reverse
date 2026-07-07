package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes.dex */
public class d extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f791f;
    public View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f792h;

    public View getContent() {
        return this.g;
    }

    public int getEmptyVisibility() {
        return this.f792h;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((rect.height() / 2.0f) + (iHeight / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i3) {
        View viewFindViewById;
        if (this.f791f == i3) {
            return;
        }
        View view = this.g;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.a) this.g.getLayoutParams()).f675a0 = false;
            this.g = null;
        }
        this.f791f = i3;
        if (i3 == -1 || (viewFindViewById = ((View) getParent()).findViewById(i3)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i3) {
        this.f792h = i3;
    }
}
