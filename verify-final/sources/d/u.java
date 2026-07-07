package d;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static u f2375d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LocationManager f2377b;
    public final a c = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f2378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f2379b;
    }

    public u(Context context, LocationManager locationManager) {
        this.f2376a = context;
        this.f2377b = locationManager;
    }

    public final Location a(String str) {
        try {
            if (this.f2377b.isProviderEnabled(str)) {
                return this.f2377b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e5) {
            Log.d("TwilightManager", "Failed to get last known location", e5);
            return null;
        }
    }
}
