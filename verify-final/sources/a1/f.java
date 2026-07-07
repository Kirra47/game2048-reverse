package a1;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface f {

    public enum a {
        GIF(true),
        JPEG(false),
        /* JADX INFO: Fake field, exist only in values array */
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        UNKNOWN(false);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f31f;

        a(boolean z4) {
            this.f31f = z4;
        }
    }

    a a(ByteBuffer byteBuffer);

    a b(InputStream inputStream);

    int c(InputStream inputStream, e1.b bVar);
}
