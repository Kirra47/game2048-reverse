package d0;

import android.net.Uri;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f2431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2432b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2434e;

    @Deprecated
    public l(Uri uri, int i3, int i5, boolean z4, int i6) {
        Objects.requireNonNull(uri);
        this.f2431a = uri;
        this.f2432b = i3;
        this.c = i5;
        this.f2433d = z4;
        this.f2434e = i6;
    }
}
