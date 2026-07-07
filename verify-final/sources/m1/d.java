package m1;

import a1.j;
import a1.k;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import d1.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements k<Uri, Drawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3427a;

    public d(Context context) {
        this.f3427a = context.getApplicationContext();
    }

    @Override // a1.k
    public /* bridge */ /* synthetic */ t<Drawable> a(Uri uri, int i3, int i5, j jVar) {
        return c(uri);
    }

    @Override // a1.k
    public boolean b(Uri uri, j jVar) {
        return uri.getScheme().equals("android.resource");
    }

    public t c(Uri uri) {
        Integer numValueOf;
        Context contextCreatePackageContext;
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            String authority = uri.getAuthority();
            numValueOf = Integer.valueOf(this.f3427a.getResources().getIdentifier(pathSegments.get(1), pathSegments.get(0), authority));
        } else if (pathSegments.size() == 1) {
            try {
                numValueOf = Integer.valueOf(pathSegments.get(0));
            } catch (NumberFormatException unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
        }
        if (numValueOf.intValue() == 0) {
            throw new IllegalArgumentException("Failed to obtain resource id for: " + uri);
        }
        int iIntValue = numValueOf.intValue();
        String authority2 = uri.getAuthority();
        if (authority2.equals(this.f3427a.getPackageName())) {
            contextCreatePackageContext = this.f3427a;
        } else {
            try {
                contextCreatePackageContext = this.f3427a.createPackageContext(authority2, 0);
            } catch (PackageManager.NameNotFoundException e5) {
                throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e5);
            }
        }
        Drawable drawableA = a.a(contextCreatePackageContext, iIntValue, null);
        if (drawableA != null) {
            return new c(drawableA, 0);
        }
        return null;
    }
}
