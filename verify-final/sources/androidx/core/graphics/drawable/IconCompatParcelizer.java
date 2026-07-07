package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import java.nio.charset.Charset;
import java.util.Objects;
import v0.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        iconCompat.f832a = aVar.k(iconCompat.f832a, 1);
        byte[] bArrG = iconCompat.c;
        if (aVar.i(2)) {
            bArrG = aVar.g();
        }
        iconCompat.c = bArrG;
        iconCompat.f834d = aVar.m(iconCompat.f834d, 3);
        iconCompat.f835e = aVar.k(iconCompat.f835e, 4);
        iconCompat.f836f = aVar.k(iconCompat.f836f, 5);
        iconCompat.g = (ColorStateList) aVar.m(iconCompat.g, 6);
        String strN = iconCompat.f838i;
        if (aVar.i(7)) {
            strN = aVar.n();
        }
        iconCompat.f838i = strN;
        String strN2 = iconCompat.f839j;
        if (aVar.i(8)) {
            strN2 = aVar.n();
        }
        iconCompat.f839j = strN2;
        iconCompat.f837h = PorterDuff.Mode.valueOf(iconCompat.f838i);
        switch (iconCompat.f832a) {
            case -1:
                parcelable = iconCompat.f834d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f833b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.f834d;
                if (parcelable != null) {
                    iconCompat.f833b = parcelable;
                } else {
                    byte[] bArr = iconCompat.c;
                    iconCompat.f833b = bArr;
                    iconCompat.f832a = 3;
                    iconCompat.f835e = 0;
                    iconCompat.f836f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.f833b = str;
                if (iconCompat.f832a == 2 && iconCompat.f839j == null) {
                    iconCompat.f839j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f833b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        Objects.requireNonNull(aVar);
        iconCompat.f838i = iconCompat.f837h.name();
        switch (iconCompat.f832a) {
            case -1:
            case 1:
            case 5:
                iconCompat.f834d = (Parcelable) iconCompat.f833b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.f833b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.f833b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.f833b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i3 = iconCompat.f832a;
        if (-1 != i3) {
            aVar.p(1);
            aVar.t(i3);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            aVar.p(2);
            aVar.r(bArr);
        }
        Parcelable parcelable = iconCompat.f834d;
        if (parcelable != null) {
            aVar.p(3);
            aVar.u(parcelable);
        }
        int i5 = iconCompat.f835e;
        if (i5 != 0) {
            aVar.p(4);
            aVar.t(i5);
        }
        int i6 = iconCompat.f836f;
        if (i6 != 0) {
            aVar.p(5);
            aVar.t(i6);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            aVar.p(6);
            aVar.u(colorStateList);
        }
        String str = iconCompat.f838i;
        if (str != null) {
            aVar.p(7);
            aVar.v(str);
        }
        String str2 = iconCompat.f839j;
        if (str2 != null) {
            aVar.p(8);
            aVar.v(str2);
        }
    }
}
