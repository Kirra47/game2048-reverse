package m0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import g0.o;
import g0.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import m0.b;
import n.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends g0.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f3394n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    public static final b.a<h0.b> o = new C0068a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final b.InterfaceC0069b<h<h0.b>, h0.b> f3395p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f3399h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f3400i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c f3401j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f3396d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f3397e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f3398f = new Rect();
    public final int[] g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3402k = Integer.MIN_VALUE;
    public int l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3403m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m0.a$a, reason: collision with other inner class name */
    public static class C0068a implements b.a<h0.b> {
        public void a(Object obj, Rect rect) {
            ((h0.b) obj).f3068a.getBoundsInParent(rect);
        }
    }

    public static class b implements b.InterfaceC0069b<h<h0.b>, h0.b> {
    }

    public class c extends h0.c {
        public c() {
        }

        @Override // h0.c
        public h0.b a(int i3) {
            return new h0.b(AccessibilityNodeInfo.obtain(a.this.o(i3).f3068a));
        }

        @Override // h0.c
        public h0.b b(int i3) {
            int i5 = i3 == 2 ? a.this.f3402k : a.this.l;
            if (i5 == Integer.MIN_VALUE) {
                return null;
            }
            return new h0.b(AccessibilityNodeInfo.obtain(a.this.o(i5).f3068a));
        }

        @Override // h0.c
        public boolean c(int i3, int i5, Bundle bundle) {
            int i6;
            a aVar = a.this;
            if (i3 == -1) {
                View view = aVar.f3400i;
                WeakHashMap<View, q> weakHashMap = o.f2945a;
                return view.performAccessibilityAction(i5, bundle);
            }
            boolean z4 = true;
            if (i5 == 1) {
                return aVar.t(i3);
            }
            if (i5 == 2) {
                return aVar.k(i3);
            }
            if (i5 != 64) {
                return i5 != 128 ? aVar.p(i3, i5, bundle) : aVar.j(i3);
            }
            if (aVar.f3399h.isEnabled() && aVar.f3399h.isTouchExplorationEnabled() && (i6 = aVar.f3402k) != i3) {
                if (i6 != Integer.MIN_VALUE) {
                    aVar.j(i6);
                }
                aVar.f3402k = i3;
                aVar.f3400i.invalidate();
                aVar.u(i3, 32768);
            } else {
                z4 = false;
            }
            return z4;
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f3400i = view;
        this.f3399h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Override // g0.a
    public h0.c b(View view) {
        if (this.f3401j == null) {
            this.f3401j = new c();
        }
        return this.f3401j;
    }

    @Override // g0.a
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f2921a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // g0.a
    public void d(View view, h0.b bVar) {
        this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
        q(bVar);
    }

    public final boolean j(int i3) {
        if (this.f3402k != i3) {
            return false;
        }
        this.f3402k = Integer.MIN_VALUE;
        this.f3400i.invalidate();
        u(i3, 65536);
        return true;
    }

    public final boolean k(int i3) {
        if (this.l != i3) {
            return false;
        }
        this.l = Integer.MIN_VALUE;
        s(i3, false);
        u(i3, 8);
        return true;
    }

    public final h0.b l(int i3) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        h0.b bVar = new h0.b(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        accessibilityNodeInfoObtain.setClassName("android.view.View");
        Rect rect = f3394n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        View view = this.f3400i;
        bVar.f3069b = -1;
        accessibilityNodeInfoObtain.setParent(view);
        r(i3, bVar);
        if (bVar.g() == null && bVar.e() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.getBoundsInParent(this.f3397e);
        if (this.f3397e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(this.f3400i.getContext().getPackageName());
        View view2 = this.f3400i;
        bVar.c = i3;
        accessibilityNodeInfoObtain.setSource(view2, i3);
        boolean z4 = false;
        if (this.f3402k == i3) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            accessibilityNodeInfoObtain.addAction(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            accessibilityNodeInfoObtain.addAction(64);
        }
        boolean z5 = this.l == i3;
        if (z5) {
            accessibilityNodeInfoObtain.addAction(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            accessibilityNodeInfoObtain.addAction(1);
        }
        accessibilityNodeInfoObtain.setFocused(z5);
        this.f3400i.getLocationOnScreen(this.g);
        accessibilityNodeInfoObtain.getBoundsInScreen(this.f3396d);
        if (this.f3396d.equals(rect)) {
            accessibilityNodeInfoObtain.getBoundsInParent(this.f3396d);
            if (bVar.f3069b != -1) {
                h0.b bVar2 = new h0.b(AccessibilityNodeInfo.obtain());
                for (int i5 = bVar.f3069b; i5 != -1; i5 = bVar2.f3069b) {
                    View view3 = this.f3400i;
                    bVar2.f3069b = -1;
                    bVar2.f3068a.setParent(view3, -1);
                    bVar2.f3068a.setBoundsInParent(f3394n);
                    r(i5, bVar2);
                    bVar2.f3068a.getBoundsInParent(this.f3397e);
                    Rect rect2 = this.f3396d;
                    Rect rect3 = this.f3397e;
                    rect2.offset(rect3.left, rect3.top);
                }
                bVar2.f3068a.recycle();
            }
            this.f3396d.offset(this.g[0] - this.f3400i.getScrollX(), this.g[1] - this.f3400i.getScrollY());
        }
        if (this.f3400i.getLocalVisibleRect(this.f3398f)) {
            this.f3398f.offset(this.g[0] - this.f3400i.getScrollX(), this.g[1] - this.f3400i.getScrollY());
            if (this.f3396d.intersect(this.f3398f)) {
                bVar.f3068a.setBoundsInScreen(this.f3396d);
                Rect rect4 = this.f3396d;
                if (rect4 != null && !rect4.isEmpty() && this.f3400i.getWindowVisibility() == 0) {
                    View view4 = this.f3400i;
                    while (true) {
                        Object parent = view4.getParent();
                        if (parent instanceof View) {
                            view4 = (View) parent;
                            if (view4.getAlpha() <= 0.0f || view4.getVisibility() != 0) {
                                break;
                            }
                        } else if (parent != null) {
                            z4 = true;
                        }
                    }
                }
                if (z4) {
                    bVar.f3068a.setVisibleToUser(true);
                }
            }
        }
        return bVar;
    }

    public abstract void m(List<Integer> list);

    /* JADX WARN: Removed duplicated region for block: B:117:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(int i3, Rect rect) {
        Object obj;
        h0.b bVar;
        int iE;
        int iWidth;
        int iG;
        int i5;
        boolean z4;
        int iHeight;
        ArrayList arrayList = new ArrayList();
        m(arrayList);
        h hVar = new h();
        int i6 = 0;
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            hVar.f(i7, l(i7));
        }
        int i8 = this.l;
        h0.b bVar2 = i8 == Integer.MIN_VALUE ? null : (h0.b) hVar.c(i8);
        int i9 = -1;
        if (i3 == 1 || i3 == 2) {
            View view = this.f3400i;
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            boolean z5 = view.getLayoutDirection() == 1;
            b.InterfaceC0069b<h<h0.b>, h0.b> interfaceC0069b = f3395p;
            b.a<h0.b> aVar = o;
            Objects.requireNonNull((b) interfaceC0069b);
            int iG2 = hVar.g();
            ArrayList arrayList2 = new ArrayList(iG2);
            for (int i10 = 0; i10 < iG2; i10++) {
                arrayList2.add((h0.b) hVar.g[i10]);
            }
            Collections.sort(arrayList2, new b.c(z5, aVar));
            if (i3 == 1) {
                int size = arrayList2.size();
                if (bVar2 != null) {
                    size = arrayList2.indexOf(bVar2);
                }
                int i11 = size - 1;
                if (i11 >= 0) {
                    obj = arrayList2.get(i11);
                }
                bVar = (h0.b) obj;
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (bVar2 == null ? -1 : arrayList2.lastIndexOf(bVar2)) + 1;
                obj = iLastIndexOf < size2 ? arrayList2.get(iLastIndexOf) : null;
                bVar = (h0.b) obj;
            }
        } else {
            if (i3 != 17 && i3 != 33 && i3 != 66 && i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.l;
            if (i12 != Integer.MIN_VALUE) {
                o(i12).f3068a.getBoundsInParent(rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                View view2 = this.f3400i;
                int width = view2.getWidth();
                int height = view2.getHeight();
                if (i3 == 17) {
                    rect2.set(width, 0, width, height);
                } else if (i3 == 33) {
                    rect2.set(0, height, width, height);
                } else if (i3 == 66) {
                    rect2.set(-1, 0, -1, height);
                } else {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    rect2.set(0, -1, width, -1);
                }
            }
            b.InterfaceC0069b<h<h0.b>, h0.b> interfaceC0069b2 = f3395p;
            b.a<h0.b> aVar2 = o;
            Rect rect3 = new Rect(rect2);
            if (i3 != 17) {
                if (i3 == 33) {
                    iHeight = rect2.height() + 1;
                } else if (i3 == 66) {
                    iWidth = -(rect2.width() + 1);
                } else {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    iHeight = -(rect2.height() + 1);
                }
                rect3.offset(0, iHeight);
                Objects.requireNonNull((b) interfaceC0069b2);
                iG = hVar.g();
                Rect rect4 = new Rect();
                bVar = null;
                for (i5 = 0; i5 < iG; i5++) {
                    h0.b bVar3 = (h0.b) hVar.g[i5];
                    if (bVar3 != bVar2) {
                        ((C0068a) aVar2).a(bVar3, rect4);
                        if (m0.b.c(rect2, rect4, i3)) {
                            if (m0.b.c(rect2, rect3, i3) && !m0.b.a(i3, rect2, rect4, rect3)) {
                                if (!m0.b.a(i3, rect2, rect3, rect4)) {
                                    int iD = m0.b.d(i3, rect2, rect4);
                                    int iE2 = m0.b.e(i3, rect2, rect4);
                                    int i13 = (iE2 * iE2) + (iD * 13 * iD);
                                    int iD2 = m0.b.d(i3, rect2, rect3);
                                    int iE3 = m0.b.e(i3, rect2, rect3);
                                    if (i13 < (iE3 * iE3) + (iD2 * 13 * iD2)) {
                                    }
                                    if (!z4) {
                                        rect3.set(rect4);
                                        bVar = bVar3;
                                    }
                                }
                                z4 = false;
                                if (!z4) {
                                }
                            }
                            z4 = true;
                            if (!z4) {
                            }
                        } else {
                            z4 = false;
                            if (!z4) {
                            }
                        }
                    }
                }
            } else {
                iWidth = rect2.width() + 1;
            }
            rect3.offset(iWidth, 0);
            Objects.requireNonNull((b) interfaceC0069b2);
            iG = hVar.g();
            Rect rect42 = new Rect();
            bVar = null;
            while (i5 < iG) {
            }
        }
        h0.b bVar4 = bVar;
        if (bVar4 == null) {
            iE = Integer.MIN_VALUE;
        } else {
            while (true) {
                if (i6 >= hVar.f3471h) {
                    break;
                }
                if (hVar.g[i6] == bVar4) {
                    i9 = i6;
                    break;
                }
                i6++;
            }
            iE = hVar.e(i9);
        }
        return t(iE);
    }

    public h0.b o(int i3) {
        if (i3 != -1) {
            return l(i3);
        }
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(this.f3400i);
        h0.b bVar = new h0.b(accessibilityNodeInfoObtain);
        View view = this.f3400i;
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        m(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            bVar.f3068a.addChild(this.f3400i, ((Integer) arrayList.get(i5)).intValue());
        }
        return bVar;
    }

    public abstract boolean p(int i3, int i5, Bundle bundle);

    public void q(h0.b bVar) {
    }

    public abstract void r(int i3, h0.b bVar);

    public void s(int i3, boolean z4) {
    }

    public final boolean t(int i3) {
        int i5;
        if ((!this.f3400i.isFocused() && !this.f3400i.requestFocus()) || (i5 = this.l) == i3) {
            return false;
        }
        if (i5 != Integer.MIN_VALUE) {
            k(i5);
        }
        this.l = i3;
        s(i3, true);
        u(i3, 8);
        return true;
    }

    public final boolean u(int i3, int i5) {
        ViewParent parent;
        AccessibilityEvent accessibilityEventObtain;
        if (i3 == Integer.MIN_VALUE || !this.f3399h.isEnabled() || (parent = this.f3400i.getParent()) == null) {
            return false;
        }
        if (i3 != -1) {
            accessibilityEventObtain = AccessibilityEvent.obtain(i5);
            h0.b bVarO = o(i3);
            accessibilityEventObtain.getText().add(bVarO.g());
            accessibilityEventObtain.setContentDescription(bVarO.e());
            accessibilityEventObtain.setScrollable(bVarO.f3068a.isScrollable());
            accessibilityEventObtain.setPassword(bVarO.f3068a.isPassword());
            accessibilityEventObtain.setEnabled(bVarO.f3068a.isEnabled());
            accessibilityEventObtain.setChecked(bVarO.f3068a.isChecked());
            if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEventObtain.setClassName(bVarO.f3068a.getClassName());
            accessibilityEventObtain.setSource(this.f3400i, i3);
            accessibilityEventObtain.setPackageName(this.f3400i.getContext().getPackageName());
        } else {
            accessibilityEventObtain = AccessibilityEvent.obtain(i5);
            this.f3400i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        }
        return parent.requestSendAccessibilityEvent(this.f3400i, accessibilityEventObtain);
    }

    public final void v(int i3) {
        int i5 = this.f3403m;
        if (i5 == i3) {
            return;
        }
        this.f3403m = i3;
        u(i3, 128);
        u(i5, 256);
    }
}
