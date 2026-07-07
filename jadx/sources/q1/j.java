package q1;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.a0;
import androidx.fragment.app.p;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class j implements Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f3669f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile x0.i f3670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<FragmentManager, i> f3671b = new HashMap();
    public final Map<a0, m> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f3672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f3673e;

    public class a implements b {
    }

    public interface b {
    }

    public j(b bVar) {
        new Bundle();
        this.f3673e = bVar == null ? f3669f : bVar;
        this.f3672d = new Handler(Looper.getMainLooper(), this);
    }

    public x0.i a(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (x1.h.h() && !(context instanceof Application)) {
            if (context instanceof p) {
                return b((p) context);
            }
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (x1.h.g()) {
                    return a(activity.getApplicationContext());
                }
                if (activity.isDestroyed()) {
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                }
                i iVarC = c(activity.getFragmentManager(), null);
                x0.i iVar = iVarC.f3665i;
                if (iVar != null) {
                    return iVar;
                }
                x0.c cVarB = x0.c.b(activity);
                b bVar = this.f3673e;
                q1.a aVar = iVarC.f3663f;
                k kVar = iVarC.g;
                Objects.requireNonNull((a) bVar);
                x0.i iVar2 = new x0.i(cVarB, aVar, kVar, activity);
                iVarC.f3665i = iVar2;
                return iVar2;
            }
            if (context instanceof ContextWrapper) {
                return a(((ContextWrapper) context).getBaseContext());
            }
        }
        if (this.f3670a == null) {
            synchronized (this) {
                if (this.f3670a == null) {
                    x0.c cVarB2 = x0.c.b(context.getApplicationContext());
                    b bVar2 = this.f3673e;
                    s.d dVar = new s.d();
                    v2.e eVar = new v2.e();
                    Context applicationContext = context.getApplicationContext();
                    Objects.requireNonNull((a) bVar2);
                    this.f3670a = new x0.i(cVarB2, dVar, eVar, applicationContext);
                }
            }
        }
        return this.f3670a;
    }

    public x0.i b(p pVar) {
        if (x1.h.g()) {
            return a(pVar.getApplicationContext());
        }
        if (pVar.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        m mVarD = d(pVar.m(), null);
        x0.i iVar = mVarD.f3677b0;
        if (iVar != null) {
            return iVar;
        }
        x0.c cVarB = x0.c.b(pVar);
        b bVar = this.f3673e;
        q1.a aVar = mVarD.X;
        k kVar = mVarD.Y;
        Objects.requireNonNull((a) bVar);
        x0.i iVar2 = new x0.i(cVarB, aVar, kVar, pVar);
        mVarD.f3677b0 = iVar2;
        return iVar2;
    }

    public i c(FragmentManager fragmentManager, Fragment fragment) {
        i iVar = (i) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (iVar == null && (iVar = this.f3671b.get(fragmentManager)) == null) {
            iVar = new i();
            iVar.f3667k = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                iVar.a(fragment.getActivity());
            }
            this.f3671b.put(fragmentManager, iVar);
            fragmentManager.beginTransaction().add(iVar, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f3672d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return iVar;
    }

    public m d(a0 a0Var, androidx.fragment.app.m mVar) {
        m mVar2 = (m) a0Var.I("com.bumptech.glide.manager");
        if (mVar2 == null && (mVar2 = this.c.get(a0Var)) == null) {
            mVar2 = new m();
            mVar2.f3678c0 = mVar;
            if (mVar != null && mVar.g() != null) {
                mVar2.g0(mVar.g());
            }
            this.c.put(a0Var, mVar2);
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(a0Var);
            aVar.e(0, mVar2, "com.bumptech.glide.manager", 1);
            aVar.d(true);
            this.f3672d.obtainMessage(2, a0Var).sendToTarget();
        }
        return mVar2;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Object obj;
        Map map;
        Object obj2;
        int i3 = message.what;
        Object objRemove = null;
        boolean z4 = true;
        if (i3 == 1) {
            obj = (FragmentManager) message.obj;
            map = this.f3671b;
        } else {
            if (i3 != 2) {
                z4 = false;
                obj2 = null;
                if (z4 && objRemove == null && Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
                }
                return z4;
            }
            obj = (a0) message.obj;
            map = this.c;
        }
        Object obj3 = obj;
        objRemove = map.remove(obj);
        obj2 = obj3;
        if (z4) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z4;
    }
}
