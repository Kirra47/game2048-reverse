package u3;

import java.util.NoSuchElementException;
import n3.m;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4065f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4066h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4067i;

    public b(int i3, int i5, int i6) {
        this.f4067i = i6;
        this.f4065f = i5;
        boolean z4 = true;
        if (i6 <= 0 ? i3 < i5 : i3 > i5) {
            z4 = false;
        }
        this.g = z4;
        this.f4066h = z4 ? i3 : i5;
    }

    @Override // n3.m
    public int a() {
        int i3 = this.f4066h;
        if (i3 != this.f4065f) {
            this.f4066h = this.f4067i + i3;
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
