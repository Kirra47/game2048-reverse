package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;
import p.g;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f718d = {0, 4, 8};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static SparseIntArray f719e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public HashMap<String, s.a> f720a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f721b = true;
    public HashMap<Integer, a> c = new HashMap<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d f723b = new d();
        public final c c = new c();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final C0005b f724d = new C0005b();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final e f725e = new e();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public HashMap<String, s.a> f726f = new HashMap<>();

        public void a(ConstraintLayout.a aVar) {
            C0005b c0005b = this.f724d;
            aVar.f679d = c0005b.f740h;
            aVar.f681e = c0005b.f742i;
            aVar.f683f = c0005b.f744j;
            aVar.g = c0005b.f746k;
            aVar.f686h = c0005b.l;
            aVar.f688i = c0005b.f747m;
            aVar.f690j = c0005b.f748n;
            aVar.f692k = c0005b.o;
            aVar.l = c0005b.f749p;
            aVar.f697p = c0005b.f750q;
            aVar.f698q = c0005b.f751r;
            aVar.f699r = c0005b.f752s;
            aVar.f700s = c0005b.t;
            ((ViewGroup.MarginLayoutParams) aVar).leftMargin = c0005b.D;
            ((ViewGroup.MarginLayoutParams) aVar).rightMargin = c0005b.E;
            ((ViewGroup.MarginLayoutParams) aVar).topMargin = c0005b.F;
            ((ViewGroup.MarginLayoutParams) aVar).bottomMargin = c0005b.G;
            aVar.f703x = c0005b.O;
            aVar.f704y = c0005b.N;
            aVar.f701u = c0005b.K;
            aVar.f702w = c0005b.M;
            aVar.f705z = c0005b.f753u;
            aVar.A = c0005b.v;
            aVar.f695m = c0005b.f755x;
            aVar.f696n = c0005b.f756y;
            aVar.o = c0005b.f757z;
            aVar.B = c0005b.f754w;
            aVar.P = c0005b.A;
            aVar.Q = c0005b.B;
            aVar.E = c0005b.P;
            aVar.D = c0005b.Q;
            aVar.G = c0005b.S;
            aVar.F = c0005b.R;
            aVar.S = c0005b.f741h0;
            aVar.T = c0005b.f743i0;
            aVar.H = c0005b.T;
            aVar.I = c0005b.U;
            aVar.L = c0005b.V;
            aVar.M = c0005b.W;
            aVar.J = c0005b.X;
            aVar.K = c0005b.Y;
            aVar.N = c0005b.Z;
            aVar.O = c0005b.f729a0;
            aVar.R = c0005b.C;
            aVar.c = c0005b.g;
            aVar.f674a = c0005b.f735e;
            aVar.f676b = c0005b.f737f;
            ((ViewGroup.MarginLayoutParams) aVar).width = c0005b.c;
            ((ViewGroup.MarginLayoutParams) aVar).height = c0005b.f733d;
            String str = c0005b.f739g0;
            if (str != null) {
                aVar.U = str;
            }
            aVar.setMarginStart(c0005b.I);
            aVar.setMarginEnd(this.f724d.H);
            aVar.a();
        }

        public final void b(int i3, ConstraintLayout.a aVar) {
            this.f722a = i3;
            C0005b c0005b = this.f724d;
            c0005b.f740h = aVar.f679d;
            c0005b.f742i = aVar.f681e;
            c0005b.f744j = aVar.f683f;
            c0005b.f746k = aVar.g;
            c0005b.l = aVar.f686h;
            c0005b.f747m = aVar.f688i;
            c0005b.f748n = aVar.f690j;
            c0005b.o = aVar.f692k;
            c0005b.f749p = aVar.l;
            c0005b.f750q = aVar.f697p;
            c0005b.f751r = aVar.f698q;
            c0005b.f752s = aVar.f699r;
            c0005b.t = aVar.f700s;
            c0005b.f753u = aVar.f705z;
            c0005b.v = aVar.A;
            c0005b.f754w = aVar.B;
            c0005b.f755x = aVar.f695m;
            c0005b.f756y = aVar.f696n;
            c0005b.f757z = aVar.o;
            c0005b.A = aVar.P;
            c0005b.B = aVar.Q;
            c0005b.C = aVar.R;
            c0005b.g = aVar.c;
            c0005b.f735e = aVar.f674a;
            c0005b.f737f = aVar.f676b;
            c0005b.c = ((ViewGroup.MarginLayoutParams) aVar).width;
            c0005b.f733d = ((ViewGroup.MarginLayoutParams) aVar).height;
            c0005b.D = ((ViewGroup.MarginLayoutParams) aVar).leftMargin;
            c0005b.E = ((ViewGroup.MarginLayoutParams) aVar).rightMargin;
            c0005b.F = ((ViewGroup.MarginLayoutParams) aVar).topMargin;
            c0005b.G = ((ViewGroup.MarginLayoutParams) aVar).bottomMargin;
            c0005b.P = aVar.E;
            c0005b.Q = aVar.D;
            c0005b.S = aVar.G;
            c0005b.R = aVar.F;
            c0005b.f741h0 = aVar.S;
            c0005b.f743i0 = aVar.T;
            c0005b.T = aVar.H;
            c0005b.U = aVar.I;
            c0005b.V = aVar.L;
            c0005b.W = aVar.M;
            c0005b.X = aVar.J;
            c0005b.Y = aVar.K;
            c0005b.Z = aVar.N;
            c0005b.f729a0 = aVar.O;
            c0005b.f739g0 = aVar.U;
            c0005b.K = aVar.f701u;
            c0005b.M = aVar.f702w;
            c0005b.J = aVar.t;
            c0005b.L = aVar.v;
            c0005b.O = aVar.f703x;
            c0005b.N = aVar.f704y;
            c0005b.H = aVar.getMarginEnd();
            this.f724d.I = aVar.getMarginStart();
        }

        public final void c(int i3, c.a aVar) {
            b(i3, aVar);
            this.f723b.f766d = aVar.f780m0;
            e eVar = this.f725e;
            eVar.f770b = aVar.f782p0;
            eVar.c = aVar.q0;
            eVar.f771d = aVar.f783r0;
            eVar.f772e = aVar.f784s0;
            eVar.f773f = aVar.f785t0;
            eVar.g = aVar.f786u0;
            eVar.f774h = aVar.f787v0;
            eVar.f775i = aVar.f788w0;
            eVar.f776j = aVar.f789x0;
            eVar.f777k = aVar.f790y0;
            eVar.f778m = aVar.f781o0;
            eVar.l = aVar.n0;
        }

        public Object clone() {
            a aVar = new a();
            C0005b c0005b = aVar.f724d;
            C0005b c0005b2 = this.f724d;
            Objects.requireNonNull(c0005b);
            c0005b.f728a = c0005b2.f728a;
            c0005b.c = c0005b2.c;
            c0005b.f730b = c0005b2.f730b;
            c0005b.f733d = c0005b2.f733d;
            c0005b.f735e = c0005b2.f735e;
            c0005b.f737f = c0005b2.f737f;
            c0005b.g = c0005b2.g;
            c0005b.f740h = c0005b2.f740h;
            c0005b.f742i = c0005b2.f742i;
            c0005b.f744j = c0005b2.f744j;
            c0005b.f746k = c0005b2.f746k;
            c0005b.l = c0005b2.l;
            c0005b.f747m = c0005b2.f747m;
            c0005b.f748n = c0005b2.f748n;
            c0005b.o = c0005b2.o;
            c0005b.f749p = c0005b2.f749p;
            c0005b.f750q = c0005b2.f750q;
            c0005b.f751r = c0005b2.f751r;
            c0005b.f752s = c0005b2.f752s;
            c0005b.t = c0005b2.t;
            c0005b.f753u = c0005b2.f753u;
            c0005b.v = c0005b2.v;
            c0005b.f754w = c0005b2.f754w;
            c0005b.f755x = c0005b2.f755x;
            c0005b.f756y = c0005b2.f756y;
            c0005b.f757z = c0005b2.f757z;
            c0005b.A = c0005b2.A;
            c0005b.B = c0005b2.B;
            c0005b.C = c0005b2.C;
            c0005b.D = c0005b2.D;
            c0005b.E = c0005b2.E;
            c0005b.F = c0005b2.F;
            c0005b.G = c0005b2.G;
            c0005b.H = c0005b2.H;
            c0005b.I = c0005b2.I;
            c0005b.J = c0005b2.J;
            c0005b.K = c0005b2.K;
            c0005b.L = c0005b2.L;
            c0005b.M = c0005b2.M;
            c0005b.N = c0005b2.N;
            c0005b.O = c0005b2.O;
            c0005b.P = c0005b2.P;
            c0005b.Q = c0005b2.Q;
            c0005b.R = c0005b2.R;
            c0005b.S = c0005b2.S;
            c0005b.T = c0005b2.T;
            c0005b.U = c0005b2.U;
            c0005b.V = c0005b2.V;
            c0005b.W = c0005b2.W;
            c0005b.X = c0005b2.X;
            c0005b.Y = c0005b2.Y;
            c0005b.Z = c0005b2.Z;
            c0005b.f729a0 = c0005b2.f729a0;
            c0005b.f731b0 = c0005b2.f731b0;
            c0005b.f732c0 = c0005b2.f732c0;
            c0005b.f734d0 = c0005b2.f734d0;
            c0005b.f739g0 = c0005b2.f739g0;
            int[] iArr = c0005b2.f736e0;
            if (iArr != null) {
                c0005b.f736e0 = Arrays.copyOf(iArr, iArr.length);
            } else {
                c0005b.f736e0 = null;
            }
            c0005b.f738f0 = c0005b2.f738f0;
            c0005b.f741h0 = c0005b2.f741h0;
            c0005b.f743i0 = c0005b2.f743i0;
            c0005b.f745j0 = c0005b2.f745j0;
            c cVar = aVar.c;
            c cVar2 = this.c;
            Objects.requireNonNull(cVar);
            cVar.f759a = cVar2.f759a;
            cVar.f760b = cVar2.f760b;
            cVar.c = cVar2.c;
            cVar.f761d = cVar2.f761d;
            cVar.f762e = cVar2.f762e;
            cVar.g = cVar2.g;
            cVar.f763f = cVar2.f763f;
            d dVar = aVar.f723b;
            d dVar2 = this.f723b;
            Objects.requireNonNull(dVar);
            dVar.f764a = dVar2.f764a;
            dVar.f765b = dVar2.f765b;
            dVar.f766d = dVar2.f766d;
            dVar.f767e = dVar2.f767e;
            dVar.c = dVar2.c;
            e eVar = aVar.f725e;
            e eVar2 = this.f725e;
            Objects.requireNonNull(eVar);
            eVar.f769a = eVar2.f769a;
            eVar.f770b = eVar2.f770b;
            eVar.c = eVar2.c;
            eVar.f771d = eVar2.f771d;
            eVar.f772e = eVar2.f772e;
            eVar.f773f = eVar2.f773f;
            eVar.g = eVar2.g;
            eVar.f774h = eVar2.f774h;
            eVar.f775i = eVar2.f775i;
            eVar.f776j = eVar2.f776j;
            eVar.f777k = eVar2.f777k;
            eVar.l = eVar2.l;
            eVar.f778m = eVar2.f778m;
            aVar.f722a = this.f722a;
            return aVar;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0005b {

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public static SparseIntArray f727k0;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f733d;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int[] f736e0;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public String f738f0;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public String f739g0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f728a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f730b = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f735e = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f737f = -1;
        public float g = -1.0f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f740h = -1;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f742i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f744j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f746k = -1;
        public int l = -1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f747m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f748n = -1;
        public int o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f749p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f750q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f751r = -1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f752s = -1;
        public int t = -1;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f753u = 0.5f;
        public float v = 0.5f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public String f754w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f755x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f756y = 0;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f757z = 0.0f;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = -1;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = -1;
        public int I = -1;
        public int J = -1;
        public int K = -1;
        public int L = -1;
        public int M = -1;
        public int N = -1;
        public int O = -1;
        public float P = -1.0f;
        public float Q = -1.0f;
        public int R = 0;
        public int S = 0;
        public int T = 0;
        public int U = 0;
        public int V = -1;
        public int W = -1;
        public int X = -1;
        public int Y = -1;
        public float Z = 1.0f;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public float f729a0 = 1.0f;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f731b0 = -1;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f732c0 = 0;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f734d0 = -1;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public boolean f741h0 = false;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public boolean f743i0 = false;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public boolean f745j0 = true;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f727k0 = sparseIntArray;
            sparseIntArray.append(39, 24);
            f727k0.append(40, 25);
            f727k0.append(42, 28);
            f727k0.append(43, 29);
            f727k0.append(48, 35);
            f727k0.append(47, 34);
            f727k0.append(21, 4);
            f727k0.append(20, 3);
            f727k0.append(18, 1);
            f727k0.append(56, 6);
            f727k0.append(57, 7);
            f727k0.append(28, 17);
            f727k0.append(29, 18);
            f727k0.append(30, 19);
            f727k0.append(0, 26);
            f727k0.append(44, 31);
            f727k0.append(45, 32);
            f727k0.append(27, 10);
            f727k0.append(26, 9);
            f727k0.append(60, 13);
            f727k0.append(63, 16);
            f727k0.append(61, 14);
            f727k0.append(58, 11);
            f727k0.append(62, 15);
            f727k0.append(59, 12);
            f727k0.append(51, 38);
            f727k0.append(37, 37);
            f727k0.append(36, 39);
            f727k0.append(50, 40);
            f727k0.append(35, 20);
            f727k0.append(49, 36);
            f727k0.append(25, 5);
            f727k0.append(38, 76);
            f727k0.append(46, 76);
            f727k0.append(41, 76);
            f727k0.append(19, 76);
            f727k0.append(17, 76);
            f727k0.append(3, 23);
            f727k0.append(5, 27);
            f727k0.append(7, 30);
            f727k0.append(8, 8);
            f727k0.append(4, 33);
            f727k0.append(6, 2);
            f727k0.append(1, 22);
            f727k0.append(2, 21);
            f727k0.append(22, 61);
            f727k0.append(24, 62);
            f727k0.append(23, 63);
            f727k0.append(55, 69);
            f727k0.append(34, 70);
            f727k0.append(12, 71);
            f727k0.append(10, 72);
            f727k0.append(11, 73);
            f727k0.append(13, 74);
            f727k0.append(9, 75);
        }

        public void a(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3819p);
            this.f730b = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                int i5 = f727k0.get(index);
                if (i5 == 80) {
                    this.f741h0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f741h0);
                } else if (i5 != 81) {
                    switch (i5) {
                        case 1:
                            int i6 = this.f749p;
                            int[] iArr = b.f718d;
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i6);
                            if (resourceId == -1) {
                                resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f749p = resourceId;
                            break;
                        case 2:
                            this.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.G);
                            break;
                        case 3:
                            int i7 = this.o;
                            int[] iArr2 = b.f718d;
                            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, i7);
                            if (resourceId2 == -1) {
                                resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.o = resourceId2;
                            break;
                        case 4:
                            int i8 = this.f748n;
                            int[] iArr3 = b.f718d;
                            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, i8);
                            if (resourceId3 == -1) {
                                resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f748n = resourceId3;
                            break;
                        case 5:
                            this.f754w = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 6:
                            this.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.A);
                            break;
                        case 7:
                            this.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.B);
                            break;
                        case 8:
                            this.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.H);
                            break;
                        case 9:
                            int i9 = this.t;
                            int[] iArr4 = b.f718d;
                            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, i9);
                            if (resourceId4 == -1) {
                                resourceId4 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.t = resourceId4;
                            break;
                        case 10:
                            int i10 = this.f752s;
                            int[] iArr5 = b.f718d;
                            int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, i10);
                            if (resourceId5 == -1) {
                                resourceId5 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f752s = resourceId5;
                            break;
                        case 11:
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            break;
                        case 12:
                            this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.N);
                            break;
                        case 13:
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            break;
                        case 14:
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            break;
                        case 15:
                            this.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.O);
                            break;
                        case 16:
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            break;
                        case 17:
                            this.f735e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f735e);
                            break;
                        case 18:
                            this.f737f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f737f);
                            break;
                        case 19:
                            this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                            break;
                        case 20:
                            this.f753u = typedArrayObtainStyledAttributes.getFloat(index, this.f753u);
                            break;
                        case 21:
                            this.f733d = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.f733d);
                            break;
                        case 22:
                            this.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.c);
                            break;
                        case 23:
                            this.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.D);
                            break;
                        case 24:
                            int i11 = this.f740h;
                            int[] iArr6 = b.f718d;
                            int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, i11);
                            if (resourceId6 == -1) {
                                resourceId6 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f740h = resourceId6;
                            break;
                        case 25:
                            int i12 = this.f742i;
                            int[] iArr7 = b.f718d;
                            int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, i12);
                            if (resourceId7 == -1) {
                                resourceId7 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f742i = resourceId7;
                            break;
                        case 26:
                            this.C = typedArrayObtainStyledAttributes.getInt(index, this.C);
                            break;
                        case 27:
                            this.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.E);
                            break;
                        case 28:
                            int i13 = this.f744j;
                            int[] iArr8 = b.f718d;
                            int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, i13);
                            if (resourceId8 == -1) {
                                resourceId8 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f744j = resourceId8;
                            break;
                        case 29:
                            int i14 = this.f746k;
                            int[] iArr9 = b.f718d;
                            int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, i14);
                            if (resourceId9 == -1) {
                                resourceId9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f746k = resourceId9;
                            break;
                        case 30:
                            this.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.I);
                            break;
                        case 31:
                            int i15 = this.f750q;
                            int[] iArr10 = b.f718d;
                            int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, i15);
                            if (resourceId10 == -1) {
                                resourceId10 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f750q = resourceId10;
                            break;
                        case 32:
                            int i16 = this.f751r;
                            int[] iArr11 = b.f718d;
                            int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, i16);
                            if (resourceId11 == -1) {
                                resourceId11 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f751r = resourceId11;
                            break;
                        case 33:
                            this.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.F);
                            break;
                        case 34:
                            int i17 = this.f747m;
                            int[] iArr12 = b.f718d;
                            int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, i17);
                            if (resourceId12 == -1) {
                                resourceId12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.f747m = resourceId12;
                            break;
                        case 35:
                            int i18 = this.l;
                            int[] iArr13 = b.f718d;
                            int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, i18);
                            if (resourceId13 == -1) {
                                resourceId13 = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            this.l = resourceId13;
                            break;
                        case 36:
                            this.v = typedArrayObtainStyledAttributes.getFloat(index, this.v);
                            break;
                        case 37:
                            this.Q = typedArrayObtainStyledAttributes.getFloat(index, this.Q);
                            break;
                        case 38:
                            this.P = typedArrayObtainStyledAttributes.getFloat(index, this.P);
                            break;
                        case 39:
                            this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                            break;
                        case 40:
                            this.S = typedArrayObtainStyledAttributes.getInt(index, this.S);
                            break;
                        default:
                            switch (i5) {
                                case 54:
                                    this.T = typedArrayObtainStyledAttributes.getInt(index, this.T);
                                    break;
                                case 55:
                                    this.U = typedArrayObtainStyledAttributes.getInt(index, this.U);
                                    break;
                                case 56:
                                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.V);
                                    break;
                                case 57:
                                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.W);
                                    break;
                                case 58:
                                    this.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.X);
                                    break;
                                case 59:
                                    this.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Y);
                                    break;
                                default:
                                    switch (i5) {
                                        case 61:
                                            int i19 = this.f755x;
                                            int[] iArr14 = b.f718d;
                                            int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, i19);
                                            if (resourceId14 == -1) {
                                                resourceId14 = typedArrayObtainStyledAttributes.getInt(index, -1);
                                            }
                                            this.f755x = resourceId14;
                                            break;
                                        case 62:
                                            this.f756y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f756y);
                                            break;
                                        case 63:
                                            this.f757z = typedArrayObtainStyledAttributes.getFloat(index, this.f757z);
                                            break;
                                        default:
                                            switch (i5) {
                                                case 69:
                                                    this.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 70:
                                                    this.f729a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                                    continue;
                                                case 71:
                                                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                                                    continue;
                                                case 72:
                                                    this.f731b0 = typedArrayObtainStyledAttributes.getInt(index, this.f731b0);
                                                    continue;
                                                case 73:
                                                    this.f732c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f732c0);
                                                    continue;
                                                case 74:
                                                    this.f738f0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                case 75:
                                                    this.f745j0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f745j0);
                                                    continue;
                                                case 76:
                                                    sb = new StringBuilder();
                                                    str = "unused attribute 0x";
                                                    break;
                                                case 77:
                                                    this.f739g0 = typedArrayObtainStyledAttributes.getString(index);
                                                    continue;
                                                default:
                                                    sb = new StringBuilder();
                                                    str = "Unknown attribute 0x";
                                                    break;
                                            }
                                            sb.append(str);
                                            sb.append(Integer.toHexString(index));
                                            sb.append("   ");
                                            sb.append(f727k0.get(index));
                                            Log.w("ConstraintSet", sb.toString());
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                } else {
                    this.f743i0 = typedArrayObtainStyledAttributes.getBoolean(index, this.f743i0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static SparseIntArray f758h;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f759a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f760b = -1;
        public String c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f761d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f762e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f763f = Float.NaN;
        public float g = Float.NaN;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f758h = sparseIntArray;
            sparseIntArray.append(2, 1);
            f758h.append(4, 2);
            f758h.append(5, 3);
            f758h.append(1, 4);
            f758h.append(0, 5);
            f758h.append(3, 6);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3820q);
            this.f759a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                switch (f758h.get(index)) {
                    case 1:
                        this.g = typedArrayObtainStyledAttributes.getFloat(index, this.g);
                        break;
                    case 2:
                        this.f761d = typedArrayObtainStyledAttributes.getInt(index, this.f761d);
                        break;
                    case 3:
                        this.c = typedArrayObtainStyledAttributes.peekValue(index).type == 3 ? typedArrayObtainStyledAttributes.getString(index) : v2.e.M[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f762e = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        int i5 = this.f760b;
                        int[] iArr = b.f718d;
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, i5);
                        if (resourceId == -1) {
                            resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        this.f760b = resourceId;
                        break;
                    case 6:
                        this.f763f = typedArrayObtainStyledAttributes.getFloat(index, this.f763f);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f764a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f765b = 0;
        public int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f766d = 1.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f767e = Float.NaN;

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3821r);
            this.f764a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 1) {
                    this.f766d = typedArrayObtainStyledAttributes.getFloat(index, this.f766d);
                } else if (index == 0) {
                    int i5 = typedArrayObtainStyledAttributes.getInt(index, this.f765b);
                    this.f765b = i5;
                    int[] iArr = b.f718d;
                    this.f765b = b.f718d[i5];
                } else if (index == 4) {
                    this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                } else if (index == 3) {
                    this.f767e = typedArrayObtainStyledAttributes.getFloat(index, this.f767e);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static SparseIntArray f768n;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f769a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f770b = 0.0f;
        public float c = 0.0f;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f771d = 0.0f;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f772e = 1.0f;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f773f = 1.0f;
        public float g = Float.NaN;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public float f774h = Float.NaN;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public float f775i = 0.0f;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public float f776j = 0.0f;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public float f777k = 0.0f;
        public boolean l = false;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public float f778m = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f768n = sparseIntArray;
            sparseIntArray.append(6, 1);
            f768n.append(7, 2);
            f768n.append(8, 3);
            f768n.append(4, 4);
            f768n.append(5, 5);
            f768n.append(0, 6);
            f768n.append(1, 7);
            f768n.append(2, 8);
            f768n.append(3, 9);
            f768n.append(9, 10);
            f768n.append(10, 11);
        }

        public void a(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.t);
            this.f769a = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                switch (f768n.get(index)) {
                    case 1:
                        this.f770b = typedArrayObtainStyledAttributes.getFloat(index, this.f770b);
                        break;
                    case 2:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        break;
                    case 3:
                        this.f771d = typedArrayObtainStyledAttributes.getFloat(index, this.f771d);
                        break;
                    case 4:
                        this.f772e = typedArrayObtainStyledAttributes.getFloat(index, this.f772e);
                        break;
                    case 5:
                        this.f773f = typedArrayObtainStyledAttributes.getFloat(index, this.f773f);
                        break;
                    case 6:
                        this.g = typedArrayObtainStyledAttributes.getDimension(index, this.g);
                        break;
                    case 7:
                        this.f774h = typedArrayObtainStyledAttributes.getDimension(index, this.f774h);
                        break;
                    case 8:
                        this.f775i = typedArrayObtainStyledAttributes.getDimension(index, this.f775i);
                        break;
                    case 9:
                        this.f776j = typedArrayObtainStyledAttributes.getDimension(index, this.f776j);
                        break;
                    case 10:
                        this.f777k = typedArrayObtainStyledAttributes.getDimension(index, this.f777k);
                        break;
                    case 11:
                        this.l = true;
                        this.f778m = typedArrayObtainStyledAttributes.getDimension(index, this.f778m);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f719e = sparseIntArray;
        sparseIntArray.append(77, 25);
        f719e.append(78, 26);
        f719e.append(80, 29);
        f719e.append(81, 30);
        f719e.append(87, 36);
        f719e.append(86, 35);
        f719e.append(59, 4);
        f719e.append(58, 3);
        f719e.append(56, 1);
        f719e.append(95, 6);
        f719e.append(96, 7);
        f719e.append(66, 17);
        f719e.append(67, 18);
        f719e.append(68, 19);
        f719e.append(0, 27);
        f719e.append(82, 32);
        f719e.append(83, 33);
        f719e.append(65, 10);
        f719e.append(64, 9);
        f719e.append(99, 13);
        f719e.append(102, 16);
        f719e.append(100, 14);
        f719e.append(97, 11);
        f719e.append(101, 15);
        f719e.append(98, 12);
        f719e.append(90, 40);
        f719e.append(75, 39);
        f719e.append(74, 41);
        f719e.append(89, 42);
        f719e.append(73, 20);
        f719e.append(88, 37);
        f719e.append(63, 5);
        f719e.append(76, 82);
        f719e.append(85, 82);
        f719e.append(79, 82);
        f719e.append(57, 82);
        f719e.append(55, 82);
        f719e.append(5, 24);
        f719e.append(7, 28);
        f719e.append(23, 31);
        f719e.append(24, 8);
        f719e.append(6, 34);
        f719e.append(8, 2);
        f719e.append(3, 23);
        f719e.append(4, 21);
        f719e.append(2, 22);
        f719e.append(13, 43);
        f719e.append(26, 44);
        f719e.append(21, 45);
        f719e.append(22, 46);
        f719e.append(20, 60);
        f719e.append(18, 47);
        f719e.append(19, 48);
        f719e.append(14, 49);
        f719e.append(15, 50);
        f719e.append(16, 51);
        f719e.append(17, 52);
        f719e.append(25, 53);
        f719e.append(91, 54);
        f719e.append(69, 55);
        f719e.append(92, 56);
        f719e.append(70, 57);
        f719e.append(93, 58);
        f719e.append(71, 59);
        f719e.append(60, 61);
        f719e.append(62, 62);
        f719e.append(61, 63);
        f719e.append(27, 64);
        f719e.append(107, 65);
        f719e.append(34, 66);
        f719e.append(108, 67);
        f719e.append(104, 79);
        f719e.append(1, 38);
        f719e.append(103, 68);
        f719e.append(94, 69);
        f719e.append(72, 70);
        f719e.append(31, 71);
        f719e.append(29, 72);
        f719e.append(30, 73);
        f719e.append(32, 74);
        f719e.append(28, 75);
        f719e.append(105, 76);
        f719e.append(84, 77);
        f719e.append(109, 78);
        f719e.append(54, 80);
        f719e.append(53, 81);
    }

    public void a(ConstraintLayout constraintLayout, boolean z4) {
        int i3;
        Iterator<String> it;
        String resourceEntryName;
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.c.keySet());
        int i5 = 0;
        while (i5 < childCount) {
            View childAt = constraintLayout.getChildAt(i5);
            int id = childAt.getId();
            if (!this.c.containsKey(Integer.valueOf(id))) {
                StringBuilder sbL = androidx.activity.result.a.l("id unknown ");
                try {
                    resourceEntryName = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    resourceEntryName = "UNKNOWN";
                }
                sbL.append(resourceEntryName);
                Log.w("ConstraintSet", sbL.toString());
            } else {
                if (this.f721b && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.c.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        a aVar = this.c.get(Integer.valueOf(id));
                        if (childAt instanceof Barrier) {
                            aVar.f724d.f734d0 = 1;
                        }
                        int i6 = aVar.f724d.f734d0;
                        if (i6 != -1 && i6 == 1) {
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id);
                            barrier.setType(aVar.f724d.f731b0);
                            barrier.setMargin(aVar.f724d.f732c0);
                            barrier.setAllowsGoneWidget(aVar.f724d.f745j0);
                            C0005b c0005b = aVar.f724d;
                            int[] iArr = c0005b.f736e0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = c0005b.f738f0;
                                if (str != null) {
                                    c0005b.f736e0 = c(barrier, str);
                                    barrier.setReferencedIds(aVar.f724d.f736e0);
                                }
                            }
                        }
                        ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
                        aVar2.a();
                        aVar.a(aVar2);
                        if (z4) {
                            HashMap<String, s.a> map = aVar.f726f;
                            Class<?> cls = childAt.getClass();
                            Iterator<String> it2 = map.keySet().iterator();
                            while (it2.hasNext()) {
                                String next = it2.next();
                                s.a aVar3 = map.get(next);
                                int i7 = childCount;
                                String strI = androidx.activity.result.a.i("set", next);
                                HashMap<String, s.a> map2 = map;
                                try {
                                    switch (g.b(aVar3.f3795b)) {
                                        case 0:
                                            it = it2;
                                            cls.getMethod(strI, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.c));
                                            break;
                                        case 1:
                                            it = it2;
                                            cls.getMethod(strI, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.f3796d));
                                            break;
                                        case 2:
                                            it = it2;
                                            cls.getMethod(strI, Integer.TYPE).invoke(childAt, Integer.valueOf(aVar3.g));
                                            break;
                                        case 3:
                                            it = it2;
                                            Method method = cls.getMethod(strI, Drawable.class);
                                            ColorDrawable colorDrawable = new ColorDrawable();
                                            colorDrawable.setColor(aVar3.g);
                                            method.invoke(childAt, colorDrawable);
                                            break;
                                        case 4:
                                            it = it2;
                                            cls.getMethod(strI, CharSequence.class).invoke(childAt, aVar3.f3797e);
                                            break;
                                        case 5:
                                            it = it2;
                                            cls.getMethod(strI, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar3.f3798f));
                                            break;
                                        case 6:
                                            it = it2;
                                            try {
                                                cls.getMethod(strI, Float.TYPE).invoke(childAt, Float.valueOf(aVar3.f3796d));
                                            } catch (IllegalAccessException e5) {
                                                e = e5;
                                                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                                e.printStackTrace();
                                            } catch (NoSuchMethodException e6) {
                                                e = e6;
                                                Log.e("TransitionLayout", e.getMessage());
                                                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(cls.getName());
                                                sb.append(" must have a method ");
                                                sb.append(strI);
                                                Log.e("TransitionLayout", sb.toString());
                                            } catch (InvocationTargetException e7) {
                                                e = e7;
                                                Log.e("TransitionLayout", " Custom Attribute \"" + next + "\" not found on " + cls.getName());
                                                e.printStackTrace();
                                            }
                                            break;
                                        default:
                                            it = it2;
                                            break;
                                    }
                                } catch (IllegalAccessException e8) {
                                    e = e8;
                                    it = it2;
                                } catch (NoSuchMethodException e9) {
                                    e = e9;
                                    it = it2;
                                } catch (InvocationTargetException e10) {
                                    e = e10;
                                    it = it2;
                                }
                                childCount = i7;
                                map = map2;
                                it2 = it;
                            }
                        }
                        i3 = childCount;
                        childAt.setLayoutParams(aVar2);
                        d dVar = aVar.f723b;
                        if (dVar.c == 0) {
                            childAt.setVisibility(dVar.f765b);
                        }
                        childAt.setAlpha(aVar.f723b.f766d);
                        childAt.setRotation(aVar.f725e.f770b);
                        childAt.setRotationX(aVar.f725e.c);
                        childAt.setRotationY(aVar.f725e.f771d);
                        childAt.setScaleX(aVar.f725e.f772e);
                        childAt.setScaleY(aVar.f725e.f773f);
                        if (!Float.isNaN(aVar.f725e.g)) {
                            childAt.setPivotX(aVar.f725e.g);
                        }
                        if (!Float.isNaN(aVar.f725e.f774h)) {
                            childAt.setPivotY(aVar.f725e.f774h);
                        }
                        childAt.setTranslationX(aVar.f725e.f775i);
                        childAt.setTranslationY(aVar.f725e.f776j);
                        childAt.setTranslationZ(aVar.f725e.f777k);
                        e eVar = aVar.f725e;
                        if (eVar.l) {
                            childAt.setElevation(eVar.f778m);
                        }
                    } else {
                        i3 = childCount;
                        Log.v("ConstraintSet", "WARNING NO CONSTRAINTS for view " + id);
                    }
                }
                i5++;
                childCount = i3;
            }
            i3 = childCount;
            i5++;
            childCount = i3;
        }
        for (Integer num : hashSet) {
            a aVar4 = this.c.get(num);
            int i8 = aVar4.f724d.f734d0;
            if (i8 != -1 && i8 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                C0005b c0005b2 = aVar4.f724d;
                int[] iArr2 = c0005b2.f736e0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str2 = c0005b2.f738f0;
                    if (str2 != null) {
                        c0005b2.f736e0 = c(barrier2, str2);
                        barrier2.setReferencedIds(aVar4.f724d.f736e0);
                    }
                }
                barrier2.setType(aVar4.f724d.f731b0);
                barrier2.setMargin(aVar4.f724d.f732c0);
                ConstraintLayout.a aVarGenerateDefaultLayoutParams = constraintLayout.generateDefaultLayoutParams();
                barrier2.h();
                aVar4.a(aVarGenerateDefaultLayoutParams);
                constraintLayout.addView(barrier2, aVarGenerateDefaultLayoutParams);
            }
            if (aVar4.f724d.f728a) {
                View guideline = new Guideline(constraintLayout.getContext());
                guideline.setId(num.intValue());
                ConstraintLayout.a aVarGenerateDefaultLayoutParams2 = constraintLayout.generateDefaultLayoutParams();
                aVar4.a(aVarGenerateDefaultLayoutParams2);
                constraintLayout.addView(guideline, aVarGenerateDefaultLayoutParams2);
            }
        }
    }

    public void b(ConstraintLayout constraintLayout) {
        s.a aVar;
        b bVar = this;
        int childCount = constraintLayout.getChildCount();
        bVar.c.clear();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = constraintLayout.getChildAt(i3);
            ConstraintLayout.a aVar2 = (ConstraintLayout.a) childAt.getLayoutParams();
            int id = childAt.getId();
            if (bVar.f721b && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!bVar.c.containsKey(Integer.valueOf(id))) {
                bVar.c.put(Integer.valueOf(id), new a());
            }
            a aVar3 = bVar.c.get(Integer.valueOf(id));
            HashMap<String, s.a> map = bVar.f720a;
            HashMap<String, s.a> map2 = new HashMap<>();
            Class<?> cls = childAt.getClass();
            for (String str : map.keySet()) {
                s.a aVar4 = map.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        aVar = new s.a(aVar4, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor()));
                    } else {
                        try {
                            aVar = new s.a(aVar4, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0]));
                        } catch (IllegalAccessException e5) {
                            e = e5;
                            e.printStackTrace();
                        } catch (NoSuchMethodException e6) {
                            e = e6;
                            e.printStackTrace();
                        } catch (InvocationTargetException e7) {
                            e = e7;
                            e.printStackTrace();
                        }
                    }
                    map2.put(str, aVar);
                } catch (IllegalAccessException e8) {
                    e = e8;
                } catch (NoSuchMethodException e9) {
                    e = e9;
                } catch (InvocationTargetException e10) {
                    e = e10;
                }
            }
            aVar3.f726f = map2;
            aVar3.b(id, aVar2);
            aVar3.f723b.f765b = childAt.getVisibility();
            aVar3.f723b.f766d = childAt.getAlpha();
            aVar3.f725e.f770b = childAt.getRotation();
            aVar3.f725e.c = childAt.getRotationX();
            aVar3.f725e.f771d = childAt.getRotationY();
            aVar3.f725e.f772e = childAt.getScaleX();
            aVar3.f725e.f773f = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                e eVar = aVar3.f725e;
                eVar.g = pivotX;
                eVar.f774h = pivotY;
            }
            aVar3.f725e.f775i = childAt.getTranslationX();
            aVar3.f725e.f776j = childAt.getTranslationY();
            aVar3.f725e.f777k = childAt.getTranslationZ();
            e eVar2 = aVar3.f725e;
            if (eVar2.l) {
                eVar2.f778m = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                C0005b c0005b = aVar3.f724d;
                c0005b.f745j0 = barrier.o.f3575o0;
                c0005b.f736e0 = barrier.getReferencedIds();
                aVar3.f724d.f731b0 = barrier.getType();
                aVar3.f724d.f732c0 = barrier.getMargin();
            }
            i3++;
            bVar = this;
        }
    }

    public final int[] c(View view, String str) {
        int iIntValue;
        Object objC;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i3 = 0;
        int i5 = 0;
        while (i3 < strArrSplit.length) {
            String strTrim = strArrSplit[i3].trim();
            try {
                iIntValue = s.d.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objC = ((ConstraintLayout) view.getParent()).c(0, strTrim)) != null && (objC instanceof Integer)) {
                iIntValue = ((Integer) objC).intValue();
            }
            iArr[i5] = iIntValue;
            i3++;
            i5++;
        }
        return i5 != strArrSplit.length ? Arrays.copyOf(iArr, i5) : iArr;
    }

    public final a d(Context context, AttributeSet attributeSet) {
        c cVar;
        String string;
        StringBuilder sb;
        String str;
        a aVar = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.l);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index != 1 && 23 != index && 24 != index) {
                aVar.c.f759a = true;
                aVar.f724d.f730b = true;
                aVar.f723b.f764a = true;
                aVar.f725e.f769a = true;
            }
            switch (f719e.get(index)) {
                case 1:
                    C0005b c0005b = aVar.f724d;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, c0005b.f749p);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b.f749p = resourceId;
                    continue;
                    break;
                case 2:
                    C0005b c0005b2 = aVar.f724d;
                    c0005b2.G = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b2.G);
                    continue;
                    break;
                case 3:
                    C0005b c0005b3 = aVar.f724d;
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b3.o);
                    if (resourceId2 == -1) {
                        resourceId2 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b3.o = resourceId2;
                    continue;
                    break;
                case 4:
                    C0005b c0005b4 = aVar.f724d;
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b4.f748n);
                    if (resourceId3 == -1) {
                        resourceId3 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b4.f748n = resourceId3;
                    continue;
                    break;
                case 5:
                    aVar.f724d.f754w = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 6:
                    C0005b c0005b5 = aVar.f724d;
                    c0005b5.A = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0005b5.A);
                    continue;
                    break;
                case 7:
                    C0005b c0005b6 = aVar.f724d;
                    c0005b6.B = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0005b6.B);
                    continue;
                    break;
                case 8:
                    C0005b c0005b7 = aVar.f724d;
                    c0005b7.H = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b7.H);
                    continue;
                    break;
                case 9:
                    C0005b c0005b8 = aVar.f724d;
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b8.t);
                    if (resourceId4 == -1) {
                        resourceId4 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b8.t = resourceId4;
                    continue;
                    break;
                case 10:
                    C0005b c0005b9 = aVar.f724d;
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b9.f752s);
                    if (resourceId5 == -1) {
                        resourceId5 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b9.f752s = resourceId5;
                    continue;
                    break;
                case 11:
                    C0005b c0005b10 = aVar.f724d;
                    c0005b10.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b10.M);
                    continue;
                    break;
                case 12:
                    C0005b c0005b11 = aVar.f724d;
                    c0005b11.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b11.N);
                    continue;
                    break;
                case 13:
                    C0005b c0005b12 = aVar.f724d;
                    c0005b12.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b12.J);
                    continue;
                    break;
                case 14:
                    C0005b c0005b13 = aVar.f724d;
                    c0005b13.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b13.L);
                    continue;
                    break;
                case 15:
                    C0005b c0005b14 = aVar.f724d;
                    c0005b14.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b14.O);
                    continue;
                    break;
                case 16:
                    C0005b c0005b15 = aVar.f724d;
                    c0005b15.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b15.K);
                    continue;
                    break;
                case 17:
                    C0005b c0005b16 = aVar.f724d;
                    c0005b16.f735e = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0005b16.f735e);
                    continue;
                    break;
                case 18:
                    C0005b c0005b17 = aVar.f724d;
                    c0005b17.f737f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, c0005b17.f737f);
                    continue;
                    break;
                case 19:
                    C0005b c0005b18 = aVar.f724d;
                    c0005b18.g = typedArrayObtainStyledAttributes.getFloat(index, c0005b18.g);
                    continue;
                    break;
                case 20:
                    C0005b c0005b19 = aVar.f724d;
                    c0005b19.f753u = typedArrayObtainStyledAttributes.getFloat(index, c0005b19.f753u);
                    continue;
                    break;
                case 21:
                    C0005b c0005b20 = aVar.f724d;
                    c0005b20.f733d = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0005b20.f733d);
                    continue;
                    break;
                case 22:
                    d dVar = aVar.f723b;
                    dVar.f765b = typedArrayObtainStyledAttributes.getInt(index, dVar.f765b);
                    d dVar2 = aVar.f723b;
                    dVar2.f765b = f718d[dVar2.f765b];
                    continue;
                    break;
                case 23:
                    C0005b c0005b21 = aVar.f724d;
                    c0005b21.c = typedArrayObtainStyledAttributes.getLayoutDimension(index, c0005b21.c);
                    continue;
                    break;
                case 24:
                    C0005b c0005b22 = aVar.f724d;
                    c0005b22.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b22.D);
                    continue;
                    break;
                case 25:
                    C0005b c0005b23 = aVar.f724d;
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b23.f740h);
                    if (resourceId6 == -1) {
                        resourceId6 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b23.f740h = resourceId6;
                    continue;
                    break;
                case 26:
                    C0005b c0005b24 = aVar.f724d;
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b24.f742i);
                    if (resourceId7 == -1) {
                        resourceId7 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b24.f742i = resourceId7;
                    continue;
                    break;
                case 27:
                    C0005b c0005b25 = aVar.f724d;
                    c0005b25.C = typedArrayObtainStyledAttributes.getInt(index, c0005b25.C);
                    continue;
                    break;
                case 28:
                    C0005b c0005b26 = aVar.f724d;
                    c0005b26.E = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b26.E);
                    continue;
                    break;
                case 29:
                    C0005b c0005b27 = aVar.f724d;
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b27.f744j);
                    if (resourceId8 == -1) {
                        resourceId8 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b27.f744j = resourceId8;
                    continue;
                    break;
                case 30:
                    C0005b c0005b28 = aVar.f724d;
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b28.f746k);
                    if (resourceId9 == -1) {
                        resourceId9 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b28.f746k = resourceId9;
                    continue;
                    break;
                case 31:
                    C0005b c0005b29 = aVar.f724d;
                    c0005b29.I = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b29.I);
                    continue;
                    break;
                case 32:
                    C0005b c0005b30 = aVar.f724d;
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b30.f750q);
                    if (resourceId10 == -1) {
                        resourceId10 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b30.f750q = resourceId10;
                    continue;
                    break;
                case 33:
                    C0005b c0005b31 = aVar.f724d;
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b31.f751r);
                    if (resourceId11 == -1) {
                        resourceId11 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b31.f751r = resourceId11;
                    continue;
                    break;
                case 34:
                    C0005b c0005b32 = aVar.f724d;
                    c0005b32.F = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b32.F);
                    continue;
                    break;
                case 35:
                    C0005b c0005b33 = aVar.f724d;
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b33.f747m);
                    if (resourceId12 == -1) {
                        resourceId12 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b33.f747m = resourceId12;
                    continue;
                    break;
                case 36:
                    C0005b c0005b34 = aVar.f724d;
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b34.l);
                    if (resourceId13 == -1) {
                        resourceId13 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b34.l = resourceId13;
                    continue;
                    break;
                case 37:
                    C0005b c0005b35 = aVar.f724d;
                    c0005b35.v = typedArrayObtainStyledAttributes.getFloat(index, c0005b35.v);
                    continue;
                    break;
                case 38:
                    aVar.f722a = typedArrayObtainStyledAttributes.getResourceId(index, aVar.f722a);
                    continue;
                    break;
                case 39:
                    C0005b c0005b36 = aVar.f724d;
                    c0005b36.Q = typedArrayObtainStyledAttributes.getFloat(index, c0005b36.Q);
                    continue;
                    break;
                case 40:
                    C0005b c0005b37 = aVar.f724d;
                    c0005b37.P = typedArrayObtainStyledAttributes.getFloat(index, c0005b37.P);
                    continue;
                    break;
                case 41:
                    C0005b c0005b38 = aVar.f724d;
                    c0005b38.R = typedArrayObtainStyledAttributes.getInt(index, c0005b38.R);
                    continue;
                    break;
                case 42:
                    C0005b c0005b39 = aVar.f724d;
                    c0005b39.S = typedArrayObtainStyledAttributes.getInt(index, c0005b39.S);
                    continue;
                    break;
                case 43:
                    d dVar3 = aVar.f723b;
                    dVar3.f766d = typedArrayObtainStyledAttributes.getFloat(index, dVar3.f766d);
                    continue;
                    break;
                case 44:
                    e eVar = aVar.f725e;
                    eVar.l = true;
                    eVar.f778m = typedArrayObtainStyledAttributes.getDimension(index, eVar.f778m);
                    continue;
                    break;
                case 45:
                    e eVar2 = aVar.f725e;
                    eVar2.c = typedArrayObtainStyledAttributes.getFloat(index, eVar2.c);
                    continue;
                    break;
                case 46:
                    e eVar3 = aVar.f725e;
                    eVar3.f771d = typedArrayObtainStyledAttributes.getFloat(index, eVar3.f771d);
                    continue;
                    break;
                case 47:
                    e eVar4 = aVar.f725e;
                    eVar4.f772e = typedArrayObtainStyledAttributes.getFloat(index, eVar4.f772e);
                    continue;
                    break;
                case 48:
                    e eVar5 = aVar.f725e;
                    eVar5.f773f = typedArrayObtainStyledAttributes.getFloat(index, eVar5.f773f);
                    continue;
                    break;
                case 49:
                    e eVar6 = aVar.f725e;
                    eVar6.g = typedArrayObtainStyledAttributes.getDimension(index, eVar6.g);
                    continue;
                    break;
                case 50:
                    e eVar7 = aVar.f725e;
                    eVar7.f774h = typedArrayObtainStyledAttributes.getDimension(index, eVar7.f774h);
                    continue;
                    break;
                case 51:
                    e eVar8 = aVar.f725e;
                    eVar8.f775i = typedArrayObtainStyledAttributes.getDimension(index, eVar8.f775i);
                    continue;
                    break;
                case 52:
                    e eVar9 = aVar.f725e;
                    eVar9.f776j = typedArrayObtainStyledAttributes.getDimension(index, eVar9.f776j);
                    continue;
                    break;
                case 53:
                    e eVar10 = aVar.f725e;
                    eVar10.f777k = typedArrayObtainStyledAttributes.getDimension(index, eVar10.f777k);
                    continue;
                    break;
                case 54:
                    C0005b c0005b40 = aVar.f724d;
                    c0005b40.T = typedArrayObtainStyledAttributes.getInt(index, c0005b40.T);
                    continue;
                    break;
                case 55:
                    C0005b c0005b41 = aVar.f724d;
                    c0005b41.U = typedArrayObtainStyledAttributes.getInt(index, c0005b41.U);
                    continue;
                    break;
                case 56:
                    C0005b c0005b42 = aVar.f724d;
                    c0005b42.V = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b42.V);
                    continue;
                    break;
                case 57:
                    C0005b c0005b43 = aVar.f724d;
                    c0005b43.W = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b43.W);
                    continue;
                    break;
                case 58:
                    C0005b c0005b44 = aVar.f724d;
                    c0005b44.X = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b44.X);
                    continue;
                    break;
                case 59:
                    C0005b c0005b45 = aVar.f724d;
                    c0005b45.Y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b45.Y);
                    continue;
                    break;
                case 60:
                    e eVar11 = aVar.f725e;
                    eVar11.f770b = typedArrayObtainStyledAttributes.getFloat(index, eVar11.f770b);
                    continue;
                    break;
                case 61:
                    C0005b c0005b46 = aVar.f724d;
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, c0005b46.f755x);
                    if (resourceId14 == -1) {
                        resourceId14 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    c0005b46.f755x = resourceId14;
                    continue;
                    break;
                case 62:
                    C0005b c0005b47 = aVar.f724d;
                    c0005b47.f756y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b47.f756y);
                    continue;
                    break;
                case 63:
                    C0005b c0005b48 = aVar.f724d;
                    c0005b48.f757z = typedArrayObtainStyledAttributes.getFloat(index, c0005b48.f757z);
                    continue;
                    break;
                case 64:
                    c cVar2 = aVar.c;
                    int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, cVar2.f760b);
                    if (resourceId15 == -1) {
                        resourceId15 = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    cVar2.f760b = resourceId15;
                    continue;
                    break;
                case 65:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        cVar = aVar.c;
                        string = typedArrayObtainStyledAttributes.getString(index);
                    } else {
                        cVar = aVar.c;
                        string = v2.e.M[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    cVar.c = string;
                    continue;
                    break;
                case 66:
                    aVar.c.f762e = typedArrayObtainStyledAttributes.getInt(index, 0);
                    continue;
                    break;
                case 67:
                    c cVar3 = aVar.c;
                    cVar3.g = typedArrayObtainStyledAttributes.getFloat(index, cVar3.g);
                    continue;
                    break;
                case 68:
                    d dVar4 = aVar.f723b;
                    dVar4.f767e = typedArrayObtainStyledAttributes.getFloat(index, dVar4.f767e);
                    continue;
                    break;
                case 69:
                    aVar.f724d.Z = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    continue;
                    break;
                case 70:
                    aVar.f724d.f729a0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                    continue;
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    continue;
                    break;
                case 72:
                    C0005b c0005b49 = aVar.f724d;
                    c0005b49.f731b0 = typedArrayObtainStyledAttributes.getInt(index, c0005b49.f731b0);
                    continue;
                    break;
                case 73:
                    C0005b c0005b50 = aVar.f724d;
                    c0005b50.f732c0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, c0005b50.f732c0);
                    continue;
                    break;
                case 74:
                    aVar.f724d.f738f0 = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 75:
                    C0005b c0005b51 = aVar.f724d;
                    c0005b51.f745j0 = typedArrayObtainStyledAttributes.getBoolean(index, c0005b51.f745j0);
                    continue;
                    break;
                case 76:
                    c cVar4 = aVar.c;
                    cVar4.f761d = typedArrayObtainStyledAttributes.getInt(index, cVar4.f761d);
                    continue;
                    break;
                case 77:
                    aVar.f724d.f739g0 = typedArrayObtainStyledAttributes.getString(index);
                    continue;
                    break;
                case 78:
                    d dVar5 = aVar.f723b;
                    dVar5.c = typedArrayObtainStyledAttributes.getInt(index, dVar5.c);
                    continue;
                    break;
                case 79:
                    c cVar5 = aVar.c;
                    cVar5.f763f = typedArrayObtainStyledAttributes.getFloat(index, cVar5.f763f);
                    continue;
                    break;
                case 80:
                    C0005b c0005b52 = aVar.f724d;
                    c0005b52.f741h0 = typedArrayObtainStyledAttributes.getBoolean(index, c0005b52.f741h0);
                    continue;
                    break;
                case 81:
                    C0005b c0005b53 = aVar.f724d;
                    c0005b53.f743i0 = typedArrayObtainStyledAttributes.getBoolean(index, c0005b53.f743i0);
                    continue;
                    break;
                case 82:
                    sb = new StringBuilder();
                    str = "unused attribute 0x";
                    break;
                default:
                    sb = new StringBuilder();
                    str = "Unknown attribute 0x";
                    break;
            }
            sb.append(str);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(f719e.get(index));
            Log.w("ConstraintSet", sb.toString());
        }
        typedArrayObtainStyledAttributes.recycle();
        return aVar;
    }

    public void e(Context context, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a aVarD = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        aVarD.f724d.f728a = true;
                    }
                    this.c.put(Integer.valueOf(aVarD.f722a), aVarD);
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }
}
