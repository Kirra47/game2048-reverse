package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class v0 extends Writer {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f1097f;
    public StringBuilder g = new StringBuilder(128);

    public v0(String str) {
        this.f1097f = str;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        y();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        y();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i5) {
        for (int i6 = 0; i6 < i5; i6++) {
            char c = cArr[i3 + i6];
            if (c == '\n') {
                y();
            } else {
                this.g.append(c);
            }
        }
    }

    public final void y() {
        if (this.g.length() > 0) {
            Log.d(this.f1097f, this.g.toString());
            StringBuilder sb = this.g;
            sb.delete(0, sb.length());
        }
    }
}
