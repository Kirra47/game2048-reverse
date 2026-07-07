package p;

/* JADX INFO: loaded from: classes.dex */
public class e implements f0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3548b;
    public int c;

    public e(int i3, int i5) {
        this.f3547a = i5;
        if (i5 != 1) {
            if (i3 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f3548b = new Object[i3];
        } else {
            if (i3 <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f3548b = new Object[i3];
        }
    }

    @Override // f0.c
    public boolean a(Object obj) {
        switch (this.f3547a) {
            case 0:
                int i3 = this.c;
                Object[] objArr = this.f3548b;
                if (i3 >= objArr.length) {
                    return false;
                }
                objArr[i3] = obj;
                this.c = i3 + 1;
                return true;
            default:
                if (c(obj)) {
                    throw new IllegalStateException("Already in the pool!");
                }
                int i5 = this.c;
                Object[] objArr2 = this.f3548b;
                if (i5 >= objArr2.length) {
                    return false;
                }
                objArr2[i5] = obj;
                this.c = i5 + 1;
                return true;
        }
    }

    @Override // f0.c
    public Object b() {
        switch (this.f3547a) {
            case 0:
                int i3 = this.c;
                if (i3 <= 0) {
                    return null;
                }
                int i5 = i3 - 1;
                Object[] objArr = this.f3548b;
                Object obj = objArr[i5];
                objArr[i5] = null;
                this.c = i5;
                return obj;
            default:
                int i6 = this.c;
                if (i6 <= 0) {
                    return null;
                }
                int i7 = i6 - 1;
                Object[] objArr2 = this.f3548b;
                Object obj2 = objArr2[i7];
                objArr2[i7] = null;
                this.c = i7;
                return obj2;
        }
    }

    public boolean c(Object obj) {
        for (int i3 = 0; i3 < this.c; i3++) {
            if (this.f3548b[i3] == obj) {
                return true;
            }
        }
        return false;
    }
}
