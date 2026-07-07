package h1;

import b1.c;
import h1.m;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class b<Data> implements m<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0055b<Data> f3073a;

    public static class a implements n<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: h1.b$a$a, reason: collision with other inner class name */
        public class C0054a implements InterfaceC0055b<ByteBuffer> {
            public C0054a(a aVar) {
            }

            @Override // h1.b.InterfaceC0055b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // h1.b.InterfaceC0055b
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // h1.n
        public m<byte[], ByteBuffer> b(q qVar) {
            return new b(new C0054a(this));
        }
    }

    /* JADX INFO: renamed from: h1.b$b, reason: collision with other inner class name */
    public interface InterfaceC0055b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    public static class c<Data> implements b1.c<Data> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f3074f;
        public final InterfaceC0055b<Data> g;

        public c(byte[] bArr, InterfaceC0055b<Data> interfaceC0055b) {
            this.f3074f = bArr;
            this.g = interfaceC0055b;
        }

        @Override // b1.c
        public Class<Data> a() {
            return this.g.a();
        }

        @Override // b1.c
        public void b() {
        }

        @Override // b1.c
        public void c(x0.f fVar, c.a<? super Data> aVar) {
            aVar.f(this.g.b(this.f3074f));
        }

        @Override // b1.c
        public void cancel() {
        }

        @Override // b1.c
        public a1.a d() {
            return a1.a.LOCAL;
        }
    }

    public static class d implements n<byte[], InputStream> {

        public class a implements InterfaceC0055b<InputStream> {
            public a(d dVar) {
            }

            @Override // h1.b.InterfaceC0055b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // h1.b.InterfaceC0055b
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // h1.n
        public m<byte[], InputStream> b(q qVar) {
            return new b(new a(this));
        }
    }

    public b(InterfaceC0055b<Data> interfaceC0055b) {
        this.f3073a = interfaceC0055b;
    }

    @Override // h1.m
    public m.a a(byte[] bArr, int i3, int i5, a1.j jVar) {
        byte[] bArr2 = bArr;
        return new m.a(new w1.b(bArr2), new c(bArr2, this.f3073a));
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(byte[] bArr) {
        return true;
    }
}
