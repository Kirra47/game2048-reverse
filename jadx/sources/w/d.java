package w;

import android.util.Log;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4198f;
    public final /* synthetic */ Object g;

    public d(Object obj, Object obj2) {
        this.f4198f = obj;
        this.g = obj2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Method method = c.f4188d;
            if (method != null) {
                method.invoke(this.f4198f, this.g, Boolean.FALSE, "AppCompat recreation");
            } else {
                c.f4189e.invoke(this.f4198f, this.g, Boolean.FALSE);
            }
        } catch (RuntimeException e5) {
            if (e5.getClass() == RuntimeException.class && e5.getMessage() != null && e5.getMessage().startsWith("Unable to stop")) {
                throw e5;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
        }
    }
}
