package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.ImageButton;
import androidx.appcompat.widget.l;
import g0.o;

/* JADX INFO: loaded from: classes.dex */
public class CheckableImageButton extends l implements Checkable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f2057k = {R.attr.state_checked};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2060j;

    public static class a extends l0.a {
        public static final Parcelable.Creator<a> CREATOR = new C0019a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f2061h;

        /* JADX INFO: renamed from: com.google.android.material.internal.CheckableImageButton$a$a, reason: collision with other inner class name */
        public static class C0019a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new a[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2061h = parcel.readInt() == 1;
        }

        public a(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3373f, i3);
            parcel.writeInt(this.f2061h ? 1 : 0);
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.magicalstory.game2048.R.attr.imageButtonStyle);
        this.f2059i = true;
        this.f2060j = true;
        o.t(this, new q2.a(this));
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f2058h;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        if (!this.f2058h) {
            return super.onCreateDrawableState(i3);
        }
        int[] iArr = f2057k;
        return ImageButton.mergeDrawableStates(super.onCreateDrawableState(i3 + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        a aVar = (a) parcelable;
        super.onRestoreInstanceState(aVar.f3373f);
        setChecked(aVar.f2061h);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        a aVar = new a(super.onSaveInstanceState());
        aVar.f2061h = this.f2058h;
        return aVar;
    }

    public void setCheckable(boolean z4) {
        if (this.f2059i != z4) {
            this.f2059i = z4;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z4) {
        if (!this.f2059i || this.f2058h == z4) {
            return;
        }
        this.f2058h = z4;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z4) {
        this.f2060j = z4;
    }

    @Override // android.view.View
    public void setPressed(boolean z4) {
        if (this.f2060j) {
            super.setPressed(z4);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f2058h);
    }
}
