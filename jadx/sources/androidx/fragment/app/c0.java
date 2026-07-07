package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.a0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class c0 implements Parcelable {
    public static final Parcelable.Creator<c0> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList<f0> f912f;
    public ArrayList<String> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b[] f913h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f914i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f915j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<String> f916k;
    public ArrayList<Bundle> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<a0.k> f917m;

    public class a implements Parcelable.Creator<c0> {
        @Override // android.os.Parcelable.Creator
        public c0 createFromParcel(Parcel parcel) {
            return new c0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public c0[] newArray(int i3) {
            return new c0[i3];
        }
    }

    public c0() {
        this.f915j = null;
        this.f916k = new ArrayList<>();
        this.l = new ArrayList<>();
    }

    public c0(Parcel parcel) {
        this.f915j = null;
        this.f916k = new ArrayList<>();
        this.l = new ArrayList<>();
        this.f912f = parcel.createTypedArrayList(f0.CREATOR);
        this.g = parcel.createStringArrayList();
        this.f913h = (b[]) parcel.createTypedArray(b.CREATOR);
        this.f914i = parcel.readInt();
        this.f915j = parcel.readString();
        this.f916k = parcel.createStringArrayList();
        this.l = parcel.createTypedArrayList(Bundle.CREATOR);
        this.f917m = parcel.createTypedArrayList(a0.k.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeTypedList(this.f912f);
        parcel.writeStringList(this.g);
        parcel.writeTypedArray(this.f913h, i3);
        parcel.writeInt(this.f914i);
        parcel.writeString(this.f915j);
        parcel.writeStringList(this.f916k);
        parcel.writeTypedList(this.l);
        parcel.writeTypedList(this.f917m);
    }
}
