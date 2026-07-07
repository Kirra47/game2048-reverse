package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class f0 implements Parcelable {
    public static final Parcelable.Creator<f0> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f931f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f932h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f933i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f934j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f935k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f936m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f937n;
    public final Bundle o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f939q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Bundle f940r;

    public class a implements Parcelable.Creator<f0> {
        @Override // android.os.Parcelable.Creator
        public f0 createFromParcel(Parcel parcel) {
            return new f0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public f0[] newArray(int i3) {
            return new f0[i3];
        }
    }

    public f0(Parcel parcel) {
        this.f931f = parcel.readString();
        this.g = parcel.readString();
        this.f932h = parcel.readInt() != 0;
        this.f933i = parcel.readInt();
        this.f934j = parcel.readInt();
        this.f935k = parcel.readString();
        this.l = parcel.readInt() != 0;
        this.f936m = parcel.readInt() != 0;
        this.f937n = parcel.readInt() != 0;
        this.o = parcel.readBundle();
        this.f938p = parcel.readInt() != 0;
        this.f940r = parcel.readBundle();
        this.f939q = parcel.readInt();
    }

    public f0(m mVar) {
        this.f931f = mVar.getClass().getName();
        this.g = mVar.f999j;
        this.f932h = mVar.f1005r;
        this.f933i = mVar.A;
        this.f934j = mVar.B;
        this.f935k = mVar.C;
        this.l = mVar.F;
        this.f936m = mVar.f1004q;
        this.f937n = mVar.E;
        this.o = mVar.f1000k;
        this.f938p = mVar.D;
        this.f939q = mVar.Q.ordinal();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f931f);
        sb.append(" (");
        sb.append(this.g);
        sb.append(")}:");
        if (this.f932h) {
            sb.append(" fromLayout");
        }
        if (this.f934j != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f934j));
        }
        String str = this.f935k;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f935k);
        }
        if (this.l) {
            sb.append(" retainInstance");
        }
        if (this.f936m) {
            sb.append(" removing");
        }
        if (this.f937n) {
            sb.append(" detached");
        }
        if (this.f938p) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f931f);
        parcel.writeString(this.g);
        parcel.writeInt(this.f932h ? 1 : 0);
        parcel.writeInt(this.f933i);
        parcel.writeInt(this.f934j);
        parcel.writeString(this.f935k);
        parcel.writeInt(this.l ? 1 : 0);
        parcel.writeInt(this.f936m ? 1 : 0);
        parcel.writeInt(this.f937n ? 1 : 0);
        parcel.writeBundle(this.o);
        parcel.writeInt(this.f938p ? 1 : 0);
        parcel.writeBundle(this.f940r);
        parcel.writeInt(this.f939q);
    }
}
