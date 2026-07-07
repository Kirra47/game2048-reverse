package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f401f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<View> f402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutInflater f403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f404j;

    public interface a {
        void a(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f401f = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.E, 0, 0);
        this.g = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        this.f401f = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(0, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    public View a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f401f == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f403i;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f401f, viewGroup, false);
        int i3 = this.g;
        if (i3 != -1) {
            viewInflate.setId(i3);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f402h = new WeakReference<>(viewInflate);
        a aVar = this.f404j;
        if (aVar != null) {
            aVar.a(this, viewInflate);
        }
        return viewInflate;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public int getInflatedId() {
        return this.g;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f403i;
    }

    public int getLayoutResource() {
        return this.f401f;
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i5) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i3) {
        this.g = i3;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f403i = layoutInflater;
    }

    public void setLayoutResource(int i3) {
        this.f401f = i3;
    }

    public void setOnInflateListener(a aVar) {
        this.f404j = aVar;
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        WeakReference<View> weakReference = this.f402h;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i3);
            return;
        }
        super.setVisibility(i3);
        if (i3 == 0 || i3 == 4) {
            a();
        }
    }
}
