package b3;

import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<a>[][] f1570b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a> f1569a = new ArrayList<>();
    public int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1571d = false;

    public b(int i3, int i5) {
        this.f1570b = (ArrayList[][]) Array.newInstance((Class<?>) ArrayList.class, i3, i5);
        for (int i6 = 0; i6 < i3; i6++) {
            for (int i7 = 0; i7 < i5; i7++) {
                this.f1570b[i6][i7] = new ArrayList<>();
            }
        }
    }

    public void a() {
        for (ArrayList<a>[] arrayListArr : this.f1570b) {
            for (ArrayList<a> arrayList : arrayListArr) {
                arrayList.clear();
            }
        }
        this.f1569a.clear();
        this.c = 0;
    }

    public boolean b() {
        if (this.c != 0) {
            this.f1571d = true;
            return true;
        }
        if (!this.f1571d) {
            return false;
        }
        this.f1571d = false;
        return true;
    }

    public void c(int i3, int i5, int i6, long j3, long j5, int[] iArr) {
        ((i3 == -1 && i5 == -1) ? this.f1569a : this.f1570b[i3][i5]).add(new a(i3, i5, i6, j3, j5, iArr));
        this.c++;
    }
}
