package v0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f4072d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f4073e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4074f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4076i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4077j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4078k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new n.a(), new n.a(), new n.a());
    }

    public b(Parcel parcel, int i3, int i5, String str, n.a<String, Method> aVar, n.a<String, Method> aVar2, n.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f4072d = new SparseIntArray();
        this.f4076i = -1;
        this.f4077j = 0;
        this.f4078k = -1;
        this.f4073e = parcel;
        this.f4074f = i3;
        this.g = i5;
        this.f4077j = i3;
        this.f4075h = str;
    }

    @Override // v0.a
    public void a() {
        int i3 = this.f4076i;
        if (i3 >= 0) {
            int i5 = this.f4072d.get(i3);
            int iDataPosition = this.f4073e.dataPosition();
            this.f4073e.setDataPosition(i5);
            this.f4073e.writeInt(iDataPosition - i5);
            this.f4073e.setDataPosition(iDataPosition);
        }
    }

    @Override // v0.a
    public a b() {
        Parcel parcel = this.f4073e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f4077j;
        if (i3 == this.f4074f) {
            i3 = this.g;
        }
        return new b(parcel, iDataPosition, i3, this.f4075h + "  ", this.f4070a, this.f4071b, this.c);
    }

    @Override // v0.a
    public boolean f() {
        return this.f4073e.readInt() != 0;
    }

    @Override // v0.a
    public byte[] g() {
        int i3 = this.f4073e.readInt();
        if (i3 < 0) {
            return null;
        }
        byte[] bArr = new byte[i3];
        this.f4073e.readByteArray(bArr);
        return bArr;
    }

    @Override // v0.a
    public CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4073e);
    }

    @Override // v0.a
    public boolean i(int i3) {
        while (this.f4077j < this.g) {
            int i5 = this.f4078k;
            if (i5 == i3) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            this.f4073e.setDataPosition(this.f4077j);
            int i6 = this.f4073e.readInt();
            this.f4078k = this.f4073e.readInt();
            this.f4077j += i6;
        }
        return this.f4078k == i3;
    }

    @Override // v0.a
    public int j() {
        return this.f4073e.readInt();
    }

    @Override // v0.a
    public <T extends Parcelable> T l() {
        return (T) this.f4073e.readParcelable(b.class.getClassLoader());
    }

    @Override // v0.a
    public String n() {
        return this.f4073e.readString();
    }

    @Override // v0.a
    public void p(int i3) {
        a();
        this.f4076i = i3;
        this.f4072d.put(i3, this.f4073e.dataPosition());
        this.f4073e.writeInt(0);
        this.f4073e.writeInt(i3);
    }

    @Override // v0.a
    public void q(boolean z4) {
        this.f4073e.writeInt(z4 ? 1 : 0);
    }

    @Override // v0.a
    public void r(byte[] bArr) {
        if (bArr == null) {
            this.f4073e.writeInt(-1);
        } else {
            this.f4073e.writeInt(bArr.length);
            this.f4073e.writeByteArray(bArr);
        }
    }

    @Override // v0.a
    public void s(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4073e, 0);
    }

    @Override // v0.a
    public void t(int i3) {
        this.f4073e.writeInt(i3);
    }

    @Override // v0.a
    public void u(Parcelable parcelable) {
        this.f4073e.writeParcelable(parcelable, 0);
    }

    @Override // v0.a
    public void v(String str) {
        this.f4073e.writeString(str);
    }
}
