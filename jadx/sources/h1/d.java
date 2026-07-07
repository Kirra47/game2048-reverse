package h1;

import android.util.Base64;
import b1.c;
import h1.m;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d<Data> implements m<String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a<Data> f3076a;

    public interface a<Data> {
    }

    public static final class b<Data> implements b1.c<Data> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f3077f;
        public final a<Data> g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Data f3078h;

        public b(String str, a<Data> aVar) {
            this.f3077f = str;
            this.g = aVar;
        }

        @Override // b1.c
        public Class<Data> a() {
            Objects.requireNonNull((c.a) this.g);
            return InputStream.class;
        }

        @Override // b1.c
        public void b() {
            try {
                a<Data> aVar = this.g;
                Data data = this.f3078h;
                Objects.requireNonNull((c.a) aVar);
                ((InputStream) data).close();
            } catch (IOException unused) {
            }
        }

        /* JADX WARN: Type inference failed for: r2v4, types: [Data, java.lang.Object] */
        @Override // b1.c
        public void c(x0.f fVar, c.a<? super Data> aVar) {
            try {
                ?? r22 = (Data) ((c.a) this.g).a(this.f3077f);
                this.f3078h = r22;
                aVar.f(r22);
            } catch (IllegalArgumentException e5) {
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

    public static final class c implements n<String, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a<InputStream> f3079a = new a(this);

        public class a implements a<InputStream> {
            public a(c cVar) {
            }

            public Object a(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // h1.n
        public m<String, InputStream> b(q qVar) {
            return new d(this.f3079a);
        }
    }

    public d(a<Data> aVar) {
        this.f3076a = aVar;
    }

    @Override // h1.m
    public m.a a(String str, int i3, int i5, a1.j jVar) {
        String str2 = str;
        return new m.a(new w1.b(str2), new b(str2, this.f3076a));
    }

    @Override // h1.m
    public boolean b(String str) {
        return str.startsWith("data:image");
    }
}
