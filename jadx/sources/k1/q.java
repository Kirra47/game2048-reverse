package k1;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import k1.j;

/* JADX INFO: loaded from: classes.dex */
public class q implements a1.k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1.b f3344b;

    public static class a implements j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f3345a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final x1.c f3346b;

        public a(o oVar, x1.c cVar) {
            this.f3345a = oVar;
            this.f3346b = cVar;
        }

        @Override // k1.j.b
        public void a(e1.d dVar, Bitmap bitmap) throws IOException {
            IOException iOException = this.f3346b.g;
            if (iOException != null) {
                if (bitmap == null) {
                    throw iOException;
                }
                dVar.e(bitmap);
                throw iOException;
            }
        }

        @Override // k1.j.b
        public void b() {
            o oVar = this.f3345a;
            synchronized (oVar) {
                oVar.f3338h = oVar.f3337f.length;
            }
        }
    }

    public q(j jVar, e1.b bVar) {
        this.f3343a = jVar;
        this.f3344b = bVar;
    }

    @Override // a1.k
    public d1.t<Bitmap> a(InputStream inputStream, int i3, int i5, a1.j jVar) {
        o oVar;
        boolean z4;
        x1.c cVar;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof o) {
            oVar = (o) inputStream2;
            z4 = false;
        } else {
            oVar = new o(inputStream2, this.f3344b);
            z4 = true;
        }
        Queue<x1.c> queue = x1.c.f4287h;
        synchronized (queue) {
            cVar = (x1.c) ((ArrayDeque) queue).poll();
        }
        if (cVar == null) {
            cVar = new x1.c();
        }
        cVar.f4288f = oVar;
        try {
            return this.f3343a.a(new x1.f(cVar), i3, i5, jVar, new a(oVar, cVar));
        } finally {
            cVar.y();
            if (z4) {
                oVar.z();
            }
        }
    }

    @Override // a1.k
    public boolean b(InputStream inputStream, a1.j jVar) {
        Objects.requireNonNull(this.f3343a);
        return true;
    }
}
