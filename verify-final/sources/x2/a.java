package x2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import n.g;

/* JADX INFO: loaded from: classes.dex */
public class a extends l0.a {
    public static final Parcelable.Creator<a> CREATOR = new C0091a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g<String, Bundle> f4313h;

    /* JADX INFO: renamed from: x2.a$a, reason: collision with other inner class name */
    public static class C0091a implements Parcelable.ClassLoaderCreator<a> {
        @Override // android.os.Parcelable.Creator
        public Object createFromParcel(Parcel parcel) {
            return new a(parcel, null, null);
        }

        @Override // android.os.Parcelable.Creator
        public Object[] newArray(int i3) {
            return new a[i3];
        }

        @Override // android.os.Parcelable.ClassLoaderCreator
        public a createFromParcel(Parcel parcel, ClassLoader classLoader) {
            return new a(parcel, classLoader, null);
        }
    }

    public a(Parcel parcel, ClassLoader classLoader, C0091a c0091a) {
        super(parcel, classLoader);
        int i3 = parcel.readInt();
        String[] strArr = new String[i3];
        parcel.readStringArray(strArr);
        Bundle[] bundleArr = new Bundle[i3];
        parcel.readTypedArray(bundleArr, Bundle.CREATOR);
        this.f4313h = new g<>(i3);
        for (int i5 = 0; i5 < i3; i5++) {
            this.f4313h.put(strArr[i5], bundleArr[i5]);
        }
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ExtendableSavedState{");
        sbL.append(Integer.toHexString(System.identityHashCode(this)));
        sbL.append(" states=");
        sbL.append(this.f4313h);
        sbL.append("}");
        return sbL.toString();
    }

    @Override // l0.a, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.f3373f, i3);
        int i5 = this.f4313h.f3468h;
        parcel.writeInt(i5);
        String[] strArr = new String[i5];
        Bundle[] bundleArr = new Bundle[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            strArr[i6] = this.f4313h.h(i6);
            bundleArr[i6] = this.f4313h.l(i6);
        }
        parcel.writeStringArray(strArr);
        parcel.writeTypedArray(bundleArr, 0);
    }
}
