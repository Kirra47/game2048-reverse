package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f1372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public a f1373b = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1374a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1375b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1376d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1377e;

        public boolean a() {
            int i3 = this.f1374a;
            if ((i3 & 7) != 0 && (i3 & (b(this.f1376d, this.f1375b) << 0)) == 0) {
                return false;
            }
            int i5 = this.f1374a;
            if ((i5 & 112) != 0 && (i5 & (b(this.f1376d, this.c) << 4)) == 0) {
                return false;
            }
            int i6 = this.f1374a;
            if ((i6 & 1792) != 0 && (i6 & (b(this.f1377e, this.f1375b) << 8)) == 0) {
                return false;
            }
            int i7 = this.f1374a;
            return (i7 & 28672) == 0 || (i7 & (b(this.f1377e, this.c) << 12)) != 0;
        }

        public int b(int i3, int i5) {
            if (i3 > i5) {
                return 1;
            }
            return i3 == i5 ? 2 : 4;
        }
    }

    public interface b {
        View a(int i3);

        int b();

        int c();

        int d(View view);

        int e(View view);
    }

    public b0(b bVar) {
        this.f1372a = bVar;
    }

    public View a(int i3, int i5, int i6, int i7) {
        int iC = this.f1372a.c();
        int iB = this.f1372a.b();
        int i8 = i5 > i3 ? 1 : -1;
        View view = null;
        while (i3 != i5) {
            View viewA = this.f1372a.a(i3);
            int iE = this.f1372a.e(viewA);
            int iD = this.f1372a.d(viewA);
            a aVar = this.f1373b;
            aVar.f1375b = iC;
            aVar.c = iB;
            aVar.f1376d = iE;
            aVar.f1377e = iD;
            if (i6 != 0) {
                aVar.f1374a = 0;
                aVar.f1374a = i6 | 0;
                if (aVar.a()) {
                    return viewA;
                }
            }
            if (i7 != 0) {
                a aVar2 = this.f1373b;
                aVar2.f1374a = 0;
                aVar2.f1374a = i7 | 0;
                if (aVar2.a()) {
                    view = viewA;
                }
            }
            i3 += i8;
        }
        return view;
    }

    public boolean b(View view, int i3) {
        a aVar = this.f1373b;
        int iC = this.f1372a.c();
        int iB = this.f1372a.b();
        int iE = this.f1372a.e(view);
        int iD = this.f1372a.d(view);
        aVar.f1375b = iC;
        aVar.c = iB;
        aVar.f1376d = iE;
        aVar.f1377e = iD;
        if (i3 == 0) {
            return false;
        }
        a aVar2 = this.f1373b;
        aVar2.f1374a = 0;
        aVar2.f1374a = 0 | i3;
        return aVar2.a();
    }
}
