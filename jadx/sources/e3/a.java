package e3;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.magicalstory.game2048.R;
import r3.b;
import s.d;
import s3.h;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e3.a$a, reason: collision with other inner class name */
    public static final class ViewTreeObserverOnGlobalLayoutListenerC0036a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ View f2652f;

        public ViewTreeObserverOnGlobalLayoutListenerC0036a(View view) {
            this.f2652f = view;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (a.a(this.f2652f) < 0) {
                View view = this.f2652f;
                view.setTag(R.id.kbl_origin_height, Integer.valueOf(view.getHeight()));
            }
            View view2 = this.f2652f;
            Rect rect = new Rect();
            view2.getWindowVisibleDisplayFrame(rect);
            int iHeight = rect.height();
            if (a.b(this.f2652f) < 0) {
                this.f2652f.setTag(R.id.kbl_origin_visible_height, Integer.valueOf(iHeight));
            }
            int iB = a.b(this.f2652f) - iHeight;
            Object tag = this.f2652f.getTag(R.id.kbl_keyboard_opened);
            Boolean bool = Boolean.TRUE;
            if (!d.q(tag, bool) && iB > e.C(100)) {
                Object tag2 = this.f2652f.getTag(R.id.kbl_open_keyboard);
                h.a(tag2, 1);
                b bVar = (b) tag2;
                if (bVar != null) {
                }
                this.f2652f.setTag(R.id.kbl_keyboard_opened, bool);
            }
            if (d.q(this.f2652f.getTag(R.id.kbl_keyboard_opened), bool) && a.c(this.f2652f) > 0 && iHeight - a.c(this.f2652f) > e.C(100)) {
                Object tag3 = this.f2652f.getTag(R.id.kbl_close_keyboard);
                h.a(tag3, 1);
                b bVar2 = (b) tag3;
                if (bVar2 != null) {
                }
                this.f2652f.setTag(R.id.kbl_keyboard_opened, Boolean.FALSE);
            }
            this.f2652f.setTag(R.id.kbl_visible_height, Integer.valueOf(iHeight));
        }
    }

    public static final int a(View view) {
        Object tag = view.getTag(R.id.kbl_origin_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    public static final int b(View view) {
        Object tag = view.getTag(R.id.kbl_origin_visible_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    public static final int c(View view) {
        Object tag = view.getTag(R.id.kbl_visible_height);
        if (tag instanceof Integer) {
            return ((Number) tag).intValue();
        }
        return -1;
    }

    public static final void d(View view) {
        Object tag = view.getTag(R.id.kbl_keyboard_listener);
        Boolean bool = Boolean.TRUE;
        if (d.q(tag, bool)) {
            return;
        }
        int height = view.getHeight();
        if (height > 0) {
            view.setTag(R.id.kbl_origin_height, Integer.valueOf(height));
            view.setTag(R.id.kbl_origin_visible_height, Integer.valueOf(height));
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0036a(view));
        view.setTag(R.id.kbl_keyboard_listener, bool);
    }
}
