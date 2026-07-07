package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class p extends ComponentActivity {
    public boolean o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1050p;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final v f1048m = new v(new a());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.h f1049n = new androidx.lifecycle.h(this);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1051q = true;

    public class a extends x<p> implements androidx.lifecycle.t, androidx.activity.c, androidx.activity.result.f, e0 {
        public a() {
            super(p.this);
        }

        @Override // androidx.lifecycle.g
        public androidx.lifecycle.d a() {
            return p.this.f1049n;
        }

        @Override // androidx.activity.c
        public OnBackPressedDispatcher b() {
            return p.this.f76k;
        }

        @Override // androidx.activity.result.f
        public androidx.activity.result.e d() {
            return p.this.l;
        }

        @Override // androidx.fragment.app.e0
        public void g(a0 a0Var, m mVar) {
            Objects.requireNonNull(p.this);
        }

        @Override // androidx.lifecycle.t
        public androidx.lifecycle.s h() {
            return p.this.h();
        }

        @Override // androidx.activity.result.d
        public View n(int i3) {
            return p.this.findViewById(i3);
        }

        @Override // androidx.activity.result.d
        public boolean q() {
            Window window = p.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.fragment.app.x
        public p t() {
            return p.this;
        }

        @Override // androidx.fragment.app.x
        public LayoutInflater u() {
            return p.this.getLayoutInflater().cloneInContext(p.this);
        }

        @Override // androidx.fragment.app.x
        public boolean v(m mVar) {
            return !p.this.isFinishing();
        }

        @Override // androidx.fragment.app.x
        public void w() {
            p.this.o();
        }
    }

    public p() {
        this.f74i.f1491b.b("android:support:fragments", new n(this));
        o oVar = new o(this);
        a.a aVar = this.g;
        if (aVar.f1b != null) {
            oVar.a(aVar.f1b);
        }
        aVar.f0a.add(oVar);
    }

    public static boolean n(a0 a0Var, d.c cVar) {
        d.c cVar2 = d.c.STARTED;
        boolean zN = false;
        for (m mVar : a0Var.c.n()) {
            if (mVar != null) {
                x<?> xVar = mVar.f1009x;
                if ((xVar == null ? null : xVar.t()) != null) {
                    zN |= n(mVar.j(), cVar);
                }
                u0 u0Var = mVar.S;
                if (u0Var != null) {
                    u0Var.e();
                    if (u0Var.g.f1156b.compareTo(cVar2) >= 0) {
                        androidx.lifecycle.h hVar = mVar.S.g;
                        hVar.c("setCurrentState");
                        hVar.f(cVar);
                        zN = true;
                    }
                }
                if (mVar.R.f1156b.compareTo(cVar2) >= 0) {
                    androidx.lifecycle.h hVar2 = mVar.R;
                    hVar2.c("setCurrentState");
                    hVar2.f(cVar);
                    zN = true;
                }
            }
        }
        return zN;
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.o);
        printWriter.print(" mResumed=");
        printWriter.print(this.f1050p);
        printWriter.print(" mStopped=");
        printWriter.print(this.f1051q);
        if (getApplication() != null) {
            p0.a.b(this).a(str2, fileDescriptor, printWriter, strArr);
        }
        this.f1048m.f1096a.f1102i.y(str, fileDescriptor, printWriter, strArr);
    }

    public a0 m() {
        return this.f1048m.f1096a.f1102i;
    }

    @Deprecated
    public void o() {
        invalidateOptionsMenu();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i3, int i5, Intent intent) {
        this.f1048m.a();
        super.onActivityResult(i3, i5, intent);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f1048m.a();
        this.f1048m.f1096a.f1102i.k(configuration);
    }

    @Override // androidx.activity.ComponentActivity, w.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f1049n.d(d.b.ON_CREATE);
        this.f1048m.f1096a.f1102i.m();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i3, Menu menu) {
        if (i3 != 0) {
            return super.onCreatePanelMenu(i3, menu);
        }
        boolean zOnCreatePanelMenu = super.onCreatePanelMenu(i3, menu);
        v vVar = this.f1048m;
        return zOnCreatePanelMenu | vVar.f1096a.f1102i.n(menu, getMenuInflater());
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f1048m.f1096a.f1102i.f865f.onCreateView(view, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f1048m.f1096a.f1102i.o();
        this.f1049n.d(d.b.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        this.f1048m.f1096a.f1102i.p();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i3, MenuItem menuItem) {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        if (i3 == 0) {
            return this.f1048m.f1096a.f1102i.r(menuItem);
        }
        if (i3 != 6) {
            return false;
        }
        return this.f1048m.f1096a.f1102i.l(menuItem);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z4) {
        this.f1048m.f1096a.f1102i.q(z4);
    }

    @Override // android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        super.onNewIntent(intent);
        this.f1048m.a();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i3, Menu menu) {
        if (i3 == 0) {
            this.f1048m.f1096a.f1102i.s(menu);
        }
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.f1050p = false;
        this.f1048m.f1096a.f1102i.w(5);
        this.f1049n.d(d.b.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z4) {
        this.f1048m.f1096a.f1102i.u(z4);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        this.f1049n.d(d.b.ON_RESUME);
        a0 a0Var = this.f1048m.f1096a.f1102i;
        a0Var.B = false;
        a0Var.C = false;
        a0Var.J.g = false;
        a0Var.w(7);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i3, View view, Menu menu) {
        return i3 == 0 ? super.onPreparePanel(0, view, menu) | this.f1048m.f1096a.f1102i.v(menu) : super.onPreparePanel(i3, view, menu);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        this.f1048m.a();
        super.onRequestPermissionsResult(i3, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f1050p = true;
        this.f1048m.a();
        this.f1048m.f1096a.f1102i.C(true);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        this.f1051q = false;
        if (!this.o) {
            this.o = true;
            a0 a0Var = this.f1048m.f1096a.f1102i;
            a0Var.B = false;
            a0Var.C = false;
            a0Var.J.g = false;
            a0Var.w(4);
        }
        this.f1048m.a();
        this.f1048m.f1096a.f1102i.C(true);
        this.f1049n.d(d.b.ON_START);
        a0 a0Var2 = this.f1048m.f1096a.f1102i;
        a0Var2.B = false;
        a0Var2.C = false;
        a0Var2.J.g = false;
        a0Var2.w(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.f1048m.a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f1051q = true;
        while (n(m(), d.c.CREATED)) {
        }
        a0 a0Var = this.f1048m.f1096a.f1102i;
        a0Var.C = true;
        a0Var.J.g = true;
        a0Var.w(4);
        this.f1049n.d(d.b.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewOnCreateView = this.f1048m.f1096a.f1102i.f865f.onCreateView(null, str, context, attributeSet);
        return viewOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewOnCreateView;
    }
}
