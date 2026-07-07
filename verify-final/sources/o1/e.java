package o1;

import a1.m;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import d1.j;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import x0.h;
import x0.i;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0.a f3505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3506b;
    public final List<b> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f3507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e1.d f3508e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3509f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h<Bitmap> f3510h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3512j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f3513k;
    public Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m<Bitmap> f3514m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f3515n;

    public static class a extends u1.d<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Handler f3516d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3517e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f3518f;
        public Bitmap g;

        public a(Handler handler, int i3, long j3) {
            this.f3516d = handler;
            this.f3517e = i3;
            this.f3518f = j3;
        }

        @Override // u1.f
        public void a(Object obj, v1.b bVar) {
            this.g = (Bitmap) obj;
            this.f3516d.sendMessageAtTime(this.f3516d.obtainMessage(1, this), this.f3518f);
        }
    }

    public interface b {
        void a();
    }

    public class c implements Handler.Callback {
        public c() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 1) {
                e.this.c((a) message.obj);
                return true;
            }
            if (i3 != 2) {
                return false;
            }
            e.this.f3507d.l((a) message.obj);
            return false;
        }
    }

    public e(x0.c cVar, z0.a aVar, int i3, int i5, m<Bitmap> mVar, Bitmap bitmap) {
        e1.d dVar = cVar.f4241f;
        Context baseContext = cVar.f4242h.getBaseContext();
        Objects.requireNonNull(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        i iVarA = x0.c.b(baseContext).f4245k.a(baseContext);
        Context baseContext2 = cVar.f4242h.getBaseContext();
        Objects.requireNonNull(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        i iVarA2 = x0.c.b(baseContext2).f4245k.a(baseContext2);
        Objects.requireNonNull(iVarA2);
        h<Bitmap> hVar = new h<>(iVarA2.f4285a, iVarA2, Bitmap.class, iVarA2.f4286b);
        hVar.a(i.f4284k);
        hVar.a(new t1.d().e(j.f2499a).p(true).m(true).h(i3, i5));
        this.c = new ArrayList();
        this.f3507d = iVarA;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f3508e = dVar;
        this.f3506b = handler;
        this.f3510h = hVar;
        this.f3505a = aVar;
        d(mVar, bitmap);
    }

    public Bitmap a() {
        a aVar = this.f3511i;
        return aVar != null ? aVar.g : this.l;
    }

    public final void b() {
        if (!this.f3509f || this.g) {
            return;
        }
        a aVar = this.f3515n;
        if (aVar != null) {
            this.f3515n = null;
            c(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f3505a.f());
        this.f3505a.d();
        this.f3513k = new a(this.f3506b, this.f3505a.a(), jUptimeMillis);
        h<Bitmap> hVar = this.f3510h;
        hVar.a(new t1.d().l(new w1.b(Double.valueOf(Math.random()))));
        hVar.f4280m = this.f3505a;
        hVar.f4281n = true;
        a aVar2 = this.f3513k;
        t1.d dVar = hVar.f4277i;
        t1.d dVarC = hVar.f4279k;
        if (dVar == dVarC) {
            dVarC = dVarC.clone();
        }
        hVar.c(aVar2, null, dVarC);
    }

    public void c(a aVar) {
        this.g = false;
        if (this.f3512j) {
            this.f3506b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f3509f) {
            this.f3515n = aVar;
            return;
        }
        if (aVar.g != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.f3508e.e(bitmap);
                this.l = null;
            }
            a aVar2 = this.f3511i;
            this.f3511i = aVar;
            int size = this.c.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    this.c.get(size).a();
                }
            }
            if (aVar2 != null) {
                this.f3506b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        b();
    }

    public void d(m<Bitmap> mVar, Bitmap bitmap) {
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.f3514m = mVar;
        Objects.requireNonNull(bitmap, "Argument must not be null");
        this.l = bitmap;
        h<Bitmap> hVar = this.f3510h;
        hVar.a(new t1.d().n(mVar, true));
        this.f3510h = hVar;
    }
}
