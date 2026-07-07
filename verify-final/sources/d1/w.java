package d1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2574b = new Handler(Looper.getMainLooper(), new a());

    public static final class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((t) message.obj).a();
            return true;
        }
    }

    public void a(t<?> tVar) {
        x1.h.a();
        if (this.f2573a) {
            this.f2574b.obtainMessage(1, tVar).sendToTarget();
            return;
        }
        this.f2573a = true;
        tVar.a();
        this.f2573a = false;
    }
}
