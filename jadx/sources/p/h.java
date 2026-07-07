package p;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f3554m = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3555a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f3558e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3561i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3556b = -1;
    public int c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3557d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3559f = false;
    public float[] g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float[] f3560h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b[] f3562j = new b[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3563k = 0;
    public int l = 0;

    public h(int i3) {
        this.f3561i = i3;
    }

    public final void a(b bVar) {
        int i3 = 0;
        while (true) {
            int i5 = this.f3563k;
            if (i3 >= i5) {
                b[] bVarArr = this.f3562j;
                if (i5 >= bVarArr.length) {
                    this.f3562j = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f3562j;
                int i6 = this.f3563k;
                bVarArr2[i6] = bVar;
                this.f3563k = i6 + 1;
                return;
            }
            if (this.f3562j[i3] == bVar) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void b(b bVar) {
        int i3 = this.f3563k;
        int i5 = 0;
        while (i5 < i3) {
            if (this.f3562j[i5] == bVar) {
                while (i5 < i3 - 1) {
                    b[] bVarArr = this.f3562j;
                    int i6 = i5 + 1;
                    bVarArr[i5] = bVarArr[i6];
                    i5 = i6;
                }
                this.f3563k--;
                return;
            }
            i5++;
        }
    }

    public void c() {
        this.f3561i = 5;
        this.f3557d = 0;
        this.f3556b = -1;
        this.c = -1;
        this.f3558e = 0.0f;
        this.f3559f = false;
        int i3 = this.f3563k;
        for (int i5 = 0; i5 < i3; i5++) {
            this.f3562j[i5] = null;
        }
        this.f3563k = 0;
        this.l = 0;
        this.f3555a = false;
        Arrays.fill(this.f3560h, 0.0f);
    }

    public void d(d dVar, float f5) {
        this.f3558e = f5;
        this.f3559f = true;
        int i3 = this.f3563k;
        this.c = -1;
        for (int i5 = 0; i5 < i3; i5++) {
            this.f3562j[i5].k(dVar, this, false);
        }
        this.f3563k = 0;
    }

    public final void e(d dVar, b bVar) {
        int i3 = this.f3563k;
        for (int i5 = 0; i5 < i3; i5++) {
            this.f3562j[i5].l(dVar, bVar, false);
        }
        this.f3563k = 0;
    }

    public String toString() {
        StringBuilder sbL = androidx.activity.result.a.l("");
        sbL.append(this.f3556b);
        return sbL.toString();
    }
}
