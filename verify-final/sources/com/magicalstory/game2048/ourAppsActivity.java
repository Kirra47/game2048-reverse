package com.magicalstory.game2048;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import b3.f;
import b3.j;
import b3.p;
import b3.r;
import com.magicalstory.game2048.b;
import d.h;
import f3.b;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import v2.e;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public class ourAppsActivity extends h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c3.a f2271s;
    public int t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList<d> f2272u = new ArrayList<>();
    public String v = "2048沉浸版";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f2273w = "com.magicalstory.cleaner";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Handler f2274x = new Handler();

    public class a implements ViewPager.h {
        public a() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void a(int i3, float f5, int i5) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void b(int i3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public void c(int i3) {
            Integer numValueOf = Integer.valueOf(ourAppsActivity.this.t);
            Integer numValueOf2 = Integer.valueOf(ourAppsActivity.this.f2272u.get(i3).c);
            ourAppsActivity.this.t = numValueOf2.intValue();
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), numValueOf, numValueOf2);
            valueAnimatorOfObject.addUpdateListener(new f(this, 1));
            valueAnimatorOfObject.setDuration(400L);
            valueAnimatorOfObject.start();
        }
    }

    public class b implements b.c {

        public class a extends Thread {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ String f2277f;

            public a(String str) {
                this.f2277f = str;
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x0082  */
            @Override // java.lang.Thread, java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                boolean z4;
                PackageInfo packageInfo;
                super.run();
                String[] strArrSplit = this.f2277f.split("<分割线>");
                int length = strArrSplit.length;
                int i3 = 0;
                while (true) {
                    int i5 = 1;
                    if (i3 >= length) {
                        ourAppsActivity.this.f2274x.post(new j(this, i5));
                        return;
                    }
                    String str = strArrSplit[i3];
                    if (!str.isEmpty()) {
                        String strH = e.H(str, "<name>", "<name>");
                        if (!strH.equals(ourAppsActivity.this.v)) {
                            String strH2 = e.H(str, "<icon>", "<icon>");
                            String strH3 = e.H(str, "<color>", "<color>");
                            String strH4 = e.H(str, "<url>", "<url>");
                            String strReplace = e.H(str, "<introduction>", "<introduction>").replace("|", "\n");
                            String strH5 = e.H(str, "<packetName>", "<packetName>");
                            ourAppsActivity ourappsactivity = ourAppsActivity.this;
                            int color = Color.parseColor(strH3);
                            ourAppsActivity ourappsactivity2 = ourAppsActivity.this;
                            if (strH5 == null || strH5.isEmpty()) {
                                z4 = false;
                                ourAppsActivity.this.f2272u.add(new d(ourappsactivity, strH, strReplace, color, strH4, strH2, strH5, z4));
                            } else {
                                try {
                                    packageInfo = ourappsactivity2.getPackageManager().getPackageInfo(strH5, 0);
                                } catch (PackageManager.NameNotFoundException e5) {
                                    e5.printStackTrace();
                                    packageInfo = null;
                                }
                                if (packageInfo != null) {
                                    z4 = true;
                                }
                                ourAppsActivity.this.f2272u.add(new d(ourappsactivity, strH, strReplace, color, strH4, strH2, strH5, z4));
                            }
                        }
                    }
                    i3++;
                }
            }
        }

        public b() {
        }

        @Override // com.magicalstory.game2048.b.c
        public void a(x3.d dVar, IOException iOException) {
            ourAppsActivity.this.f2274x.post(new r(this, 1));
        }

        @Override // com.magicalstory.game2048.b.c
        public void b(x3.d dVar, y yVar) throws IllegalAccessException, IOException, InvocationTargetException {
            String strC = yVar.l.C();
            if (strC == null || strC.isEmpty()) {
                ourAppsActivity.this.f2274x.post(new r(this, 0));
            } else {
                new a(strC).start();
            }
        }
    }

    public class c extends w0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ArrayList<View> f2278a = new ArrayList<>();

        public c() {
        }

        @Override // w0.a
        public int a() {
            return ourAppsActivity.this.f2272u.size();
        }
    }

    public class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f2280a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f2281b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f2282d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f2283e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f2284f;
        public boolean g;

        public d(ourAppsActivity ourappsactivity, String str, String str2, int i3, String str3, String str4, String str5, boolean z4) {
            this.f2280a = str;
            this.f2281b = str2;
            this.c = i3;
            this.f2282d = str3;
            this.f2283e = str4;
            this.f2284f = str5;
            this.g = z4;
        }
    }

    public void back(View view) {
        finish();
    }

    @Override // androidx.fragment.app.p, androidx.activity.ComponentActivity, w.e, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setNavigationBarColor(0);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_our_apps, (ViewGroup) null, false);
        int i3 = R.id.bottomText;
        TextView textView = (TextView) s.d.I(viewInflate, R.id.bottomText);
        if (textView != null) {
            i3 = R.id.button_back4;
            ImageView imageView = (ImageView) s.d.I(viewInflate, R.id.button_back4);
            if (imageView != null) {
                i3 = R.id.imageView5;
                ImageView imageView2 = (ImageView) s.d.I(viewInflate, R.id.imageView5);
                if (imageView2 != null) {
                    i3 = R.id.imageView8;
                    ImageView imageView3 = (ImageView) s.d.I(viewInflate, R.id.imageView8);
                    if (imageView3 != null) {
                        i3 = R.id.progressBar;
                        ProgressBar progressBar = (ProgressBar) s.d.I(viewInflate, R.id.progressBar);
                        if (progressBar != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                            TextView textView2 = (TextView) s.d.I(viewInflate, R.id.title_bottom);
                            if (textView2 != null) {
                                TextView textView3 = (TextView) s.d.I(viewInflate, R.id.title_top);
                                if (textView3 != null) {
                                    ViewPager viewPager = (ViewPager) s.d.I(viewInflate, R.id.viewPager);
                                    if (viewPager != null) {
                                        this.f2271s = new c3.a(constraintLayout, textView, imageView, imageView2, imageView3, progressBar, constraintLayout, textView2, textView3, viewPager);
                                        setContentView(constraintLayout);
                                        getPackageManager();
                                        g3.b bVar = new g3.b();
                                        bVar.f2993b.a();
                                        bVar.f2994d.a();
                                        bVar.f2992a = true;
                                        bVar.c = false;
                                        bVar.a();
                                        h3.c.j(this);
                                        b.a aVar = b.a.f2892b;
                                        s.d.b0(this, b.a.f2891a.l(this).c, bVar.c);
                                        h3.c.m(this, bVar);
                                        h3.c.c(this);
                                        h3.c.b(this);
                                        d dVar = new d(this, this.v, "体验最初简简单单快乐🎉", getResources().getColor(R.color.icon_background), "https://www.coolapk.com/apk/com.magicalstory.game2048", "https://www.9292922.cn/app/icon/2048.png", "com.magicalstory.game2048", true);
                                        this.f2272u.add(dVar);
                                        this.t = dVar.c;
                                        ((ViewPager) this.f2271s.f1748h).setClipToPadding(false);
                                        ((ViewPager) this.f2271s.f1748h).setPadding(s.d.F(this, 30.0f), 0, s.d.F(this, 30.0f), 0);
                                        ((ViewPager) this.f2271s.f1748h).setPageMargin(s.d.F(this, 10.0f));
                                        ((ConstraintLayout) this.f2271s.f1745d).setBackgroundColor(this.t);
                                        p.a(this, this.t);
                                        ViewPager viewPager2 = (ViewPager) this.f2271s.f1748h;
                                        a aVar2 = new a();
                                        if (viewPager2.V == null) {
                                            viewPager2.V = new ArrayList();
                                        }
                                        viewPager2.V.add(aVar2);
                                        com.magicalstory.game2048.b.b().a("https://www.9292922.cn/app/apps.ini", new b());
                                        return;
                                    }
                                    i3 = R.id.viewPager;
                                } else {
                                    i3 = R.id.title_top;
                                }
                            } else {
                                i3 = R.id.title_bottom;
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
    }
}
