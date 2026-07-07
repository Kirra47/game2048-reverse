package h1;

import android.util.Log;
import b1.c;
import h1.m;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class c implements m<File, ByteBuffer> {

    public static final class a implements b1.c<ByteBuffer> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final File f3089f;

        public a(File file) {
            this.f3089f = file;
        }

        @Override // b1.c
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // b1.c
        public void b() {
        }

        @Override // b1.c
        public void c(x0.f fVar, c.a<? super ByteBuffer> aVar) {
            try {
                aVar.f(x1.a.a(this.f3089f));
            } catch (IOException e5) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e5);
                }
                aVar.e(e5);
            }
        }

        @Override // b1.c
        public void cancel() {
        }

        @Override // b1.c
        public a1.a d() {
            return a1.a.LOCAL;
        }
    }

    public static class b implements n<File, ByteBuffer> {
        @Override // h1.n
        public m<File, ByteBuffer> b(q qVar) {
            return new c();
        }
    }

    @Override // h1.m
    public m.a<ByteBuffer> a(File file, int i3, int i5, a1.j jVar) {
        File file2 = file;
        return new m.a<>(new w1.b(file2), new a(file2));
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}
