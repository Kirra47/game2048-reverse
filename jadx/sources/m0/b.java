package m0;

import android.graphics.Rect;
import java.util.Comparator;
import m0.a;

/* JADX INFO: loaded from: classes.dex */
public class b {

    public interface a<T> {
    }

    /* JADX INFO: renamed from: m0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0069b<T, V> {
    }

    public static class c<T> implements Comparator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Rect f3391a = new Rect();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f3392b = new Rect();
        public final boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a<T> f3393d;

        public c(boolean z4, a<T> aVar) {
            this.c = z4;
            this.f3393d = aVar;
        }

        @Override // java.util.Comparator
        public int compare(T t, T t4) {
            Rect rect = this.f3391a;
            Rect rect2 = this.f3392b;
            ((a.C0068a) this.f3393d).a(t, rect);
            ((a.C0068a) this.f3393d).a(t4, rect2);
            int i3 = rect.top;
            int i5 = rect2.top;
            if (i3 < i5) {
                return -1;
            }
            if (i3 > i5) {
                return 1;
            }
            int i6 = rect.left;
            int i7 = rect2.left;
            if (i6 < i7) {
                return this.c ? 1 : -1;
            }
            if (i6 > i7) {
                return this.c ? -1 : 1;
            }
            int i8 = rect.bottom;
            int i9 = rect2.bottom;
            if (i8 < i9) {
                return -1;
            }
            if (i8 > i9) {
                return 1;
            }
            int i10 = rect.right;
            int i11 = rect2.right;
            if (i10 < i11) {
                return this.c ? 1 : -1;
            }
            if (i10 > i11) {
                return this.c ? -1 : 1;
            }
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(int i3, Rect rect, Rect rect2, Rect rect3) {
        boolean z4;
        int i5;
        int i6;
        boolean zB = b(i3, rect, rect2);
        if (b(i3, rect, rect3) || !zB) {
            return false;
        }
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    z4 = rect.bottom <= rect3.top;
                } else if (rect.right <= rect3.left) {
                }
            } else if (rect.top >= rect3.bottom) {
            }
        } else if (rect.left >= rect3.right) {
        }
        if (!z4 || i3 == 17 || i3 == 66) {
            return true;
        }
        int iD = d(i3, rect, rect2);
        if (i3 == 17) {
            i5 = rect.left;
            i6 = rect3.left;
        } else if (i3 == 33) {
            i5 = rect.top;
            i6 = rect3.top;
        } else if (i3 == 66) {
            i5 = rect3.right;
            i6 = rect.right;
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i5 = rect3.bottom;
            i6 = rect.bottom;
        }
        return iD < Math.max(1, i5 - i6);
    }

    public static boolean b(int i3, Rect rect, Rect rect2) {
        if (i3 != 17) {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            return rect2.right >= rect.left && rect2.left <= rect.right;
        }
        return rect2.bottom >= rect.top && rect2.top <= rect.bottom;
    }

    public static boolean c(Rect rect, Rect rect2, int i3) {
        if (i3 == 17) {
            int i5 = rect.right;
            int i6 = rect2.right;
            return (i5 > i6 || rect.left >= i6) && rect.left > rect2.left;
        }
        if (i3 == 33) {
            int i7 = rect.bottom;
            int i8 = rect2.bottom;
            return (i7 > i8 || rect.top >= i8) && rect.top > rect2.top;
        }
        if (i3 == 66) {
            int i9 = rect.left;
            int i10 = rect2.left;
            return (i9 < i10 || rect.right <= i10) && rect.right < rect2.right;
        }
        if (i3 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        int i11 = rect.top;
        int i12 = rect2.top;
        return (i11 < i12 || rect.bottom <= i12) && rect.bottom < rect2.bottom;
    }

    public static int d(int i3, Rect rect, Rect rect2) {
        int i5;
        int i6;
        if (i3 == 17) {
            i5 = rect.left;
            i6 = rect2.right;
        } else if (i3 == 33) {
            i5 = rect.top;
            i6 = rect2.bottom;
        } else if (i3 == 66) {
            i5 = rect2.left;
            i6 = rect.right;
        } else {
            if (i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            i5 = rect2.top;
            i6 = rect.bottom;
        }
        return Math.max(0, i5 - i6);
    }

    public static int e(int i3, Rect rect, Rect rect2) {
        int iHeight;
        int i5;
        int iHeight2;
        if (i3 == 17) {
            iHeight = (rect.height() / 2) + rect.top;
            i5 = rect2.top;
            iHeight2 = rect2.height();
        } else {
            if (i3 != 33) {
                if (i3 != 66) {
                    if (i3 != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
                iHeight = (rect.height() / 2) + rect.top;
                i5 = rect2.top;
                iHeight2 = rect2.height();
            }
            iHeight = (rect.width() / 2) + rect.left;
            i5 = rect2.left;
            iHeight2 = rect2.width();
        }
        return Math.abs(iHeight - ((iHeight2 / 2) + i5));
    }
}
