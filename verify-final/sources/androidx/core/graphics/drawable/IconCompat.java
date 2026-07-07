package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f831k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f833b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f839j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f832a = -1;
    public byte[] c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Parcelable f834d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f835e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f836f = 0;
    public ColorStateList g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f837h = f831k;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f838i = null;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String str;
        int height;
        int iIntValue;
        int i3;
        if (this.f832a == -1) {
            return String.valueOf(this.f833b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        switch (this.f832a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb.append(str);
        switch (this.f832a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f833b).getWidth());
                sb.append("x");
                height = ((Bitmap) this.f833b).getHeight();
                sb.append(height);
                if (this.g != null) {
                    sb.append(" tint=");
                    sb.append(this.g);
                }
                if (this.f837h != f831k) {
                    sb.append(" mode=");
                    sb.append(this.f837h);
                }
                sb.append(")");
                return sb.toString();
            case 2:
                sb.append(" pkg=");
                sb.append(this.f839j);
                sb.append(" id=");
                Object[] objArr = new Object[1];
                int i5 = this.f832a;
                if (i5 == -1 && (i3 = Build.VERSION.SDK_INT) >= 23) {
                    Icon icon = (Icon) this.f833b;
                    if (i3 >= 28) {
                        iIntValue = icon.getResId();
                    } else {
                        try {
                            iIntValue = ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e5) {
                            Log.e("IconCompat", "Unable to get icon resource", e5);
                            iIntValue = 0;
                        }
                    }
                    break;
                } else {
                    if (i5 != 2) {
                        throw new IllegalStateException("called getResId() on " + this);
                    }
                    iIntValue = this.f835e;
                }
                objArr[0] = Integer.valueOf(iIntValue);
                sb.append(String.format("0x%08x", objArr));
                if (this.g != null) {
                }
                if (this.f837h != f831k) {
                }
                sb.append(")");
                return sb.toString();
            case 3:
                sb.append(" len=");
                sb.append(this.f835e);
                if (this.f836f != 0) {
                    sb.append(" off=");
                    height = this.f836f;
                    sb.append(height);
                }
                if (this.g != null) {
                }
                if (this.f837h != f831k) {
                }
                sb.append(")");
                return sb.toString();
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f833b);
                if (this.g != null) {
                }
                if (this.f837h != f831k) {
                }
                sb.append(")");
                return sb.toString();
            default:
                if (this.g != null) {
                }
                if (this.f837h != f831k) {
                }
                sb.append(")");
                return sb.toString();
        }
    }
}
