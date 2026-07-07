package b3;

/* JADX INFO: compiled from: HistorySnapshot.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q[][] f1638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1639b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1642f;

    public u(q[][] qVarArr, long j3, int i3, int i5, int i6, int i7) {
        this.f1639b = j3;
        this.c = i3;
        this.f1640d = i5;
        this.f1641e = i6;
        this.f1642f = i7;
        int length = qVarArr.length;
        q[][] qVarArr2 = new q[length][];
        this.f1638a = qVarArr2;
        for (int i8 = 0; i8 < length; i8++) {
            q[] qVarArr3 = qVarArr[i8];
            int length2 = qVarArr3.length;
            q[] qVarArr4 = new q[length2];
            qVarArr2[i8] = qVarArr4;
            for (int i9 = 0; i9 < length2; i9++) {
                q qVar = qVarArr3[i9];
                if (qVar != null) {
                    q qVar2 = new q(i8, i9, qVar.c);
                    qVar2.f1632e = qVar.f1632e;
                    qVarArr4[i9] = qVar2;
                }
            }
        }
    }
}
