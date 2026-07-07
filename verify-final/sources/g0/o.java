package g0;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.magicalstory.game2048.R;
import g0.a;
import g0.t;
import h0.b;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap<View, q> f2945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f2946b;
    public static boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ThreadLocal<Rect> f2947d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f2948e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f2949f;

    public class a implements m {
        @Override // g0.m
        public g0.c a(g0.c cVar) {
            return cVar;
        }
    }

    public static class b {

        public class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public t f2950a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ View f2951b;
            public final /* synthetic */ k c;

            public a(View view, k kVar) {
                this.f2951b = view;
                this.c = kVar;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                t tVarJ = t.j(windowInsets, view);
                int i3 = Build.VERSION.SDK_INT;
                if (i3 < 30) {
                    b.a(windowInsets, this.f2951b);
                    if (tVarJ.equals(this.f2950a)) {
                        return this.c.a(view, tVarJ).h();
                    }
                }
                this.f2950a = tVarJ;
                t tVarA = this.c.a(view, tVarJ);
                if (i3 >= 30) {
                    return tVarA.h();
                }
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                view.requestApplyInsets();
                return tVarA.h();
            }
        }

        public static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        public static t b(View view, t tVar, Rect rect) {
            WindowInsets windowInsetsH = tVar.h();
            if (windowInsetsH != null) {
                return t.j(view.computeSystemWindowInsets(windowInsetsH, rect), view);
            }
            rect.setEmpty();
            return tVar;
        }

        public static t c(View view) {
            if (!t.a.f2964d || !view.isAttachedToWindow()) {
                return null;
            }
            try {
                Object obj = t.a.f2962a.get(view.getRootView());
                if (obj == null) {
                    return null;
                }
                Rect rect = (Rect) t.a.f2963b.get(obj);
                Rect rect2 = (Rect) t.a.c.get(obj);
                if (rect == null || rect2 == null) {
                    return null;
                }
                int i3 = Build.VERSION.SDK_INT;
                t.e dVar = i3 >= 30 ? new t.d() : i3 >= 29 ? new t.c() : new t.b();
                dVar.c(z.b.a(rect.left, rect.top, rect.right, rect.bottom));
                dVar.d(z.b.a(rect2.left, rect2.top, rect2.right, rect2.bottom));
                t tVarB = dVar.b();
                tVarB.f2961a.m(tVarB);
                tVarB.f2961a.d(view.getRootView());
                return tVarB;
            } catch (IllegalAccessException e5) {
                StringBuilder sbL = androidx.activity.result.a.l("Failed to get insets from AttachInfo. ");
                sbL.append(e5.getMessage());
                Log.w("WindowInsetsCompat", sbL.toString(), e5);
                return null;
            }
        }

        public static void d(View view, k kVar) {
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(R.id.tag_on_apply_window_listener, kVar);
            }
            if (kVar == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, kVar));
            }
        }
    }

    public static class c {
        public static t a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            t tVarJ = t.j(rootWindowInsets, null);
            tVarJ.f2961a.m(tVarJ);
            tVarJ.f2961a.d(view.getRootView());
            return tVarJ;
        }
    }

    public static class d {
        public static void a(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i5) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i3, i5);
        }
    }

    public interface e {
        boolean a(View view, KeyEvent keyEvent);
    }

    public static class f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ArrayList<WeakReference<View>> f2952d = new ArrayList<>();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakHashMap<View, Boolean> f2953a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public SparseArray<WeakReference<View>> f2954b = null;
        public WeakReference<KeyEvent> c = null;

        public final View a(View view, KeyEvent keyEvent) {
            WeakHashMap<View, Boolean> weakHashMap = this.f2953a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View viewA = a(viewGroup.getChildAt(childCount), keyEvent);
                        if (viewA != null) {
                            return viewA;
                        }
                    }
                }
                if (b(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        public final boolean b(View view, KeyEvent keyEvent) {
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList == null) {
                return false;
            }
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (((e) arrayList.get(size)).a(view, keyEvent)) {
                    return true;
                }
            }
            return false;
        }
    }

    static {
        new AtomicInteger(1);
        f2945a = null;
        c = false;
        f2948e = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f2949f = new a();
        new WeakHashMap();
    }

    public static void a(View view, b.a aVar) {
        g0.a aVarG = g(view);
        if (aVarG == null) {
            aVarG = new g0.a();
        }
        t(view, aVarG);
        q(aVar.a(), view);
        j(view).add(aVar);
        l(view, 0);
    }

    public static q b(View view) {
        if (f2945a == null) {
            f2945a = new WeakHashMap<>();
        }
        q qVar = f2945a.get(view);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(view);
        f2945a.put(view, qVar2);
        return qVar2;
    }

    public static void c(View view, int i3) {
        view.offsetLeftAndRight(i3);
        if (view.getVisibility() == 0) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
            Object parent = view.getParent();
            if (parent instanceof View) {
                u((View) parent);
            }
        }
    }

    public static void d(View view, int i3) {
        view.offsetTopAndBottom(i3);
        if (view.getVisibility() == 0) {
            float translationY = view.getTranslationY();
            view.setTranslationY(1.0f + translationY);
            view.setTranslationY(translationY);
            Object parent = view.getParent();
            if (parent instanceof View) {
                u((View) parent);
            }
        }
    }

    public static t e(View view, t tVar) {
        WindowInsets windowInsetsH = tVar.h();
        if (windowInsetsH != null) {
            WindowInsets windowInsetsDispatchApplyWindowInsets = view.dispatchApplyWindowInsets(windowInsetsH);
            if (!windowInsetsDispatchApplyWindowInsets.equals(windowInsetsH)) {
                return t.j(windowInsetsDispatchApplyWindowInsets, view);
            }
        }
        return tVar;
    }

    public static boolean f(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList<WeakReference<View>> arrayList = f.f2952d;
        f fVar = (f) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (fVar == null) {
            fVar = new f();
            view.setTag(R.id.tag_unhandled_key_event_manager, fVar);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap<View, Boolean> weakHashMap = fVar.f2953a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList<WeakReference<View>> arrayList2 = f.f2952d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    if (fVar.f2953a == null) {
                        fVar.f2953a = new WeakHashMap<>();
                    }
                    int size = arrayList2.size();
                    while (true) {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        ArrayList<WeakReference<View>> arrayList3 = f.f2952d;
                        View view2 = arrayList3.get(size).get();
                        if (view2 == null) {
                            arrayList3.remove(size);
                        } else {
                            fVar.f2953a.put(view2, Boolean.TRUE);
                            for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                fVar.f2953a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                }
            }
        }
        View viewA = fVar.a(view, keyEvent);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (fVar.f2954b == null) {
                    fVar.f2954b = new SparseArray<>();
                }
                fVar.f2954b.put(keyCode, new WeakReference<>(viewA));
            }
        }
        return viewA != null;
    }

    public static g0.a g(View view) {
        View.AccessibilityDelegate accessibilityDelegateH = h(view);
        if (accessibilityDelegateH == null) {
            return null;
        }
        return accessibilityDelegateH instanceof a.C0043a ? ((a.C0043a) accessibilityDelegateH).f2923a : new g0.a(accessibilityDelegateH);
    }

    public static View.AccessibilityDelegate h(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return view.getAccessibilityDelegate();
        }
        if (c) {
            return null;
        }
        if (f2946b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f2946b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                c = true;
                return null;
            }
        }
        Object obj = f2946b.get(view);
        if (obj instanceof View.AccessibilityDelegate) {
            return (View.AccessibilityDelegate) obj;
        }
        return null;
    }

    public static CharSequence i(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = view.getAccessibilityPaneTitle();
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static List<b.a> j(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static Rect k() {
        if (f2947d == null) {
            f2947d = new ThreadLocal<>();
        }
        Rect rect = f2947d.get();
        if (rect == null) {
            rect = new Rect();
            f2947d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void l(View view, int i3) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z4 = i(view) != null && view.getVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z4) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z4 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i3);
                if (z4) {
                    accessibilityEventObtain.getText().add(i(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                    ViewParent parent = view.getParent();
                    while (true) {
                        if (!(parent instanceof View)) {
                            break;
                        }
                        if (((View) parent).getImportantForAccessibility() == 4) {
                            view.setImportantForAccessibility(2);
                            break;
                        }
                        parent = parent.getParent();
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i3 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i3);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(i(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i3);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e5);
                }
            }
        }
    }

    public static void m(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i3);
            return;
        }
        Rect rectK = k();
        boolean z4 = false;
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectK.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z4 = !rectK.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        c(view, i3);
        if (z4 && rectK.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectK);
        }
    }

    public static void n(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i3);
            return;
        }
        Rect rectK = k();
        boolean z4 = false;
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            rectK.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z4 = !rectK.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        d(view, i3);
        if (z4 && rectK.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(rectK);
        }
    }

    public static t o(View view, t tVar) {
        WindowInsets windowInsetsH = tVar.h();
        if (windowInsetsH != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsH);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsH)) {
                return t.j(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return tVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g0.c p(View view, g0.c cVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + cVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        l lVar = (l) view.getTag(R.id.tag_on_receive_content_listener);
        if (lVar == null) {
            return (view instanceof m ? (m) view : f2949f).a(cVar);
        }
        g0.c cVarA = lVar.a(view, cVar);
        if (cVarA == null) {
            return null;
        }
        return (view instanceof m ? (m) view : f2949f).a(cVarA);
    }

    public static void q(int i3, View view) {
        List<b.a> listJ = j(view);
        for (int i5 = 0; i5 < listJ.size(); i5++) {
            if (listJ.get(i5).a() == i3) {
                listJ.remove(i5);
                return;
            }
        }
    }

    public static void r(View view, b.a aVar, CharSequence charSequence, h0.d dVar) {
        a(view, new b.a(null, aVar.f3077b, null, dVar, aVar.c));
    }

    public static void s(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3, int i5) {
        if (Build.VERSION.SDK_INT >= 29) {
            d.a(view, context, iArr, attributeSet, typedArray, i3, i5);
        }
    }

    public static void t(View view, g0.a aVar) {
        if (aVar == null && (h(view) instanceof a.C0043a)) {
            aVar = new g0.a();
        }
        view.setAccessibilityDelegate(aVar == null ? null : aVar.f2922b);
    }

    public static void u(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }
}
