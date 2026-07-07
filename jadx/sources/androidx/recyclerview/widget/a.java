package androidx.recyclerview.widget;

import androidx.recyclerview.widget.p;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements p.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0009a f1359d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f0.c<b> f1357a = new p.e(30, 1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f1358b = new ArrayList<>();
    public final ArrayList<b> c = new ArrayList<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p f1360e = new p(this);

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    public interface InterfaceC0009a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1362b;
        public Object c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1363d;

        public b(int i3, int i5, int i6, Object obj) {
            this.f1361a = i3;
            this.f1362b = i5;
            this.f1363d = i6;
            this.c = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            int i3 = this.f1361a;
            if (i3 != bVar.f1361a) {
                return false;
            }
            if (i3 == 8 && Math.abs(this.f1363d - this.f1362b) == 1 && this.f1363d == bVar.f1362b && this.f1362b == bVar.f1363d) {
                return true;
            }
            if (this.f1363d != bVar.f1363d || this.f1362b != bVar.f1362b) {
                return false;
            }
            Object obj2 = this.c;
            Object obj3 = bVar.c;
            if (obj2 != null) {
                if (!obj2.equals(obj3)) {
                    return false;
                }
            } else if (obj3 != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f1361a * 31) + this.f1362b) * 31) + this.f1363d;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append("[");
            int i3 = this.f1361a;
            sb.append(i3 != 1 ? i3 != 2 ? i3 != 4 ? i3 != 8 ? "??" : "mv" : "up" : "rm" : "add");
            sb.append(",s:");
            sb.append(this.f1362b);
            sb.append("c:");
            sb.append(this.f1363d);
            sb.append(",p:");
            sb.append(this.c);
            sb.append("]");
            return sb.toString();
        }
    }

    public a(InterfaceC0009a interfaceC0009a) {
        this.f1359d = interfaceC0009a;
    }

    public final boolean a(int i3) {
        int size = this.c.size();
        for (int i5 = 0; i5 < size; i5++) {
            b bVar = this.c.get(i5);
            int i6 = bVar.f1361a;
            if (i6 == 8) {
                if (f(bVar.f1363d, i5 + 1) == i3) {
                    return true;
                }
            } else if (i6 == 1) {
                int i7 = bVar.f1362b;
                int i8 = bVar.f1363d + i7;
                while (i7 < i8) {
                    if (f(i7, i5 + 1) == i3) {
                        return true;
                    }
                    i7++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public void b() {
        int size = this.c.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((w) this.f1359d).a(this.c.get(i3));
        }
        l(this.c);
    }

    public void c() {
        b();
        int size = this.f1358b.size();
        for (int i3 = 0; i3 < size; i3++) {
            b bVar = this.f1358b.get(i3);
            int i5 = bVar.f1361a;
            if (i5 == 1) {
                ((w) this.f1359d).a(bVar);
                ((w) this.f1359d).d(bVar.f1362b, bVar.f1363d);
            } else if (i5 == 2) {
                ((w) this.f1359d).a(bVar);
                InterfaceC0009a interfaceC0009a = this.f1359d;
                int i6 = bVar.f1362b;
                int i7 = bVar.f1363d;
                w wVar = (w) interfaceC0009a;
                wVar.f1478a.R(i6, i7, true);
                RecyclerView recyclerView = wVar.f1478a;
                recyclerView.f1215l0 = true;
                recyclerView.f1210i0.c += i7;
            } else if (i5 == 4) {
                ((w) this.f1359d).a(bVar);
                ((w) this.f1359d).c(bVar.f1362b, bVar.f1363d, bVar.c);
            } else if (i5 == 8) {
                ((w) this.f1359d).a(bVar);
                ((w) this.f1359d).e(bVar.f1362b, bVar.f1363d);
            }
        }
        l(this.f1358b);
    }

    public final void d(b bVar) {
        int i3;
        int i5 = bVar.f1361a;
        if (i5 == 1 || i5 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM = m(bVar.f1362b, i5);
        int i6 = bVar.f1362b;
        int i7 = bVar.f1361a;
        if (i7 == 2) {
            i3 = 0;
        } else {
            if (i7 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i3 = 1;
        }
        int i8 = 1;
        for (int i9 = 1; i9 < bVar.f1363d; i9++) {
            int iM2 = m((i3 * i9) + bVar.f1362b, bVar.f1361a);
            int i10 = bVar.f1361a;
            if (i10 == 2 ? iM2 == iM : i10 == 4 && iM2 == iM + 1) {
                i8++;
            } else {
                b bVarH = h(i10, iM, i8, bVar.c);
                e(bVarH, i6);
                k(bVarH);
                if (bVar.f1361a == 4) {
                    i6 += i8;
                }
                iM = iM2;
                i8 = 1;
            }
        }
        Object obj = bVar.c;
        k(bVar);
        if (i8 > 0) {
            b bVarH2 = h(bVar.f1361a, iM, i8, obj);
            e(bVarH2, i6);
            k(bVarH2);
        }
    }

    public void e(b bVar, int i3) {
        ((w) this.f1359d).a(bVar);
        int i5 = bVar.f1361a;
        if (i5 != 2) {
            if (i5 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            ((w) this.f1359d).c(i3, bVar.f1363d, bVar.c);
            return;
        }
        InterfaceC0009a interfaceC0009a = this.f1359d;
        int i6 = bVar.f1363d;
        w wVar = (w) interfaceC0009a;
        wVar.f1478a.R(i3, i6, true);
        RecyclerView recyclerView = wVar.f1478a;
        recyclerView.f1215l0 = true;
        recyclerView.f1210i0.c += i6;
    }

    public int f(int i3, int i5) {
        int size = this.c.size();
        while (i5 < size) {
            b bVar = this.c.get(i5);
            int i6 = bVar.f1361a;
            if (i6 == 8) {
                int i7 = bVar.f1362b;
                if (i7 == i3) {
                    i3 = bVar.f1363d;
                } else {
                    if (i7 < i3) {
                        i3--;
                    }
                    if (bVar.f1363d <= i3) {
                        i3++;
                    }
                }
            } else {
                int i8 = bVar.f1362b;
                if (i8 > i3) {
                    continue;
                } else if (i6 == 2) {
                    int i9 = bVar.f1363d;
                    if (i3 < i8 + i9) {
                        return -1;
                    }
                    i3 -= i9;
                } else if (i6 == 1) {
                    i3 += bVar.f1363d;
                }
            }
            i5++;
        }
        return i3;
    }

    public boolean g() {
        return this.f1358b.size() > 0;
    }

    public b h(int i3, int i5, int i6, Object obj) {
        b bVarB = this.f1357a.b();
        if (bVarB == null) {
            return new b(i3, i5, i6, obj);
        }
        bVarB.f1361a = i3;
        bVarB.f1362b = i5;
        bVarB.f1363d = i6;
        bVarB.c = obj;
        return bVarB;
    }

    public final void i(b bVar) {
        this.c.add(bVar);
        int i3 = bVar.f1361a;
        if (i3 == 1) {
            ((w) this.f1359d).d(bVar.f1362b, bVar.f1363d);
            return;
        }
        if (i3 == 2) {
            w wVar = (w) this.f1359d;
            wVar.f1478a.R(bVar.f1362b, bVar.f1363d, false);
            wVar.f1478a.f1215l0 = true;
            return;
        }
        if (i3 == 4) {
            ((w) this.f1359d).c(bVar.f1362b, bVar.f1363d, bVar.c);
        } else if (i3 == 8) {
            ((w) this.f1359d).e(bVar.f1362b, bVar.f1363d);
        } else {
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:183:0x018f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0178 A[PHI: r4
      0x0178: PHI (r4v15 int) = (r4v9 int), (r4v19 int) binds: [B:95:0x0176, B:82:0x014c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j() {
        boolean z4;
        byte b5;
        b bVarH;
        int i3;
        int i5;
        boolean z5;
        boolean z6;
        boolean z7;
        int i6;
        int i7;
        int i8;
        p pVar = this.f1360e;
        ArrayList<b> arrayList = this.f1358b;
        Objects.requireNonNull(pVar);
        while (true) {
            int size = arrayList.size() - 1;
            boolean z8 = false;
            while (true) {
                if (size < 0) {
                    size = -1;
                    break;
                }
                if (arrayList.get(size).f1361a == 8) {
                    if (z8) {
                        break;
                    }
                } else {
                    z8 = true;
                }
                size--;
            }
            b bVarH2 = null;
            if (size == -1) {
                break;
            }
            int i9 = size + 1;
            b bVar = arrayList.get(size);
            b bVar2 = arrayList.get(i9);
            int i10 = bVar2.f1361a;
            if (i10 == 1) {
                int i11 = bVar.f1363d;
                int i12 = bVar2.f1362b;
                int i13 = i11 < i12 ? -1 : 0;
                int i14 = bVar.f1362b;
                if (i14 < i12) {
                    i13++;
                }
                if (i12 <= i14) {
                    bVar.f1362b = i14 + bVar2.f1363d;
                }
                int i15 = bVar2.f1362b;
                if (i15 <= i11) {
                    bVar.f1363d = i11 + bVar2.f1363d;
                }
                bVar2.f1362b = i15 + i13;
                arrayList.set(size, bVar2);
                arrayList.set(i9, bVar);
            } else if (i10 == 2) {
                int i16 = bVar.f1362b;
                int i17 = bVar.f1363d;
                int i18 = bVar2.f1362b;
                if (i16 < i17) {
                    if (i18 == i16 && bVar2.f1363d == i17 - i16) {
                        z7 = false;
                        z6 = z7;
                        z5 = true;
                        if (i17 >= i18) {
                        }
                        i6 = bVar.f1362b;
                        i7 = bVar2.f1362b;
                        if (i6 > i7) {
                        }
                        if (!z5) {
                        }
                    } else {
                        z5 = false;
                        z6 = false;
                        if (i17 >= i18) {
                            bVar2.f1362b = i18 - 1;
                        } else {
                            int i19 = bVar2.f1363d;
                            if (i17 < i18 + i19) {
                                bVar2.f1363d = i19 - 1;
                                bVar.f1361a = 2;
                                bVar.f1363d = 1;
                                if (bVar2.f1363d == 0) {
                                    arrayList.remove(i9);
                                    ((a) pVar.f1472a).k(bVar2);
                                }
                            }
                        }
                        i6 = bVar.f1362b;
                        i7 = bVar2.f1362b;
                        if (i6 > i7) {
                            bVar2.f1362b = i7 + 1;
                        } else {
                            int i20 = i7 + bVar2.f1363d;
                            if (i6 < i20) {
                                bVarH2 = ((a) pVar.f1472a).h(2, i6 + 1, i20 - i6, null);
                                bVar2.f1363d = bVar.f1362b - bVar2.f1362b;
                            }
                        }
                        if (!z5) {
                            arrayList.set(size, bVar2);
                            arrayList.remove(i9);
                            ((a) pVar.f1472a).k(bVar);
                        } else if (z6) {
                            if (bVarH2 != null) {
                                int i21 = bVar.f1362b;
                                if (i21 > bVarH2.f1362b) {
                                    bVar.f1362b = i21 - bVarH2.f1363d;
                                }
                                int i22 = bVar.f1363d;
                                if (i22 > bVarH2.f1362b) {
                                    bVar.f1363d = i22 - bVarH2.f1363d;
                                }
                            }
                            int i23 = bVar.f1362b;
                            if (i23 > bVar2.f1362b) {
                                bVar.f1362b = i23 - bVar2.f1363d;
                            }
                            i8 = bVar.f1363d;
                            if (i8 > bVar2.f1362b) {
                                bVar.f1363d = i8 - bVar2.f1363d;
                            }
                            arrayList.set(size, bVar2);
                            if (bVar.f1362b == bVar.f1363d) {
                                arrayList.set(i9, bVar);
                            } else {
                                arrayList.remove(i9);
                            }
                            if (bVarH2 == null) {
                                arrayList.add(size, bVarH2);
                            }
                        } else {
                            if (bVarH2 != null) {
                                int i24 = bVar.f1362b;
                                if (i24 >= bVarH2.f1362b) {
                                    bVar.f1362b = i24 - bVarH2.f1363d;
                                }
                                int i25 = bVar.f1363d;
                                if (i25 >= bVarH2.f1362b) {
                                    bVar.f1363d = i25 - bVarH2.f1363d;
                                }
                            }
                            int i26 = bVar.f1362b;
                            if (i26 >= bVar2.f1362b) {
                                bVar.f1362b = i26 - bVar2.f1363d;
                            }
                            i8 = bVar.f1363d;
                            if (i8 >= bVar2.f1362b) {
                            }
                            arrayList.set(size, bVar2);
                            if (bVar.f1362b == bVar.f1363d) {
                            }
                            if (bVarH2 == null) {
                            }
                        }
                    }
                } else if (i18 == i17 + 1 && bVar2.f1363d == i16 - i17) {
                    z7 = true;
                    z6 = z7;
                    z5 = true;
                    if (i17 >= i18) {
                    }
                    i6 = bVar.f1362b;
                    i7 = bVar2.f1362b;
                    if (i6 > i7) {
                    }
                    if (!z5) {
                    }
                } else {
                    z5 = false;
                    z6 = true;
                    if (i17 >= i18) {
                    }
                    i6 = bVar.f1362b;
                    i7 = bVar2.f1362b;
                    if (i6 > i7) {
                    }
                    if (!z5) {
                    }
                }
            } else if (i10 == 4) {
                int i27 = bVar.f1363d;
                int i28 = bVar2.f1362b;
                if (i27 < i28) {
                    bVar2.f1362b = i28 - 1;
                } else {
                    int i29 = bVar2.f1363d;
                    if (i27 < i28 + i29) {
                        bVar2.f1363d = i29 - 1;
                        bVarH = ((a) pVar.f1472a).h(4, bVar.f1362b, 1, bVar2.c);
                    }
                    i3 = bVar.f1362b;
                    i5 = bVar2.f1362b;
                    if (i3 > i5) {
                        bVar2.f1362b = i5 + 1;
                    } else {
                        int i30 = i5 + bVar2.f1363d;
                        if (i3 < i30) {
                            int i31 = i30 - i3;
                            bVarH2 = ((a) pVar.f1472a).h(4, i3 + 1, i31, bVar2.c);
                            bVar2.f1363d -= i31;
                        }
                    }
                    arrayList.set(i9, bVar);
                    if (bVar2.f1363d <= 0) {
                        arrayList.set(size, bVar2);
                    } else {
                        arrayList.remove(size);
                        ((a) pVar.f1472a).k(bVar2);
                    }
                    if (bVarH != null) {
                        arrayList.add(size, bVarH);
                    }
                    if (bVarH2 == null) {
                        arrayList.add(size, bVarH2);
                    }
                }
                bVarH = null;
                i3 = bVar.f1362b;
                i5 = bVar2.f1362b;
                if (i3 > i5) {
                }
                arrayList.set(i9, bVar);
                if (bVar2.f1363d <= 0) {
                }
                if (bVarH != null) {
                }
                if (bVarH2 == null) {
                }
            }
        }
        int size2 = this.f1358b.size();
        for (int i32 = 0; i32 < size2; i32++) {
            b bVarH3 = this.f1358b.get(i32);
            int i33 = bVarH3.f1361a;
            if (i33 == 1) {
                i(bVarH3);
            } else if (i33 == 2) {
                int i34 = bVarH3.f1362b;
                int i35 = bVarH3.f1363d + i34;
                int i36 = i34;
                int i37 = 0;
                byte b6 = -1;
                while (i36 < i35) {
                    if (((w) this.f1359d).b(i36) != null || a(i36)) {
                        if (b6 == 0) {
                            d(h(2, i34, i37, null));
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        b5 = 1;
                    } else {
                        if (b6 == 1) {
                            i(h(2, i34, i37, null));
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        b5 = 0;
                    }
                    if (z4) {
                        i36 -= i37;
                        i35 -= i37;
                        i37 = 1;
                    } else {
                        i37++;
                    }
                    i36++;
                    b6 = b5;
                }
                if (i37 != bVarH3.f1363d) {
                    k(bVarH3);
                    bVarH3 = h(2, i34, i37, null);
                }
                if (b6 == 0) {
                    d(bVarH3);
                } else {
                    i(bVarH3);
                }
            } else if (i33 == 4) {
                int i38 = bVarH3.f1362b;
                int i39 = bVarH3.f1363d + i38;
                int i40 = i38;
                int i41 = 0;
                byte b7 = -1;
                while (i38 < i39) {
                    if (((w) this.f1359d).b(i38) != null || a(i38)) {
                        if (b7 == 0) {
                            d(h(4, i40, i41, bVarH3.c));
                            i40 = i38;
                            i41 = 0;
                        }
                        b7 = 1;
                    } else {
                        if (b7 == 1) {
                            i(h(4, i40, i41, bVarH3.c));
                            i40 = i38;
                            i41 = 0;
                        }
                        b7 = 0;
                    }
                    i41++;
                    i38++;
                }
                if (i41 != bVarH3.f1363d) {
                    Object obj = bVarH3.c;
                    k(bVarH3);
                    bVarH3 = h(4, i40, i41, obj);
                }
                if (b7 == 0) {
                    d(bVarH3);
                } else {
                    i(bVarH3);
                }
            } else if (i33 == 8) {
                i(bVarH3);
            }
        }
        this.f1358b.clear();
    }

    public void k(b bVar) {
        bVar.c = null;
        this.f1357a.a(bVar);
    }

    public void l(List<b> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            k(list.get(i3));
        }
        list.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m(int i3, int i5) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            b bVar = this.c.get(size);
            int i12 = bVar.f1361a;
            if (i12 == 8) {
                int i13 = bVar.f1362b;
                int i14 = bVar.f1363d;
                if (i13 < i14) {
                    i8 = i13;
                    i7 = i14;
                } else {
                    i7 = i13;
                    i8 = i14;
                }
                if (i3 < i8 || i3 > i7) {
                    if (i3 < i13) {
                        if (i5 == 1) {
                            bVar.f1362b = i13 + 1;
                            i9 = i14 + 1;
                        } else if (i5 == 2) {
                            bVar.f1362b = i13 - 1;
                            i9 = i14 - 1;
                        }
                        bVar.f1363d = i9;
                    }
                } else if (i8 == i13) {
                    if (i5 == 1) {
                        i11 = i14 + 1;
                    } else {
                        if (i5 == 2) {
                            i11 = i14 - 1;
                        }
                        i3++;
                    }
                    bVar.f1363d = i11;
                    i3++;
                } else {
                    if (i5 == 1) {
                        i10 = i13 + 1;
                    } else {
                        if (i5 == 2) {
                            i10 = i13 - 1;
                        }
                        i3--;
                    }
                    bVar.f1362b = i10;
                    i3--;
                }
            } else {
                int i15 = bVar.f1362b;
                if (i15 > i3) {
                    if (i5 == 1) {
                        i6 = i15 + 1;
                    } else if (i5 == 2) {
                        i6 = i15 - 1;
                    }
                    bVar.f1362b = i6;
                } else if (i12 == 1) {
                    i3 -= bVar.f1363d;
                } else if (i12 == 2) {
                    i3 += bVar.f1363d;
                }
            }
        }
        for (int size2 = this.c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.c.get(size2);
            if (bVar2.f1361a == 8) {
                int i16 = bVar2.f1363d;
                if (i16 == bVar2.f1362b || i16 < 0) {
                    this.c.remove(size2);
                    k(bVar2);
                }
            } else if (bVar2.f1363d <= 0) {
            }
        }
        return i3;
    }
}
