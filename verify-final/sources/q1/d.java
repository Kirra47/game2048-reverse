package q1;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import java.util.ArrayList;
import java.util.Objects;
import q1.b;
import x0.i;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b.a f3673b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BroadcastReceiver f3675e = new a();

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            d dVar = d.this;
            boolean z4 = dVar.c;
            dVar.c = dVar.l(context);
            if (z4 != d.this.c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    StringBuilder sbL = androidx.activity.result.a.l("connectivity changed, isConnected: ");
                    sbL.append(d.this.c);
                    Log.d("ConnectivityMonitor", sbL.toString());
                }
                d dVar2 = d.this;
                b.a aVar = dVar2.f3673b;
                boolean z5 = dVar2.c;
                i.c cVar = (i.c) aVar;
                Objects.requireNonNull(cVar);
                if (z5) {
                    l lVar = cVar.f4295a;
                    for (t1.a aVar2 : (ArrayList) x1.h.e(lVar.f3688a)) {
                        if (!aVar2.e() && !aVar2.b()) {
                            aVar2.c();
                            if (lVar.c) {
                                lVar.f3689b.add(aVar2);
                            } else {
                                aVar2.d();
                            }
                        }
                    }
                }
            }
        }
    }

    public d(Context context, b.a aVar) {
        this.f3672a = context.getApplicationContext();
        this.f3673b = aVar;
    }

    @Override // q1.g
    public void f() {
        if (this.f3674d) {
            this.f3672a.unregisterReceiver(this.f3675e);
            this.f3674d = false;
        }
    }

    @Override // q1.g
    public void j() {
        if (this.f3674d) {
            return;
        }
        this.c = l(this.f3672a);
        try {
            this.f3672a.registerReceiver(this.f3675e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f3674d = true;
        } catch (SecurityException e5) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register", e5);
            }
        }
    }

    @Override // q1.g
    public void k() {
    }

    @SuppressLint({"MissingPermission"})
    public boolean l(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Objects.requireNonNull(connectivityManager, "Argument must not be null");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (RuntimeException e5) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e5);
            }
            return true;
        }
    }
}
