package l1;

import b1.d;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class a implements d<ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteBuffer f3374a;

    /* JADX INFO: renamed from: l1.a$a, reason: collision with other inner class name */
    public static class C0066a implements d.a<ByteBuffer> {
        @Override // b1.d.a
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // b1.d.a
        public d<ByteBuffer> b(ByteBuffer byteBuffer) {
            return new a(byteBuffer);
        }
    }

    public a(ByteBuffer byteBuffer) {
        this.f3374a = byteBuffer;
    }

    @Override // b1.d
    public ByteBuffer a() {
        this.f3374a.position(0);
        return this.f3374a;
    }

    @Override // b1.d
    public void b() {
    }
}
