package v0;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f4086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f4087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4088f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f4091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4092k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new n.a(), new n.a(), new n.a());
    }

    public b(Parcel parcel, int i3, int i5, String str, n.a<String, Method> aVar, n.a<String, Method> aVar2, n.a<String, Class> aVar3) {
        super(aVar, aVar2, aVar3);
        this.f4086d = new SparseIntArray();
        this.f4090i = -1;
        this.f4091j = 0;
        this.f4092k = -1;
        this.f4087e = parcel;
        this.f4088f = i3;
        this.g = i5;
        this.f4091j = i3;
        this.f4089h = str;
    }

    @Override // v0.a
    public void a() {
        int i3 = this.f4090i;
        if (i3 >= 0) {
            int i5 = this.f4086d.get(i3);
            int iDataPosition = this.f4087e.dataPosition();
            this.f4087e.setDataPosition(i5);
            this.f4087e.writeInt(iDataPosition - i5);
            this.f4087e.setDataPosition(iDataPosition);
        }
    }

    @Override // v0.a
    public a b() {
        Parcel parcel = this.f4087e;
        int iDataPosition = parcel.dataPosition();
        int i3 = this.f4091j;
        if (i3 == this.f4088f) {
            i3 = this.g;
        }
        return new b(parcel, iDataPosition, i3, this.f4089h + "  ", this.f4084a, this.f4085b, this.c);
    }

    @Override // v0.a
    public boolean f() {
        return this.f4087e.readInt() != 0;
    }

    @Override // v0.a
    public byte[] g() {
        int i3 = this.f4087e.readInt();
        if (i3 < 0) {
            return null;
        }
        byte[] bArr = new byte[i3];
        this.f4087e.readByteArray(bArr);
        return bArr;
    }

    @Override // v0.a
    public CharSequence h() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f4087e);
    }

    @Override // v0.a
    public boolean i(int i3) {
        while (this.f4091j < this.g) {
            int i5 = this.f4092k;
            if (i5 == i3) {
                return true;
            }
            if (String.valueOf(i5).compareTo(String.valueOf(i3)) > 0) {
                return false;
            }
            this.f4087e.setDataPosition(this.f4091j);
            int i6 = this.f4087e.readInt();
            this.f4092k = this.f4087e.readInt();
            this.f4091j += i6;
        }
        return this.f4092k == i3;
    }

    @Override // v0.a
    public int j() {
        return this.f4087e.readInt();
    }

    @Override // v0.a
    public <T extends Parcelable> T l() {
        return (T) this.f4087e.readParcelable(b.class.getClassLoader());
    }

    @Override // v0.a
    public String n() {
        return this.f4087e.readString();
    }

    @Override // v0.a
    public void p(int i3) {
        a();
        this.f4090i = i3;
        this.f4086d.put(i3, this.f4087e.dataPosition());
        this.f4087e.writeInt(0);
        this.f4087e.writeInt(i3);
    }

    @Override // v0.a
    public void q(boolean z4) {
        this.f4087e.writeInt(z4 ? 1 : 0);
    }

    @Override // v0.a
    public void r(byte[] bArr) {
        if (bArr == null) {
            this.f4087e.writeInt(-1);
        } else {
            this.f4087e.writeInt(bArr.length);
            this.f4087e.writeByteArray(bArr);
        }
    }

    @Override // v0.a
    public void s(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f4087e, 0);
    }

    @Override // v0.a
    public void t(int i3) {
        this.f4087e.writeInt(i3);
    }

    @Override // v0.a
    public void u(Parcelable parcelable) {
        this.f4087e.writeParcelable(parcelable, 0);
    }

    @Override // v0.a
    public void v(String str) {
        this.f4087e.writeString(str);
    }
}
