package d2;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.StateSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.widget.FrameLayout;
import h.f;
import java.util.Objects;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f2566f;
    public MenuInflater g;

    /* JADX INFO: renamed from: d2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0030a {
    }

    public interface b {
    }

    public static class c extends l0.a {
        public static final Parcelable.Creator<c> CREATOR = new C0031a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Bundle f2567h;

        /* JADX INFO: renamed from: d2.a$c$a, reason: collision with other inner class name */
        public static class C0031a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new c[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2567h = parcel.readBundle(classLoader == null ? c.class.getClassLoader() : classLoader);
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            parcel.writeBundle(this.f2567h);
        }
    }

    private MenuInflater getMenuInflater() {
        if (this.g == null) {
            this.g = new f(getContext());
        }
        return this.g;
    }

    public Drawable getItemBackground() {
        throw null;
    }

    @Deprecated
    public int getItemBackgroundResource() {
        throw null;
    }

    public int getItemIconSize() {
        throw null;
    }

    public ColorStateList getItemIconTintList() {
        throw null;
    }

    public ColorStateList getItemRippleColor() {
        return this.f2566f;
    }

    public int getItemTextAppearanceActive() {
        throw null;
    }

    public int getItemTextAppearanceInactive() {
        throw null;
    }

    public ColorStateList getItemTextColor() {
        throw null;
    }

    public int getLabelVisibilityMode() {
        throw null;
    }

    public int getMaxItemCount() {
        return 5;
    }

    public Menu getMenu() {
        return null;
    }

    public int getSelectedItemId() {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable background = getBackground();
        if (background instanceof v2.f) {
            e.S(this, (v2.f) background);
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof c) {
            super.onRestoreInstanceState(((c) parcelable).f3359f);
            throw null;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        if (super.onSaveInstanceState() == null) {
            throw new IllegalArgumentException("superState must not be null");
        }
        new Bundle();
        throw null;
    }

    @Override // android.view.View
    public void setElevation(float f5) {
        super.setElevation(f5);
        e.P(this, f5);
    }

    public void setItemBackground(Drawable drawable) {
        throw null;
    }

    public void setItemBackgroundResource(int i3) {
        throw null;
    }

    public void setItemHorizontalTranslationEnabled(boolean z4) {
        throw null;
    }

    public void setItemIconSize(int i3) {
        throw null;
    }

    public void setItemIconSizeRes(int i3) {
        setItemIconSize(getResources().getDimensionPixelSize(i3));
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        throw null;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.f2566f == colorStateList) {
            Objects.requireNonNull(colorStateList);
            return;
        }
        this.f2566f = colorStateList;
        Objects.requireNonNull(colorStateList);
        new RippleDrawable(new ColorStateList(new int[][]{t2.a.c, StateSet.NOTHING}, new int[]{t2.a.a(colorStateList, t2.a.f3968b), t2.a.a(colorStateList, t2.a.f3967a)}), null, null);
        throw null;
    }

    public void setItemTextAppearanceActive(int i3) {
        throw null;
    }

    public void setItemTextAppearanceInactive(int i3) {
        throw null;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        throw null;
    }

    public void setLabelVisibilityMode(int i3) {
        throw null;
    }

    public void setOnNavigationItemReselectedListener(InterfaceC0030a interfaceC0030a) {
    }

    public void setOnNavigationItemSelectedListener(b bVar) {
    }

    public void setSelectedItemId(int i3) {
        throw null;
    }
}
