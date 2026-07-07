package d;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: d.a$a, reason: collision with other inner class name */
    public static class C0027a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2278a;

        public C0027a(int i3, int i5) {
            super(i3, i5);
            this.f2278a = 0;
            this.f2278a = 8388627;
        }

        public C0027a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f2278a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.g);
            this.f2278a = typedArrayObtainStyledAttributes.getInt(0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0027a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2278a = 0;
        }

        public C0027a(C0027a c0027a) {
            super((ViewGroup.MarginLayoutParams) c0027a);
            this.f2278a = 0;
            this.f2278a = c0027a.f2278a;
        }
    }

    public interface b {
        void a(boolean z4);
    }

    @Deprecated
    public static abstract class c {
        public abstract void a();
    }

    public abstract void a(boolean z4);

    public abstract Context b();

    public abstract void c(boolean z4);
}
