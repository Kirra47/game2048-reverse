package com.magicalstory.game2048;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.widget.Toast;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import com.magicalstory.game2048.R;
import com.magicalstory.game2048.a;
import com.magicalstory.game2048.b;
import com.tencent.mmkv.MMKV;
import java.io.IOException;
import java.util.Objects;
import v2.e;
import x3.d;
import x3.y;

/* JADX INFO: loaded from: classes.dex */
public class a implements b.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f2251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2252b;

    /* JADX INFO: renamed from: com.magicalstory.game2048.a$a, reason: collision with other inner class name */
    public class C0025a extends Thread {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f2253f;

        public C0025a(String str) {
            this.f2253f = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            PackageInfo packageInfo;
            super.run();
            try {
                packageInfo = a.this.f2252b.getPackageManager().getPackageInfo(a.this.f2252b.getPackageName(), 0);
            } catch (PackageManager.NameNotFoundException e5) {
                e5.printStackTrace();
                packageInfo = null;
            }
            String strH = e.H(this.f2253f, "<Build>", "<Build>");
            if (strH.equals(this.f2253f)) {
                strH = "0";
            }
            final int i3 = Integer.parseInt(strH);
            Objects.requireNonNull(packageInfo);
            if (i3 > packageInfo.versionCode) {
                if (MMKV.b().a(i3 + "", true)) {
                    Handler handler = a.this.f2251a;
                    final String str = this.f2253f;
                    handler.post(new Runnable() { // from class: b3.m
                        @Override // java.lang.Runnable
                        public final void run() {
                            final a.C0025a c0025a = this.f1595f;
                            String str2 = str;
                            final int i5 = i3;
                            Objects.requireNonNull(c0025a);
                            final String strH2 = v2.e.H(str2, "<url>", "<url>");
                            String strH3 = v2.e.H(str2, "<message>", "<message>");
                            b.a aVar = new b.a(com.magicalstory.game2048.a.this.f2252b, R.style.DialogStyle);
                            aVar.f143a.f129d = "游戏更新啦";
                            StringBuilder sbL = androidx.activity.result.a.l("\n更新内容:");
                            sbL.append(strH3.replace("|", "\n"));
                            String string = sbL.toString();
                            AlertController.b bVar = aVar.f143a;
                            bVar.f131f = string;
                            DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() { // from class: b3.l
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i6) {
                                    com.magicalstory.game2048.a.this.f2252b.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(strH2)));
                                }
                            };
                            bVar.g = "官方更新";
                            bVar.f132h = onClickListener;
                            h hVar = new h(c0025a, 1);
                            bVar.f133i = "应用市场";
                            bVar.f134j = hVar;
                            DialogInterface.OnClickListener onClickListener2 = new DialogInterface.OnClickListener() { // from class: b3.k
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i6) {
                                    a.C0025a c0025a2 = c0025a;
                                    int i7 = i5;
                                    Objects.requireNonNull(c0025a2);
                                    MMKV.b().c(i7 + "", false);
                                    Toast.makeText(com.magicalstory.game2048.a.this.f2252b, "你已忽略该版本的更新", 0).show();
                                }
                            };
                            bVar.f135k = "忽略";
                            bVar.l = onClickListener2;
                            aVar.a().show();
                        }
                    });
                }
            }
        }
    }

    public a(MainActivity mainActivity, Handler handler) {
        this.f2252b = mainActivity;
        this.f2251a = handler;
    }

    @Override // com.magicalstory.game2048.b.c
    public void a(d dVar, IOException iOException) {
    }

    @Override // com.magicalstory.game2048.b.c
    public void b(d dVar, y yVar) {
        new C0025a(yVar.l.C()).start();
    }
}
