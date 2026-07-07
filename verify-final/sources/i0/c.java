package i0;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.appcompat.widget.t;
import g0.c;
import g0.o;
import i0.e;

/* JADX INFO: loaded from: classes.dex */
public class c extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f3189a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(InputConnection inputConnection, boolean z4, d dVar) {
        super(inputConnection, z4);
        this.f3189a = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00d8  */
    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean performPrivateCommand(String str, Bundle bundle) throws Throwable {
        boolean z4;
        ResultReceiver resultReceiver;
        c.a aVar;
        d dVar = this.f3189a;
        int i3 = 0;
        if (bundle != null) {
            if (!TextUtils.equals("androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str)) {
                z4 = TextUtils.equals("android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT", str);
            }
            try {
                resultReceiver = (ResultReceiver) bundle.getParcelable(z4 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER");
            } catch (Throwable th) {
                th = th;
                resultReceiver = null;
            }
            try {
                Uri uri = (Uri) bundle.getParcelable(z4 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI");
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z4 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION");
                Uri uri2 = (Uri) bundle.getParcelable(z4 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI");
                int i5 = bundle.getInt(z4 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS");
                Bundle bundle2 = (Bundle) bundle.getParcelable(z4 ? "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS" : "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS");
                if (uri != null && clipDescription != null) {
                    int i6 = Build.VERSION.SDK_INT;
                    e.c aVar2 = i6 >= 25 ? new e.a(uri, clipDescription, uri2) : new e.b(uri, clipDescription, uri2);
                    t tVar = (t) dVar;
                    if (i6 < 25 || (i5 & 1) == 0) {
                        aVar = new c.a(new ClipData(aVar2.c(), new ClipData.Item(aVar2.e())), 2);
                        aVar.f2931d = aVar2.b();
                        aVar.f2932e = bundle2;
                        if (o.p(tVar.f590a, new g0.c(aVar)) == null) {
                            i3 = 1;
                        }
                    } else {
                        try {
                            aVar2.a();
                            InputContentInfo inputContentInfo = (InputContentInfo) aVar2.d();
                            bundle2 = bundle2 == null ? new Bundle() : new Bundle(bundle2);
                            bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo);
                            aVar = new c.a(new ClipData(aVar2.c(), new ClipData.Item(aVar2.e())), 2);
                            aVar.f2931d = aVar2.b();
                            aVar.f2932e = bundle2;
                            if (o.p(tVar.f590a, new g0.c(aVar)) == null) {
                            }
                        } catch (Exception e5) {
                            Log.w("ReceiveContent", "Can't insert content from IME; requestPermission() failed", e5);
                        }
                    }
                }
                if (resultReceiver != null) {
                    resultReceiver.send(i3, null);
                }
            } catch (Throwable th2) {
                th = th2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        }
        if (i3 != 0) {
            return true;
        }
        return super.performPrivateCommand(str, bundle);
    }
}
