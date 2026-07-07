package u1;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class g<T extends View, Z> extends u1.a<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f4063b;
    public final a c;

    public static final class a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static Integer f4064d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f4065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<e> f4066b = new ArrayList();
        public ViewTreeObserverOnPreDrawListenerC0086a c;

        /* JADX INFO: renamed from: u1.g$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0086a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final WeakReference<a> f4067f;

            public ViewTreeObserverOnPreDrawListenerC0086a(a aVar) {
                this.f4067f = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f4067f.get();
                if (aVar == null || aVar.f4066b.isEmpty()) {
                    return true;
                }
                int iD = aVar.d();
                int iC = aVar.c();
                if (!aVar.e(iD, iC)) {
                    return true;
                }
                Iterator it = new ArrayList(aVar.f4066b).iterator();
                while (it.hasNext()) {
                    ((e) it.next()).h(iD, iC);
                }
                aVar.a();
                return true;
            }
        }

        public a(View view) {
            this.f4065a = view;
        }

        public void a() {
            ViewTreeObserver viewTreeObserver = this.f4065a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.c);
            }
            this.c = null;
            this.f4066b.clear();
        }

        public final int b(int i3, int i5, int i6) {
            int i7 = i5 - i6;
            if (i7 > 0) {
                return i7;
            }
            int i8 = i3 - i6;
            if (i8 > 0) {
                return i8;
            }
            if (this.f4065a.isLayoutRequested() || i5 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            Context context = this.f4065a.getContext();
            if (f4064d == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                Objects.requireNonNull(windowManager, "Argument must not be null");
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f4064d = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f4064d.intValue();
        }

        public final int c() {
            int paddingBottom = this.f4065a.getPaddingBottom() + this.f4065a.getPaddingTop();
            ViewGroup.LayoutParams layoutParams = this.f4065a.getLayoutParams();
            return b(this.f4065a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingBottom);
        }

        public final int d() {
            int paddingRight = this.f4065a.getPaddingRight() + this.f4065a.getPaddingLeft();
            ViewGroup.LayoutParams layoutParams = this.f4065a.getLayoutParams();
            return b(this.f4065a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        }

        public final boolean e(int i3, int i5) {
            if (i3 > 0 || i3 == Integer.MIN_VALUE) {
                if (i5 > 0 || i5 == Integer.MIN_VALUE) {
                    return true;
                }
            }
            return false;
        }
    }

    public g(T t) {
        Objects.requireNonNull(t, "Argument must not be null");
        this.f4063b = t;
        this.c = new a(t);
    }

    @Override // u1.f
    public void b(e eVar) {
        this.c.f4066b.remove(eVar);
    }

    @Override // u1.a, u1.f
    public void c(t1.a aVar) {
        this.f4063b.setTag(aVar);
    }

    @Override // u1.a, u1.f
    public t1.a g() {
        Object tag = this.f4063b.getTag();
        if (tag == null) {
            return null;
        }
        if (tag instanceof t1.a) {
            return (t1.a) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // u1.f
    public void h(e eVar) {
        a aVar = this.c;
        int iD = aVar.d();
        int iC = aVar.c();
        if (aVar.e(iD, iC)) {
            ((t1.f) eVar).h(iD, iC);
            return;
        }
        if (!aVar.f4066b.contains(eVar)) {
            aVar.f4066b.add(eVar);
        }
        if (aVar.c == null) {
            ViewTreeObserver viewTreeObserver = aVar.f4065a.getViewTreeObserver();
            a.ViewTreeObserverOnPreDrawListenerC0086a viewTreeObserverOnPreDrawListenerC0086a = new a.ViewTreeObserverOnPreDrawListenerC0086a(aVar);
            aVar.c = viewTreeObserverOnPreDrawListenerC0086a;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0086a);
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("Target for: ");
        sbL.append(this.f4063b);
        return sbL.toString();
    }
}
