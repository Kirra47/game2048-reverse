package androidx.fragment.app;

import androidx.lifecycle.d;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f956b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f959f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f960h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f961i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f962j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f963k;
    public CharSequence l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<String> f964m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ArrayList<String> f965n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<a> f955a = new ArrayList<>();
    public boolean o = false;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public m f967b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f968d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f969e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f970f;
        public d.c g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public d.c f971h;

        public a() {
        }

        public a(int i3, m mVar) {
            this.f966a = i3;
            this.f967b = mVar;
            d.c cVar = d.c.RESUMED;
            this.g = cVar;
            this.f971h = cVar;
        }
    }

    public i0(w wVar, ClassLoader classLoader) {
    }

    public void b(a aVar) {
        this.f955a.add(aVar);
        aVar.c = this.f956b;
        aVar.f968d = this.c;
        aVar.f969e = this.f957d;
        aVar.f970f = this.f958e;
    }
}
