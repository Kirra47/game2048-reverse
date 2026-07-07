package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.d0;
import androidx.fragment.app.i0;
import androidx.fragment.app.m;
import androidx.fragment.app.p0;
import androidx.fragment.app.t;
import androidx.lifecycle.d;
import com.magicalstory.game2048.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public ArrayList<androidx.fragment.app.a> F;
    public ArrayList<Boolean> G;
    public ArrayList<androidx.fragment.app.m> H;
    public ArrayList<n> I;
    public d0 J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f862b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.m> f864e;
    public OnBackPressedDispatcher g;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public x<?> f873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public androidx.activity.result.d f874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public androidx.fragment.app.m f875s;
    public androidx.fragment.app.m t;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public androidx.activity.result.d f877w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public androidx.activity.result.d f878x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public androidx.activity.result.d f879y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<l> f861a = new ArrayList<>();
    public final h0 c = new h0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y f865f = new y(this);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.activity.b f866h = new c(false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f867i = new AtomicInteger();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map<String, Bundle> f868j = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map<String, Object> f869k = Collections.synchronizedMap(new HashMap());
    public Map<androidx.fragment.app.m, HashSet<c0.a>> l = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p0.a f870m = new d();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final z f871n = new z(this);
    public final CopyOnWriteArrayList<e0> o = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f872p = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public w f876u = new e();
    public a1 v = new f(this);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayDeque<k> f880z = new ArrayDeque<>();
    public Runnable K = new g();

    public class a implements androidx.activity.result.c<androidx.activity.result.b> {
        public a() {
        }

        @Override // androidx.activity.result.c
        public void a(androidx.activity.result.b bVar) {
            StringBuilder sbA;
            androidx.activity.result.b bVar2 = bVar;
            k kVarPollFirst = a0.this.f880z.pollFirst();
            if (kVarPollFirst == null) {
                sbA = new StringBuilder();
                sbA.append("No IntentSenders were started for ");
                sbA.append(this);
            } else {
                String str = kVarPollFirst.f888f;
                int i3 = kVarPollFirst.g;
                androidx.fragment.app.m mVarH = a0.this.c.h(str);
                if (mVarH != null) {
                    mVarH.E(i3, bVar2.f95f, bVar2.g);
                    return;
                }
                sbA = p.g.a("Intent Sender result delivered for unknown Fragment ", str);
            }
            Log.w("FragmentManager", sbA.toString());
        }
    }

    public class b implements androidx.activity.result.c<Map<String, Boolean>> {
        public b() {
        }

        @Override // androidx.activity.result.c
        @SuppressLint({"SyntheticAccessor"})
        public void a(Map<String, Boolean> map) {
            String strI;
            Map<String, Boolean> map2 = map;
            ArrayList arrayList = new ArrayList(map2.values());
            int[] iArr = new int[arrayList.size()];
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                iArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue() ? 0 : -1;
            }
            k kVarPollFirst = a0.this.f880z.pollFirst();
            if (kVarPollFirst == null) {
                strI = "No permissions were requested for " + this;
            } else {
                String str = kVarPollFirst.f888f;
                if (a0.this.c.h(str) != null) {
                    return;
                } else {
                    strI = androidx.activity.result.a.i("Permission request result delivered for unknown Fragment ", str);
                }
            }
            Log.w("FragmentManager", strI);
        }
    }

    public class c extends androidx.activity.b {
        public c(boolean z4) {
            super(z4);
        }

        @Override // androidx.activity.b
        public void a() {
            a0 a0Var = a0.this;
            a0Var.C(true);
            if (a0Var.f866h.f93a) {
                a0Var.V();
            } else {
                a0Var.g.b();
            }
        }
    }

    public class d implements p0.a {
        public d() {
        }

        public void a(androidx.fragment.app.m mVar, c0.a aVar) {
            boolean z4;
            synchronized (aVar) {
                z4 = aVar.f1716a;
            }
            if (z4) {
                return;
            }
            a0 a0Var = a0.this;
            HashSet<c0.a> hashSet = a0Var.l.get(mVar);
            if (hashSet != null && hashSet.remove(aVar) && hashSet.isEmpty()) {
                a0Var.l.remove(mVar);
                if (mVar.f996f < 5) {
                    a0Var.i(mVar);
                    a0Var.T(mVar, a0Var.f872p);
                }
            }
        }

        public void b(androidx.fragment.app.m mVar, c0.a aVar) {
            a0 a0Var = a0.this;
            if (a0Var.l.get(mVar) == null) {
                a0Var.l.put(mVar, new HashSet<>());
            }
            a0Var.l.get(mVar).add(aVar);
        }
    }

    public class e extends w {
        public e() {
        }

        @Override // androidx.fragment.app.w
        public androidx.fragment.app.m a(ClassLoader classLoader, String str) {
            x<?> xVar = a0.this.f873q;
            Context context = xVar.g;
            Objects.requireNonNull(xVar);
            Object obj = androidx.fragment.app.m.W;
            try {
                return w.c(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e5) {
                throw new m.c(androidx.activity.result.a.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e5);
            } catch (InstantiationException e6) {
                throw new m.c(androidx.activity.result.a.j("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e6);
            } catch (NoSuchMethodException e7) {
                throw new m.c(androidx.activity.result.a.j("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e7);
            } catch (InvocationTargetException e8) {
                throw new m.c(androidx.activity.result.a.j("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e8);
            }
        }
    }

    public class f implements a1 {
        public f(a0 a0Var) {
        }
    }

    public class g implements Runnable {
        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a0.this.C(true);
        }
    }

    public class h implements e0 {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.m f886f;

        public h(a0 a0Var, androidx.fragment.app.m mVar) {
            this.f886f = mVar;
        }

        @Override // androidx.fragment.app.e0
        public void g(a0 a0Var, androidx.fragment.app.m mVar) {
            Objects.requireNonNull(this.f886f);
        }
    }

    public class i implements androidx.activity.result.c<androidx.activity.result.b> {
        public i() {
        }

        @Override // androidx.activity.result.c
        public void a(androidx.activity.result.b bVar) {
            StringBuilder sbA;
            androidx.activity.result.b bVar2 = bVar;
            k kVarPollFirst = a0.this.f880z.pollFirst();
            if (kVarPollFirst == null) {
                sbA = new StringBuilder();
                sbA.append("No Activities were started for result for ");
                sbA.append(this);
            } else {
                String str = kVarPollFirst.f888f;
                int i3 = kVarPollFirst.g;
                androidx.fragment.app.m mVarH = a0.this.c.h(str);
                if (mVarH != null) {
                    mVarH.E(i3, bVar2.f95f, bVar2.g);
                    return;
                }
                sbA = p.g.a("Activity result delivered for unknown Fragment ", str);
            }
            Log.w("FragmentManager", sbA.toString());
        }
    }

    public static class j extends b.a<Object, androidx.activity.result.b> {
        @Override // b.a
        public androidx.activity.result.b a(int i3, Intent intent) {
            return new androidx.activity.result.b(i3, intent);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class k implements Parcelable {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f888f;
        public int g;

        public class a implements Parcelable.Creator<k> {
            @Override // android.os.Parcelable.Creator
            public k createFromParcel(Parcel parcel) {
                return new k(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public k[] newArray(int i3) {
                return new k[i3];
            }
        }

        public k(Parcel parcel) {
            this.f888f = parcel.readString();
            this.g = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeString(this.f888f);
            parcel.writeInt(this.g);
        }
    }

    public interface l {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class m implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f889a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f890b;

        public m(String str, int i3, int i5) {
            this.f889a = i3;
            this.f890b = i5;
        }

        @Override // androidx.fragment.app.a0.l
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            androidx.fragment.app.m mVar = a0.this.t;
            if (mVar == null || this.f889a >= 0 || !mVar.j().V()) {
                return a0.this.W(arrayList, arrayList2, null, this.f889a, this.f890b);
            }
            return false;
        }
    }

    public static class n implements m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.fragment.app.a f892b;
        public int c;

        public void a() {
            boolean z4 = this.c > 0;
            Iterator it = this.f892b.f858p.c.n().iterator();
            while (it.hasNext()) {
                ((androidx.fragment.app.m) it.next()).e0(null);
            }
            androidx.fragment.app.a aVar = this.f892b;
            aVar.f858p.g(aVar, this.f891a, !z4, true);
        }
    }

    public static boolean N(int i3) {
        return Log.isLoggable("FragmentManager", i3);
    }

    public void A(l lVar, boolean z4) {
        if (!z4) {
            if (this.f873q == null) {
                if (!this.D) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (R()) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.f861a) {
            if (this.f873q == null) {
                if (!z4) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f861a.add(lVar);
                b0();
            }
        }
    }

    public final void B(boolean z4) {
        if (this.f862b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f873q == null) {
            if (!this.D) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.f873q.f1101h.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z4 && R()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.F == null) {
            this.F = new ArrayList<>();
            this.G = new ArrayList<>();
        }
        this.f862b = true;
        try {
            F(null, null);
        } finally {
            this.f862b = false;
        }
    }

    public boolean C(boolean z4) {
        boolean zA;
        B(z4);
        boolean z5 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.F;
            ArrayList<Boolean> arrayList2 = this.G;
            synchronized (this.f861a) {
                if (this.f861a.isEmpty()) {
                    zA = false;
                } else {
                    int size = this.f861a.size();
                    zA = false;
                    for (int i3 = 0; i3 < size; i3++) {
                        zA |= this.f861a.get(i3).a(arrayList, arrayList2);
                    }
                    this.f861a.clear();
                    this.f873q.f1101h.removeCallbacks(this.K);
                }
            }
            if (!zA) {
                i0();
                x();
                this.c.b();
                return z5;
            }
            this.f862b = true;
            try {
                Y(this.F, this.G);
                e();
                z5 = true;
            } catch (Throwable th) {
                e();
                throw th;
            }
        }
    }

    public void D(l lVar, boolean z4) {
        if (z4 && (this.f873q == null || this.D)) {
            return;
        }
        B(z4);
        ((androidx.fragment.app.a) lVar).a(this.F, this.G);
        this.f862b = true;
        try {
            Y(this.F, this.G);
            e();
            i0();
            x();
            this.c.b();
        } catch (Throwable th) {
            e();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x014c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i3, int i5) {
        ViewGroup viewGroup;
        int i6;
        int i7;
        ArrayList<Boolean> arrayList3 = arrayList2;
        boolean z4 = arrayList.get(i3).o;
        ArrayList<androidx.fragment.app.m> arrayList4 = this.H;
        if (arrayList4 == null) {
            this.H = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.H.addAll(this.c.n());
        androidx.fragment.app.m mVar = this.t;
        int i8 = i3;
        boolean z5 = false;
        while (true) {
            int i9 = 1;
            if (i8 >= i5) {
                this.H.clear();
                if (!z4 && this.f872p >= 1) {
                    for (int i10 = i3; i10 < i5; i10++) {
                        Iterator<i0.a> it = arrayList.get(i10).f955a.iterator();
                        while (it.hasNext()) {
                            androidx.fragment.app.m mVar2 = it.next().f967b;
                            if (mVar2 != null && mVar2.f1008w != null) {
                                this.c.q(h(mVar2));
                            }
                        }
                    }
                }
                int i11 = i3;
                while (i11 < i5) {
                    androidx.fragment.app.a aVar = arrayList.get(i11);
                    if (arrayList2.get(i11).booleanValue()) {
                        aVar.c(-1);
                        aVar.h(i11 == i5 + (-1));
                    } else {
                        aVar.c(1);
                        aVar.g();
                    }
                    i11++;
                }
                boolean zBooleanValue = arrayList2.get(i5 - 1).booleanValue();
                for (int i12 = i3; i12 < i5; i12++) {
                    androidx.fragment.app.a aVar2 = arrayList.get(i12);
                    if (zBooleanValue) {
                        for (int size = aVar2.f955a.size() - 1; size >= 0; size--) {
                            androidx.fragment.app.m mVar3 = aVar2.f955a.get(size).f967b;
                            if (mVar3 != null) {
                                h(mVar3).k();
                            }
                        }
                    } else {
                        Iterator<i0.a> it2 = aVar2.f955a.iterator();
                        while (it2.hasNext()) {
                            androidx.fragment.app.m mVar4 = it2.next().f967b;
                            if (mVar4 != null) {
                                h(mVar4).k();
                            }
                        }
                    }
                }
                S(this.f872p, true);
                HashSet<y0> hashSet = new HashSet();
                for (int i13 = i3; i13 < i5; i13++) {
                    Iterator<i0.a> it3 = arrayList.get(i13).f955a.iterator();
                    while (it3.hasNext()) {
                        androidx.fragment.app.m mVar5 = it3.next().f967b;
                        if (mVar5 != null && (viewGroup = mVar5.I) != null) {
                            hashSet.add(y0.g(viewGroup, L()));
                        }
                    }
                }
                for (y0 y0Var : hashSet) {
                    y0Var.f1108d = zBooleanValue;
                    y0Var.h();
                    y0Var.c();
                }
                for (int i14 = i3; i14 < i5; i14++) {
                    androidx.fragment.app.a aVar3 = arrayList.get(i14);
                    if (arrayList2.get(i14).booleanValue() && aVar3.f860r >= 0) {
                        aVar3.f860r = -1;
                    }
                    Objects.requireNonNull(aVar3);
                }
                return;
            }
            androidx.fragment.app.a aVar4 = arrayList.get(i8);
            int i15 = 3;
            if (arrayList3.get(i8).booleanValue()) {
                int i16 = 1;
                ArrayList<androidx.fragment.app.m> arrayList5 = this.H;
                int size2 = aVar4.f955a.size() - 1;
                while (size2 >= 0) {
                    i0.a aVar5 = aVar4.f955a.get(size2);
                    int i17 = aVar5.f966a;
                    if (i17 != i16) {
                        if (i17 != 3) {
                            switch (i17) {
                                case 6:
                                    arrayList5.add(aVar5.f967b);
                                    break;
                                case 8:
                                    mVar = null;
                                    break;
                                case 9:
                                    mVar = aVar5.f967b;
                                    break;
                                case 10:
                                    aVar5.f971h = aVar5.g;
                                    break;
                            }
                        }
                        size2--;
                        i16 = 1;
                    }
                    arrayList5.remove(aVar5.f967b);
                    size2--;
                    i16 = 1;
                }
            } else {
                ArrayList<androidx.fragment.app.m> arrayList6 = this.H;
                int i18 = 0;
                while (i18 < aVar4.f955a.size()) {
                    i0.a aVar6 = aVar4.f955a.get(i18);
                    int i19 = aVar6.f966a;
                    if (i19 == i9) {
                        i6 = 1;
                        arrayList6.add(aVar6.f967b);
                    } else if (i19 != 2) {
                        if (i19 == i15 || i19 == 6) {
                            arrayList6.remove(aVar6.f967b);
                            androidx.fragment.app.m mVar6 = aVar6.f967b;
                            if (mVar6 == mVar) {
                                aVar4.f955a.add(i18, new i0.a(9, mVar6));
                                i18++;
                                i6 = 1;
                                mVar = null;
                            }
                        } else {
                            if (i19 != 7) {
                                if (i19 == 8) {
                                    aVar4.f955a.add(i18, new i0.a(9, mVar));
                                    i18++;
                                    mVar = aVar6.f967b;
                                }
                            }
                            i6 = 1;
                            arrayList6.add(aVar6.f967b);
                        }
                        i6 = 1;
                    } else {
                        androidx.fragment.app.m mVar7 = aVar6.f967b;
                        int i20 = mVar7.B;
                        int size3 = arrayList6.size() - 1;
                        boolean z6 = false;
                        while (size3 >= 0) {
                            androidx.fragment.app.m mVar8 = arrayList6.get(size3);
                            if (mVar8.B != i20) {
                                i7 = i20;
                            } else if (mVar8 == mVar7) {
                                i7 = i20;
                                z6 = true;
                            } else {
                                if (mVar8 == mVar) {
                                    i7 = i20;
                                    aVar4.f955a.add(i18, new i0.a(9, mVar8));
                                    i18++;
                                    mVar = null;
                                } else {
                                    i7 = i20;
                                }
                                i0.a aVar7 = new i0.a(3, mVar8);
                                aVar7.c = aVar6.c;
                                aVar7.f969e = aVar6.f969e;
                                aVar7.f968d = aVar6.f968d;
                                aVar7.f970f = aVar6.f970f;
                                aVar4.f955a.add(i18, aVar7);
                                arrayList6.remove(mVar8);
                                i18++;
                            }
                            size3--;
                            i20 = i7;
                        }
                        if (z6) {
                            aVar4.f955a.remove(i18);
                            i18--;
                            i6 = 1;
                        } else {
                            i6 = 1;
                            aVar6.f966a = 1;
                            arrayList6.add(mVar7);
                        }
                    }
                    i18 += i6;
                    i9 = 1;
                    i15 = 3;
                }
            }
            z5 = z5 || aVar4.g;
            i8++;
            arrayList3 = arrayList2;
        }
    }

    public final void F(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<n> arrayList3 = this.I;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i3 = 0;
        while (i3 < size) {
            n nVar = this.I.get(i3);
            if (arrayList == null || nVar.f891a || (iIndexOf2 = arrayList.indexOf(nVar.f892b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf2).booleanValue()) {
                if ((nVar.c == 0) || (arrayList != null && nVar.f892b.j(arrayList, 0, arrayList.size()))) {
                    this.I.remove(i3);
                    i3--;
                    size--;
                    if (arrayList == null || nVar.f891a || (iIndexOf = arrayList.indexOf(nVar.f892b)) == -1 || arrayList2 == null || !arrayList2.get(iIndexOf).booleanValue()) {
                        nVar.a();
                    }
                }
                i3++;
            } else {
                this.I.remove(i3);
                i3--;
                size--;
            }
            androidx.fragment.app.a aVar = nVar.f892b;
            aVar.f858p.g(aVar, nVar.f891a, false, false);
            i3++;
        }
    }

    public androidx.fragment.app.m G(String str) {
        return this.c.g(str);
    }

    public androidx.fragment.app.m H(int i3) {
        h0 h0Var = this.c;
        int size = ((ArrayList) h0Var.f951f).size();
        while (true) {
            size--;
            if (size < 0) {
                for (g0 g0Var : ((HashMap) h0Var.g).values()) {
                    if (g0Var != null) {
                        androidx.fragment.app.m mVar = g0Var.c;
                        if (mVar.A == i3) {
                            return mVar;
                        }
                    }
                }
                return null;
            }
            androidx.fragment.app.m mVar2 = (androidx.fragment.app.m) ((ArrayList) h0Var.f951f).get(size);
            if (mVar2 != null && mVar2.A == i3) {
                return mVar2;
            }
        }
    }

    public androidx.fragment.app.m I(String str) {
        h0 h0Var = this.c;
        Objects.requireNonNull(h0Var);
        int size = ((ArrayList) h0Var.f951f).size();
        while (true) {
            size--;
            if (size < 0) {
                for (g0 g0Var : ((HashMap) h0Var.g).values()) {
                    if (g0Var != null) {
                        androidx.fragment.app.m mVar = g0Var.c;
                        if (str.equals(mVar.C)) {
                            return mVar;
                        }
                    }
                }
                return null;
            }
            androidx.fragment.app.m mVar2 = (androidx.fragment.app.m) ((ArrayList) h0Var.f951f).get(size);
            if (mVar2 != null && str.equals(mVar2.C)) {
                return mVar2;
            }
        }
    }

    public final ViewGroup J(androidx.fragment.app.m mVar) {
        ViewGroup viewGroup = mVar.I;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (mVar.B > 0 && this.f874r.q()) {
            View viewN = this.f874r.n(mVar.B);
            if (viewN instanceof ViewGroup) {
                return (ViewGroup) viewN;
            }
        }
        return null;
    }

    public w K() {
        androidx.fragment.app.m mVar = this.f875s;
        return mVar != null ? mVar.f1008w.K() : this.f876u;
    }

    public a1 L() {
        androidx.fragment.app.m mVar = this.f875s;
        return mVar != null ? mVar.f1008w.L() : this.v;
    }

    public void M(androidx.fragment.app.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "hide: " + mVar);
        }
        if (mVar.D) {
            return;
        }
        mVar.D = true;
        mVar.N = true ^ mVar.N;
        f0(mVar);
    }

    public final boolean O(androidx.fragment.app.m mVar) {
        a0 a0Var = mVar.f1010y;
        boolean zO = false;
        for (androidx.fragment.app.m mVar2 : (ArrayList) a0Var.c.j()) {
            if (mVar2 != null) {
                zO = a0Var.O(mVar2);
            }
            if (zO) {
                return true;
            }
        }
        return false;
    }

    public boolean P(androidx.fragment.app.m mVar) {
        a0 a0Var;
        if (mVar == null) {
            return true;
        }
        return mVar.G && ((a0Var = mVar.f1008w) == null || a0Var.P(mVar.f1011z));
    }

    public boolean Q(androidx.fragment.app.m mVar) {
        if (mVar == null) {
            return true;
        }
        a0 a0Var = mVar.f1008w;
        return mVar.equals(a0Var.t) && Q(a0Var.f875s);
    }

    public boolean R() {
        return this.B || this.C;
    }

    public void S(int i3, boolean z4) {
        x<?> xVar;
        if (this.f873q == null && i3 != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z4 || i3 != this.f872p) {
            this.f872p = i3;
            h0 h0Var = this.c;
            Iterator it = ((ArrayList) h0Var.f951f).iterator();
            while (it.hasNext()) {
                g0 g0Var = (g0) ((HashMap) h0Var.g).get(((androidx.fragment.app.m) it.next()).f999j);
                if (g0Var != null) {
                    g0Var.k();
                }
            }
            Iterator it2 = ((HashMap) h0Var.g).values().iterator();
            while (true) {
                boolean z5 = false;
                if (!it2.hasNext()) {
                    break;
                }
                g0 g0Var2 = (g0) it2.next();
                if (g0Var2 != null) {
                    g0Var2.k();
                    androidx.fragment.app.m mVar = g0Var2.c;
                    if (mVar.f1004q && !mVar.C()) {
                        z5 = true;
                    }
                    if (z5) {
                        h0Var.r(g0Var2);
                    }
                }
            }
            h0();
            if (this.A && (xVar = this.f873q) != null && this.f872p == 7) {
                xVar.w();
                this.A = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void T(androidx.fragment.app.m mVar, int i3) {
        int i5;
        ViewGroup viewGroup;
        g0 g0VarM = this.c.m(mVar.f999j);
        if (g0VarM == null) {
            g0VarM = new g0(this.f871n, this.c, mVar);
            g0VarM.f946e = 1;
        }
        g0 g0Var = g0VarM;
        int iMin = Math.min((mVar.f1005r && mVar.f1006s && mVar.f996f == 2) ? Math.max(i3, 2) : i3, g0Var.d());
        int i6 = mVar.f996f;
        if (i6 <= iMin) {
            if (i6 < iMin && !this.l.isEmpty()) {
                d(mVar);
            }
            int i7 = mVar.f996f;
            if (i7 != -1) {
                if (i7 != 0) {
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 4) {
                                if (i7 == 5) {
                                }
                            }
                            if (iMin > 5) {
                                g0Var.n();
                            }
                        }
                        if (iMin > 4) {
                            g0Var.p();
                        }
                        if (iMin > 5) {
                        }
                    }
                    if (iMin > 2) {
                        g0Var.a();
                    }
                    if (iMin > 4) {
                    }
                    if (iMin > 5) {
                    }
                }
                if (iMin > -1) {
                    g0Var.j();
                }
                if (iMin > 1) {
                    g0Var.f();
                }
                if (iMin > 2) {
                }
                if (iMin > 4) {
                }
                if (iMin > 5) {
                }
            } else if (iMin > -1) {
                g0Var.c();
            }
            if (iMin > 0) {
                g0Var.e();
            }
            if (iMin > -1) {
            }
            if (iMin > 1) {
            }
            if (iMin > 2) {
            }
            if (iMin > 4) {
            }
            if (iMin > 5) {
            }
        } else if (i6 > iMin) {
            if (i6 == 0) {
                i5 = iMin;
                if (i5 < 0) {
                    g0Var.i();
                }
                iMin = i5;
            } else {
                if (i6 != 1) {
                    if (i6 != 2) {
                        if (i6 != 4) {
                            if (i6 != 5) {
                                if (i6 == 7) {
                                    if (iMin < 7) {
                                        g0Var.l();
                                    }
                                }
                            }
                            if (iMin < 5) {
                                g0Var.q();
                            }
                        }
                        if (iMin < 4) {
                            if (N(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + mVar);
                            }
                            if (mVar.J != null && this.f873q.v(mVar) && mVar.f997h == null) {
                                g0Var.o();
                            }
                        }
                    }
                    if (iMin < 2) {
                        t.a aVarA = null;
                        View view = mVar.J;
                        if (view != null && (viewGroup = mVar.I) != null) {
                            viewGroup.endViewTransition(view);
                            mVar.J.clearAnimation();
                            if (!mVar.D()) {
                                if (this.f872p > -1 && !this.D && mVar.J.getVisibility() == 0 && mVar.O >= 0.0f) {
                                    aVarA = t.a(this.f873q.g, mVar, false, mVar.t());
                                }
                                mVar.O = 0.0f;
                                ViewGroup viewGroup2 = mVar.I;
                                View view2 = mVar.J;
                                if (aVarA != null) {
                                    p0.a aVar = this.f870m;
                                    viewGroup2.startViewTransition(view2);
                                    c0.a aVar2 = new c0.a();
                                    aVar2.b(new q(mVar));
                                    d dVar = (d) aVar;
                                    dVar.b(mVar, aVar2);
                                    if (aVarA.f1084a != null) {
                                        t.b bVar = new t.b(aVarA.f1084a, viewGroup2, view2);
                                        mVar.Y(mVar.J);
                                        bVar.setAnimationListener(new r(viewGroup2, mVar, dVar, aVar2));
                                        mVar.J.startAnimation(bVar);
                                    } else {
                                        Animator animator = aVarA.f1085b;
                                        mVar.a0(animator);
                                        animator.addListener(new s(viewGroup2, view2, mVar, dVar, aVar2));
                                        animator.setTarget(mVar.J);
                                        animator.start();
                                    }
                                }
                                viewGroup2.removeView(view2);
                                if (N(2)) {
                                    Log.v("FragmentManager", "Removing view " + view2 + " for fragment " + mVar + " from container " + viewGroup2);
                                }
                                if (viewGroup2 != mVar.I) {
                                    return;
                                }
                            }
                        }
                        if (this.l.get(mVar) == null) {
                            g0Var.h();
                        }
                    }
                }
                if (iMin < 1) {
                    if (this.l.get(mVar) != null) {
                        i5 = 1;
                        if (i5 < 0) {
                        }
                        iMin = i5;
                    } else {
                        g0Var.g();
                        i5 = iMin;
                        if (i5 < 0) {
                        }
                        iMin = i5;
                    }
                }
            }
        }
        if (mVar.f996f != iMin) {
            if (N(3)) {
                Log.d("FragmentManager", "moveToState: Fragment state for " + mVar + " not updated inline; expected state " + iMin + " found " + mVar.f996f);
            }
            mVar.f996f = iMin;
        }
    }

    public void U() {
        if (this.f873q == null) {
            return;
        }
        this.B = false;
        this.C = false;
        this.J.g = false;
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                mVar.f1010y.U();
            }
        }
    }

    public boolean V() {
        C(false);
        B(true);
        androidx.fragment.app.m mVar = this.t;
        if (mVar != null && mVar.j().V()) {
            return true;
        }
        boolean zW = W(this.F, this.G, null, -1, 0);
        if (zW) {
            this.f862b = true;
            try {
                Y(this.F, this.G);
            } finally {
                e();
            }
        }
        i0();
        x();
        this.c.b();
        return zW;
    }

    public boolean W(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i3, int i5) {
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f863d;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i3 < 0 && (i5 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f863d.remove(size));
            arrayList2.add(Boolean.TRUE);
        } else {
            int i6 = -1;
            if (str != null || i3 >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f863d.get(size2);
                    if ((str != null && str.equals(aVar.f960h)) || (i3 >= 0 && i3 == aVar.f860r)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i5 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f863d.get(size2);
                        if (str == null || !str.equals(aVar2.f960h)) {
                            if (i3 < 0 || i3 != aVar2.f860r) {
                                break;
                            }
                        }
                    }
                }
                i6 = size2;
            }
            if (i6 == this.f863d.size() - 1) {
                return false;
            }
            for (int size3 = this.f863d.size() - 1; size3 > i6; size3--) {
                arrayList.add(this.f863d.remove(size3));
                arrayList2.add(Boolean.TRUE);
            }
        }
        return true;
    }

    public void X(androidx.fragment.app.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "remove: " + mVar + " nesting=" + mVar.v);
        }
        boolean z4 = !mVar.C();
        if (!mVar.E || z4) {
            this.c.s(mVar);
            if (O(mVar)) {
                this.A = true;
            }
            mVar.f1004q = true;
            f0(mVar);
        }
    }

    public final void Y(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        F(arrayList, arrayList2);
        int size = arrayList.size();
        int i3 = 0;
        int i5 = 0;
        while (i3 < size) {
            if (!arrayList.get(i3).o) {
                if (i5 != i3) {
                    E(arrayList, arrayList2, i5, i3);
                }
                i5 = i3 + 1;
                if (arrayList2.get(i3).booleanValue()) {
                    while (i5 < size && arrayList2.get(i5).booleanValue() && !arrayList.get(i5).o) {
                        i5++;
                    }
                }
                E(arrayList, arrayList2, i3, i5);
                i3 = i5 - 1;
            }
            i3++;
        }
        if (i5 != size) {
            E(arrayList, arrayList2, i5, size);
        }
    }

    public void Z(Parcelable parcelable) {
        g0 g0Var;
        if (parcelable == null) {
            return;
        }
        c0 c0Var = (c0) parcelable;
        if (c0Var.f912f == null) {
            return;
        }
        ((HashMap) this.c.g).clear();
        for (f0 f0Var : c0Var.f912f) {
            if (f0Var != null) {
                androidx.fragment.app.m mVar = this.J.f923b.get(f0Var.g);
                if (mVar != null) {
                    if (N(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + mVar);
                    }
                    g0Var = new g0(this.f871n, this.c, mVar, f0Var);
                } else {
                    g0Var = new g0(this.f871n, this.c, this.f873q.g.getClassLoader(), K(), f0Var);
                }
                androidx.fragment.app.m mVar2 = g0Var.c;
                mVar2.f1008w = this;
                if (N(2)) {
                    StringBuilder sbL = androidx.activity.result.a.l("restoreSaveState: active (");
                    sbL.append(mVar2.f999j);
                    sbL.append("): ");
                    sbL.append(mVar2);
                    Log.v("FragmentManager", sbL.toString());
                }
                g0Var.m(this.f873q.g.getClassLoader());
                this.c.q(g0Var);
                g0Var.f946e = this.f872p;
            }
        }
        d0 d0Var = this.J;
        Objects.requireNonNull(d0Var);
        for (androidx.fragment.app.m mVar3 : new ArrayList(d0Var.f923b.values())) {
            if (!this.c.e(mVar3.f999j)) {
                if (N(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + mVar3 + " that was not found in the set of active Fragments " + c0Var.f912f);
                }
                this.J.b(mVar3);
                mVar3.f1008w = this;
                g0 g0Var2 = new g0(this.f871n, this.c, mVar3);
                g0Var2.f946e = 1;
                g0Var2.k();
                mVar3.f1004q = true;
                g0Var2.k();
            }
        }
        h0 h0Var = this.c;
        ArrayList<String> arrayList = c0Var.g;
        ((ArrayList) h0Var.f951f).clear();
        if (arrayList != null) {
            for (String str : arrayList) {
                androidx.fragment.app.m mVarG = h0Var.g(str);
                if (mVarG == null) {
                    throw new IllegalStateException(androidx.activity.result.a.j("No instantiated fragment for (", str, ")"));
                }
                if (N(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + mVarG);
                }
                h0Var.a(mVarG);
            }
        }
        if (c0Var.f913h != null) {
            this.f863d = new ArrayList<>(c0Var.f913h.length);
            int i3 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = c0Var.f913h;
                if (i3 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i3];
                Objects.requireNonNull(bVar);
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    int[] iArr = bVar.f893f;
                    if (i5 >= iArr.length) {
                        break;
                    }
                    i0.a aVar2 = new i0.a();
                    int i7 = i5 + 1;
                    aVar2.f966a = iArr[i5];
                    if (N(2)) {
                        Log.v("FragmentManager", "Instantiate " + aVar + " op #" + i6 + " base fragment #" + bVar.f893f[i7]);
                    }
                    String str2 = bVar.g.get(i6);
                    aVar2.f967b = str2 != null ? this.c.g(str2) : null;
                    aVar2.g = d.c.values()[bVar.f894h[i6]];
                    aVar2.f971h = d.c.values()[bVar.f895i[i6]];
                    int[] iArr2 = bVar.f893f;
                    int i8 = i7 + 1;
                    int i9 = iArr2[i7];
                    aVar2.c = i9;
                    int i10 = i8 + 1;
                    int i11 = iArr2[i8];
                    aVar2.f968d = i11;
                    int i12 = i10 + 1;
                    int i13 = iArr2[i10];
                    aVar2.f969e = i13;
                    int i14 = iArr2[i12];
                    aVar2.f970f = i14;
                    aVar.f956b = i9;
                    aVar.c = i11;
                    aVar.f957d = i13;
                    aVar.f958e = i14;
                    aVar.b(aVar2);
                    i6++;
                    i5 = i12 + 1;
                }
                aVar.f959f = bVar.f896j;
                aVar.f960h = bVar.f897k;
                aVar.f860r = bVar.l;
                aVar.g = true;
                aVar.f961i = bVar.f898m;
                aVar.f962j = bVar.f899n;
                aVar.f963k = bVar.o;
                aVar.l = bVar.f900p;
                aVar.f964m = bVar.f901q;
                aVar.f965n = bVar.f902r;
                aVar.o = bVar.f903s;
                aVar.c(1);
                if (N(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i3 + " (index " + aVar.f860r + "): " + aVar);
                    PrintWriter printWriter = new PrintWriter(new v0("FragmentManager"));
                    aVar.f("  ", printWriter, false);
                    printWriter.close();
                }
                this.f863d.add(aVar);
                i3++;
            }
        } else {
            this.f863d = null;
        }
        this.f867i.set(c0Var.f914i);
        String str3 = c0Var.f915j;
        if (str3 != null) {
            androidx.fragment.app.m mVarG2 = G(str3);
            this.t = mVarG2;
            t(mVarG2);
        }
        ArrayList<String> arrayList2 = c0Var.f916k;
        if (arrayList2 != null) {
            for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                Bundle bundle = c0Var.l.get(i15);
                bundle.setClassLoader(this.f873q.g.getClassLoader());
                this.f868j.put(arrayList2.get(i15), bundle);
            }
        }
        this.f880z = new ArrayDeque<>(c0Var.f917m);
    }

    public g0 a(androidx.fragment.app.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "add: " + mVar);
        }
        g0 g0VarH = h(mVar);
        mVar.f1008w = this;
        this.c.q(g0VarH);
        if (!mVar.E) {
            this.c.a(mVar);
            mVar.f1004q = false;
            if (mVar.J == null) {
                mVar.N = false;
            }
            if (O(mVar)) {
                this.A = true;
            }
        }
        return g0VarH;
    }

    public Parcelable a0() {
        int i3;
        androidx.fragment.app.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Iterator it = ((HashSet) f()).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            y0 y0Var = (y0) it.next();
            if (y0Var.f1109e) {
                y0Var.f1109e = false;
                y0Var.c();
            }
        }
        z();
        C(true);
        this.B = true;
        this.J.g = true;
        h0 h0Var = this.c;
        Objects.requireNonNull(h0Var);
        ArrayList<f0> arrayList2 = new ArrayList<>(((HashMap) h0Var.g).size());
        Iterator it2 = ((HashMap) h0Var.g).values().iterator();
        while (true) {
            bVarArr = null;
            bVarArr = null;
            if (!it2.hasNext()) {
                break;
            }
            g0 g0Var = (g0) it2.next();
            if (g0Var != null) {
                androidx.fragment.app.m mVar = g0Var.c;
                f0 f0Var = new f0(mVar);
                androidx.fragment.app.m mVar2 = g0Var.c;
                if (mVar2.f996f <= -1 || f0Var.f940r != null) {
                    f0Var.f940r = mVar2.g;
                } else {
                    Bundle bundle = new Bundle();
                    androidx.fragment.app.m mVar3 = g0Var.c;
                    mVar3.N(bundle);
                    mVar3.U.b(bundle);
                    Parcelable parcelableA0 = mVar3.f1010y.a0();
                    if (parcelableA0 != null) {
                        bundle.putParcelable("android:support:fragments", parcelableA0);
                    }
                    g0Var.f943a.j(g0Var.c, bundle, false);
                    Bundle bundle2 = bundle.isEmpty() ? null : bundle;
                    if (g0Var.c.J != null) {
                        g0Var.o();
                    }
                    if (g0Var.c.f997h != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putSparseParcelableArray("android:view_state", g0Var.c.f997h);
                    }
                    if (g0Var.c.f998i != null) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBundle("android:view_registry_state", g0Var.c.f998i);
                    }
                    if (!g0Var.c.L) {
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putBoolean("android:user_visible_hint", g0Var.c.L);
                    }
                    f0Var.f940r = bundle2;
                    if (g0Var.c.f1001m != null) {
                        if (bundle2 == null) {
                            f0Var.f940r = new Bundle();
                        }
                        f0Var.f940r.putString("android:target_state", g0Var.c.f1001m);
                        int i5 = g0Var.c.f1002n;
                        if (i5 != 0) {
                            f0Var.f940r.putInt("android:target_req_state", i5);
                        }
                    }
                }
                arrayList2.add(f0Var);
                if (N(2)) {
                    Log.v("FragmentManager", "Saved state of " + mVar + ": " + f0Var.f940r);
                }
            }
        }
        if (arrayList2.isEmpty()) {
            if (N(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        h0 h0Var2 = this.c;
        synchronized (((ArrayList) h0Var2.f951f)) {
            if (((ArrayList) h0Var2.f951f).isEmpty()) {
                arrayList = null;
            } else {
                arrayList = new ArrayList<>(((ArrayList) h0Var2.f951f).size());
                for (androidx.fragment.app.m mVar4 : (ArrayList) h0Var2.f951f) {
                    arrayList.add(mVar4.f999j);
                    if (N(2)) {
                        Log.v("FragmentManager", "saveAllState: adding fragment (" + mVar4.f999j + "): " + mVar4);
                    }
                }
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f863d;
        if (arrayList3 != null && (size = arrayList3.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (i3 = 0; i3 < size; i3++) {
                bVarArr[i3] = new androidx.fragment.app.b(this.f863d.get(i3));
                if (N(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i3 + ": " + this.f863d.get(i3));
                }
            }
        }
        c0 c0Var = new c0();
        c0Var.f912f = arrayList2;
        c0Var.g = arrayList;
        c0Var.f913h = bVarArr;
        c0Var.f914i = this.f867i.get();
        androidx.fragment.app.m mVar5 = this.t;
        if (mVar5 != null) {
            c0Var.f915j = mVar5.f999j;
        }
        c0Var.f916k.addAll(this.f868j.keySet());
        c0Var.l.addAll(this.f868j.values());
        c0Var.f917m = new ArrayList<>(this.f880z);
        return c0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    @SuppressLint({"SyntheticAccessor"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(x<?> xVar, androidx.activity.result.d dVar, androidx.fragment.app.m mVar) {
        e0 hVar;
        r1.d dVar2;
        String str;
        if (this.f873q != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f873q = xVar;
        this.f874r = dVar;
        this.f875s = mVar;
        if (mVar == null) {
            if (xVar instanceof e0) {
                hVar = (e0) xVar;
            }
            if (this.f875s != null) {
                i0();
            }
            if (xVar instanceof androidx.activity.c) {
                androidx.activity.c cVar = (androidx.activity.c) xVar;
                OnBackPressedDispatcher onBackPressedDispatcherB = cVar.b();
                this.g = onBackPressedDispatcherB;
                androidx.lifecycle.g gVar = cVar;
                if (mVar != null) {
                    gVar = mVar;
                }
                onBackPressedDispatcherB.a(gVar, this.f866h);
            }
            if (mVar == null) {
                d0 d0Var = mVar.f1008w.J;
                d0 d0Var2 = d0Var.c.get(mVar.f999j);
                if (d0Var2 == null) {
                    d0Var2 = new d0(d0Var.f925e);
                    d0Var.c.put(mVar.f999j, d0Var2);
                }
                this.J = d0Var2;
            } else if (xVar instanceof androidx.lifecycle.t) {
                androidx.lifecycle.s sVarH = ((androidx.lifecycle.t) xVar).h();
                Object obj = d0.f922h;
                String canonicalName = d0.class.getCanonicalName();
                if (canonicalName == null) {
                    throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
                }
                String strI = androidx.activity.result.a.i("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
                androidx.lifecycle.o oVarA = sVarH.f1166a.get(strI);
                if (!d0.class.isInstance(oVarA)) {
                    oVarA = obj instanceof androidx.lifecycle.q ? ((androidx.lifecycle.q) obj).a(strI, d0.class) : ((d0.a) obj).a(d0.class);
                    androidx.lifecycle.o oVarPut = sVarH.f1166a.put(strI, oVarA);
                    if (oVarPut != null) {
                        oVarPut.a();
                    }
                } else if (obj instanceof androidx.lifecycle.r) {
                }
                this.J = (d0) oVarA;
            } else {
                this.J = new d0(false);
            }
            this.J.g = R();
            this.c.f952h = this.J;
            dVar2 = this.f873q;
            if (dVar2 instanceof androidx.activity.result.f) {
                return;
            }
            androidx.activity.result.e eVarD = ((androidx.activity.result.f) dVar2).d();
            if (mVar != null) {
                str = mVar.f999j + ":";
            } else {
                str = "";
            }
            String strI2 = androidx.activity.result.a.i("FragmentManager:", str);
            this.f877w = eVarD.b(androidx.activity.result.a.i(strI2, "StartActivityForResult"), new b.b(1), new i());
            this.f878x = eVarD.b(androidx.activity.result.a.i(strI2, "StartIntentSenderForResult"), new j(), new a());
            this.f879y = eVarD.b(androidx.activity.result.a.i(strI2, "RequestPermissions"), new b.b(0), new b());
            return;
        }
        hVar = new h(this, mVar);
        this.o.add(hVar);
        if (this.f875s != null) {
        }
        if (xVar instanceof androidx.activity.c) {
        }
        if (mVar == null) {
        }
        this.J.g = R();
        this.c.f952h = this.J;
        dVar2 = this.f873q;
        if (dVar2 instanceof androidx.activity.result.f) {
        }
    }

    public void b0() {
        synchronized (this.f861a) {
            ArrayList<n> arrayList = this.I;
            boolean z4 = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z5 = this.f861a.size() == 1;
            if (z4 || z5) {
                this.f873q.f1101h.removeCallbacks(this.K);
                this.f873q.f1101h.post(this.K);
                i0();
            }
        }
    }

    public void c(androidx.fragment.app.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "attach: " + mVar);
        }
        if (mVar.E) {
            mVar.E = false;
            if (mVar.f1003p) {
                return;
            }
            this.c.a(mVar);
            if (N(2)) {
                Log.v("FragmentManager", "add from attach: " + mVar);
            }
            if (O(mVar)) {
                this.A = true;
            }
        }
    }

    public void c0(androidx.fragment.app.m mVar, boolean z4) {
        ViewGroup viewGroupJ = J(mVar);
        if (viewGroupJ == null || !(viewGroupJ instanceof u)) {
            return;
        }
        ((u) viewGroupJ).setDrawDisappearingViewsLast(!z4);
    }

    public final void d(androidx.fragment.app.m mVar) {
        HashSet<c0.a> hashSet = this.l.get(mVar);
        if (hashSet != null) {
            Iterator<c0.a> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            hashSet.clear();
            i(mVar);
            this.l.remove(mVar);
        }
    }

    public void d0(androidx.fragment.app.m mVar, d.c cVar) {
        if (mVar.equals(G(mVar.f999j)) && (mVar.f1009x == null || mVar.f1008w == this)) {
            mVar.Q = cVar;
            return;
        }
        throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
    }

    public final void e() {
        this.f862b = false;
        this.G.clear();
        this.F.clear();
    }

    public void e0(androidx.fragment.app.m mVar) {
        if (mVar == null || (mVar.equals(G(mVar.f999j)) && (mVar.f1009x == null || mVar.f1008w == this))) {
            androidx.fragment.app.m mVar2 = this.t;
            this.t = mVar;
            t(mVar2);
            t(this.t);
            return;
        }
        throw new IllegalArgumentException("Fragment " + mVar + " is not an active fragment of FragmentManager " + this);
    }

    public final Set<y0> f() {
        HashSet hashSet = new HashSet();
        Iterator it = ((ArrayList) this.c.i()).iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((g0) it.next()).c.I;
            if (viewGroup != null) {
                hashSet.add(y0.g(viewGroup, L()));
            }
        }
        return hashSet;
    }

    public final void f0(androidx.fragment.app.m mVar) {
        ViewGroup viewGroupJ = J(mVar);
        if (viewGroupJ != null) {
            if (mVar.v() + mVar.u() + mVar.o() + mVar.l() > 0) {
                if (viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    viewGroupJ.setTag(R.id.visible_removing_fragment_view_tag, mVar);
                }
                ((androidx.fragment.app.m) viewGroupJ.getTag(R.id.visible_removing_fragment_view_tag)).f0(mVar.t());
            }
        }
    }

    public void g(androidx.fragment.app.a aVar, boolean z4, boolean z5, boolean z6) {
        if (z4) {
            aVar.h(z6);
        } else {
            aVar.g();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z4));
        if (z5 && this.f872p >= 1) {
            p0.p(this.f873q.g, this.f874r, arrayList, arrayList2, 0, 1, true, this.f870m);
        }
        if (z6) {
            S(this.f872p, true);
        }
        for (androidx.fragment.app.m mVar : (ArrayList) this.c.j()) {
            if (mVar != null) {
                View view = mVar.J;
            }
        }
    }

    public void g0(androidx.fragment.app.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "show: " + mVar);
        }
        if (mVar.D) {
            mVar.D = false;
            mVar.N = !mVar.N;
        }
    }

    public g0 h(androidx.fragment.app.m mVar) {
        g0 g0VarM = this.c.m(mVar.f999j);
        if (g0VarM != null) {
            return g0VarM;
        }
        g0 g0Var = new g0(this.f871n, this.c, mVar);
        g0Var.m(this.f873q.g.getClassLoader());
        g0Var.f946e = this.f872p;
        return g0Var;
    }

    public final void h0() {
        for (g0 g0Var : (ArrayList) this.c.i()) {
            androidx.fragment.app.m mVar = g0Var.c;
            if (mVar.K) {
                if (this.f862b) {
                    this.E = true;
                } else {
                    mVar.K = false;
                    g0Var.k();
                }
            }
        }
    }

    public final void i(androidx.fragment.app.m mVar) {
        mVar.S();
        this.f871n.n(mVar, false);
        mVar.I = null;
        mVar.J = null;
        mVar.S = null;
        mVar.T.h(null);
        mVar.f1006s = false;
    }

    public final void i0() {
        synchronized (this.f861a) {
            if (!this.f861a.isEmpty()) {
                this.f866h.f93a = true;
                return;
            }
            androidx.activity.b bVar = this.f866h;
            ArrayList<androidx.fragment.app.a> arrayList = this.f863d;
            bVar.f93a = (arrayList != null ? arrayList.size() : 0) > 0 && Q(this.f875s);
        }
    }

    public void j(androidx.fragment.app.m mVar) {
        if (N(2)) {
            Log.v("FragmentManager", "detach: " + mVar);
        }
        if (mVar.E) {
            return;
        }
        mVar.E = true;
        if (mVar.f1003p) {
            if (N(2)) {
                Log.v("FragmentManager", "remove from detach: " + mVar);
            }
            this.c.s(mVar);
            if (O(mVar)) {
                this.A = true;
            }
            f0(mVar);
        }
    }

    public void k(Configuration configuration) {
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                mVar.onConfigurationChanged(configuration);
                mVar.f1010y.k(configuration);
            }
        }
    }

    public boolean l(MenuItem menuItem) {
        if (this.f872p < 1) {
            return false;
        }
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                if (!mVar.D ? mVar.f1010y.l(menuItem) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public void m() {
        this.B = false;
        this.C = false;
        this.J.g = false;
        w(1);
    }

    public boolean n(Menu menu, MenuInflater menuInflater) {
        if (this.f872p < 1) {
            return false;
        }
        ArrayList<androidx.fragment.app.m> arrayList = null;
        boolean z4 = false;
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null && P(mVar)) {
                if (!mVar.D ? mVar.f1010y.n(menu, menuInflater) | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(mVar);
                    z4 = true;
                }
            }
        }
        if (this.f864e != null) {
            for (int i3 = 0; i3 < this.f864e.size(); i3++) {
                androidx.fragment.app.m mVar2 = this.f864e.get(i3);
                if (arrayList == null || !arrayList.contains(mVar2)) {
                    Objects.requireNonNull(mVar2);
                }
            }
        }
        this.f864e = arrayList;
        return z4;
    }

    public void o() {
        this.D = true;
        C(true);
        z();
        w(-1);
        this.f873q = null;
        this.f874r = null;
        this.f875s = null;
        if (this.g != null) {
            Iterator<androidx.activity.a> it = this.f866h.f94b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.g = null;
        }
        androidx.activity.result.d dVar = this.f877w;
        if (dVar != null) {
            dVar.r();
            this.f878x.r();
            this.f879y.r();
        }
    }

    public void p() {
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                mVar.T();
            }
        }
    }

    public void q(boolean z4) {
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                mVar.f1010y.q(z4);
            }
        }
    }

    public boolean r(MenuItem menuItem) {
        if (this.f872p < 1) {
            return false;
        }
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                if (!mVar.D ? mVar.f1010y.r(menuItem) : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public void s(Menu menu) {
        if (this.f872p < 1) {
            return;
        }
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null && !mVar.D) {
                mVar.f1010y.s(menu);
            }
        }
    }

    public final void t(androidx.fragment.app.m mVar) {
        if (mVar == null || !mVar.equals(G(mVar.f999j))) {
            return;
        }
        boolean zQ = mVar.f1008w.Q(mVar);
        Boolean bool = mVar.o;
        if (bool == null || bool.booleanValue() != zQ) {
            mVar.o = Boolean.valueOf(zQ);
            a0 a0Var = mVar.f1010y;
            a0Var.i0();
            a0Var.t(a0Var.t);
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.fragment.app.m mVar = this.f875s;
        if (mVar != null) {
            sb.append(mVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f875s;
        } else {
            x<?> xVar = this.f873q;
            if (xVar == null) {
                sb.append("null");
                sb.append("}}");
                return sb.toString();
            }
            sb.append(xVar.getClass().getSimpleName());
            sb.append("{");
            obj = this.f873q;
        }
        sb.append(Integer.toHexString(System.identityHashCode(obj)));
        sb.append("}");
        sb.append("}}");
        return sb.toString();
    }

    public void u(boolean z4) {
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null) {
                mVar.f1010y.u(z4);
            }
        }
    }

    public boolean v(Menu menu) {
        boolean z4 = false;
        if (this.f872p < 1) {
            return false;
        }
        for (androidx.fragment.app.m mVar : this.c.n()) {
            if (mVar != null && P(mVar) && mVar.U(menu)) {
                z4 = true;
            }
        }
        return z4;
    }

    public final void w(int i3) {
        try {
            this.f862b = true;
            for (g0 g0Var : ((HashMap) this.c.g).values()) {
                if (g0Var != null) {
                    g0Var.f946e = i3;
                }
            }
            S(i3, false);
            Iterator it = ((HashSet) f()).iterator();
            while (it.hasNext()) {
                ((y0) it.next()).e();
            }
            this.f862b = false;
            C(true);
        } catch (Throwable th) {
            this.f862b = false;
            throw th;
        }
    }

    public final void x() {
        if (this.E) {
            this.E = false;
            h0();
        }
    }

    public void y(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String strI = androidx.activity.result.a.i(str, "    ");
        h0 h0Var = this.c;
        Objects.requireNonNull(h0Var);
        String str2 = str + "    ";
        if (!((HashMap) h0Var.g).isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (g0 g0Var : ((HashMap) h0Var.g).values()) {
                printWriter.print(str);
                if (g0Var != null) {
                    androidx.fragment.app.m mVar = g0Var.c;
                    printWriter.println(mVar);
                    mVar.e(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size3 = ((ArrayList) h0Var.f951f).size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i3 = 0; i3 < size3; i3++) {
                androidx.fragment.app.m mVar2 = (androidx.fragment.app.m) ((ArrayList) h0Var.f951f).get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(mVar2.toString());
            }
        }
        ArrayList<androidx.fragment.app.m> arrayList = this.f864e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i5 = 0; i5 < size2; i5++) {
                androidx.fragment.app.m mVar3 = this.f864e.get(i5);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i5);
                printWriter.print(": ");
                printWriter.println(mVar3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f863d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i6 = 0; i6 < size; i6++) {
                androidx.fragment.app.a aVar = this.f863d.get(i6);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i6);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.f(strI, printWriter, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f867i.get());
        synchronized (this.f861a) {
            int size4 = this.f861a.size();
            if (size4 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i7 = 0; i7 < size4; i7++) {
                    Object obj = (l) this.f861a.get(i7);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i7);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f873q);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f874r);
        if (this.f875s != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f875s);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f872p);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.B);
        printWriter.print(" mStopped=");
        printWriter.print(this.C);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.D);
        if (this.A) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.A);
        }
    }

    public final void z() {
        Iterator it = ((HashSet) f()).iterator();
        while (it.hasNext()) {
            ((y0) it.next()).e();
        }
    }
}
