package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import p.g;
import q.c;
import q.e;
import q.f;
import q.h;
import q.i;
import q.j;
import r.b;
import r.l;
import r.n;
import r.p;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SparseArray<View> f662f;
    public ArrayList<androidx.constraintlayout.widget.a> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f665j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f666k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f667m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f668n;
    public androidx.constraintlayout.widget.b o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public s.b f669p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f670q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public HashMap<String, Integer> f671r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public SparseArray<q.d> f672s;
    public b t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f673u;
    public int v;

    public static class a extends ViewGroup.MarginLayoutParams {
        public float A;
        public String B;
        public int C;
        public float D;
        public float E;
        public int F;
        public int G;
        public int H;
        public int I;
        public int J;
        public int K;
        public int L;
        public int M;
        public float N;
        public float O;
        public int P;
        public int Q;
        public int R;
        public boolean S;
        public boolean T;
        public String U;
        public boolean V;
        public boolean W;
        public boolean X;
        public boolean Y;
        public boolean Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f674a;

        /* JADX INFO: renamed from: a0, reason: collision with root package name */
        public boolean f675a0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f676b;

        /* JADX INFO: renamed from: b0, reason: collision with root package name */
        public int f677b0;
        public float c;

        /* JADX INFO: renamed from: c0, reason: collision with root package name */
        public int f678c0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f679d;

        /* JADX INFO: renamed from: d0, reason: collision with root package name */
        public int f680d0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f681e;

        /* JADX INFO: renamed from: e0, reason: collision with root package name */
        public int f682e0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f683f;

        /* JADX INFO: renamed from: f0, reason: collision with root package name */
        public int f684f0;
        public int g;

        /* JADX INFO: renamed from: g0, reason: collision with root package name */
        public int f685g0;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f686h;

        /* JADX INFO: renamed from: h0, reason: collision with root package name */
        public float f687h0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f688i;

        /* JADX INFO: renamed from: i0, reason: collision with root package name */
        public int f689i0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f690j;

        /* JADX INFO: renamed from: j0, reason: collision with root package name */
        public int f691j0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f692k;

        /* JADX INFO: renamed from: k0, reason: collision with root package name */
        public float f693k0;
        public int l;

        /* JADX INFO: renamed from: l0, reason: collision with root package name */
        public q.d f694l0;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f695m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f696n;
        public float o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f697p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f698q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f699r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f700s;
        public int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public int f701u;
        public int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f702w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f703x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f704y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public float f705z;

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$a$a, reason: collision with other inner class name */
        public static class C0004a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final SparseIntArray f706a;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                f706a = sparseIntArray;
                sparseIntArray.append(64, 8);
                sparseIntArray.append(65, 9);
                sparseIntArray.append(67, 10);
                sparseIntArray.append(68, 11);
                sparseIntArray.append(74, 12);
                sparseIntArray.append(73, 13);
                sparseIntArray.append(46, 14);
                sparseIntArray.append(45, 15);
                sparseIntArray.append(43, 16);
                sparseIntArray.append(47, 2);
                sparseIntArray.append(49, 3);
                sparseIntArray.append(48, 4);
                sparseIntArray.append(82, 49);
                sparseIntArray.append(83, 50);
                sparseIntArray.append(53, 5);
                sparseIntArray.append(54, 6);
                sparseIntArray.append(55, 7);
                sparseIntArray.append(0, 1);
                sparseIntArray.append(69, 17);
                sparseIntArray.append(70, 18);
                sparseIntArray.append(52, 19);
                sparseIntArray.append(51, 20);
                sparseIntArray.append(86, 21);
                sparseIntArray.append(89, 22);
                sparseIntArray.append(87, 23);
                sparseIntArray.append(84, 24);
                sparseIntArray.append(88, 25);
                sparseIntArray.append(85, 26);
                sparseIntArray.append(60, 29);
                sparseIntArray.append(75, 30);
                sparseIntArray.append(50, 44);
                sparseIntArray.append(62, 45);
                sparseIntArray.append(77, 46);
                sparseIntArray.append(61, 47);
                sparseIntArray.append(76, 48);
                sparseIntArray.append(41, 27);
                sparseIntArray.append(40, 28);
                sparseIntArray.append(78, 31);
                sparseIntArray.append(56, 32);
                sparseIntArray.append(80, 33);
                sparseIntArray.append(79, 34);
                sparseIntArray.append(81, 35);
                sparseIntArray.append(58, 36);
                sparseIntArray.append(57, 37);
                sparseIntArray.append(59, 38);
                sparseIntArray.append(63, 39);
                sparseIntArray.append(72, 40);
                sparseIntArray.append(66, 41);
                sparseIntArray.append(44, 42);
                sparseIntArray.append(42, 43);
                sparseIntArray.append(71, 51);
            }
        }

        public a(int i3, int i5) {
            super(i3, i5);
            this.f674a = -1;
            this.f676b = -1;
            this.c = -1.0f;
            this.f679d = -1;
            this.f681e = -1;
            this.f683f = -1;
            this.g = -1;
            this.f686h = -1;
            this.f688i = -1;
            this.f690j = -1;
            this.f692k = -1;
            this.l = -1;
            this.f695m = -1;
            this.f696n = 0;
            this.o = 0.0f;
            this.f697p = -1;
            this.f698q = -1;
            this.f699r = -1;
            this.f700s = -1;
            this.t = -1;
            this.f701u = -1;
            this.v = -1;
            this.f702w = -1;
            this.f703x = -1;
            this.f704y = -1;
            this.f705z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f675a0 = false;
            this.f677b0 = -1;
            this.f678c0 = -1;
            this.f680d0 = -1;
            this.f682e0 = -1;
            this.f684f0 = -1;
            this.f685g0 = -1;
            this.f687h0 = 0.5f;
            this.f694l0 = new q.d();
        }

        public a(Context context, AttributeSet attributeSet) {
            String str;
            int i3;
            super(context, attributeSet);
            this.f674a = -1;
            this.f676b = -1;
            this.c = -1.0f;
            this.f679d = -1;
            this.f681e = -1;
            this.f683f = -1;
            this.g = -1;
            this.f686h = -1;
            this.f688i = -1;
            this.f690j = -1;
            this.f692k = -1;
            this.l = -1;
            this.f695m = -1;
            this.f696n = 0;
            this.o = 0.0f;
            this.f697p = -1;
            this.f698q = -1;
            this.f699r = -1;
            this.f700s = -1;
            this.t = -1;
            this.f701u = -1;
            this.v = -1;
            this.f702w = -1;
            this.f703x = -1;
            this.f704y = -1;
            this.f705z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f675a0 = false;
            this.f677b0 = -1;
            this.f678c0 = -1;
            this.f680d0 = -1;
            this.f682e0 = -1;
            this.f684f0 = -1;
            this.f685g0 = -1;
            this.f687h0 = 0.5f;
            this.f694l0 = new q.d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3817m);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i5 = 0; i5 < indexCount; i5++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i5);
                int i6 = C0004a.f706a.get(index);
                switch (i6) {
                    case 1:
                        this.R = typedArrayObtainStyledAttributes.getInt(index, this.R);
                        continue;
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f695m);
                        this.f695m = resourceId;
                        if (resourceId == -1) {
                            this.f695m = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 3:
                        this.f696n = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f696n);
                        continue;
                        break;
                    case 4:
                        float f5 = typedArrayObtainStyledAttributes.getFloat(index, this.o) % 360.0f;
                        this.o = f5;
                        if (f5 < 0.0f) {
                            this.o = (360.0f - f5) % 360.0f;
                        } else {
                            continue;
                        }
                        break;
                    case 5:
                        this.f674a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f674a);
                        continue;
                        break;
                    case 6:
                        this.f676b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f676b);
                        continue;
                        break;
                    case 7:
                        this.c = typedArrayObtainStyledAttributes.getFloat(index, this.c);
                        continue;
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.f679d);
                        this.f679d = resourceId2;
                        if (resourceId2 == -1) {
                            this.f679d = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.f681e);
                        this.f681e = resourceId3;
                        if (resourceId3 == -1) {
                            this.f681e = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.f683f);
                        this.f683f = resourceId4;
                        if (resourceId4 == -1) {
                            this.f683f = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.g);
                        this.g = resourceId5;
                        if (resourceId5 == -1) {
                            this.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.f686h);
                        this.f686h = resourceId6;
                        if (resourceId6 == -1) {
                            this.f686h = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.f688i);
                        this.f688i = resourceId7;
                        if (resourceId7 == -1) {
                            this.f688i = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.f690j);
                        this.f690j = resourceId8;
                        if (resourceId8 == -1) {
                            this.f690j = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.f692k);
                        this.f692k = resourceId9;
                        if (resourceId9 == -1) {
                            this.f692k = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.l);
                        this.l = resourceId10;
                        if (resourceId10 == -1) {
                            this.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.f697p);
                        this.f697p = resourceId11;
                        if (resourceId11 == -1) {
                            this.f697p = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.f698q);
                        this.f698q = resourceId12;
                        if (resourceId12 == -1) {
                            this.f698q = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.f699r);
                        this.f699r = resourceId13;
                        if (resourceId13 == -1) {
                            this.f699r = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.f700s);
                        this.f700s = resourceId14;
                        if (resourceId14 == -1) {
                            this.f700s = typedArrayObtainStyledAttributes.getInt(index, -1);
                        } else {
                            continue;
                        }
                        break;
                    case 21:
                        this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.t);
                        continue;
                        break;
                    case 22:
                        this.f701u = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f701u);
                        continue;
                        break;
                    case 23:
                        this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.v);
                        continue;
                        break;
                    case 24:
                        this.f702w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f702w);
                        continue;
                        break;
                    case 25:
                        this.f703x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f703x);
                        continue;
                        break;
                    case 26:
                        this.f704y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.f704y);
                        continue;
                        break;
                    case 27:
                        this.S = typedArrayObtainStyledAttributes.getBoolean(index, this.S);
                        continue;
                        break;
                    case 28:
                        this.T = typedArrayObtainStyledAttributes.getBoolean(index, this.T);
                        continue;
                        break;
                    case 29:
                        this.f705z = typedArrayObtainStyledAttributes.getFloat(index, this.f705z);
                        continue;
                        break;
                    case 30:
                        this.A = typedArrayObtainStyledAttributes.getFloat(index, this.A);
                        continue;
                        break;
                    case 31:
                        int i7 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.H = i7;
                        if (i7 == 1) {
                            str = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.";
                        }
                        break;
                    case 32:
                        int i8 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        this.I = i8;
                        if (i8 == 1) {
                            str = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.";
                        }
                        break;
                    case 33:
                        try {
                            this.J = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.J);
                            continue;
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.J) == -2) {
                                this.J = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.L = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.L);
                            continue;
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.L) == -2) {
                                this.L = -2;
                            }
                        }
                        break;
                    case 35:
                        this.N = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.N));
                        this.H = 2;
                        continue;
                        break;
                    case 36:
                        try {
                            this.K = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.K);
                            continue;
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.K) == -2) {
                                this.K = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.M);
                            continue;
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.M) == -2) {
                                this.M = -2;
                            }
                        }
                        break;
                    case 38:
                        this.O = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.O));
                        this.I = 2;
                        continue;
                        break;
                    default:
                        switch (i6) {
                            case 44:
                                String string = typedArrayObtainStyledAttributes.getString(index);
                                this.B = string;
                                this.C = -1;
                                if (string != null) {
                                    int length = string.length();
                                    int iIndexOf = this.B.indexOf(44);
                                    if (iIndexOf <= 0 || iIndexOf >= length - 1) {
                                        i3 = 0;
                                    } else {
                                        String strSubstring = this.B.substring(0, iIndexOf);
                                        if (strSubstring.equalsIgnoreCase("W")) {
                                            this.C = 0;
                                        } else if (strSubstring.equalsIgnoreCase("H")) {
                                            this.C = 1;
                                        }
                                        i3 = iIndexOf + 1;
                                    }
                                    int iIndexOf2 = this.B.indexOf(58);
                                    if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                                        String strSubstring2 = this.B.substring(i3);
                                        if (strSubstring2.length() > 0) {
                                            Float.parseFloat(strSubstring2);
                                            continue;
                                        }
                                    } else {
                                        String strSubstring3 = this.B.substring(i3, iIndexOf2);
                                        String strSubstring4 = this.B.substring(iIndexOf2 + 1);
                                        if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                            try {
                                                float f6 = Float.parseFloat(strSubstring3);
                                                float f7 = Float.parseFloat(strSubstring4);
                                                if (f6 > 0.0f && f7 > 0.0f) {
                                                    if (this.C == 1) {
                                                        Math.abs(f7 / f6);
                                                    } else {
                                                        Math.abs(f6 / f7);
                                                    }
                                                }
                                            } catch (NumberFormatException unused5) {
                                            }
                                        }
                                    }
                                }
                                break;
                            case 45:
                                this.D = typedArrayObtainStyledAttributes.getFloat(index, this.D);
                                break;
                            case 46:
                                this.E = typedArrayObtainStyledAttributes.getFloat(index, this.E);
                                break;
                            case 47:
                                this.F = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.G = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.P = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.P);
                                break;
                            case 50:
                                this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Q);
                                break;
                            case 51:
                                this.U = typedArrayObtainStyledAttributes.getString(index);
                                break;
                        }
                        break;
                }
                Log.e("ConstraintLayout", str);
            }
            typedArrayObtainStyledAttributes.recycle();
            a();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f674a = -1;
            this.f676b = -1;
            this.c = -1.0f;
            this.f679d = -1;
            this.f681e = -1;
            this.f683f = -1;
            this.g = -1;
            this.f686h = -1;
            this.f688i = -1;
            this.f690j = -1;
            this.f692k = -1;
            this.l = -1;
            this.f695m = -1;
            this.f696n = 0;
            this.o = 0.0f;
            this.f697p = -1;
            this.f698q = -1;
            this.f699r = -1;
            this.f700s = -1;
            this.t = -1;
            this.f701u = -1;
            this.v = -1;
            this.f702w = -1;
            this.f703x = -1;
            this.f704y = -1;
            this.f705z = 0.5f;
            this.A = 0.5f;
            this.B = null;
            this.C = 1;
            this.D = -1.0f;
            this.E = -1.0f;
            this.F = 0;
            this.G = 0;
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
            this.L = 0;
            this.M = 0;
            this.N = 1.0f;
            this.O = 1.0f;
            this.P = -1;
            this.Q = -1;
            this.R = -1;
            this.S = false;
            this.T = false;
            this.U = null;
            this.V = true;
            this.W = true;
            this.X = false;
            this.Y = false;
            this.Z = false;
            this.f675a0 = false;
            this.f677b0 = -1;
            this.f678c0 = -1;
            this.f680d0 = -1;
            this.f682e0 = -1;
            this.f684f0 = -1;
            this.f685g0 = -1;
            this.f687h0 = 0.5f;
            this.f694l0 = new q.d();
        }

        public void a() {
            this.Y = false;
            this.V = true;
            this.W = true;
            int i3 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i3 == -2 && this.S) {
                this.V = false;
                if (this.H == 0) {
                    this.H = 1;
                }
            }
            int i5 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i5 == -2 && this.T) {
                this.W = false;
                if (this.I == 0) {
                    this.I = 1;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.V = false;
                if (i3 == 0 && this.H == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.S = true;
                }
            }
            if (i5 == 0 || i5 == -1) {
                this.W = false;
                if (i5 == 0 && this.I == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.T = true;
                }
            }
            if (this.c == -1.0f && this.f674a == -1 && this.f676b == -1) {
                return;
            }
            this.Y = true;
            this.V = true;
            this.W = true;
            if (!(this.f694l0 instanceof f)) {
                this.f694l0 = new f();
            }
            ((f) this.f694l0).Q(this.R);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        @TargetApi(17)
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void resolveLayoutDirection(int i3) {
            int i5;
            int i6;
            int i7;
            int i8;
            int i9 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i10 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i3);
            boolean z4 = false;
            boolean z5 = 1 == getLayoutDirection();
            this.f680d0 = -1;
            this.f682e0 = -1;
            this.f677b0 = -1;
            this.f678c0 = -1;
            this.f684f0 = -1;
            this.f685g0 = -1;
            this.f684f0 = this.t;
            this.f685g0 = this.v;
            float f5 = this.f705z;
            this.f687h0 = f5;
            int i11 = this.f674a;
            this.f689i0 = i11;
            int i12 = this.f676b;
            this.f691j0 = i12;
            float f6 = this.c;
            this.f693k0 = f6;
            if (z5) {
                int i13 = this.f697p;
                if (i13 != -1) {
                    this.f680d0 = i13;
                } else {
                    int i14 = this.f698q;
                    if (i14 != -1) {
                        this.f682e0 = i14;
                    }
                    i5 = this.f699r;
                    if (i5 != -1) {
                        this.f678c0 = i5;
                        z4 = true;
                    }
                    i6 = this.f700s;
                    if (i6 != -1) {
                        this.f677b0 = i6;
                        z4 = true;
                    }
                    i7 = this.f703x;
                    if (i7 != -1) {
                        this.f685g0 = i7;
                    }
                    i8 = this.f704y;
                    if (i8 != -1) {
                        this.f684f0 = i8;
                    }
                    if (z4) {
                        this.f687h0 = 1.0f - f5;
                    }
                    if (this.Y && this.R == 1) {
                        if (f6 == -1.0f) {
                            this.f693k0 = 1.0f - f6;
                            this.f689i0 = -1;
                            this.f691j0 = -1;
                        } else {
                            if (i11 != -1) {
                                this.f691j0 = i11;
                                this.f689i0 = -1;
                            } else if (i12 != -1) {
                                this.f689i0 = i12;
                                this.f691j0 = -1;
                            }
                            this.f693k0 = -1.0f;
                        }
                    }
                }
                z4 = true;
                i5 = this.f699r;
                if (i5 != -1) {
                }
                i6 = this.f700s;
                if (i6 != -1) {
                }
                i7 = this.f703x;
                if (i7 != -1) {
                }
                i8 = this.f704y;
                if (i8 != -1) {
                }
                if (z4) {
                }
                if (this.Y) {
                    if (f6 == -1.0f) {
                    }
                }
            } else {
                int i15 = this.f697p;
                if (i15 != -1) {
                    this.f678c0 = i15;
                }
                int i16 = this.f698q;
                if (i16 != -1) {
                    this.f677b0 = i16;
                }
                int i17 = this.f699r;
                if (i17 != -1) {
                    this.f680d0 = i17;
                }
                int i18 = this.f700s;
                if (i18 != -1) {
                    this.f682e0 = i18;
                }
                int i19 = this.f703x;
                if (i19 != -1) {
                    this.f684f0 = i19;
                }
                int i20 = this.f704y;
                if (i20 != -1) {
                    this.f685g0 = i20;
                }
            }
            if (this.f699r == -1 && this.f700s == -1 && this.f698q == -1 && this.f697p == -1) {
                int i21 = this.f683f;
                if (i21 != -1) {
                    this.f680d0 = i21;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i10 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i10;
                    }
                } else {
                    int i22 = this.g;
                    if (i22 != -1) {
                        this.f682e0 = i22;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i10 > 0) {
                        }
                    }
                }
                int i23 = this.f679d;
                if (i23 != -1) {
                    this.f677b0 = i23;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i9 <= 0) {
                        return;
                    }
                } else {
                    int i24 = this.f681e;
                    if (i24 == -1) {
                        return;
                    }
                    this.f678c0 = i24;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i9 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i9;
            }
        }
    }

    public class b implements b.InterfaceC0077b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ConstraintLayout f707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f708b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f709d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f710e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f711f;
        public int g;

        public b(ConstraintLayout constraintLayout) {
            this.f707a = constraintLayout;
        }

        public final boolean a(int i3, int i5, int i6) {
            if (i3 == i5) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i3);
            View.MeasureSpec.getSize(i3);
            int mode2 = View.MeasureSpec.getMode(i5);
            int size = View.MeasureSpec.getSize(i5);
            if (mode2 == 1073741824) {
                return (mode == Integer.MIN_VALUE || mode == 0) && i6 == size;
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x0144  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x01a0  */
        /* JADX WARN: Removed duplicated region for block: B:124:0x01a3  */
        /* JADX WARN: Removed duplicated region for block: B:127:0x01b6  */
        /* JADX WARN: Removed duplicated region for block: B:128:0x01b8  */
        /* JADX WARN: Removed duplicated region for block: B:130:0x01bb  */
        /* JADX WARN: Removed duplicated region for block: B:131:0x01bd  */
        /* JADX WARN: Removed duplicated region for block: B:134:0x01c1 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:137:0x01c6  */
        /* JADX WARN: Removed duplicated region for block: B:139:0x01c9 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:142:0x01ce  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x01d2  */
        /* JADX WARN: Removed duplicated region for block: B:148:0x01da  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x01dd  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x01e5  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x01e8 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:156:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x00f8  */
        @SuppressLint({"WrongCall"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void b(q.d dVar, b.a aVar) {
            int iMakeMeasureSpec;
            int iMakeMeasureSpec2;
            e eVar;
            int iMax;
            int i3;
            int iMin;
            int baseline;
            int i5;
            if (dVar == null) {
                return;
            }
            int iMakeMeasureSpec3 = 0;
            if (dVar.f3610c0 == 8 && !dVar.f3636z) {
                aVar.f3747e = 0;
                aVar.f3748f = 0;
                aVar.g = 0;
                return;
            }
            if (dVar.P == null) {
                return;
            }
            int i6 = aVar.f3744a;
            int i7 = aVar.f3745b;
            int i8 = aVar.c;
            int i9 = aVar.f3746d;
            int i10 = this.f708b + this.c;
            int i11 = this.f709d;
            View view = (View) dVar.f3609b0;
            int iB = g.b(i6);
            if (iB == 0) {
                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
            } else if (iB == 1) {
                iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f711f, i11, -2);
            } else if (iB == 2) {
                iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(this.f711f, i11, -2);
                boolean z4 = dVar.l == 1;
                int i12 = aVar.f3751j;
                if (i12 == 1 || i12 == 2) {
                    if (aVar.f3751j == 2 || !z4 || (z4 && (view.getMeasuredHeight() == dVar.l())) || (view instanceof d) || dVar.z()) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(dVar.r(), 1073741824);
                    }
                }
            } else if (iB == 3) {
                int i13 = this.f711f;
                q.c cVar = dVar.D;
                int i14 = cVar != null ? cVar.g + 0 : 0;
                q.c cVar2 = dVar.F;
                if (cVar2 != null) {
                    i14 += cVar2.g;
                }
                iMakeMeasureSpec3 = ViewGroup.getChildMeasureSpec(i13, i11 + i14, -1);
            }
            int iB2 = g.b(i7);
            if (iB2 == 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
            } else if (iB2 == 1) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.g, i10, -2);
            } else if (iB2 == 2) {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.g, i10, -2);
                boolean z5 = dVar.f3626m == 1;
                int i15 = aVar.f3751j;
                if (i15 == 1 || i15 == 2) {
                    if (aVar.f3751j == 2 || !z5 || (z5 && (view.getMeasuredWidth() == dVar.r())) || (view instanceof d) || dVar.A()) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(dVar.l(), 1073741824);
                    }
                }
                eVar = (e) dVar.P;
                if (eVar != null) {
                    if (a(dVar.B, iMakeMeasureSpec3, dVar.r())) {
                        if (!a(dVar.B, iMakeMeasureSpec3, dVar.r()) && a(dVar.C, iMakeMeasureSpec2, dVar.l())) {
                        }
                    }
                }
                if (i6 == 3) {
                }
                if (i7 == 3) {
                }
                if (i7 == 4) {
                }
                if (i6 == 4) {
                }
                if (z) {
                }
                if (z) {
                }
                if (view == null) {
                }
            } else {
                if (iB2 != 3) {
                    iMakeMeasureSpec2 = 0;
                    eVar = (e) dVar.P;
                    if (eVar != null && s.d.H(ConstraintLayout.this.f668n, 256) && view.getMeasuredWidth() == dVar.r() && view.getMeasuredWidth() < eVar.r() && view.getMeasuredHeight() == dVar.l() && view.getMeasuredHeight() < eVar.l() && view.getBaseline() == dVar.W && !dVar.y()) {
                        if (!a(dVar.B, iMakeMeasureSpec3, dVar.r()) && a(dVar.C, iMakeMeasureSpec2, dVar.l())) {
                            aVar.f3747e = dVar.r();
                            aVar.f3748f = dVar.l();
                            aVar.g = dVar.W;
                            return;
                        }
                    }
                    boolean z6 = i6 == 3;
                    boolean z7 = i7 == 3;
                    boolean z8 = i7 == 4 || i7 == 1;
                    boolean z9 = i6 == 4 || i6 == 1;
                    boolean z10 = z6 && dVar.S > 0.0f;
                    boolean z11 = z7 && dVar.S > 0.0f;
                    if (view == null) {
                        return;
                    }
                    a aVar2 = (a) view.getLayoutParams();
                    int i16 = aVar.f3751j;
                    if (i16 != 1 && i16 != 2 && z6 && dVar.l == 0 && z7 && dVar.f3626m == 0) {
                        i5 = -1;
                        baseline = 0;
                        iMax = 0;
                        iMin = 0;
                    } else {
                        if ((view instanceof s.e) && (dVar instanceof i)) {
                        } else {
                            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec2);
                        }
                        dVar.B = iMakeMeasureSpec3;
                        dVar.C = iMakeMeasureSpec2;
                        dVar.g = false;
                        int measuredWidth = view.getMeasuredWidth();
                        int measuredHeight = view.getMeasuredHeight();
                        int baseline2 = view.getBaseline();
                        int i17 = dVar.o;
                        iMax = i17 > 0 ? Math.max(i17, measuredWidth) : measuredWidth;
                        int i18 = dVar.f3628p;
                        if (i18 > 0) {
                            iMax = Math.min(i18, iMax);
                        }
                        int i19 = dVar.f3630r;
                        if (i19 > 0) {
                            iMin = Math.max(i19, measuredHeight);
                            i3 = iMakeMeasureSpec3;
                        } else {
                            i3 = iMakeMeasureSpec3;
                            iMin = measuredHeight;
                        }
                        int i20 = dVar.f3631s;
                        if (i20 > 0) {
                            iMin = Math.min(i20, iMin);
                        }
                        if (!s.d.H(ConstraintLayout.this.f668n, 1)) {
                            if (z10 && z8) {
                                iMax = (int) ((iMin * dVar.S) + 0.5f);
                            } else if (z11 && z9) {
                                iMin = (int) ((iMax / dVar.S) + 0.5f);
                            }
                        }
                        if (measuredWidth == iMax && measuredHeight == iMin) {
                            baseline = baseline2;
                            i5 = -1;
                        } else {
                            int iMakeMeasureSpec4 = measuredWidth != iMax ? View.MeasureSpec.makeMeasureSpec(iMax, 1073741824) : i3;
                            if (measuredHeight != iMin) {
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
                            }
                            view.measure(iMakeMeasureSpec4, iMakeMeasureSpec2);
                            dVar.B = iMakeMeasureSpec4;
                            dVar.C = iMakeMeasureSpec2;
                            dVar.g = false;
                            int measuredWidth2 = view.getMeasuredWidth();
                            int measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                            iMax = measuredWidth2;
                            iMin = measuredHeight2;
                            i5 = -1;
                        }
                    }
                    boolean z12 = baseline != i5;
                    aVar.f3750i = (iMax == aVar.c && iMin == aVar.f3746d) ? false : true;
                    if (aVar2.X) {
                        z12 = true;
                    }
                    if (z12 && baseline != -1 && dVar.W != baseline) {
                        aVar.f3750i = true;
                    }
                    aVar.f3747e = iMax;
                    aVar.f3748f = iMin;
                    aVar.f3749h = z12;
                    aVar.g = baseline;
                    return;
                }
                int i21 = this.g;
                int i22 = dVar.D != null ? dVar.E.g + 0 : 0;
                if (dVar.F != null) {
                    i22 += dVar.G.g;
                }
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i21, i10 + i22, -1);
            }
            iMakeMeasureSpec2 = iMakeMeasureSpec;
            eVar = (e) dVar.P;
            if (eVar != null) {
            }
            if (i6 == 3) {
            }
            if (i7 == 3) {
            }
            if (i7 == 4) {
            }
            if (i6 == 4) {
            }
            if (z6) {
            }
            if (z7) {
            }
            if (view == null) {
            }
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f662f = new SparseArray<>();
        this.g = new ArrayList<>(4);
        this.f663h = new e();
        this.f664i = 0;
        this.f665j = 0;
        this.f666k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.f667m = true;
        this.f668n = 257;
        this.o = null;
        this.f669p = null;
        this.f670q = -1;
        this.f671r = new HashMap<>();
        this.f672s = new SparseArray<>();
        this.t = new b(this);
        this.f673u = 0;
        this.v = 0;
        f(attributeSet, 0, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f662f = new SparseArray<>();
        this.g = new ArrayList<>(4);
        this.f663h = new e();
        this.f664i = 0;
        this.f665j = 0;
        this.f666k = Integer.MAX_VALUE;
        this.l = Integer.MAX_VALUE;
        this.f667m = true;
        this.f668n = 257;
        this.o = null;
        this.f669p = null;
        this.f670q = -1;
        this.f671r = new HashMap<>();
        this.f672s = new SparseArray<>();
        this.t = new b(this);
        this.f673u = 0;
        this.v = 0;
        f(attributeSet, i3, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i3, layoutParams);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    public Object c(int i3, Object obj) {
        if (i3 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.f671r;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.f671r.get(str);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public View d(int i3) {
        return this.f662f.get(i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.a> arrayList = this.g;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i3 = 0; i3 < size; i3++) {
                Objects.requireNonNull(this.g.get(i3));
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            int childCount = getChildCount();
            float width = getWidth();
            float height = getHeight();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i6 = Integer.parseInt(strArrSplit[0]);
                        int i7 = Integer.parseInt(strArrSplit[1]);
                        int i8 = Integer.parseInt(strArrSplit[2]);
                        int i9 = (int) ((i6 / 1080.0f) * width);
                        int i10 = (int) ((i7 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f5 = i9;
                        float f6 = i10;
                        float f7 = i9 + ((int) ((i8 / 1080.0f) * width));
                        canvas.drawLine(f5, f6, f7, f6, paint);
                        float f8 = i10 + ((int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height));
                        canvas.drawLine(f7, f6, f7, f8, paint);
                        canvas.drawLine(f7, f8, f5, f8, paint);
                        canvas.drawLine(f5, f8, f5, f6, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f5, f6, f7, f8, paint);
                        canvas.drawLine(f5, f8, f7, f6, paint);
                    }
                }
            }
        }
    }

    public final q.d e(View view) {
        if (view == this) {
            return this.f663h;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).f694l0;
    }

    public final void f(AttributeSet attributeSet, int i3, int i5) {
        e eVar = this.f663h;
        eVar.f3609b0 = this;
        b bVar = this.t;
        eVar.f3638o0 = bVar;
        eVar.n0.f3757f = bVar;
        this.f662f.put(getId(), this);
        this.o = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, s.d.f3817m, i3, i5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i6 = 0; i6 < indexCount; i6++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i6);
                if (index == 9) {
                    this.f664i = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f664i);
                } else if (index == 10) {
                    this.f665j = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f665j);
                } else if (index == 7) {
                    this.f666k = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.f666k);
                } else if (index == 8) {
                    this.l = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.l);
                } else if (index == 90) {
                    this.f668n = typedArrayObtainStyledAttributes.getInt(index, this.f668n);
                } else if (index == 39) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            this.f669p = new s.b(getContext(), this, resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.f669p = null;
                        }
                    }
                } else if (index == 18) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        androidx.constraintlayout.widget.b bVar2 = new androidx.constraintlayout.widget.b();
                        this.o = bVar2;
                        bVar2.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.o = null;
                    }
                    this.f670q = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f663h.Z(this.f668n);
    }

    @Override // android.view.View
    public void forceLayout() {
        this.f667m = true;
        super.forceLayout();
    }

    public boolean g() {
        return ((getContext().getApplicationInfo().flags & 4194304) != 0) && 1 == getLayoutDirection();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public int getMaxHeight() {
        return this.l;
    }

    public int getMaxWidth() {
        return this.f666k;
    }

    public int getMinHeight() {
        return this.f665j;
    }

    public int getMinWidth() {
        return this.f664i;
    }

    public int getOptimizationLevel() {
        return this.f663h.f3646x0;
    }

    public void h(int i3, int i5, int i6, int i7, boolean z4, boolean z5) {
        b bVar = this.t;
        int i8 = bVar.f710e;
        int iResolveSizeAndState = ViewGroup.resolveSizeAndState(i6 + bVar.f709d, i3, 0);
        int iResolveSizeAndState2 = ViewGroup.resolveSizeAndState(i7 + i8, i5, 0) & 16777215;
        int iMin = Math.min(this.f666k, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(this.l, iResolveSizeAndState2);
        if (z4) {
            iMin |= 16777216;
        }
        if (z5) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
    }

    public void i(int i3, Object obj, Object obj2) {
        if (i3 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.f671r == null) {
                this.f671r = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            this.f671r.put(strSubstring, Integer.valueOf(((Integer) obj2).intValue()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x050e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j() {
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        int i3;
        int i5;
        q.d dVar;
        int i6;
        q.c cVarI;
        q.c cVarI2;
        q.d dVar2;
        int i7;
        q.c cVarI3;
        q.c cVarI4;
        int i8;
        q.d dVar3;
        int i9;
        int i10;
        q.c cVarI5;
        q.c cVarI6;
        int i11;
        q.d dVar4;
        int i12;
        int i13;
        q.c cVarI7;
        q.c cVarI8;
        int i14;
        float f5;
        int i15;
        int i16;
        float fAbs;
        int i17;
        String str;
        int iE;
        String resourceName;
        int id;
        q.d dVar5;
        int childCount = getChildCount();
        int i18 = 0;
        int i19 = 0;
        while (true) {
            z4 = true;
            if (i19 >= childCount) {
                z5 = false;
                break;
            }
            if (getChildAt(i19).isLayoutRequested()) {
                z5 = true;
                break;
            }
            i19++;
        }
        if (z5) {
            boolean zIsInEditMode = isInEditMode();
            int childCount2 = getChildCount();
            for (int i20 = 0; i20 < childCount2; i20++) {
                q.d dVarE = e(getChildAt(i20));
                if (dVarE != null) {
                    dVarE.B();
                }
            }
            Object obj = null;
            int i21 = -1;
            if (zIsInEditMode) {
                for (int i22 = 0; i22 < childCount2; i22++) {
                    View childAt = getChildAt(i22);
                    try {
                        resourceName = getResources().getResourceName(childAt.getId());
                        i(0, resourceName, Integer.valueOf(childAt.getId()));
                        int iIndexOf = resourceName.indexOf(47);
                        if (iIndexOf != -1) {
                            resourceName = resourceName.substring(iIndexOf + 1);
                        }
                        id = childAt.getId();
                    } catch (Resources.NotFoundException unused) {
                    }
                    if (id != 0) {
                        View viewFindViewById = this.f662f.get(id);
                        if (viewFindViewById == null && (viewFindViewById = findViewById(id)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
                            onViewAdded(viewFindViewById);
                        }
                        if (viewFindViewById != this) {
                            dVar5 = viewFindViewById == null ? null : ((a) viewFindViewById.getLayoutParams()).f694l0;
                        }
                        dVar5.f3612d0 = resourceName;
                    }
                    dVar5 = this.f663h;
                    dVar5.f3612d0 = resourceName;
                }
            }
            if (this.f670q != -1) {
                for (int i23 = 0; i23 < childCount2; i23++) {
                    View childAt2 = getChildAt(i23);
                    if (childAt2.getId() == this.f670q && (childAt2 instanceof c)) {
                        this.o = ((c) childAt2).getConstraintSet();
                    }
                }
            }
            androidx.constraintlayout.widget.b bVar = this.o;
            if (bVar != null) {
                bVar.a(this, true);
            }
            this.f663h.f3655l0.clear();
            int size = this.g.size();
            if (size > 0) {
                int i24 = 0;
                while (i24 < size) {
                    androidx.constraintlayout.widget.a aVar = this.g.get(i24);
                    if (aVar.isInEditMode()) {
                        aVar.setIds(aVar.f716j);
                    }
                    q.g gVar = aVar.f715i;
                    if (gVar != null) {
                        h hVar = (h) gVar;
                        hVar.f3654m0 = i18;
                        Arrays.fill(hVar.f3653l0, obj);
                        for (int i25 = 0; i25 < aVar.g; i25++) {
                            int i26 = aVar.f713f[i25];
                            View viewD = d(i26);
                            if (viewD == null && (iE = aVar.e(this, (str = aVar.l.get(Integer.valueOf(i26))))) != 0) {
                                aVar.f713f[i25] = iE;
                                aVar.l.put(Integer.valueOf(iE), str);
                                viewD = d(iE);
                            }
                            if (viewD != null) {
                                q.g gVar2 = aVar.f715i;
                                q.d dVarE2 = e(viewD);
                                h hVar2 = (h) gVar2;
                                Objects.requireNonNull(hVar2);
                                if (dVarE2 != hVar2 && dVarE2 != null) {
                                    int i27 = hVar2.f3654m0 + 1;
                                    q.d[] dVarArr = hVar2.f3653l0;
                                    if (i27 > dVarArr.length) {
                                        hVar2.f3653l0 = (q.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                    }
                                    q.d[] dVarArr2 = hVar2.f3653l0;
                                    int i28 = hVar2.f3654m0;
                                    dVarArr2[i28] = dVarE2;
                                    hVar2.f3654m0 = i28 + 1;
                                }
                            }
                        }
                        aVar.f715i.a(this.f663h);
                    }
                    i24++;
                    i18 = 0;
                    obj = null;
                }
            }
            for (int i29 = 0; i29 < childCount2; i29++) {
                View childAt3 = getChildAt(i29);
                if (childAt3 instanceof d) {
                    d dVar6 = (d) childAt3;
                    if (dVar6.f791f == -1 && !dVar6.isInEditMode()) {
                        dVar6.setVisibility(dVar6.f792h);
                    }
                    View viewFindViewById2 = findViewById(dVar6.f791f);
                    dVar6.g = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        ((a) viewFindViewById2.getLayoutParams()).f675a0 = true;
                        dVar6.g.setVisibility(0);
                        dVar6.setVisibility(0);
                    }
                }
            }
            this.f672s.clear();
            this.f672s.put(0, this.f663h);
            this.f672s.put(getId(), this.f663h);
            for (int i30 = 0; i30 < childCount2; i30++) {
                View childAt4 = getChildAt(i30);
                this.f672s.put(childAt4.getId(), e(childAt4));
            }
            int i31 = 0;
            while (i31 < childCount2) {
                View childAt5 = getChildAt(i31);
                q.d dVarE3 = e(childAt5);
                if (dVarE3 == null) {
                    z6 = z5;
                    z7 = zIsInEditMode;
                    i3 = childCount2;
                    i5 = i31;
                } else {
                    a aVar2 = (a) childAt5.getLayoutParams();
                    e eVar = this.f663h;
                    eVar.f3655l0.add(dVarE3);
                    q.d dVar7 = dVarE3.P;
                    if (dVar7 != null) {
                        ((j) dVar7).f3655l0.remove(dVarE3);
                        dVarE3.B();
                    }
                    dVarE3.P = eVar;
                    SparseArray<q.d> sparseArray = this.f672s;
                    c.a aVar3 = c.a.RIGHT;
                    c.a aVar4 = c.a.LEFT;
                    c.a aVar5 = c.a.BOTTOM;
                    c.a aVar6 = c.a.TOP;
                    aVar2.a();
                    dVarE3.f3610c0 = childAt5.getVisibility();
                    if (aVar2.f675a0) {
                        dVarE3.f3636z = z4;
                        dVarE3.f3610c0 = 8;
                    }
                    dVarE3.f3609b0 = childAt5;
                    if (childAt5 instanceof androidx.constraintlayout.widget.a) {
                        ((androidx.constraintlayout.widget.a) childAt5).g(dVarE3, this.f663h.f3639p0);
                    }
                    if (aVar2.Y) {
                        f fVar = (f) dVarE3;
                        int i32 = aVar2.f689i0;
                        int i33 = aVar2.f691j0;
                        float f6 = aVar2.f693k0;
                        if (f6 != -1.0f) {
                            if (f6 > -1.0f) {
                                fVar.f3649l0 = f6;
                                fVar.f3650m0 = i21;
                                fVar.n0 = i21;
                            }
                        } else if (i32 != i21) {
                            if (i32 > i21) {
                                fVar.f3649l0 = -1.0f;
                                fVar.f3650m0 = i32;
                                fVar.n0 = i21;
                            }
                        } else if (i33 != i21 && i33 > i21) {
                            fVar.f3649l0 = -1.0f;
                            fVar.f3650m0 = i21;
                            fVar.n0 = i33;
                        }
                        z6 = z5;
                        z7 = zIsInEditMode;
                        i3 = childCount2;
                        i5 = i31;
                    } else {
                        int i34 = aVar2.f677b0;
                        int i35 = aVar2.f678c0;
                        int i36 = aVar2.f680d0;
                        int i37 = aVar2.f682e0;
                        i3 = childCount2;
                        int i38 = aVar2.f684f0;
                        z6 = z5;
                        int i39 = aVar2.f685g0;
                        i5 = i31;
                        float f7 = aVar2.f687h0;
                        z7 = zIsInEditMode;
                        int i40 = aVar2.f695m;
                        if (i40 != -1) {
                            q.d dVar8 = sparseArray.get(i40);
                            if (dVar8 != null) {
                                float f8 = aVar2.o;
                                int i41 = aVar2.f696n;
                                c.a aVar7 = c.a.CENTER;
                                dVarE3.i(aVar7).a(dVar8.i(aVar7), i41, 0, true);
                                dVarE3.f3634x = f8;
                            }
                        } else if (i34 != -1) {
                            q.d dVar9 = sparseArray.get(i34);
                            if (dVar9 != null) {
                                i6 = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                                cVarI = dVarE3.i(aVar4);
                                cVarI2 = dVar9.i(aVar4);
                                cVarI.a(cVarI2, i6, i38, true);
                            }
                            if (i36 == -1) {
                                q.d dVar10 = sparseArray.get(i36);
                                if (dVar10 != null) {
                                    i7 = ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                                    cVarI3 = dVarE3.i(aVar3);
                                    cVarI4 = dVar10.i(aVar4);
                                    cVarI3.a(cVarI4, i7, i39, true);
                                }
                                i8 = aVar2.f686h;
                                if (i8 == -1) {
                                    q.d dVar11 = sparseArray.get(i8);
                                    if (dVar11 != null) {
                                        i9 = ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                                        i10 = aVar2.f701u;
                                        cVarI5 = dVarE3.i(aVar6);
                                        cVarI6 = dVar11.i(aVar6);
                                        cVarI5.a(cVarI6, i9, i10, true);
                                    }
                                    i11 = aVar2.f690j;
                                    if (i11 == -1) {
                                        q.d dVar12 = sparseArray.get(i11);
                                        if (dVar12 != null) {
                                            i12 = ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                                            i13 = aVar2.f702w;
                                            cVarI7 = dVarE3.i(aVar5);
                                            cVarI8 = dVar12.i(aVar6);
                                            cVarI7.a(cVarI8, i12, i13, true);
                                        }
                                        i14 = aVar2.l;
                                        if (i14 != -1) {
                                            View view = this.f662f.get(i14);
                                            q.d dVar13 = sparseArray.get(aVar2.l);
                                            if (dVar13 != null && view != null && (view.getLayoutParams() instanceof a)) {
                                                a aVar8 = (a) view.getLayoutParams();
                                                aVar2.X = true;
                                                aVar8.X = true;
                                                c.a aVar9 = c.a.BASELINE;
                                                dVarE3.i(aVar9).a(dVar13.i(aVar9), 0, -1, true);
                                                dVarE3.f3635y = true;
                                                aVar8.f694l0.f3635y = true;
                                                dVarE3.i(aVar6).h();
                                                dVarE3.i(aVar5).h();
                                            }
                                        }
                                        if (f7 >= 0.0f) {
                                            dVarE3.Z = f7;
                                        }
                                        f5 = aVar2.A;
                                        if (f5 >= 0.0f) {
                                            dVarE3.f3607a0 = f5;
                                        }
                                    } else {
                                        int i42 = aVar2.f692k;
                                        if (i42 != -1 && (dVar4 = sparseArray.get(i42)) != null) {
                                            i12 = ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                                            i13 = aVar2.f702w;
                                            cVarI7 = dVarE3.i(aVar5);
                                            cVarI8 = dVar4.i(aVar5);
                                            cVarI7.a(cVarI8, i12, i13, true);
                                        }
                                        i14 = aVar2.l;
                                        if (i14 != -1) {
                                        }
                                        if (f7 >= 0.0f) {
                                        }
                                        f5 = aVar2.A;
                                        if (f5 >= 0.0f) {
                                        }
                                    }
                                } else {
                                    int i43 = aVar2.f688i;
                                    if (i43 != -1 && (dVar3 = sparseArray.get(i43)) != null) {
                                        i9 = ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                                        i10 = aVar2.f701u;
                                        cVarI5 = dVarE3.i(aVar6);
                                        cVarI6 = dVar3.i(aVar5);
                                        cVarI5.a(cVarI6, i9, i10, true);
                                    }
                                    i11 = aVar2.f690j;
                                    if (i11 == -1) {
                                    }
                                }
                            } else {
                                if (i37 != -1 && (dVar2 = sparseArray.get(i37)) != null) {
                                    i7 = ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                                    cVarI3 = dVarE3.i(aVar3);
                                    cVarI4 = dVar2.i(aVar3);
                                    cVarI3.a(cVarI4, i7, i39, true);
                                }
                                i8 = aVar2.f686h;
                                if (i8 == -1) {
                                }
                            }
                        } else {
                            if (i35 != -1 && (dVar = sparseArray.get(i35)) != null) {
                                i6 = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                                cVarI = dVarE3.i(aVar4);
                                cVarI2 = dVar.i(aVar3);
                                cVarI.a(cVarI2, i6, i38, true);
                            }
                            if (i36 == -1) {
                            }
                        }
                        if (z7 && ((i17 = aVar2.P) != -1 || aVar2.Q != -1)) {
                            int i44 = aVar2.Q;
                            dVarE3.U = i17;
                            dVarE3.V = i44;
                        }
                        if (aVar2.V) {
                            dVarE3.O[0] = 1;
                            dVarE3.M(((ViewGroup.MarginLayoutParams) aVar2).width);
                            if (((ViewGroup.MarginLayoutParams) aVar2).width == -2) {
                                dVarE3.O[0] = 2;
                            }
                        } else if (((ViewGroup.MarginLayoutParams) aVar2).width == -1) {
                            if (aVar2.S) {
                                dVarE3.O[0] = 3;
                            } else {
                                dVarE3.O[0] = 4;
                            }
                            dVarE3.i(aVar4).g = ((ViewGroup.MarginLayoutParams) aVar2).leftMargin;
                            dVarE3.i(aVar3).g = ((ViewGroup.MarginLayoutParams) aVar2).rightMargin;
                        } else {
                            dVarE3.O[0] = 3;
                            dVarE3.M(0);
                        }
                        if (aVar2.W) {
                            dVarE3.O[1] = 1;
                            dVarE3.H(((ViewGroup.MarginLayoutParams) aVar2).height);
                            if (((ViewGroup.MarginLayoutParams) aVar2).height == -2) {
                                dVarE3.O[1] = 2;
                            }
                        } else if (((ViewGroup.MarginLayoutParams) aVar2).height == -1) {
                            if (aVar2.T) {
                                dVarE3.O[1] = 3;
                            } else {
                                dVarE3.O[1] = 4;
                            }
                            dVarE3.i(aVar6).g = ((ViewGroup.MarginLayoutParams) aVar2).topMargin;
                            dVarE3.i(aVar5).g = ((ViewGroup.MarginLayoutParams) aVar2).bottomMargin;
                        } else {
                            dVarE3.O[1] = 3;
                            dVarE3.H(0);
                        }
                        String str2 = aVar2.B;
                        if (str2 == null || str2.length() == 0) {
                            dVarE3.S = 0.0f;
                        } else {
                            int length = str2.length();
                            int iIndexOf2 = str2.indexOf(44);
                            if (iIndexOf2 <= 0 || iIndexOf2 >= length - 1) {
                                i15 = 0;
                                i16 = -1;
                            } else {
                                String strSubstring = str2.substring(0, iIndexOf2);
                                i16 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : -1;
                                i15 = iIndexOf2 + 1;
                            }
                            int iIndexOf3 = str2.indexOf(58);
                            if (iIndexOf3 < 0 || iIndexOf3 >= length - 1) {
                                String strSubstring2 = str2.substring(i15);
                                fAbs = strSubstring2.length() > 0 ? Float.parseFloat(strSubstring2) : 0.0f;
                                if (fAbs > 0.0f) {
                                    dVarE3.S = fAbs;
                                    dVarE3.T = i16;
                                }
                            } else {
                                String strSubstring3 = str2.substring(i15, iIndexOf3);
                                String strSubstring4 = str2.substring(iIndexOf3 + 1);
                                if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                                    try {
                                        float f9 = Float.parseFloat(strSubstring3);
                                        float f10 = Float.parseFloat(strSubstring4);
                                        if (f9 > 0.0f && f10 > 0.0f) {
                                            fAbs = i16 == 1 ? Math.abs(f10 / f9) : Math.abs(f9 / f10);
                                        }
                                    } catch (NumberFormatException unused2) {
                                    }
                                    if (fAbs > 0.0f) {
                                    }
                                }
                            }
                        }
                        float f11 = aVar2.D;
                        float[] fArr = dVarE3.f3617g0;
                        fArr[0] = f11;
                        z4 = true;
                        fArr[1] = aVar2.E;
                        dVarE3.f3614e0 = aVar2.F;
                        dVarE3.f3616f0 = aVar2.G;
                        int i45 = aVar2.H;
                        int i46 = aVar2.J;
                        int i47 = aVar2.L;
                        float f12 = aVar2.N;
                        dVarE3.l = i45;
                        dVarE3.o = i46;
                        if (i47 == Integer.MAX_VALUE) {
                            i47 = 0;
                        }
                        dVarE3.f3628p = i47;
                        dVarE3.f3629q = f12;
                        if (f12 > 0.0f && f12 < 1.0f && i45 == 0) {
                            dVarE3.l = 2;
                        }
                        int i48 = aVar2.I;
                        int i49 = aVar2.K;
                        int i50 = aVar2.M;
                        float f13 = aVar2.O;
                        dVarE3.f3626m = i48;
                        dVarE3.f3630r = i49;
                        if (i50 == Integer.MAX_VALUE) {
                            i50 = 0;
                        }
                        dVarE3.f3631s = i50;
                        dVarE3.t = f13;
                        if (f13 > 0.0f && f13 < 1.0f && i48 == 0) {
                            dVarE3.f3626m = 2;
                        }
                    }
                }
                i31 = i5 + 1;
                childCount2 = i3;
                z5 = z6;
                zIsInEditMode = z7;
                i21 = -1;
            }
        }
        return z5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        View content;
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            a aVar = (a) childAt.getLayoutParams();
            q.d dVar = aVar.f694l0;
            if ((childAt.getVisibility() != 8 || aVar.Y || aVar.Z || zIsInEditMode) && !aVar.f675a0) {
                int iS = dVar.s();
                int iT = dVar.t();
                int iR = dVar.r() + iS;
                int iL = dVar.l() + iT;
                childAt.layout(iS, iT, iR, iL);
                if ((childAt instanceof d) && (content = ((d) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iS, iT, iR, iL);
                }
            }
        }
        int size = this.g.size();
        if (size > 0) {
            for (int i9 = 0; i9 < size; i9++) {
                Objects.requireNonNull(this.g.get(i9));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x023c A[PHI: r8
      0x023c: PHI (r8v4 boolean) = (r8v3 boolean), (r8v43 boolean) binds: [B:86:0x01dd, B:442:0x023c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x05ae  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x05b2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01df  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        e eVar;
        int mode;
        int mode2;
        int iMax;
        int iMax2;
        int iMin;
        int i6;
        int i7;
        int iMax3;
        int i8;
        int i9;
        int i10;
        boolean z4;
        boolean z5;
        int i11;
        boolean z6;
        c.a aVar;
        c.a aVar2;
        b.InterfaceC0077b interfaceC0077b;
        boolean z7;
        int i12;
        boolean zV;
        int i13;
        int size;
        int i14;
        int i15;
        boolean z8;
        boolean z9;
        int i16;
        e eVar2;
        int i17;
        b.InterfaceC0077b interfaceC0077b2;
        int i18;
        b.InterfaceC0077b interfaceC0077b3;
        c.a aVar3;
        c.a aVar4;
        l lVar;
        n nVar;
        int iR;
        int i19;
        boolean z10;
        boolean z11;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z12;
        boolean z13;
        int iL;
        e eVar3;
        if (!this.f667m) {
            int childCount = getChildCount();
            int i24 = 0;
            while (true) {
                if (i24 >= childCount) {
                    break;
                }
                if (getChildAt(i24).isLayoutRequested()) {
                    this.f667m = true;
                    break;
                }
                i24++;
            }
        }
        if (this.f667m) {
            this.f673u = i3;
            this.v = i5;
            this.f663h.f3639p0 = g();
            if (this.f667m) {
                this.f667m = false;
                if (j()) {
                    e eVar4 = this.f663h;
                    eVar4.f3637m0.c(eVar4);
                }
            }
            eVar = this.f663h;
            int i25 = this.f668n;
            mode = View.MeasureSpec.getMode(i3);
            int size2 = View.MeasureSpec.getSize(i3);
            mode2 = View.MeasureSpec.getMode(i5);
            int size3 = View.MeasureSpec.getSize(i5);
            int iMax4 = Math.max(0, getPaddingTop());
            int iMax5 = Math.max(0, getPaddingBottom());
            int i26 = iMax4 + iMax5;
            int paddingWidth = getPaddingWidth();
            b bVar = this.t;
            bVar.f708b = iMax4;
            bVar.c = iMax5;
            bVar.f709d = paddingWidth;
            bVar.f710e = i26;
            bVar.f711f = i3;
            bVar.g = i5;
            iMax = Math.max(0, getPaddingStart());
            int iMax6 = Math.max(0, getPaddingEnd());
            if (iMax > 0 && iMax6 <= 0) {
                iMax = Math.max(0, getPaddingLeft());
            } else if (g()) {
                iMax = iMax6;
            }
            int i27 = size2 - paddingWidth;
            int i28 = size3 - i26;
            b bVar2 = this.t;
            int i29 = bVar2.f710e;
            int i30 = bVar2.f709d;
            int childCount2 = getChildCount();
            if (mode == Integer.MIN_VALUE) {
                if (mode == 0) {
                    i7 = childCount2 != 0 ? 2 : 1;
                } else if (mode == 1073741824) {
                    iMin = Math.min(this.f666k - i30, i27);
                    i6 = Integer.MIN_VALUE;
                    i7 = 1;
                    if (mode2 != i6) {
                        if (mode2 == 0) {
                            i8 = childCount2 != 0 ? 2 : 1;
                        } else if (mode2 == 1073741824) {
                            iMax3 = Math.min(this.l - i29, i28);
                            i8 = 1;
                            if (iMin == eVar.r() || iMax3 != eVar.l()) {
                                i9 = i28;
                                eVar.n0.c = true;
                                i10 = 0;
                            } else {
                                i9 = i28;
                                i10 = 0;
                            }
                            eVar.U = i10;
                            eVar.V = i10;
                            int i31 = this.f666k - i30;
                            int[] iArr = eVar.f3633w;
                            iArr[i10] = i31;
                            iArr[1] = this.l - i29;
                            eVar.K(i10);
                            eVar.J(i10);
                            eVar.O[i10] = i7;
                            eVar.M(iMin);
                            eVar.O[1] = i8;
                            eVar.H(iMax3);
                            eVar.K(this.f664i - i30);
                            eVar.J(this.f665j - i29);
                            eVar.f3640r0 = iMax;
                            eVar.f3641s0 = iMax4;
                            r.b bVar3 = eVar.f3637m0;
                            Objects.requireNonNull(bVar3);
                            c.a aVar5 = c.a.BOTTOM;
                            c.a aVar6 = c.a.RIGHT;
                            b.InterfaceC0077b interfaceC0077b4 = eVar.f3638o0;
                            int size4 = eVar.f3655l0.size();
                            int iR2 = eVar.r();
                            int iL2 = eVar.l();
                            boolean zH = s.d.H(i25, 128);
                            z4 = !zH || s.d.H(i25, 64);
                            if (z4) {
                                z5 = z4;
                                i11 = 1073741824;
                                if (mode != i11) {
                                    z6 = z5 & ((mode != i11 && mode2 == i11) || zH);
                                    if (z6) {
                                    }
                                    if (!zV) {
                                        int i32 = eVar.f3646x0;
                                        if (size4 > 0) {
                                        }
                                        bVar3.c(eVar);
                                        size = bVar3.f3742a.size();
                                        int i33 = i12;
                                        if (size4 > 0) {
                                        }
                                        if (size <= 0) {
                                        }
                                        eVar.Z(i14);
                                        iR = this.f663h.r();
                                        int iL3 = this.f663h.l();
                                        e eVar5 = this.f663h;
                                        boolean z14 = eVar5.f3647y0;
                                        i19 = iL3;
                                        z10 = eVar5.f3648z0;
                                        z11 = z14;
                                    }
                                } else {
                                    z6 = z5 & ((mode != i11 && mode2 == i11) || zH);
                                    if (z6) {
                                    }
                                    if (!zV) {
                                    }
                                }
                            } else {
                                int i34 = 0;
                                while (i34 < size4) {
                                    q.d dVar = eVar.f3655l0.get(i34);
                                    boolean z15 = z4;
                                    boolean z16 = (dVar.m() == 3) && (dVar.q() == 3) && dVar.S > 0.0f;
                                    if ((dVar.w() && z16) || ((dVar.x() && z16) || (dVar instanceof i) || dVar.w() || dVar.x())) {
                                        i11 = 1073741824;
                                        z5 = false;
                                        break;
                                    } else {
                                        i34++;
                                        z4 = z15;
                                    }
                                }
                                z5 = z4;
                                i11 = 1073741824;
                                z6 = z5 & ((mode != i11 && mode2 == i11) || zH);
                                if (z6) {
                                    int iMin2 = Math.min(eVar.f3633w[0], i27);
                                    int iMin3 = Math.min(eVar.f3633w[1], i9);
                                    if (mode == 1073741824 && eVar.r() != iMin2) {
                                        eVar.M(iMin2);
                                        eVar.W();
                                    }
                                    if (mode2 == 1073741824 && eVar.l() != iMin3) {
                                        eVar.H(iMin3);
                                        eVar.W();
                                    }
                                    if (mode == 1073741824 && mode2 == 1073741824) {
                                        r.e eVar6 = eVar.n0;
                                        boolean z17 = zH & true;
                                        if (eVar6.f3754b || eVar6.c) {
                                            for (q.d dVar2 : eVar6.f3753a.f3655l0) {
                                                dVar2.h();
                                                dVar2.f3606a = false;
                                                dVar2.f3611d.n();
                                                dVar2.f3613e.m();
                                            }
                                            eVar6.f3753a.h();
                                            e eVar7 = eVar6.f3753a;
                                            i23 = 0;
                                            eVar7.f3606a = false;
                                            eVar7.f3611d.n();
                                            eVar6.f3753a.f3613e.m();
                                            eVar6.c = false;
                                        } else {
                                            i23 = 0;
                                        }
                                        eVar6.b(eVar6.f3755d);
                                        e eVar8 = eVar6.f3753a;
                                        eVar8.U = i23;
                                        eVar8.V = i23;
                                        int iK = eVar8.k(i23);
                                        int iK2 = eVar6.f3753a.k(1);
                                        if (eVar6.f3754b) {
                                            eVar6.c();
                                        }
                                        int iS = eVar6.f3753a.s();
                                        z7 = z6;
                                        int iT = eVar6.f3753a.t();
                                        aVar = aVar5;
                                        eVar6.f3753a.f3611d.f3784h.c(iS);
                                        eVar6.f3753a.f3613e.f3784h.c(iT);
                                        eVar6.g();
                                        if (iK == 2 || iK2 == 2) {
                                            if (z17) {
                                                Iterator<p> it = eVar6.f3756e.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (!it.next().k()) {
                                                            z17 = false;
                                                            break;
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            }
                                            if (z17 && iK == 2) {
                                                e eVar9 = eVar6.f3753a;
                                                aVar2 = aVar6;
                                                interfaceC0077b = interfaceC0077b4;
                                                eVar9.O[0] = 1;
                                                eVar9.M(eVar6.d(eVar9, 0));
                                                e eVar10 = eVar6.f3753a;
                                                eVar10.f3611d.f3782e.c(eVar10.r());
                                            } else {
                                                aVar2 = aVar6;
                                                interfaceC0077b = interfaceC0077b4;
                                            }
                                            if (z17 && iK2 == 2) {
                                                e eVar11 = eVar6.f3753a;
                                                eVar11.O[1] = 1;
                                                eVar11.H(eVar6.d(eVar11, 1));
                                                e eVar12 = eVar6.f3753a;
                                                eVar12.f3613e.f3782e.c(eVar12.l());
                                            }
                                        } else {
                                            aVar2 = aVar6;
                                            interfaceC0077b = interfaceC0077b4;
                                        }
                                        e eVar13 = eVar6.f3753a;
                                        int[] iArr2 = eVar13.O;
                                        i12 = iR2;
                                        if (iArr2[0] == 1 || iArr2[0] == 4) {
                                            int iR3 = eVar13.r() + iS;
                                            eVar6.f3753a.f3611d.f3785i.c(iR3);
                                            eVar6.f3753a.f3611d.f3782e.c(iR3 - iS);
                                            eVar6.g();
                                            e eVar14 = eVar6.f3753a;
                                            int[] iArr3 = eVar14.O;
                                            if (iArr3[1] == 1 || iArr3[1] == 4) {
                                                int iL4 = eVar14.l() + iT;
                                                eVar6.f3753a.f3613e.f3785i.c(iL4);
                                                eVar6.f3753a.f3613e.f3782e.c(iL4 - iT);
                                            }
                                            eVar6.g();
                                            z12 = true;
                                        } else {
                                            z12 = false;
                                        }
                                        for (p pVar : eVar6.f3756e) {
                                            if (pVar.f3780b != eVar6.f3753a || pVar.g) {
                                                pVar.e();
                                            }
                                        }
                                        for (p pVar2 : eVar6.f3756e) {
                                            if (z12 || pVar2.f3780b != eVar6.f3753a) {
                                                if (!pVar2.f3784h.f3766j || ((!pVar2.f3785i.f3766j && !(pVar2 instanceof r.j)) || (!pVar2.f3782e.f3766j && !(pVar2 instanceof r.c) && !(pVar2 instanceof r.j)))) {
                                                    z13 = false;
                                                    break;
                                                }
                                            }
                                        }
                                        z13 = true;
                                        eVar6.f3753a.I(iK);
                                        eVar6.f3753a.L(iK2);
                                        zV = z13;
                                        i21 = 1073741824;
                                        i13 = 2;
                                    } else {
                                        aVar = aVar5;
                                        aVar2 = aVar6;
                                        interfaceC0077b = interfaceC0077b4;
                                        z7 = z6;
                                        i12 = iR2;
                                        r.e eVar15 = eVar.n0;
                                        if (eVar15.f3754b) {
                                            for (q.d dVar3 : eVar15.f3753a.f3655l0) {
                                                dVar3.h();
                                                dVar3.f3606a = false;
                                                l lVar2 = dVar3.f3611d;
                                                lVar2.f3782e.f3766j = false;
                                                lVar2.g = false;
                                                lVar2.n();
                                                n nVar2 = dVar3.f3613e;
                                                nVar2.f3782e.f3766j = false;
                                                nVar2.g = false;
                                                nVar2.m();
                                            }
                                            i20 = 0;
                                            eVar15.f3753a.h();
                                            e eVar16 = eVar15.f3753a;
                                            eVar16.f3606a = false;
                                            l lVar3 = eVar16.f3611d;
                                            lVar3.f3782e.f3766j = false;
                                            lVar3.g = false;
                                            lVar3.n();
                                            n nVar3 = eVar15.f3753a.f3613e;
                                            nVar3.f3782e.f3766j = false;
                                            nVar3.g = false;
                                            nVar3.m();
                                            eVar15.c();
                                        } else {
                                            i20 = 0;
                                        }
                                        eVar15.b(eVar15.f3755d);
                                        e eVar17 = eVar15.f3753a;
                                        eVar17.U = i20;
                                        eVar17.V = i20;
                                        eVar17.f3611d.f3784h.c(i20);
                                        eVar15.f3753a.f3613e.f3784h.c(i20);
                                        i21 = 1073741824;
                                        if (mode == 1073741824) {
                                            i22 = 1;
                                            zV = eVar.V(zH, i20) & true;
                                            i13 = 1;
                                        } else {
                                            i22 = 1;
                                            zV = true;
                                            i13 = 0;
                                        }
                                        if (mode2 == 1073741824) {
                                            zV &= eVar.V(zH, i22);
                                            i13++;
                                        }
                                    }
                                    if (zV) {
                                        eVar.N(mode == i21, mode2 == i21);
                                    }
                                } else {
                                    aVar = aVar5;
                                    aVar2 = aVar6;
                                    interfaceC0077b = interfaceC0077b4;
                                    z7 = z6;
                                    i12 = iR2;
                                    zV = false;
                                    i13 = 0;
                                }
                                if (!zV || i13 != 2) {
                                    int i322 = eVar.f3646x0;
                                    if (size4 > 0) {
                                        int size5 = eVar.f3655l0.size();
                                        boolean zY = eVar.Y(64);
                                        b.InterfaceC0077b interfaceC0077b5 = eVar.f3638o0;
                                        for (int i35 = 0; i35 < size5; i35++) {
                                            q.d dVar4 = eVar.f3655l0.get(i35);
                                            if (!(dVar4 instanceof f) && !(dVar4 instanceof q.a) && !dVar4.A && (!zY || (lVar = dVar4.f3611d) == null || (nVar = dVar4.f3613e) == null || !lVar.f3782e.f3766j || !nVar.f3782e.f3766j)) {
                                                int iK3 = dVar4.k(0);
                                                int iK4 = dVar4.k(1);
                                                boolean z18 = iK3 == 3 && dVar4.l != 1 && iK4 == 3 && dVar4.f3626m != 1;
                                                if (!z18 && eVar.Y(1) && !(dVar4 instanceof i)) {
                                                    if (iK3 == 3 && dVar4.l == 0 && iK4 != 3 && !dVar4.w()) {
                                                        z18 = true;
                                                    }
                                                    if (iK4 == 3 && dVar4.f3626m == 0 && iK3 != 3 && !dVar4.w()) {
                                                        z18 = true;
                                                    }
                                                    if (iK3 == 3 || iK4 == 3) {
                                                        if (dVar4.S > 0.0f) {
                                                            z18 = true;
                                                        }
                                                    }
                                                    if (z18) {
                                                        bVar3.a(interfaceC0077b5, dVar4, 0);
                                                    }
                                                }
                                                if (z18) {
                                                }
                                            }
                                        }
                                        b bVar4 = (b) interfaceC0077b5;
                                        int childCount3 = bVar4.f707a.getChildCount();
                                        for (int i36 = 0; i36 < childCount3; i36++) {
                                            View childAt = bVar4.f707a.getChildAt(i36);
                                            if (childAt instanceof d) {
                                                d dVar5 = (d) childAt;
                                                if (dVar5.g != null) {
                                                    a aVar7 = (a) dVar5.getLayoutParams();
                                                    a aVar8 = (a) dVar5.g.getLayoutParams();
                                                    aVar8.f694l0.f3610c0 = 0;
                                                    if (aVar7.f694l0.m() != 1) {
                                                        aVar7.f694l0.M(aVar8.f694l0.r());
                                                    }
                                                    if (aVar7.f694l0.q() != 1) {
                                                        aVar7.f694l0.H(aVar8.f694l0.l());
                                                    }
                                                    aVar8.f694l0.f3610c0 = 8;
                                                }
                                            }
                                        }
                                        int size6 = bVar4.f707a.g.size();
                                        if (size6 > 0) {
                                            for (int i37 = 0; i37 < size6; i37++) {
                                                Objects.requireNonNull(bVar4.f707a.g.get(i37));
                                            }
                                        }
                                    }
                                    bVar3.c(eVar);
                                    size = bVar3.f3742a.size();
                                    int i332 = i12;
                                    if (size4 > 0) {
                                        bVar3.b(eVar, i332, iL2);
                                    }
                                    if (size <= 0) {
                                        boolean z19 = eVar.m() == 2;
                                        boolean z20 = eVar.q() == 2;
                                        int iMax7 = Math.max(eVar.r(), bVar3.c.X);
                                        int iMax8 = Math.max(eVar.l(), bVar3.c.Y);
                                        int i38 = 0;
                                        boolean z21 = false;
                                        while (i38 < size) {
                                            q.d dVar6 = bVar3.f3742a.get(i38);
                                            if (dVar6 instanceof i) {
                                                int iR4 = dVar6.r();
                                                int iL5 = dVar6.l();
                                                i18 = i322;
                                                interfaceC0077b3 = interfaceC0077b;
                                                boolean zA = z21 | bVar3.a(interfaceC0077b3, dVar6, 1);
                                                int iR5 = dVar6.r();
                                                boolean z22 = zA;
                                                int iL6 = dVar6.l();
                                                if (iR5 != iR4) {
                                                    dVar6.M(iR5);
                                                    if (!z19 || dVar6.p() <= iMax7) {
                                                        aVar3 = aVar2;
                                                    } else {
                                                        aVar3 = aVar2;
                                                        iMax7 = Math.max(iMax7, dVar6.i(aVar3).d() + dVar6.p());
                                                    }
                                                    z22 = true;
                                                } else {
                                                    aVar3 = aVar2;
                                                }
                                                if (iL6 != iL5) {
                                                    dVar6.H(iL6);
                                                    if (!z20 || dVar6.j() <= iMax8) {
                                                        aVar4 = aVar;
                                                    } else {
                                                        aVar4 = aVar;
                                                        iMax8 = Math.max(iMax8, dVar6.i(aVar4).d() + dVar6.j());
                                                    }
                                                    z22 = true;
                                                } else {
                                                    aVar4 = aVar;
                                                }
                                                z21 = z22 | false;
                                            } else {
                                                i18 = i322;
                                                aVar4 = aVar;
                                                aVar3 = aVar2;
                                                interfaceC0077b3 = interfaceC0077b;
                                            }
                                            i38++;
                                            interfaceC0077b = interfaceC0077b3;
                                            aVar2 = aVar3;
                                            aVar = aVar4;
                                            i322 = i18;
                                        }
                                        int i39 = i322;
                                        c.a aVar9 = aVar;
                                        c.a aVar10 = aVar2;
                                        b.InterfaceC0077b interfaceC0077b6 = interfaceC0077b;
                                        int i40 = 0;
                                        while (true) {
                                            if (i40 >= 2) {
                                                i15 = i332;
                                                break;
                                            }
                                            boolean z23 = z21;
                                            int i41 = 0;
                                            while (i41 < size) {
                                                q.d dVar7 = bVar3.f3742a.get(i41);
                                                if ((!(dVar7 instanceof q.g) || (dVar7 instanceof i)) && !(dVar7 instanceof f)) {
                                                    i16 = size;
                                                    if (dVar7.f3610c0 != 8 && ((!z7 || !dVar7.f3611d.f3782e.f3766j || !dVar7.f3613e.f3782e.f3766j) && !(dVar7 instanceof i))) {
                                                        int iR6 = dVar7.r();
                                                        int iL7 = dVar7.l();
                                                        eVar2 = eVar;
                                                        int i42 = dVar7.W;
                                                        i17 = i332;
                                                        boolean zA2 = z23 | bVar3.a(interfaceC0077b6, dVar7, i40 == 1 ? 2 : 1);
                                                        interfaceC0077b2 = interfaceC0077b6;
                                                        int iR7 = dVar7.r();
                                                        z23 = zA2;
                                                        int iL8 = dVar7.l();
                                                        if (iR7 != iR6) {
                                                            dVar7.M(iR7);
                                                            if (z19 && dVar7.p() > iMax7) {
                                                                iMax7 = Math.max(iMax7, dVar7.i(aVar10).d() + dVar7.p());
                                                            }
                                                            z23 = true;
                                                        }
                                                        if (iL8 != iL7) {
                                                            dVar7.H(iL8);
                                                            if (z20 && dVar7.j() > iMax8) {
                                                                iMax8 = Math.max(iMax8, dVar7.i(aVar9).d() + dVar7.j());
                                                            }
                                                            z23 = true;
                                                        }
                                                        if (dVar7.f3635y && i42 != dVar7.W) {
                                                            z23 = true;
                                                        }
                                                    }
                                                    i41++;
                                                    size = i16;
                                                    eVar = eVar2;
                                                    interfaceC0077b6 = interfaceC0077b2;
                                                    i332 = i17;
                                                } else {
                                                    i16 = size;
                                                }
                                                eVar2 = eVar;
                                                interfaceC0077b2 = interfaceC0077b6;
                                                i17 = i332;
                                                i41++;
                                                size = i16;
                                                eVar = eVar2;
                                                interfaceC0077b6 = interfaceC0077b2;
                                                i332 = i17;
                                            }
                                            e eVar18 = eVar;
                                            b.InterfaceC0077b interfaceC0077b7 = interfaceC0077b6;
                                            int i43 = size;
                                            int i44 = i332;
                                            if (!z23) {
                                                eVar = eVar18;
                                                i15 = i44;
                                                z21 = z23;
                                                break;
                                            } else {
                                                eVar = eVar18;
                                                bVar3.b(eVar, i44, iL2);
                                                i40++;
                                                i332 = i44;
                                                size = i43;
                                                interfaceC0077b6 = interfaceC0077b7;
                                                z21 = false;
                                            }
                                        }
                                        if (z21) {
                                            bVar3.b(eVar, i15, iL2);
                                            if (eVar.r() < iMax7) {
                                                eVar.M(iMax7);
                                                z8 = true;
                                            } else {
                                                z8 = false;
                                            }
                                            if (eVar.l() < iMax8) {
                                                eVar.H(iMax8);
                                                z9 = true;
                                            } else {
                                                z9 = z8;
                                            }
                                            if (z9) {
                                                bVar3.b(eVar, i15, iL2);
                                            }
                                        }
                                        i14 = i39;
                                    } else {
                                        i14 = i322;
                                    }
                                    eVar.Z(i14);
                                }
                                iR = this.f663h.r();
                                int iL32 = this.f663h.l();
                                e eVar52 = this.f663h;
                                boolean z142 = eVar52.f3647y0;
                                i19 = iL32;
                                z10 = eVar52.f3648z0;
                                z11 = z142;
                            }
                        }
                        iMax3 = 0;
                        if (iMin == eVar.r()) {
                            i9 = i28;
                            eVar.n0.c = true;
                            i10 = 0;
                            eVar.U = i10;
                            eVar.V = i10;
                            int i312 = this.f666k - i30;
                            int[] iArr4 = eVar.f3633w;
                            iArr4[i10] = i312;
                            iArr4[1] = this.l - i29;
                            eVar.K(i10);
                            eVar.J(i10);
                            eVar.O[i10] = i7;
                            eVar.M(iMin);
                            eVar.O[1] = i8;
                            eVar.H(iMax3);
                            eVar.K(this.f664i - i30);
                            eVar.J(this.f665j - i29);
                            eVar.f3640r0 = iMax;
                            eVar.f3641s0 = iMax4;
                            r.b bVar32 = eVar.f3637m0;
                            Objects.requireNonNull(bVar32);
                            c.a aVar52 = c.a.BOTTOM;
                            c.a aVar62 = c.a.RIGHT;
                            b.InterfaceC0077b interfaceC0077b42 = eVar.f3638o0;
                            int size42 = eVar.f3655l0.size();
                            int iR22 = eVar.r();
                            int iL22 = eVar.l();
                            boolean zH2 = s.d.H(i25, 128);
                            if (zH2) {
                                if (z4) {
                                }
                            }
                        }
                    } else {
                        if (childCount2 != 0) {
                            iMax3 = i28;
                        }
                        i8 = 2;
                        if (iMin == eVar.r()) {
                        }
                    }
                    iMax3 = Math.max(0, this.f665j);
                    i8 = 2;
                    if (iMin == eVar.r()) {
                    }
                }
                i6 = Integer.MIN_VALUE;
                iMin = 0;
                if (mode2 != i6) {
                }
                iMax3 = Math.max(0, this.f665j);
                i8 = 2;
                if (iMin == eVar.r()) {
                }
            } else {
                if (childCount2 != 0) {
                    iMax2 = i27;
                }
                iMin = iMax2;
                i6 = Integer.MIN_VALUE;
                i7 = 2;
                if (mode2 != i6) {
                }
                iMax3 = Math.max(0, this.f665j);
                i8 = 2;
                if (iMin == eVar.r()) {
                }
            }
            iMax2 = Math.max(0, this.f664i);
            iMin = iMax2;
            i6 = Integer.MIN_VALUE;
            i7 = 2;
            if (mode2 != i6) {
            }
            iMax3 = Math.max(0, this.f665j);
            i8 = 2;
            if (iMin == eVar.r()) {
            }
        } else {
            int i45 = this.f673u;
            if (i45 == i3 && this.v == i5) {
                iR = this.f663h.r();
                iL = this.f663h.l();
                eVar3 = this.f663h;
            } else {
                if (i45 == i3 && View.MeasureSpec.getMode(i3) == 1073741824 && View.MeasureSpec.getMode(i5) == Integer.MIN_VALUE && View.MeasureSpec.getMode(this.v) == Integer.MIN_VALUE && View.MeasureSpec.getSize(i5) >= this.f663h.l()) {
                    this.f673u = i3;
                    this.v = i5;
                    iR = this.f663h.r();
                    iL = this.f663h.l();
                    eVar3 = this.f663h;
                }
                this.f673u = i3;
                this.v = i5;
                this.f663h.f3639p0 = g();
                if (this.f667m) {
                }
                eVar = this.f663h;
                int i252 = this.f668n;
                mode = View.MeasureSpec.getMode(i3);
                int size22 = View.MeasureSpec.getSize(i3);
                mode2 = View.MeasureSpec.getMode(i5);
                int size32 = View.MeasureSpec.getSize(i5);
                int iMax42 = Math.max(0, getPaddingTop());
                int iMax52 = Math.max(0, getPaddingBottom());
                int i262 = iMax42 + iMax52;
                int paddingWidth2 = getPaddingWidth();
                b bVar5 = this.t;
                bVar5.f708b = iMax42;
                bVar5.c = iMax52;
                bVar5.f709d = paddingWidth2;
                bVar5.f710e = i262;
                bVar5.f711f = i3;
                bVar5.g = i5;
                iMax = Math.max(0, getPaddingStart());
                int iMax62 = Math.max(0, getPaddingEnd());
                if (iMax > 0) {
                    if (g()) {
                    }
                    int i272 = size22 - paddingWidth2;
                    int i282 = size32 - i262;
                    b bVar22 = this.t;
                    int i292 = bVar22.f710e;
                    int i302 = bVar22.f709d;
                    int childCount22 = getChildCount();
                    if (mode == Integer.MIN_VALUE) {
                    }
                    iMax2 = Math.max(0, this.f664i);
                    iMin = iMax2;
                    i6 = Integer.MIN_VALUE;
                    i7 = 2;
                    if (mode2 != i6) {
                    }
                    iMax3 = Math.max(0, this.f665j);
                    i8 = 2;
                    if (iMin == eVar.r()) {
                    }
                }
            }
            z11 = eVar3.f3647y0;
            z10 = eVar3.f3648z0;
            i19 = iL;
        }
        h(i3, i5, iR, i19, z11, z10);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        q.d dVarE = e(view);
        if ((view instanceof Guideline) && !(dVarE instanceof f)) {
            a aVar = (a) view.getLayoutParams();
            f fVar = new f();
            aVar.f694l0 = fVar;
            aVar.Y = true;
            fVar.Q(aVar.R);
        }
        if (view instanceof androidx.constraintlayout.widget.a) {
            androidx.constraintlayout.widget.a aVar2 = (androidx.constraintlayout.widget.a) view;
            aVar2.h();
            ((a) view.getLayoutParams()).Z = true;
            if (!this.g.contains(aVar2)) {
                this.g.add(aVar2);
            }
        }
        this.f662f.put(view.getId(), view);
        this.f667m = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f662f.remove(view.getId());
        q.d dVarE = e(view);
        this.f663h.f3655l0.remove(dVarE);
        dVarE.B();
        this.g.remove(view);
        this.f667m = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        super.removeView(view);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.f667m = true;
        super.requestLayout();
    }

    public void setConstraintSet(androidx.constraintlayout.widget.b bVar) {
        this.o = bVar;
    }

    @Override // android.view.View
    public void setId(int i3) {
        this.f662f.remove(getId());
        super.setId(i3);
        this.f662f.put(getId(), this);
    }

    public void setMaxHeight(int i3) {
        if (i3 == this.l) {
            return;
        }
        this.l = i3;
        requestLayout();
    }

    public void setMaxWidth(int i3) {
        if (i3 == this.f666k) {
            return;
        }
        this.f666k = i3;
        requestLayout();
    }

    public void setMinHeight(int i3) {
        if (i3 == this.f665j) {
            return;
        }
        this.f665j = i3;
        requestLayout();
    }

    public void setMinWidth(int i3) {
        if (i3 == this.f664i) {
            return;
        }
        this.f664i = i3;
        requestLayout();
    }

    public void setOnConstraintsChanged(s.c cVar) {
        s.b bVar = this.f669p;
        if (bVar != null) {
            Objects.requireNonNull(bVar);
        }
    }

    public void setOptimizationLevel(int i3) {
        this.f668n = i3;
        e eVar = this.f663h;
        eVar.f3646x0 = i3;
        p.d.f3533p = eVar.Y(512);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }
}
