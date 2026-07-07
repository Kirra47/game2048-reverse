package r;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public static o a(q.d dVar, int i3, ArrayList<o> arrayList, o oVar) {
        q.c cVar;
        int i5;
        int i6 = i3 == 0 ? dVar.f3637j0 : dVar.f3639k0;
        if (i6 != -1 && (oVar == null || i6 != oVar.f3790b)) {
            int i7 = 0;
            while (true) {
                if (i7 >= arrayList.size()) {
                    break;
                }
                o oVar2 = arrayList.get(i7);
                if (oVar2.f3790b == i6) {
                    if (oVar != null) {
                        oVar.d(i3, oVar2);
                        arrayList.remove(oVar);
                    }
                    oVar = oVar2;
                } else {
                    i7++;
                }
            }
        } else if (i6 != -1) {
            return oVar;
        }
        if (oVar == null) {
            if (dVar instanceof q.h) {
                q.h hVar = (q.h) dVar;
                int i8 = 0;
                while (true) {
                    if (i8 >= hVar.f3668m0) {
                        i5 = -1;
                        break;
                    }
                    q.d dVar2 = hVar.f3667l0[i8];
                    if ((i3 == 0 && (i5 = dVar2.f3637j0) != -1) || (i3 == 1 && (i5 = dVar2.f3639k0) != -1)) {
                        break;
                    }
                    i8++;
                }
                if (i5 != -1) {
                    int i9 = 0;
                    while (true) {
                        if (i9 >= arrayList.size()) {
                            break;
                        }
                        o oVar3 = arrayList.get(i9);
                        if (oVar3.f3790b == i5) {
                            oVar = oVar3;
                            break;
                        }
                        i9++;
                    }
                }
            }
            if (oVar == null) {
                oVar = new o(i3);
            }
            arrayList.add(oVar);
        }
        if (oVar.a(dVar)) {
            if (dVar instanceof q.f) {
                q.f fVar = (q.f) dVar;
                fVar.f3665o0.b(fVar.f3666p0 == 0 ? 1 : 0, arrayList, oVar);
            }
            if (i3 == 0) {
                dVar.f3637j0 = oVar.f3790b;
                dVar.D.b(i3, arrayList, oVar);
                cVar = dVar.F;
            } else {
                dVar.f3639k0 = oVar.f3790b;
                dVar.E.b(i3, arrayList, oVar);
                dVar.H.b(i3, arrayList, oVar);
                cVar = dVar.G;
            }
            cVar.b(i3, arrayList, oVar);
            dVar.K.b(i3, arrayList, oVar);
        }
        return oVar;
    }

    public static o b(ArrayList<o> arrayList, int i3) {
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            o oVar = arrayList.get(i5);
            if (i3 == oVar.f3790b) {
                return oVar;
            }
        }
        return null;
    }

    public static boolean c(int i3, int i5, int i6, int i7) {
        return (i6 == 1 || i6 == 2 || (i6 == 4 && i3 != 2)) || (i7 == 1 || i7 == 2 || (i7 == 4 && i5 != 2));
    }
}
