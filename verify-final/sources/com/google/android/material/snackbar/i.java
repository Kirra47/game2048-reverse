package com.google.android.material.snackbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static i f2100e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2101a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2102b = new Handler(Looper.getMainLooper(), new a());
    public c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f2103d;

    public class a implements Handler.Callback {
        public a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            i iVar = i.this;
            c cVar = (c) message.obj;
            synchronized (iVar.f2101a) {
                if (iVar.c == cVar || iVar.f2103d == cVar) {
                    iVar.a(cVar, 2);
                }
            }
            return true;
        }
    }

    public interface b {
        void a();

        void b(int i3);
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WeakReference<b> f2105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2106b;
        public boolean c;

        public c(int i3, b bVar) {
            this.f2105a = new WeakReference<>(bVar);
            this.f2106b = i3;
        }
    }

    public static i b() {
        if (f2100e == null) {
            f2100e = new i();
        }
        return f2100e;
    }

    public final boolean a(c cVar, int i3) {
        b bVar = cVar.f2105a.get();
        if (bVar == null) {
            return false;
        }
        this.f2102b.removeCallbacksAndMessages(cVar);
        bVar.b(i3);
        return true;
    }

    public final boolean c(b bVar) {
        c cVar = this.c;
        if (cVar != null) {
            return bVar != null && cVar.f2105a.get() == bVar;
        }
        return false;
    }

    public final boolean d(b bVar) {
        c cVar = this.f2103d;
        if (cVar != null) {
            return bVar != null && cVar.f2105a.get() == bVar;
        }
        return false;
    }

    public void e(b bVar) {
        synchronized (this.f2101a) {
            if (c(bVar)) {
                c cVar = this.c;
                if (!cVar.c) {
                    cVar.c = true;
                    this.f2102b.removeCallbacksAndMessages(cVar);
                }
            }
        }
    }

    public void f(b bVar) {
        synchronized (this.f2101a) {
            if (c(bVar)) {
                c cVar = this.c;
                if (cVar.c) {
                    cVar.c = false;
                    g(cVar);
                }
            }
        }
    }

    public final void g(c cVar) {
        int i3 = cVar.f2106b;
        if (i3 == -2) {
            return;
        }
        if (i3 <= 0) {
            i3 = i3 == -1 ? 1500 : 2750;
        }
        this.f2102b.removeCallbacksAndMessages(cVar);
        Handler handler = this.f2102b;
        handler.sendMessageDelayed(Message.obtain(handler, 0, cVar), i3);
    }

    public final void h() {
        c cVar = this.f2103d;
        if (cVar != null) {
            this.c = cVar;
            this.f2103d = null;
            b bVar = cVar.f2105a.get();
            if (bVar != null) {
                bVar.a();
            } else {
                this.c = null;
            }
        }
    }
}
