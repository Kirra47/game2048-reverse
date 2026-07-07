package j4;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: loaded from: classes.dex */
public interface w extends Closeable, Flushable {
    z c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    void w(e eVar, long j3);
}
