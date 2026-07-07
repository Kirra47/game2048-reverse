package a1;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class e extends IOException {
    public e(int i3) {
        super(androidx.activity.result.a.f("Http request failed with status code: ", i3), null);
    }

    public e(String str) {
        super(str, null);
    }

    public e(String str, int i3) {
        super(str, null);
    }
}
