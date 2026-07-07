package d;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static u f2361d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f2363b;
    public final a c = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2365b;
    }

    public u(Context context, LocationManager locationManager) {
        this.f2362a = context;
        this.f2363b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f2363b.isProviderEnabled(str)) {
                return this.f2363b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e5) {
            Log.d("TwilightManager", "Failed to get last known location", e5);
            return null;
        }
    }
}
