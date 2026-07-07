package androidx.appcompat.widget;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputContentInfo;
import g0.c;

/* JADX INFO: loaded from: classes.dex */
public class t implements i0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f590a;

    public t(View view) {
        this.f590a = view;
    }

    public boolean a(i0.e eVar, int i3, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i3 & 1) != 0) {
            try {
                eVar.f3190a.a();
                InputContentInfo inputContentInfo = (InputContentInfo) eVar.f3190a.d();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
            } catch (Exception e5) {
                Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e5);
                return false;
            }
        }
        c.a aVar = new c.a(new ClipData(eVar.f3190a.c(), new ClipData.Item(eVar.f3190a.e())), 2);
        aVar.f2931d = eVar.f3190a.b();
        aVar.f2932e = bundle;
        return g0.o.p(this.f590a, new g0.c(aVar)) == null;
    }
}
