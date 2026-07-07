package b;

import android.content.Intent;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1528a;

    @Override // b.a
    public Object a(int i3, Intent intent) {
        switch (this.f1528a) {
            case 0:
                if (i3 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        HashMap map = new HashMap();
                        int length = stringArrayExtra.length;
                        for (int i5 = 0; i5 < length; i5++) {
                            map.put(stringArrayExtra[i5], Boolean.valueOf(intArrayExtra[i5] == 0));
                        }
                        return map;
                    }
                }
                return Collections.emptyMap();
            default:
                return new androidx.activity.result.b(i3, intent);
        }
    }
}
