package y;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f4493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f4494b;

    public d(int i3, int i5) {
        this.f4493a = new int[]{i3, i5};
        this.f4494b = new float[]{0.0f, 1.0f};
    }

    public d(int i3, int i5, int i6) {
        this.f4493a = new int[]{i3, i5, i6};
        this.f4494b = new float[]{0.0f, 0.5f, 1.0f};
    }

    public d(List<Integer> list, List<Float> list2) {
        int size = list.size();
        this.f4493a = new int[size];
        this.f4494b = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            this.f4493a[i3] = list.get(i3).intValue();
            this.f4494b[i3] = list2.get(i3).floatValue();
        }
    }
}
