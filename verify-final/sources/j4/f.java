package j4;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface f extends w, WritableByteChannel {
    e b();

    f d(byte[] bArr);

    f e(long j3);

    @Override // j4.w, java.io.Flushable
    void flush();

    f j(int i3);

    f l(int i3);

    f n(h hVar);

    f q(String str);

    f s(int i3);
}
