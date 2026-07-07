package u3;

import java.util.NoSuchElementException;
import n3.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4079f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4081i;

    public b(int i3, int i5, int i6) {
        this.f4081i = i6;
        this.f4079f = i5;
        boolean z4 = true;
        if (i6 <= 0 ? i3 < i5 : i3 > i5) {
            z4 = false;
        }
        this.g = z4;
        this.f4080h = z4 ? i3 : i5;
    }

    @Override // n3.m
    public int a() {
        int i3 = this.f4080h;
        if (i3 != this.f4079f) {
            this.f4080h = this.f4081i + i3;
        } else {
            if (!this.g) {
                throw new NoSuchElementException();
            }
            this.g = false;
        }
        return i3;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.g;
    }
}
