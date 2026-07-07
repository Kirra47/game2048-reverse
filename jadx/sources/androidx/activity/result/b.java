package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f95f;
    public final Intent g;

    public class a implements Parcelable.Creator<b> {
        @Override // android.os.Parcelable.Creator
        public b createFromParcel(Parcel parcel) {
            return new b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public b[] newArray(int i3) {
            return new b[i3];
        }
    }

    public b(int i3, Intent intent) {
        this.f95f = i3;
        this.g = intent;
    }

    public b(Parcel parcel) {
        this.f95f = parcel.readInt();
        this.g = parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("ActivityResult{resultCode=");
        int i3 = this.f95f;
        sbL.append(i3 != -1 ? i3 != 0 ? String.valueOf(i3) : "RESULT_CANCELED" : "RESULT_OK");
        sbL.append(", data=");
        sbL.append(this.g);
        sbL.append('}');
        return sbL.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f95f);
        parcel.writeInt(this.g == null ? 0 : 1);
        Intent intent = this.g;
        if (intent != null) {
            intent.writeToParcel(parcel, i3);
        }
    }
}
