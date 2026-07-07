package t0;

import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v2.e f3919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Property<View, Float> f3920b;

    public static class a extends Property<View, Float> {
        public a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Float get(View view) {
            return Float.valueOf(p.a(view));
        }

        @Override // android.util.Property
        public void set(View view, Float f5) {
            float fFloatValue = f5.floatValue();
            p.f3919a.T(view, fFloatValue);
        }
    }

    public static class b extends Property<View, Rect> {
        public b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        public Rect get(View view) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            return view.getClipBounds();
        }

        @Override // android.util.Property
        public void set(View view, Rect rect) {
            WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
            view.setClipBounds(rect);
        }
    }

    static {
        int i3 = Build.VERSION.SDK_INT;
        f3919a = i3 >= 29 ? new u() : i3 >= 23 ? new t() : i3 >= 22 ? new s() : new r();
        f3920b = new a(Float.class, "translationAlpha");
        new b(Rect.class, "clipBounds");
    }

    public static float a(View view) {
        return f3919a.I(view);
    }

    public static void b(View view, int i3, int i5, int i6, int i7) {
        f3919a.Q(view, i3, i5, i6, i7);
    }
}
