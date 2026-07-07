package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.a0.m;
import androidx.fragment.app.i0;
import androidx.fragment.app.m;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class l extends m implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {
    public Handler X;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f983g0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public Dialog f985i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f986j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f987k0;
    public Runnable Y = new a();
    public DialogInterface.OnCancelListener Z = new b();

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public DialogInterface.OnDismissListener f977a0 = new c();

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f978b0 = 0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f979c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f980d0 = true;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f981e0 = true;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f982f0 = -1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public androidx.lifecycle.l<androidx.lifecycle.g> f984h0 = new d();

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public boolean f988l0 = false;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            l lVar = l.this;
            lVar.f977a0.onDismiss(lVar.f985i0);
        }
    }

    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        @SuppressLint({"SyntheticAccessor"})
        public void onCancel(DialogInterface dialogInterface) {
            l lVar = l.this;
            Dialog dialog = lVar.f985i0;
            if (dialog != null) {
                lVar.onCancel(dialog);
            }
        }
    }

    public class c implements DialogInterface.OnDismissListener {
        public c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        @SuppressLint({"SyntheticAccessor"})
        public void onDismiss(DialogInterface dialogInterface) {
            l lVar = l.this;
            Dialog dialog = lVar.f985i0;
            if (dialog != null) {
                lVar.onDismiss(dialog);
            }
        }
    }

    public class d implements androidx.lifecycle.l<androidx.lifecycle.g> {
        public d() {
        }
    }

    public class e extends androidx.activity.result.d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.activity.result.d f993f;

        public e(androidx.activity.result.d dVar) {
            this.f993f = dVar;
        }

        @Override // androidx.activity.result.d
        public View n(int i3) {
            if (this.f993f.q()) {
                return this.f993f.n(i3);
            }
            Dialog dialog = l.this.f985i0;
            if (dialog != null) {
                return dialog.findViewById(i3);
            }
            return null;
        }

        @Override // androidx.activity.result.d
        public boolean q() {
            return this.f993f.q() || l.this.f988l0;
        }
    }

    @Override // androidx.fragment.app.m
    public void F(Context context) {
        super.F(context);
        this.T.d(this.f984h0);
        this.f987k0 = false;
    }

    @Override // androidx.fragment.app.m
    public void G(Bundle bundle) {
        super.G(bundle);
        this.X = new Handler();
        this.f981e0 = this.B == 0;
        if (bundle != null) {
            this.f978b0 = bundle.getInt("android:style", 0);
            this.f979c0 = bundle.getInt("android:theme", 0);
            this.f980d0 = bundle.getBoolean("android:cancelable", true);
            this.f981e0 = bundle.getBoolean("android:showsDialog", this.f981e0);
            this.f982f0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.m
    public void J() {
        this.H = true;
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            this.f986j0 = true;
            dialog.setOnDismissListener(null);
            this.f985i0.dismiss();
            if (!this.f987k0) {
                onDismiss(this.f985i0);
            }
            this.f985i0 = null;
            this.f988l0 = false;
        }
    }

    @Override // androidx.fragment.app.m
    public void K() {
        this.H = true;
        if (!this.f987k0) {
            this.f987k0 = true;
        }
        this.T.g(this.f984h0);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046 A[Catch: all -> 0x006b, TryCatch #0 {all -> 0x006b, blocks: (B:12:0x001a, B:14:0x0026, B:24:0x003e, B:26:0x0046, B:27:0x004d, B:20:0x0030, B:22:0x0036, B:23:0x003b, B:28:0x0065), top: B:48:0x001a }] */
    @Override // androidx.fragment.app.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LayoutInflater L(Bundle bundle) {
        StringBuilder sb;
        String str;
        Context contextK;
        LayoutInflater layoutInflaterL = super.L(bundle);
        boolean z4 = this.f981e0;
        if (!z4 || this.f983g0) {
            if (a0.N(2)) {
                String str2 = "getting layout inflater for DialogFragment " + this;
                if (this.f981e0) {
                    sb = new StringBuilder();
                    str = "mCreatingDialog = true: ";
                } else {
                    sb = new StringBuilder();
                    str = "mShowsDialog = false: ";
                }
                sb.append(str);
                sb.append(str2);
                Log.d("FragmentManager", sb.toString());
            }
            return layoutInflaterL;
        }
        if (z4 && !this.f988l0) {
            try {
                this.f983g0 = true;
                Dialog dialogH0 = h0(bundle);
                this.f985i0 = dialogH0;
                if (this.f981e0) {
                    int i3 = this.f978b0;
                    if (i3 == 1 || i3 == 2) {
                        dialogH0.requestWindowFeature(1);
                        contextK = k();
                        if (contextK instanceof Activity) {
                            this.f985i0.setOwnerActivity((Activity) contextK);
                        }
                        this.f985i0.setCancelable(this.f980d0);
                        this.f985i0.setOnCancelListener(this.Z);
                        this.f985i0.setOnDismissListener(this.f977a0);
                        this.f988l0 = true;
                    } else if (i3 == 3) {
                        Window window = dialogH0.getWindow();
                        if (window != null) {
                            window.addFlags(24);
                        }
                        dialogH0.requestWindowFeature(1);
                        contextK = k();
                        if (contextK instanceof Activity) {
                        }
                        this.f985i0.setCancelable(this.f980d0);
                        this.f985i0.setOnCancelListener(this.Z);
                        this.f985i0.setOnDismissListener(this.f977a0);
                        this.f988l0 = true;
                    } else {
                        contextK = k();
                        if (contextK instanceof Activity) {
                        }
                        this.f985i0.setCancelable(this.f980d0);
                        this.f985i0.setOnCancelListener(this.Z);
                        this.f985i0.setOnDismissListener(this.f977a0);
                        this.f988l0 = true;
                    }
                } else {
                    this.f985i0 = null;
                }
            } finally {
                this.f983g0 = false;
            }
        }
        if (a0.N(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.f985i0;
        return dialog != null ? layoutInflaterL.cloneInContext(dialog.getContext()) : layoutInflaterL;
    }

    @Override // androidx.fragment.app.m
    public void N(Bundle bundle) {
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i3 = this.f978b0;
        if (i3 != 0) {
            bundle.putInt("android:style", i3);
        }
        int i5 = this.f979c0;
        if (i5 != 0) {
            bundle.putInt("android:theme", i5);
        }
        boolean z4 = this.f980d0;
        if (!z4) {
            bundle.putBoolean("android:cancelable", z4);
        }
        boolean z5 = this.f981e0;
        if (!z5) {
            bundle.putBoolean("android:showsDialog", z5);
        }
        int i6 = this.f982f0;
        if (i6 != -1) {
            bundle.putInt("android:backStackId", i6);
        }
    }

    @Override // androidx.fragment.app.m
    public void O() {
        this.H = true;
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            this.f986j0 = false;
            dialog.show();
            View decorView = this.f985i0.getWindow().getDecorView();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // androidx.fragment.app.m
    public void P() {
        this.H = true;
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.m
    public void Q(Bundle bundle) {
        Bundle bundle2;
        this.H = true;
        if (this.f985i0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f985i0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.m
    public void R(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.R(layoutInflater, viewGroup, bundle);
        if (this.J != null || this.f985i0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f985i0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.m
    public androidx.activity.result.d d() {
        return new e(new m.a());
    }

    public final void g0(boolean z4, boolean z5) {
        if (this.f987k0) {
            return;
        }
        this.f987k0 = true;
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f985i0.dismiss();
            if (!z5) {
                if (Looper.myLooper() == this.X.getLooper()) {
                    onDismiss(this.f985i0);
                } else {
                    this.X.post(this.Y);
                }
            }
        }
        this.f986j0 = true;
        if (this.f982f0 >= 0) {
            a0 a0VarS = s();
            int i3 = this.f982f0;
            if (i3 < 0) {
                throw new IllegalArgumentException(androidx.activity.result.a.f("Bad id: ", i3));
            }
            a0VarS.A(a0VarS.new m(null, i3, 1), false);
            this.f982f0 = -1;
            return;
        }
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(s());
        a0 a0Var = this.f1008w;
        if (a0Var != null && a0Var != aVar.f858p) {
            StringBuilder sbL = androidx.activity.result.a.l("Cannot remove Fragment attached to a different FragmentManager. Fragment ");
            sbL.append(toString());
            sbL.append(" is already attached to a FragmentManager.");
            throw new IllegalStateException(sbL.toString());
        }
        aVar.b(new i0.a(3, this));
        if (z4) {
            aVar.d(true);
        } else {
            aVar.d(false);
        }
    }

    public Dialog h0(Bundle bundle) {
        if (a0.N(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(W(), this.f979c0);
    }

    public final Dialog i0() {
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            return dialog;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f986j0) {
            return;
        }
        if (a0.N(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        g0(true, true);
    }
}
