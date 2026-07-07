package q1;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.p;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class m extends androidx.fragment.app.m {
    public final q1.a X;
    public final k Y;
    public final Set<m> Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public m f3690a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public x0.i f3691b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public androidx.fragment.app.m f3692c0;

    public class a implements k {
        public a() {
        }

        public String toString() {
            return super.toString() + "{fragment=" + m.this + "}";
        }
    }

    public m() {
        q1.a aVar = new q1.a();
        this.Y = new a();
        this.Z = new HashSet();
        this.X = aVar;
    }

    @Override // androidx.fragment.app.m
    public void F(Context context) {
        super.F(context);
        try {
            g0(g());
        } catch (IllegalStateException e5) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root", e5);
            }
        }
    }

    @Override // androidx.fragment.app.m
    public void I() {
        this.H = true;
        this.X.a();
        h0();
    }

    @Override // androidx.fragment.app.m
    public void K() {
        this.H = true;
        this.f3692c0 = null;
        h0();
    }

    @Override // androidx.fragment.app.m
    public void O() {
        this.H = true;
        this.X.b();
    }

    @Override // androidx.fragment.app.m
    public void P() {
        this.H = true;
        this.X.c();
    }

    public final void g0(p pVar) {
        h0();
        m mVarD = x0.c.b(pVar).f4245k.d(pVar.m(), null);
        this.f3690a0 = mVarD;
        if (equals(mVarD)) {
            return;
        }
        this.f3690a0.Z.add(this);
    }

    public final void h0() {
        m mVar = this.f3690a0;
        if (mVar != null) {
            mVar.Z.remove(this);
            this.f3690a0 = null;
        }
    }

    @Override // androidx.fragment.app.m
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("{parent=");
        androidx.fragment.app.m mVar = this.f1011z;
        if (mVar == null) {
            mVar = this.f3692c0;
        }
        sb.append(mVar);
        sb.append("}");
        return sb.toString();
    }
}
