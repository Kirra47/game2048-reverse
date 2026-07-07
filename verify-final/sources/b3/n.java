package b3;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Vibrator;
import android.preference.PreferenceManager;
import androidx.fragment.app.h0;
import com.magicalstory.game2048.MainActivity;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class n {
    public static int o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f1599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f1600e;
    public b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1602h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Vibrator f1606m;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1609q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f1610r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f1611s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1597a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1598b = 0;
    public int c = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0 f1601f = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1603i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f1604j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f1605k = 0;
    public long l = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f1607n = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList f1608p = new ArrayList();
    public boolean t = false;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1612u0 = 0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f1613v0 = 0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f1614w0 = 0;

    public n(Context context, o oVar) {
        this.f1609q = 0;
        this.f1610r = 0;
        this.f1611s = 0;
        this.f1599d = context;
        this.f1600e = oVar;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        this.f1609q = defaultSharedPreferences.getInt("merge streak", 0);
        this.f1610r = defaultSharedPreferences.getInt("diy items", 0);
        this.f1611s = defaultSharedPreferences.getInt("clear items", 0);
        this.f1606m = (Vibrator) context.getSystemService("vibrator");
        o = (int) Math.pow(2.0d, 20);
    }

    public final void a() {
        if (this.f1601f.k().size() >= 1) {
            int i3 = Math.random() < 0.9d ? 2 : 4;
            ArrayList arrayListK = this.f1601f.k();
            m(new q(arrayListK.size() >= 1 ? (e) arrayListK.get((int) Math.floor(Math.random() * ((double) arrayListK.size()))) : null, i3));
        }
    }

    public boolean b() {
        int i3 = this.f1597a;
        return (i3 == 2 || i3 == 3) ? false : true;
    }

    public final void c() {
        this.g.c(-1, -1, 0, 500000000L, 200000000L, null);
        long j3 = this.f1603i;
        if (j3 >= this.f1604j) {
            this.f1604j = j3;
            k();
        }
    }

    public boolean d() {
        return this.f1597a == -1;
    }

    public boolean e() {
        int i3 = this.f1597a;
        return i3 > 0 && i3 % 2 != 0;
    }

    public final e f(int i3) {
        return new e[]{new e(0, -1), new e(1, 0), new e(0, 1), new e(-1, 0)}[i3];
    }

    public boolean g() {
        return (e() || d()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void h(int i3) {
        Object obj;
        int i5;
        boolean z4;
        e eVar;
        boolean z5;
        Object obj2;
        e eVar2;
        this.g.a();
        this.t = false;
        if (g()) {
            j();
            e eVarF = f(i3);
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < 4; i6++) {
                arrayList.add(Integer.valueOf(i6));
            }
            char c = 1;
            if (eVarF.f1574a == 1) {
                Collections.reverse(arrayList);
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i7 = 0; i7 < 4; i7++) {
                arrayList2.add(Integer.valueOf(i7));
            }
            if (eVarF.f1575b == 1) {
                Collections.reverse(arrayList2);
            }
            q[][] qVarArr = (q[][]) this.f1601f.f951f;
            int length = qVarArr.length;
            int i8 = 0;
            while (true) {
                obj = null;
                if (i8 >= length) {
                    break;
                }
                for (q qVar : qVarArr[i8]) {
                    if (this.f1601f.l(qVar) != null) {
                        qVar.f1631d = null;
                    }
                }
                i8++;
            }
            Iterator it = arrayList.iterator();
            boolean z6 = false;
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    int iIntValue2 = ((Integer) it2.next()).intValue();
                    e eVar3 = new e(iIntValue, iIntValue2);
                    q qVarL = this.f1601f.l(eVar3);
                    if (qVarL != null) {
                        e eVar4 = new e(eVar3.f1574a, eVar3.f1575b);
                        while (true) {
                            eVar2 = new e(eVar4.f1574a + eVarF.f1574a, eVar4.f1575b + eVarF.f1575b);
                            if (!this.f1601f.p(eVar2)) {
                                break;
                            }
                            if (((this.f1601f.l(eVar2) != null ? (char) 1 : (char) 0) ^ c) == 0) {
                                break;
                            } else {
                                eVar4 = eVar2;
                            }
                        }
                        e[] eVarArr = new e[2];
                        eVarArr[0] = eVar4;
                        eVarArr[c] = eVar2;
                        q qVarL2 = this.f1601f.l(eVarArr[c]);
                        if (qVarL2 != null) {
                            int i9 = qVarL2.c;
                            int i10 = qVarL.c;
                            if (i9 == i10 && qVarL2.f1631d == null) {
                                int i11 = i10 * 2;
                                q qVar2 = new q(eVarArr[c], i11);
                                eVar = eVarF;
                                q[] qVarArr2 = new q[2];
                                qVarArr2[0] = qVarL;
                                qVarArr2[c] = qVarL2;
                                qVar2.f1631d = qVarArr2;
                                u(qVar2, qVarL, qVarL2);
                                q[][] qVarArr3 = (q[][]) this.f1601f.f951f;
                                qVarArr3[qVar2.f1574a][qVar2.f1575b] = qVar2;
                                qVarArr3[qVarL.f1574a][qVarL.f1575b] = null;
                                e eVar5 = eVarArr[c];
                                qVarL.f1574a = eVar5.f1574a;
                                qVarL.f1575b = eVar5.f1575b;
                                int[] iArr = new int[2];
                                iArr[0] = iIntValue;
                                iArr[c] = iIntValue2;
                                this.g.c(qVar2.f1574a, qVar2.f1575b, 0, 100000000L, 0L, iArr);
                                this.g.c(qVar2.f1574a, qVar2.f1575b, 1, 100000000L, 100000000L, null);
                                z5 = z6;
                                if (!qVar2.f1632e) {
                                    long j3 = this.f1603i + ((long) i11);
                                    this.f1603i = j3;
                                    long jMax = Math.max(j3, this.f1604j);
                                    this.f1604j = jMax;
                                    long j5 = this.f1603i;
                                    if (j5 >= jMax) {
                                        this.f1604j = j5;
                                        k();
                                    }
                                }
                                if (i11 >= (!b() ? o : 2048) && !e()) {
                                    this.f1597a++;
                                    c();
                                }
                                obj2 = null;
                            } else {
                                eVar = eVarF;
                                z5 = z6;
                                e eVar6 = eVarArr[0];
                                q[][] qVarArr4 = (q[][]) this.f1601f.f951f;
                                obj2 = null;
                                qVarArr4[qVarL.f1574a][qVarL.f1575b] = null;
                                int i12 = eVar6.f1574a;
                                q[] qVarArr5 = qVarArr4[i12];
                                int i13 = eVar6.f1575b;
                                qVarArr5[i13] = qVarL;
                                qVarL.f1574a = i12;
                                qVarL.f1575b = i13;
                                this.g.c(eVarArr[0].f1574a, eVarArr[0].f1575b, 0, 100000000L, 0L, new int[]{iIntValue, iIntValue2, 0});
                            }
                            if (!(eVar3.f1574a == qVarL.f1574a && eVar3.f1575b == qVarL.f1575b)) {
                                z6 = true;
                            }
                        }
                        obj = obj2;
                        eVarF = eVar;
                        c = 1;
                    } else {
                        eVar = eVarF;
                        z5 = z6;
                        obj2 = obj;
                    }
                    z6 = z5;
                    obj = obj2;
                    eVarF = eVar;
                    c = 1;
                }
                c = 1;
            }
            if (z6) {
                v();
                l();
                a();
                if (!(this.f1601f.k().size() >= 1)) {
                    int i14 = 0;
                    loop7: while (true) {
                        if (i14 >= 4) {
                            z4 = false;
                            break;
                        }
                        for (int i15 = 0; i15 < 4; i15++) {
                            q qVarL3 = this.f1601f.l(new e(i14, i15));
                            if (qVarL3 != null) {
                                for (int i16 = 0; i16 < 4; i16++) {
                                    e eVarF2 = f(i16);
                                    q qVarL4 = this.f1601f.l(new e(eVarF2.f1574a + i14, eVarF2.f1575b + i15));
                                    if (qVarL4 != null && qVarL4.c == qVarL3.c) {
                                        z4 = true;
                                        break loop7;
                                    }
                                }
                            }
                        }
                        i14++;
                    }
                    boolean z7 = z4;
                    if (!z7 && !e()) {
                        this.f1597a = -1;
                        c();
                    }
                }
            }
            this.f1600e.d();
            this.f1600e.invalidate();
            if (MMKV.b().a("vibrator", true)) {
                this.f1606m.vibrate(10L);
            }
            long j6 = this.f1603i;
            if (j6 != this.f1607n) {
                this.f1607n = j6;
                i5 = 5;
            } else {
                i5 = 4;
            }
            d.a(i5);
        }
    }

    public void i() {
        int i3 = 4;
        if (this.f1601f == null) {
            this.f1601f = new h0(i3, i3);
        } else {
            j();
            l();
            this.f1601f.c();
        }
        this.g = new b(4, 4);
        long j3 = PreferenceManager.getDefaultSharedPreferences(this.f1599d).getLong("high score", -1L);
        this.f1604j = j3;
        long j5 = this.f1603i;
        if (j5 >= j3) {
            this.f1604j = j5;
            k();
        }
        this.f1603i = 0L;
        boolean z4 = false;
        this.f1597a = 0;
        this.f1608p.clear();
        this.f1602h = false;
        for (int i5 = 0; i5 < 2; i5++) {
            a();
        }
        o oVar = this.f1600e;
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f1599d);
        if (defaultSharedPreferences.getBoolean("first run", true)) {
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            editorEdit.putBoolean("first run", false);
            editorEdit.apply();
            z4 = true;
        }
        oVar.f1626u = z4;
        o oVar2 = this.f1600e;
        oVar2.t = true;
        oVar2.d();
        this.f1600e.invalidate();
    }

    public final void j() {
        h0 h0Var = this.f1601f;
        for (int i3 = 0; i3 < ((q[][]) h0Var.f951f).length; i3++) {
            int i5 = 0;
            while (true) {
                q[][] qVarArr = (q[][]) h0Var.f951f;
                if (i5 < qVarArr[0].length) {
                    if (qVarArr[i3][i5] == null) {
                        ((q[][]) h0Var.f952h)[i3][i5] = null;
                    } else {
                        q[] qVarArr2 = ((q[][]) h0Var.f952h)[i3];
                        q qVar = new q(i3, i5, qVarArr[i3][i5].c);
                        qVar.f1632e = ((q[][]) h0Var.f951f)[i3][i5].f1632e;
                        qVarArr2[i5] = qVar;
                    }
                    i5++;
                }
            }
        }
        this.l = this.f1603i;
        this.c = this.f1597a;
        this.f1612u0 = this.f1609q;
        this.f1613v0 = this.f1610r;
        this.f1614w0 = this.f1611s;
    }

    public final void k() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.f1599d).edit();
        editorEdit.putLong("high score", this.f1604j);
        editorEdit.apply();
    }

    public final void l() {
        h0 h0Var = this.f1601f;
        for (int i3 = 0; i3 < ((q[][]) h0Var.f952h).length; i3++) {
            int i5 = 0;
            while (true) {
                q[][] qVarArr = (q[][]) h0Var.f952h;
                if (i5 < qVarArr[0].length) {
                    if (qVarArr[i3][i5] == null) {
                        ((q[][]) h0Var.g)[i3][i5] = null;
                    } else {
                        q[] qVarArr2 = ((q[][]) h0Var.g)[i3];
                        q qVar = new q(i3, i5, qVarArr[i3][i5].c);
                        qVar.f1632e = ((q[][]) h0Var.f952h)[i3][i5].f1632e;
                        qVarArr2[i5] = qVar;
                    }
                    i5++;
                }
            }
        }
        this.f1602h = true;
        this.f1605k = this.l;
        this.f1598b = this.c;
        u uVar = new u((q[][]) this.f1601f.f952h, this.l, this.c, this.f1612u0, this.f1613v0, this.f1614w0);
        ArrayList arrayList = this.f1608p;
        arrayList.add(uVar);
        if (arrayList.size() > 5) {
            arrayList.remove(0);
        }
        this.f1602h = true;
    }

    public final void m(q qVar) {
        q[][] qVarArr = (q[][]) this.f1601f.f951f;
        int i3 = qVar.f1574a;
        q[] qVarArr2 = qVarArr[i3];
        int i5 = qVar.f1575b;
        qVarArr2[i5] = qVar;
        this.g.c(i3, i5, -1, 100000000L, 100000000L, null);
    }

    public void n() {
        ArrayList arrayList = this.f1608p;
        int size = arrayList.size();
        if (size > 0) {
            u uVar = (u) arrayList.remove(size - 1);
            this.g.a();
            q[][] qVarArr = (q[][]) this.f1601f.f951f;
            q[][] qVarArr2 = uVar.f1638a;
            for (int i3 = 0; i3 < qVarArr2.length; i3++) {
                int i5 = 0;
                while (true) {
                    q[] qVarArr3 = qVarArr2[i3];
                    if (i5 < qVarArr3.length) {
                        q qVar = qVarArr3[i5];
                        q[] qVarArr4 = qVarArr[i3];
                        if (qVar != null) {
                            q qVar2 = new q(i3, i5, qVar.c);
                            qVar2.f1632e = qVarArr2[i3][i5].f1632e;
                            qVarArr4[i5] = qVar2;
                        } else {
                            qVarArr4[i5] = null;
                        }
                        i5++;
                    }
                }
            }
            this.f1603i = uVar.f1639b;
            this.f1597a = uVar.c;
            this.f1609q = uVar.f1640d;
            this.f1610r = uVar.f1641e;
            this.f1611s = uVar.f1642f;
            this.f1602h = !arrayList.isEmpty();
            o oVar = this.f1600e;
            oVar.t = true;
            oVar.d();
            oVar.invalidate();
            y();
        }
    }

    public void o() {
        if (this.f1611s > 0) {
            j();
            boolean z4 = false;
            for (q[] qVarArr : (q[][]) this.f1601f.f951f) {
                int i3 = 0;
                while (true) {
                    if (i3 < qVarArr.length) {
                        q qVar = qVarArr[i3];
                        if (qVar != null && qVar.c <= 128) {
                            qVarArr[i3] = null;
                            z4 = true;
                        }
                        i3++;
                    }
                }
            }
            if (z4) {
                this.f1611s--;
                l();
                this.f1597a = 0;
                this.g.a();
                if (this.f1601f.k().size() == 16) {
                    a();
                }
                o oVar = this.f1600e;
                oVar.t = true;
                oVar.d();
                oVar.invalidate();
                y();
            }
        }
    }

    public void p(int i3) {
        ArrayList arrayListK;
        int size;
        int i5 = this.f1610r;
        if (i5 <= 0 || (size = (arrayListK = this.f1601f.k()).size()) <= 0) {
            return;
        }
        j();
        l();
        q qVar = new q((e) arrayListK.get((int) (Math.random() * ((double) size))), i3);
        qVar.f1632e = true;
        m(qVar);
        this.f1610r = i5 - 1;
        o oVar = this.f1600e;
        oVar.t = true;
        oVar.d();
        oVar.invalidate();
        y();
    }

    public void u(q qVar, q qVar2, q qVar3) {
        this.t = true;
        qVar.f1632e = qVar2.f1632e & qVar3.f1632e;
        if (qVar.c == 512) {
            this.f1611s++;
            y();
        }
    }

    public void v() {
        boolean z4 = this.t;
        if (!z4) {
            this.f1609q = 0;
            y();
            return;
        }
        int i3 = this.f1609q + (z4 ? 1 : 0);
        if (i3 >= 20) {
            i3 = 0;
            this.f1610r += z4 ? 1 : 0;
        }
        this.f1609q = i3;
        y();
    }

    public void y() {
        Context context = this.f1599d;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putInt("merge streak", this.f1609q);
        editorEdit.putInt("diy items", this.f1610r);
        editorEdit.putInt("clear items", this.f1611s);
        editorEdit.apply();
        if (context instanceof MainActivity) {
            ((MainActivity) context).refreshItems();
        }
    }
}
