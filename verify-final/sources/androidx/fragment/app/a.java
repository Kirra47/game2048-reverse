package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.a0;
import androidx.fragment.app.i0;
import androidx.fragment.app.m;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends i0 implements a0.l {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final a0 f858p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f859q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f860r;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(a0 a0Var) {
        w wVarK = a0Var.K();
        x<?> xVar = a0Var.f873q;
        super(wVarK, xVar != null ? xVar.g.getClassLoader() : null);
        this.f860r = -1;
        this.f858p = a0Var;
    }

    @Override // androidx.fragment.app.a0.l
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (a0.N(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        a0 a0Var = this.f858p;
        if (a0Var.f863d == null) {
            a0Var.f863d = new ArrayList<>();
        }
        a0Var.f863d.add(this);
        return true;
    }

    public void c(int i3) {
        if (this.g) {
            if (a0.N(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i3);
            }
            int size = this.f955a.size();
            for (int i5 = 0; i5 < size; i5++) {
                i0.a aVar = this.f955a.get(i5);
                m mVar = aVar.f967b;
                if (mVar != null) {
                    mVar.v += i3;
                    if (a0.N(2)) {
                        StringBuilder sbL = androidx.activity.result.a.l("Bump nesting of ");
                        sbL.append(aVar.f967b);
                        sbL.append(" to ");
                        sbL.append(aVar.f967b.v);
                        Log.v("FragmentManager", sbL.toString());
                    }
                }
            }
        }
    }

    public int d(boolean z4) {
        if (this.f859q) {
            throw new IllegalStateException("commit already called");
        }
        if (a0.N(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new v0("FragmentManager"));
            f("  ", printWriter, true);
            printWriter.close();
        }
        this.f859q = true;
        this.f860r = this.g ? this.f858p.f867i.getAndIncrement() : -1;
        this.f858p.A(this, z4);
        return this.f860r;
    }

    public void e(int i3, m mVar, String str, int i5) {
        Class<?> cls = mVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            StringBuilder sbL = androidx.activity.result.a.l("Fragment ");
            sbL.append(cls.getCanonicalName());
            sbL.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(sbL.toString());
        }
        if (str != null) {
            String str2 = mVar.C;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + mVar + ": was " + mVar.C + " now " + str);
            }
            mVar.C = str;
        }
        if (i3 != 0) {
            if (i3 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + mVar + " with tag " + str + " to container view with no id");
            }
            int i6 = mVar.A;
            if (i6 != 0 && i6 != i3) {
                throw new IllegalStateException("Can't change container ID of fragment " + mVar + ": was " + mVar.A + " now " + i3);
            }
            mVar.A = i3;
            mVar.B = i3;
        }
        b(new i0.a(i5, mVar));
        mVar.f1008w = this.f858p;
    }

    public void f(String str, PrintWriter printWriter, boolean z4) {
        String string;
        if (z4) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f960h);
            printWriter.print(" mIndex=");
            printWriter.print(this.f860r);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f859q);
            if (this.f959f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f959f));
            }
            if (this.f956b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f956b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.f957d != 0 || this.f958e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f957d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f958e));
            }
            if (this.f961i != 0 || this.f962j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f961i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f962j);
            }
            if (this.f963k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f963k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        if (this.f955a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f955a.size();
        for (int i3 = 0; i3 < size; i3++) {
            i0.a aVar = this.f955a.get(i3);
            switch (aVar.f966a) {
                case 0:
                    string = "NULL";
                    break;
                case 1:
                    string = "ADD";
                    break;
                case 2:
                    string = "REPLACE";
                    break;
                case 3:
                    string = "REMOVE";
                    break;
                case 4:
                    string = "HIDE";
                    break;
                case 5:
                    string = "SHOW";
                    break;
                case 6:
                    string = "DETACH";
                    break;
                case 7:
                    string = "ATTACH";
                    break;
                case 8:
                    string = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    string = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    string = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    StringBuilder sbL = androidx.activity.result.a.l("cmd=");
                    sbL.append(aVar.f966a);
                    string = sbL.toString();
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i3);
            printWriter.print(": ");
            printWriter.print(string);
            printWriter.print(" ");
            printWriter.println(aVar.f967b);
            if (z4) {
                if (aVar.c != 0 || aVar.f968d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f968d));
                }
                if (aVar.f969e != 0 || aVar.f970f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f969e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f970f));
                }
            }
        }
    }

    public void g() {
        a0 a0Var;
        int size = this.f955a.size();
        for (int i3 = 0; i3 < size; i3++) {
            i0.a aVar = this.f955a.get(i3);
            m mVar = aVar.f967b;
            if (mVar != null) {
                mVar.f0(false);
                int i5 = this.f959f;
                if (mVar.M != null || i5 != 0) {
                    mVar.f();
                    mVar.M.f1018h = i5;
                }
                ArrayList<String> arrayList = this.f964m;
                ArrayList<String> arrayList2 = this.f965n;
                mVar.f();
                m.b bVar = mVar.M;
                bVar.f1019i = arrayList;
                bVar.f1020j = arrayList2;
            }
            switch (aVar.f966a) {
                case 1:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c0(mVar, false);
                    this.f858p.a(mVar);
                    continue;
                    break;
                case 2:
                default:
                    StringBuilder sbL = androidx.activity.result.a.l("Unknown cmd: ");
                    sbL.append(aVar.f966a);
                    throw new IllegalArgumentException(sbL.toString());
                case 3:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.X(mVar);
                    continue;
                    break;
                case 4:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.M(mVar);
                    continue;
                    break;
                case 5:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c0(mVar, false);
                    this.f858p.g0(mVar);
                    continue;
                    break;
                case 6:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.j(mVar);
                    continue;
                    break;
                case 7:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c0(mVar, false);
                    this.f858p.c(mVar);
                    continue;
                    break;
                case 8:
                    a0Var = this.f858p;
                    break;
                case 9:
                    a0Var = this.f858p;
                    mVar = null;
                    break;
                case 10:
                    this.f858p.d0(mVar, aVar.f971h);
                    continue;
                    break;
            }
            a0Var.e0(mVar);
        }
    }

    public void h(boolean z4) {
        a0 a0Var;
        for (int size = this.f955a.size() - 1; size >= 0; size--) {
            i0.a aVar = this.f955a.get(size);
            m mVar = aVar.f967b;
            if (mVar != null) {
                mVar.f0(true);
                int i3 = this.f959f;
                int i5 = i3 != 4097 ? i3 != 4099 ? i3 != 8194 ? 0 : 4097 : 4099 : 8194;
                if (mVar.M != null || i5 != 0) {
                    mVar.f();
                    mVar.M.f1018h = i5;
                }
                ArrayList<String> arrayList = this.f965n;
                ArrayList<String> arrayList2 = this.f964m;
                mVar.f();
                m.b bVar = mVar.M;
                bVar.f1019i = arrayList;
                bVar.f1020j = arrayList2;
            }
            switch (aVar.f966a) {
                case 1:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c0(mVar, true);
                    this.f858p.X(mVar);
                    continue;
                    break;
                case 2:
                default:
                    StringBuilder sbL = androidx.activity.result.a.l("Unknown cmd: ");
                    sbL.append(aVar.f966a);
                    throw new IllegalArgumentException(sbL.toString());
                case 3:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.a(mVar);
                    continue;
                    break;
                case 4:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.g0(mVar);
                    continue;
                    break;
                case 5:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c0(mVar, true);
                    this.f858p.M(mVar);
                    continue;
                    break;
                case 6:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c(mVar);
                    continue;
                    break;
                case 7:
                    mVar.Z(aVar.c, aVar.f968d, aVar.f969e, aVar.f970f);
                    this.f858p.c0(mVar, true);
                    this.f858p.j(mVar);
                    continue;
                    break;
                case 8:
                    a0Var = this.f858p;
                    mVar = null;
                    break;
                case 9:
                    a0Var = this.f858p;
                    break;
                case 10:
                    this.f858p.d0(mVar, aVar.g);
                    continue;
                    break;
            }
            a0Var.e0(mVar);
        }
    }

    public boolean i(int i3) {
        int size = this.f955a.size();
        for (int i5 = 0; i5 < size; i5++) {
            m mVar = this.f955a.get(i5).f967b;
            int i6 = mVar != null ? mVar.B : 0;
            if (i6 != 0 && i6 == i3) {
                return true;
            }
        }
        return false;
    }

    public boolean j(ArrayList<a> arrayList, int i3, int i5) {
        if (i5 == i3) {
            return false;
        }
        int size = this.f955a.size();
        int i6 = -1;
        for (int i7 = 0; i7 < size; i7++) {
            m mVar = this.f955a.get(i7).f967b;
            int i8 = mVar != null ? mVar.B : 0;
            if (i8 != 0 && i8 != i6) {
                for (int i9 = i3; i9 < i5; i9++) {
                    a aVar = arrayList.get(i9);
                    int size2 = aVar.f955a.size();
                    for (int i10 = 0; i10 < size2; i10++) {
                        m mVar2 = aVar.f955a.get(i10).f967b;
                        if ((mVar2 != null ? mVar2.B : 0) == i8) {
                            return true;
                        }
                    }
                }
                i6 = i8;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f860r >= 0) {
            sb.append(" #");
            sb.append(this.f860r);
        }
        if (this.f960h != null) {
            sb.append(" ");
            sb.append(this.f960h);
        }
        sb.append("}");
        return sb.toString();
    }
}
