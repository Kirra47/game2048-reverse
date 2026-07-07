package d0;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f2417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2418b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2420e;

    @Deprecated
    public l(Uri uri, int i3, int i5, boolean z4, int i6) {
        Objects.requireNonNull(uri);
        this.f2417a = uri;
        this.f2418b = i3;
        this.c = i5;
        this.f2419d = z4;
        this.f2420e = i6;
    }
}
