package g0;

import android.util.Log;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f2937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f2938b;
    public final View c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f2940e;

    public g(View view) {
        this.c = view;
    }

    public boolean a(float f5, float f6, boolean z4) {
        ViewParent viewParentG;
        if (!this.f2939d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return viewParentG.onNestedFling(this.c, f5, f6, z4);
        } catch (AbstractMethodError e5) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedFling", e5);
            return false;
        }
    }

    public boolean b(float f5, float f6) {
        ViewParent viewParentG;
        if (!this.f2939d || (viewParentG = g(0)) == null) {
            return false;
        }
        try {
            return viewParentG.onNestedPreFling(this.c, f5, f6);
        } catch (AbstractMethodError e5) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedPreFling", e5);
            return false;
        }
    }

    public boolean c(int i3, int i5, int[] iArr, int[] iArr2, int i6) {
        ViewParent viewParentG;
        int i7;
        int i8;
        int[] iArr3;
        if (!this.f2939d || (viewParentG = g(i6)) == null) {
            return false;
        }
        if (i3 != 0 || i5 != 0) {
            if (iArr2 != null) {
                this.c.getLocationInWindow(iArr2);
                i7 = iArr2[0];
                i8 = iArr2[1];
            } else {
                i7 = 0;
                i8 = 0;
            }
            if (iArr == null) {
                if (this.f2940e == null) {
                    this.f2940e = new int[2];
                }
                iArr3 = this.f2940e;
            } else {
                iArr3 = iArr;
            }
            iArr3[0] = 0;
            iArr3[1] = 0;
            View view = this.c;
            if (viewParentG instanceof h) {
                ((h) viewParentG).j(view, i3, i5, iArr3, i6);
            } else if (i6 == 0) {
                try {
                    viewParentG.onNestedPreScroll(view, i3, i5, iArr3);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedPreScroll", e5);
                }
            }
            if (iArr2 != null) {
                this.c.getLocationInWindow(iArr2);
                iArr2[0] = iArr2[0] - i7;
                iArr2[1] = iArr2[1] - i8;
            }
            if (iArr3[0] != 0 || iArr3[1] != 0) {
                return true;
            }
        } else if (iArr2 != null) {
            iArr2[0] = 0;
            iArr2[1] = 0;
        }
        return false;
    }

    public void d(int i3, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        f(i3, i5, i6, i7, null, i8, iArr2);
    }

    public boolean e(int i3, int i5, int i6, int i7, int[] iArr) {
        return f(i3, i5, i6, i7, iArr, 0, null);
    }

    public final boolean f(int i3, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        ViewParent viewParentG;
        int i9;
        int i10;
        int[] iArr3;
        if (!this.f2939d || (viewParentG = g(i8)) == null) {
            return false;
        }
        if (i3 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.c.getLocationInWindow(iArr);
            i9 = iArr[0];
            i10 = iArr[1];
        } else {
            i9 = 0;
            i10 = 0;
        }
        if (iArr2 == null) {
            if (this.f2940e == null) {
                this.f2940e = new int[2];
            }
            int[] iArr4 = this.f2940e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        View view = this.c;
        if (viewParentG instanceof i) {
            ((i) viewParentG).m(view, i3, i5, i6, i7, i8, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i6;
            iArr3[1] = iArr3[1] + i7;
            if (viewParentG instanceof h) {
                ((h) viewParentG).n(view, i3, i5, i6, i7, i8);
            } else if (i8 == 0) {
                try {
                    viewParentG.onNestedScroll(view, i3, i5, i6, i7);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onNestedScroll", e5);
                }
            }
        }
        if (iArr != null) {
            this.c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i9;
            iArr[1] = iArr[1] - i10;
        }
        return true;
    }

    public final ViewParent g(int i3) {
        if (i3 == 0) {
            return this.f2937a;
        }
        if (i3 != 1) {
            return null;
        }
        return this.f2938b;
    }

    public boolean h(int i3) {
        return g(i3) != null;
    }

    public boolean i(int i3, int i5) {
        boolean zOnStartNestedScroll;
        if (g(i5) != null) {
            return true;
        }
        if (this.f2939d) {
            View view = this.c;
            for (ViewParent parent = this.c.getParent(); parent != null; parent = parent.getParent()) {
                View view2 = this.c;
                boolean z4 = parent instanceof h;
                if (z4) {
                    zOnStartNestedScroll = ((h) parent).o(view, view2, i3, i5);
                } else if (i5 == 0) {
                    try {
                        zOnStartNestedScroll = parent.onStartNestedScroll(view, view2, i3);
                    } catch (AbstractMethodError e5) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e5);
                        zOnStartNestedScroll = false;
                    }
                } else {
                    zOnStartNestedScroll = false;
                }
                if (zOnStartNestedScroll) {
                    if (i5 == 0) {
                        this.f2937a = parent;
                    } else if (i5 == 1) {
                        this.f2938b = parent;
                    }
                    View view3 = this.c;
                    if (z4) {
                        ((h) parent).h(view, view3, i3, i5);
                    } else if (i5 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view, view3, i3);
                        } catch (AbstractMethodError e6) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e6);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public void j(int i3) {
        ViewParent viewParentG = g(i3);
        if (viewParentG != null) {
            View view = this.c;
            if (viewParentG instanceof h) {
                ((h) viewParentG).i(view, i3);
            } else if (i3 == 0) {
                try {
                    viewParentG.onStopNestedScroll(view);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentG + " does not implement interface method onStopNestedScroll", e5);
                }
            }
            if (i3 == 0) {
                this.f2937a = null;
            } else {
                if (i3 != 1) {
                    return;
                }
                this.f2938b = null;
            }
        }
    }
}
