package d;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.magicalstory.game2048.R;
import g0.e;
import h.a;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class p extends Dialog implements i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j f2342f;
    public final e.a g;

    public class a implements e.a {
        public a() {
        }

        @Override // g0.e.a
        public boolean e(KeyEvent keyEvent) {
            return p.this.b(keyEvent);
        }
    }

    public p(Context context, int i3) {
        int i5;
        if (i3 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i5 = typedValue.resourceId;
        } else {
            i5 = i3;
        }
        super(context, i5);
        this.g = new a();
        j jVarA = a();
        if (i3 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i3 = typedValue2.resourceId;
        }
        jVarA.x(i3);
        jVarA.l(null);
    }

    public j a() {
        if (this.f2342f == null) {
            n.c<WeakReference<j>> cVar = j.f2290f;
            this.f2342f = new k(getContext(), getWindow(), this, this);
        }
        return this.f2342f;
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().c(view, layoutParams);
    }

    public boolean b(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        a().m();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return g0.e.b(this.g, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // d.i
    public h.a f(a.InterfaceC0049a interfaceC0049a) {
        return null;
    }

    @Override // android.app.Dialog
    public <T extends View> T findViewById(int i3) {
        return (T) a().e(i3);
    }

    @Override // d.i
    public void g(h.a aVar) {
    }

    @Override // d.i
    public void i(h.a aVar) {
    }

    @Override // android.app.Dialog
    public void invalidateOptionsMenu() {
        a().j();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        a().i();
        super.onCreate(bundle);
        a().l(bundle);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        a().r();
    }

    @Override // android.app.Dialog
    public void setContentView(int i3) {
        a().u(i3);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        a().v(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        a().w(view, layoutParams);
    }

    @Override // android.app.Dialog
    public void setTitle(int i3) {
        super.setTitle(i3);
        a().y(getContext().getString(i3));
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        a().y(charSequence);
    }
}
