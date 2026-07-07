package d1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import d1.o;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2442b = new Handler(Looper.getMainLooper(), new C0028a());
    public final Map<a1.h, b> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public o.a f2443d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ReferenceQueue<o<?>> f2444e;

    /* JADX INFO: renamed from: d1.a$a, reason: collision with other inner class name */
    public class C0028a implements Handler.Callback {
        public C0028a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            a.this.b((b) message.obj);
            return true;
        }
    }

    public static final class b extends WeakReference<o<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a1.h f2446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2447b;
        public t<?> c;

        public b(a1.h hVar, o<?> oVar, ReferenceQueue<? super o<?>> referenceQueue, boolean z4) {
            t<?> tVar;
            super(oVar, referenceQueue);
            Objects.requireNonNull(hVar, "Argument must not be null");
            this.f2446a = hVar;
            if (oVar.f2542f && z4) {
                tVar = oVar.l;
                Objects.requireNonNull(tVar, "Argument must not be null");
            } else {
                tVar = null;
            }
            this.c = tVar;
            this.f2447b = oVar.f2542f;
        }
    }

    public a(boolean z4) {
        this.f2441a = z4;
    }

    public void a(a1.h hVar, o<?> oVar) {
        if (this.f2444e == null) {
            this.f2444e = new ReferenceQueue<>();
            new Thread(new d1.b(this), "glide-active-resources").start();
        }
        b bVarPut = this.c.put(hVar, new b(hVar, oVar, this.f2444e, this.f2441a));
        if (bVarPut != null) {
            bVarPut.c = null;
            bVarPut.clear();
        }
    }

    public void b(b bVar) {
        t<?> tVar;
        x1.h.a();
        this.c.remove(bVar.f2446a);
        if (!bVar.f2447b || (tVar = bVar.c) == null) {
            return;
        }
        o<?> oVar = new o<>(tVar, true, false);
        a1.h hVar = bVar.f2446a;
        o.a aVar = this.f2443d;
        oVar.f2544i = hVar;
        oVar.f2543h = aVar;
        ((k) aVar).d(hVar, oVar);
    }
}
