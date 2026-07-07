package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.i0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f893f;
    public final ArrayList<String> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f897k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CharSequence f899n;
    public final int o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final CharSequence f900p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final ArrayList<String> f901q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ArrayList<String> f902r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f903s;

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

    public b(Parcel parcel) {
        this.f893f = parcel.createIntArray();
        this.g = parcel.createStringArrayList();
        this.f894h = parcel.createIntArray();
        this.f895i = parcel.createIntArray();
        this.f896j = parcel.readInt();
        this.f897k = parcel.readString();
        this.l = parcel.readInt();
        this.f898m = parcel.readInt();
        this.f899n = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.o = parcel.readInt();
        this.f900p = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f901q = parcel.createStringArrayList();
        this.f902r = parcel.createStringArrayList();
        this.f903s = parcel.readInt() != 0;
    }

    public b(androidx.fragment.app.a aVar) {
        int size = aVar.f955a.size();
        this.f893f = new int[size * 5];
        if (!aVar.g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.g = new ArrayList<>(size);
        this.f894h = new int[size];
        this.f895i = new int[size];
        int i3 = 0;
        int i5 = 0;
        while (i3 < size) {
            i0.a aVar2 = aVar.f955a.get(i3);
            int i6 = i5 + 1;
            this.f893f[i5] = aVar2.f966a;
            ArrayList<String> arrayList = this.g;
            m mVar = aVar2.f967b;
            arrayList.add(mVar != null ? mVar.f999j : null);
            int[] iArr = this.f893f;
            int i7 = i6 + 1;
            iArr[i6] = aVar2.c;
            int i8 = i7 + 1;
            iArr[i7] = aVar2.f968d;
            int i9 = i8 + 1;
            iArr[i8] = aVar2.f969e;
            iArr[i9] = aVar2.f970f;
            this.f894h[i3] = aVar2.g.ordinal();
            this.f895i[i3] = aVar2.f971h.ordinal();
            i3++;
            i5 = i9 + 1;
        }
        this.f896j = aVar.f959f;
        this.f897k = aVar.f960h;
        this.l = aVar.f860r;
        this.f898m = aVar.f961i;
        this.f899n = aVar.f962j;
        this.o = aVar.f963k;
        this.f900p = aVar.l;
        this.f901q = aVar.f964m;
        this.f902r = aVar.f965n;
        this.f903s = aVar.o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeIntArray(this.f893f);
        parcel.writeStringList(this.g);
        parcel.writeIntArray(this.f894h);
        parcel.writeIntArray(this.f895i);
        parcel.writeInt(this.f896j);
        parcel.writeString(this.f897k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.f898m);
        TextUtils.writeToParcel(this.f899n, parcel, 0);
        parcel.writeInt(this.o);
        TextUtils.writeToParcel(this.f900p, parcel, 0);
        parcel.writeStringList(this.f901q);
        parcel.writeStringList(this.f902r);
        parcel.writeInt(this.f903s ? 1 : 0);
    }
}
