package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class p extends PopupWindow {
    public p(Context context, AttributeSet attributeSet, int i3, int i5) {
        int resourceId;
        super(context, attributeSet, i3, i5);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.f4110w, i3, i5);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            j0.e.a(this, typedArrayObtainStyledAttributes.getBoolean(2, false));
        }
        setBackgroundDrawable((!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes.getDrawable(0) : e.a.b(context, resourceId));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i3, int i5) {
        super.showAsDropDown(view, i3, i5);
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view, int i3, int i5, int i6) {
        super.showAsDropDown(view, i3, i5, i6);
    }

    @Override // android.widget.PopupWindow
    public void update(View view, int i3, int i5, int i6, int i7) {
        super.update(view, i3, i5, i6, i7);
    }
}
