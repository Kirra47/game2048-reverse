package w3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class b implements v3.c<u3.c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4215b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r3.c<CharSequence, Integer, m3.c<Integer, Integer>> f4216d;

    public static final class a implements Iterator<u3.c>, t3.a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f4217f = -1;
        public int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4218h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public u3.c f4219i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4220j;

        public a() {
            int i3 = b.this.f4215b;
            int length = b.this.f4214a.length();
            if (length >= 0) {
                if (i3 < 0) {
                    i3 = 0;
                } else if (i3 > length) {
                    i3 = length;
                }
                this.g = i3;
                this.f4218h = i3;
                return;
            }
            throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + length + " is less than minimum 0.");
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a() {
            u3.c cVar;
            int i3 = this.f4218h;
            if (i3 < 0) {
                this.f4217f = 0;
                this.f4219i = null;
                return;
            }
            b bVar = b.this;
            int i5 = bVar.c;
            if (i5 > 0) {
                int i6 = this.f4220j + 1;
                this.f4220j = i6;
                if (i6 < i5) {
                    if (i3 > bVar.f4214a.length()) {
                        cVar = new u3.c(this.g, j.y0(b.this.f4214a));
                    } else {
                        b bVar2 = b.this;
                        m3.c<Integer, Integer> cVarI = bVar2.f4216d.i(bVar2.f4214a, Integer.valueOf(this.f4218h));
                        if (cVarI == null) {
                            cVar = new u3.c(this.g, j.y0(b.this.f4214a));
                        } else {
                            int iIntValue = cVarI.f3415f.intValue();
                            int iIntValue2 = cVarI.g.intValue();
                            this.f4219i = v2.e.b0(this.g, iIntValue);
                            int i7 = iIntValue + iIntValue2;
                            this.g = i7;
                            this.f4218h = i7 + (iIntValue2 == 0 ? 1 : 0);
                        }
                    }
                    this.f4219i = cVar;
                    this.f4218h = -1;
                }
            }
            this.f4217f = 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f4217f == -1) {
                a();
            }
            return this.f4217f == 1;
        }

        @Override // java.util.Iterator
        public u3.c next() {
            if (this.f4217f == -1) {
                a();
            }
            if (this.f4217f == 0) {
                throw new NoSuchElementException();
            }
            u3.c cVar = this.f4219i;
            Objects.requireNonNull(cVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f4219i = null;
            this.f4217f = -1;
            return cVar;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(CharSequence charSequence, int i3, int i5, r3.c<? super CharSequence, ? super Integer, m3.c<Integer, Integer>> cVar) {
        s.d.z(charSequence, "input");
        this.f4214a = charSequence;
        this.f4215b = i3;
        this.c = i5;
        this.f4216d = cVar;
    }

    @Override // v3.c
    public Iterator<u3.c> iterator() {
        return new a();
    }
}
