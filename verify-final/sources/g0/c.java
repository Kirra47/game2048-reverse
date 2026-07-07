package g0;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipData f2925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2926b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f2927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f2928e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ClipData f2929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2930b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Uri f2931d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Bundle f2932e;

        public a(ClipData clipData, int i3) {
            this.f2929a = clipData;
            this.f2930b = i3;
        }
    }

    public c(a aVar) {
        ClipData clipData = aVar.f2929a;
        Objects.requireNonNull(clipData);
        this.f2925a = clipData;
        int i3 = aVar.f2930b;
        if (i3 < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", "source", 0, 3));
        }
        if (i3 > 3) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", "source", 0, 3));
        }
        this.f2926b = i3;
        int i5 = aVar.c;
        if ((i5 & 1) == i5) {
            this.c = i5;
            this.f2927d = aVar.f2931d;
            this.f2928e = aVar.f2932e;
        } else {
            StringBuilder sbL = androidx.activity.result.a.l("Requested flags 0x");
            sbL.append(Integer.toHexString(i5));
            sbL.append(", but only 0x");
            sbL.append(Integer.toHexString(1));
            sbL.append(" are allowed");
            throw new IllegalArgumentException(sbL.toString());
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ContentInfoCompat{clip=");
        sbL.append(this.f2925a);
        sbL.append(", source=");
        int i3 = this.f2926b;
        sbL.append(i3 != 0 ? i3 != 1 ? i3 != 2 ? i3 != 3 ? String.valueOf(i3) : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP");
        sbL.append(", flags=");
        int i5 = this.c;
        sbL.append((i5 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i5));
        sbL.append(", linkUri=");
        sbL.append(this.f2927d);
        sbL.append(", extras=");
        sbL.append(this.f2928e);
        sbL.append("}");
        return sbL.toString();
    }
}
