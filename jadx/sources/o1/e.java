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
    public final z0.a f3491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f3492b;
    public final List<b> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f3493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e1.d f3494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3495f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h<Bitmap> f3496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f3499k;
    public Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public m<Bitmap> f3500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f3501n;

    public static class a extends u1.d<Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Handler f3502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f3503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f3504f;
        public Bitmap g;

        public a(Handler handler, int i3, long j3) {
            this.f3502d = handler;
            this.f3503e = i3;
            this.f3504f = j3;
        }

        @Override // u1.f
        public void a(Object obj, v1.b bVar) {
            this.g = (Bitmap) obj;
            this.f3502d.sendMessageAtTime(this.f3502d.obtainMessage(1, this), this.f3504f);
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
            e.this.f3493d.l((a) message.obj);
            return false;
        }
    }

    public e(x0.c cVar, z0.a aVar, int i3, int i5, m<Bitmap> mVar, Bitmap bitmap) {
        e1.d dVar = cVar.f4227f;
        Context baseContext = cVar.f4228h.getBaseContext();
        Objects.requireNonNull(baseContext, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        i iVarA = x0.c.b(baseContext).f4231k.a(baseContext);
        Context baseContext2 = cVar.f4228h.getBaseContext();
        Objects.requireNonNull(baseContext2, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        i iVarA2 = x0.c.b(baseContext2).f4231k.a(baseContext2);
        Objects.requireNonNull(iVarA2);
        h<Bitmap> hVar = new h<>(iVarA2.f4271a, iVarA2, Bitmap.class, iVarA2.f4272b);
        hVar.a(i.f4270k);
        hVar.a(new t1.d().e(j.f2485a).p(true).m(true).h(i3, i5));
        this.c = new ArrayList();
        this.f3493d = iVarA;
        Handler handler = new Handler(Looper.getMainLooper(), new c());
        this.f3494e = dVar;
        this.f3492b = handler;
        this.f3496h = hVar;
        this.f3491a = aVar;
        d(mVar, bitmap);
    }

    public Bitmap a() {
        a aVar = this.f3497i;
        return aVar != null ? aVar.g : this.l;
    }

    public final void b() {
        if (!this.f3495f || this.g) {
            return;
        }
        a aVar = this.f3501n;
        if (aVar != null) {
            this.f3501n = null;
            c(aVar);
            return;
        }
        this.g = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.f3491a.f());
        this.f3491a.d();
        this.f3499k = new a(this.f3492b, this.f3491a.a(), jUptimeMillis);
        h<Bitmap> hVar = this.f3496h;
        hVar.a(new t1.d().l(new w1.b(Double.valueOf(Math.random()))));
        hVar.f4266m = this.f3491a;
        hVar.f4267n = true;
        a aVar2 = this.f3499k;
        t1.d dVar = hVar.f4263i;
        t1.d dVarC = hVar.f4265k;
        if (dVar == dVarC) {
            dVarC = dVarC.clone();
        }
        hVar.c(aVar2, null, dVarC);
    }

    public void c(a aVar) {
        this.g = false;
        if (this.f3498j) {
            this.f3492b.obtainMessage(2, aVar).sendToTarget();
            return;
        }
        if (!this.f3495f) {
            this.f3501n = aVar;
            return;
        }
        if (aVar.g != null) {
            Bitmap bitmap = this.l;
            if (bitmap != null) {
                this.f3494e.e(bitmap);
                this.l = null;
            }
            a aVar2 = this.f3497i;
            this.f3497i = aVar;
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
                this.f3492b.obtainMessage(2, aVar2).sendToTarget();
            }
        }
        b();
    }

    public void d(m<Bitmap> mVar, Bitmap bitmap) {
        Objects.requireNonNull(mVar, "Argument must not be null");
        this.f3500m = mVar;
        Objects.requireNonNull(bitmap, "Argument must not be null");
        this.l = bitmap;
        h<Bitmap> hVar = this.f3496h;
        hVar.a(new t1.d().n(mVar, true));
        this.f3496h = hVar;
    }
}
