package j4;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class p extends n3.b<h> implements RandomAccess {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f3265h = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h[] f3266f;
    public final int[] g;

    public static final class a {
        public a(v2.e eVar) {
        }

        public final void a(long j3, e eVar, int i3, List<? extends h> list, int i5, int i6, List<Integer> list2) {
            int i7;
            int i8;
            int i9;
            int i10;
            e eVar2;
            int i11 = i3;
            if (!(i5 < i6)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i12 = i5; i12 < i6; i12++) {
                if (!(list.get(i12).c() >= i11)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            h hVar = list.get(i5);
            h hVar2 = list.get(i6 - 1);
            if (i11 == hVar.c()) {
                int iIntValue = list2.get(i5).intValue();
                int i13 = i5 + 1;
                h hVar3 = list.get(i13);
                i7 = i13;
                i8 = iIntValue;
                hVar = hVar3;
            } else {
                i7 = i5;
                i8 = -1;
            }
            if (hVar.f(i11) == hVar2.f(i11)) {
                int iMin = Math.min(hVar.c(), hVar2.c());
                int i14 = 0;
                for (int i15 = i11; i15 < iMin && hVar.f(i15) == hVar2.f(i15); i15++) {
                    i14++;
                }
                long jB = b(eVar) + j3 + ((long) 2) + ((long) i14) + 1;
                eVar.O(-i14);
                eVar.O(i8);
                int i16 = i11 + i14;
                while (i11 < i16) {
                    eVar.O(hVar.f(i11) & 255);
                    i11++;
                }
                if (i7 + 1 == i6) {
                    if (!(i16 == list.get(i7).c())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    eVar.O(list2.get(i7).intValue());
                    return;
                } else {
                    e eVar3 = new e();
                    eVar.O(((int) (b(eVar3) + jB)) * (-1));
                    a(jB, eVar3, i16, list, i7, i6, list2);
                    eVar.L(eVar3);
                    return;
                }
            }
            int i17 = 1;
            for (int i18 = i7 + 1; i18 < i6; i18++) {
                if (list.get(i18 - 1).f(i11) != list.get(i18).f(i11)) {
                    i17++;
                }
            }
            long jB2 = b(eVar) + j3 + ((long) 2) + ((long) (i17 * 2));
            eVar.O(i17);
            eVar.O(i8);
            for (int i19 = i7; i19 < i6; i19++) {
                byte bF = list.get(i19).f(i11);
                if (i19 == i7 || bF != list.get(i19 - 1).f(i11)) {
                    eVar.O(bF & 255);
                }
            }
            e eVar4 = new e();
            while (i7 < i6) {
                byte bF2 = list.get(i7).f(i11);
                int i20 = i7 + 1;
                int i21 = i20;
                while (true) {
                    if (i21 >= i6) {
                        i9 = i6;
                        break;
                    } else {
                        if (bF2 != list.get(i21).f(i11)) {
                            i9 = i21;
                            break;
                        }
                        i21++;
                    }
                }
                if (i20 == i9 && i11 + 1 == list.get(i7).c()) {
                    eVar.O(list2.get(i7).intValue());
                    i10 = i9;
                    eVar2 = eVar4;
                } else {
                    eVar.O(((int) (b(eVar4) + jB2)) * (-1));
                    i10 = i9;
                    eVar2 = eVar4;
                    a(jB2, eVar4, i11 + 1, list, i7, i9, list2);
                }
                eVar4 = eVar2;
                i7 = i10;
            }
            eVar.L(eVar4);
        }

        public final long b(e eVar) {
            return eVar.g / ((long) 4);
        }
    }

    public p(h[] hVarArr, int[] iArr, v2.e eVar) {
        this.f3266f = hVarArr;
        this.g = iArr;
    }

    @Override // n3.a
    public int a() {
        return this.f3266f.length;
    }

    @Override // n3.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof h) {
            return super.contains((h) obj);
        }
        return false;
    }

    @Override // n3.b, java.util.List
    public Object get(int i3) {
        return this.f3266f[i3];
    }

    @Override // n3.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof h) {
            return super.indexOf((h) obj);
        }
        return -1;
    }

    @Override // n3.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof h) {
            return super.lastIndexOf((h) obj);
        }
        return -1;
    }
}
