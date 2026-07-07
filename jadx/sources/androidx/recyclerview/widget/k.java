package androidx.recyclerview.widget;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class k extends z {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static TimeInterpolator f1403s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<RecyclerView.z> f1404h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<RecyclerView.z> f1405i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList<b> f1406j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ArrayList<a> f1407k = new ArrayList<>();
    public ArrayList<ArrayList<RecyclerView.z>> l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<ArrayList<b>> f1408m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<ArrayList<a>> f1409n = new ArrayList<>();
    public ArrayList<RecyclerView.z> o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<RecyclerView.z> f1410p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<RecyclerView.z> f1411q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList<RecyclerView.z> f1412r = new ArrayList<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.z f1413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.z f1414b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1415d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1416e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f1417f;

        public a(RecyclerView.z zVar, RecyclerView.z zVar2, int i3, int i5, int i6, int i7) {
            this.f1413a = zVar;
            this.f1414b = zVar2;
            this.c = i3;
            this.f1415d = i5;
            this.f1416e = i6;
            this.f1417f = i7;
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("ChangeInfo{oldHolder=");
            sbL.append(this.f1413a);
            sbL.append(", newHolder=");
            sbL.append(this.f1414b);
            sbL.append(", fromX=");
            sbL.append(this.c);
            sbL.append(", fromY=");
            sbL.append(this.f1415d);
            sbL.append(", toX=");
            sbL.append(this.f1416e);
            sbL.append(", toY=");
            sbL.append(this.f1417f);
            sbL.append('}');
            return sbL.toString();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.z f1418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f1419b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f1420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f1421e;

        public b(RecyclerView.z zVar, int i3, int i5, int i6, int i7) {
            this.f1418a = zVar;
            this.f1419b = i3;
            this.c = i5;
            this.f1420d = i6;
            this.f1421e = i7;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void e(RecyclerView.z zVar) {
        View view = zVar.f1310a;
        view.animate().cancel();
        int size = this.f1406j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f1406j.get(size).f1418a == zVar) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                c(zVar);
                this.f1406j.remove(size);
            }
        }
        l(this.f1407k, zVar);
        if (this.f1404h.remove(zVar)) {
            view.setAlpha(1.0f);
            c(zVar);
        }
        if (this.f1405i.remove(zVar)) {
            view.setAlpha(1.0f);
            c(zVar);
        }
        int size2 = this.f1409n.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            ArrayList<a> arrayList = this.f1409n.get(size2);
            l(arrayList, zVar);
            if (arrayList.isEmpty()) {
                this.f1409n.remove(size2);
            }
        }
        int size3 = this.f1408m.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            ArrayList<b> arrayList2 = this.f1408m.get(size3);
            int size4 = arrayList2.size();
            while (true) {
                size4--;
                if (size4 < 0) {
                    break;
                }
                if (arrayList2.get(size4).f1418a == zVar) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    c(zVar);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.f1408m.remove(size3);
                    }
                }
            }
        }
        int size5 = this.l.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                this.f1411q.remove(zVar);
                this.o.remove(zVar);
                this.f1412r.remove(zVar);
                this.f1410p.remove(zVar);
                k();
                return;
            }
            ArrayList<RecyclerView.z> arrayList3 = this.l.get(size5);
            if (arrayList3.remove(zVar)) {
                view.setAlpha(1.0f);
                c(zVar);
                if (arrayList3.isEmpty()) {
                    this.l.remove(size5);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public void f() {
        int size = this.f1406j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            b bVar = this.f1406j.get(size);
            View view = bVar.f1418a.f1310a;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            c(bVar.f1418a);
            this.f1406j.remove(size);
        }
        int size2 = this.f1404h.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c(this.f1404h.get(size2));
            this.f1404h.remove(size2);
        }
        int size3 = this.f1405i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.z zVar = this.f1405i.get(size3);
            zVar.f1310a.setAlpha(1.0f);
            c(zVar);
            this.f1405i.remove(size3);
        }
        int size4 = this.f1407k.size();
        while (true) {
            size4--;
            if (size4 < 0) {
                break;
            }
            a aVar = this.f1407k.get(size4);
            RecyclerView.z zVar2 = aVar.f1413a;
            if (zVar2 != null) {
                m(aVar, zVar2);
            }
            RecyclerView.z zVar3 = aVar.f1414b;
            if (zVar3 != null) {
                m(aVar, zVar3);
            }
        }
        this.f1407k.clear();
        if (!g()) {
            return;
        }
        int size5 = this.f1408m.size();
        while (true) {
            size5--;
            if (size5 < 0) {
                break;
            }
            ArrayList<b> arrayList = this.f1408m.get(size5);
            int size6 = arrayList.size();
            while (true) {
                size6--;
                if (size6 >= 0) {
                    b bVar2 = arrayList.get(size6);
                    View view2 = bVar2.f1418a.f1310a;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    c(bVar2.f1418a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f1408m.remove(arrayList);
                    }
                }
            }
        }
        int size7 = this.l.size();
        while (true) {
            size7--;
            if (size7 < 0) {
                break;
            }
            ArrayList<RecyclerView.z> arrayList2 = this.l.get(size7);
            int size8 = arrayList2.size();
            while (true) {
                size8--;
                if (size8 >= 0) {
                    RecyclerView.z zVar4 = arrayList2.get(size8);
                    zVar4.f1310a.setAlpha(1.0f);
                    c(zVar4);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.l.remove(arrayList2);
                    }
                }
            }
        }
        int size9 = this.f1409n.size();
        while (true) {
            size9--;
            if (size9 < 0) {
                j(this.f1411q);
                j(this.f1410p);
                j(this.o);
                j(this.f1412r);
                d();
                return;
            }
            ArrayList<a> arrayList3 = this.f1409n.get(size9);
            int size10 = arrayList3.size();
            while (true) {
                size10--;
                if (size10 >= 0) {
                    a aVar2 = arrayList3.get(size10);
                    RecyclerView.z zVar5 = aVar2.f1413a;
                    if (zVar5 != null) {
                        m(aVar2, zVar5);
                    }
                    RecyclerView.z zVar6 = aVar2.f1414b;
                    if (zVar6 != null) {
                        m(aVar2, zVar6);
                    }
                    if (arrayList3.isEmpty()) {
                        this.f1409n.remove(arrayList3);
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.i
    public boolean g() {
        return (this.f1405i.isEmpty() && this.f1407k.isEmpty() && this.f1406j.isEmpty() && this.f1404h.isEmpty() && this.f1410p.isEmpty() && this.f1411q.isEmpty() && this.o.isEmpty() && this.f1412r.isEmpty() && this.f1408m.isEmpty() && this.l.isEmpty() && this.f1409n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.z
    public boolean i(RecyclerView.z zVar, int i3, int i5, int i6, int i7) {
        View view = zVar.f1310a;
        int translationX = i3 + ((int) view.getTranslationX());
        int translationY = i5 + ((int) zVar.f1310a.getTranslationY());
        n(zVar);
        int i8 = i6 - translationX;
        int i9 = i7 - translationY;
        if (i8 == 0 && i9 == 0) {
            c(zVar);
            return false;
        }
        if (i8 != 0) {
            view.setTranslationX(-i8);
        }
        if (i9 != 0) {
            view.setTranslationY(-i9);
        }
        this.f1406j.add(new b(zVar, translationX, translationY, i6, i7));
        return true;
    }

    public void j(List<RecyclerView.z> list) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            } else {
                list.get(size).f1310a.animate().cancel();
            }
        }
    }

    public void k() {
        if (g()) {
            return;
        }
        d();
    }

    public final void l(List<a> list, RecyclerView.z zVar) {
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            a aVar = list.get(size);
            if (m(aVar, zVar) && aVar.f1413a == null && aVar.f1414b == null) {
                list.remove(aVar);
            }
        }
    }

    public final boolean m(a aVar, RecyclerView.z zVar) {
        if (aVar.f1414b == zVar) {
            aVar.f1414b = null;
        } else {
            if (aVar.f1413a != zVar) {
                return false;
            }
            aVar.f1413a = null;
        }
        zVar.f1310a.setAlpha(1.0f);
        zVar.f1310a.setTranslationX(0.0f);
        zVar.f1310a.setTranslationY(0.0f);
        c(zVar);
        return true;
    }

    public final void n(RecyclerView.z zVar) {
        if (f1403s == null) {
            f1403s = new ValueAnimator().getInterpolator();
        }
        zVar.f1310a.animate().setInterpolator(f1403s);
        e(zVar);
    }
}
