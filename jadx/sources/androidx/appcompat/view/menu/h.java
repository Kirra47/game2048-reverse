package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.i;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f250b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f253f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f254h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i.a f255i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.d f256j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PopupWindow.OnDismissListener f257k;
    public int g = 8388611;
    public final PopupWindow.OnDismissListener l = new a();

    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            h.this.c();
        }
    }

    public h(Context context, e eVar, View view, boolean z4, int i3, int i5) {
        this.f249a = context;
        this.f250b = eVar;
        this.f253f = view;
        this.c = z4;
        this.f251d = i3;
        this.f252e = i5;
    }

    public i.d a() {
        if (this.f256j == null) {
            Display defaultDisplay = ((WindowManager) this.f249a.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            i.d bVar = Math.min(point.x, point.y) >= this.f249a.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width) ? new b(this.f249a, this.f253f, this.f251d, this.f252e, this.c) : new k(this.f249a, this.f250b, this.f253f, this.f251d, this.f252e, this.c);
            bVar.l(this.f250b);
            bVar.r(this.l);
            bVar.n(this.f253f);
            bVar.h(this.f255i);
            bVar.o(this.f254h);
            bVar.p(this.g);
            this.f256j = bVar;
        }
        return this.f256j;
    }

    public boolean b() {
        i.d dVar = this.f256j;
        return dVar != null && dVar.c();
    }

    public void c() {
        this.f256j = null;
        PopupWindow.OnDismissListener onDismissListener = this.f257k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void d(i.a aVar) {
        this.f255i = aVar;
        i.d dVar = this.f256j;
        if (dVar != null) {
            dVar.h(aVar);
        }
    }

    public final void e(int i3, int i5, boolean z4, boolean z5) {
        i.d dVarA = a();
        dVarA.s(z5);
        if (z4) {
            int i6 = this.g;
            View view = this.f253f;
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            if ((Gravity.getAbsoluteGravity(i6, view.getLayoutDirection()) & 7) == 5) {
                i3 -= this.f253f.getWidth();
            }
            dVarA.q(i3);
            dVarA.t(i5);
            int i7 = (int) ((this.f249a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            dVarA.f3170f = new Rect(i3 - i7, i5 - i7, i3 + i7, i5 + i7);
        }
        dVarA.a();
    }

    public boolean f() {
        if (b()) {
            return true;
        }
        if (this.f253f == null) {
            return false;
        }
        e(0, 0, false, false);
        return true;
    }
}
