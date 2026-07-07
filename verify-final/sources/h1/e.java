package h1;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import b1.c;
import h1.m;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class e<Data> implements m<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<Data> f3094a;

    public static class a<Data> implements n<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d<Data> f3095a;

        public a(d<Data> dVar) {
            this.f3095a = dVar;
        }

        @Override // h1.n
        public final m<File, Data> b(q qVar) {
            return new e(this.f3095a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // h1.e.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // h1.e.d
            public ParcelFileDescriptor b(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }

            @Override // h1.e.d
            public void c(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements b1.c<Data> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final File f3096f;
        public final d<Data> g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Data f3097h;

        public c(File file, d<Data> dVar) {
            this.f3096f = file;
            this.g = dVar;
        }

        @Override // b1.c
        public Class<Data> a() {
            return this.g.a();
        }

        @Override // b1.c
        public void b() {
            Data data = this.f3097h;
            if (data != null) {
                try {
                    this.g.c(data);
                } catch (IOException unused) {
                }
            }
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // b1.c
        public void c(x0.f fVar, c.a<? super Data> aVar) {
            try {
                Data dataB = this.g.b(this.f3096f);
                this.f3097h = dataB;
                aVar.f(dataB);
            } catch (FileNotFoundException e5) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e5);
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

    public interface d<Data> {
        Class<Data> a();

        Data b(File file);

        void c(Data data);
    }

    /* JADX INFO: renamed from: h1.e$e, reason: collision with other inner class name */
    public static class C0056e extends a<InputStream> {

        /* JADX INFO: renamed from: h1.e$e$a */
        public class a implements d<InputStream> {
            @Override // h1.e.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // h1.e.d
            public InputStream b(File file) {
                return new FileInputStream(file);
            }

            @Override // h1.e.d
            public void c(InputStream inputStream) throws IOException {
                inputStream.close();
            }
        }

        public C0056e() {
            super(new a());
        }
    }

    public e(d<Data> dVar) {
        this.f3094a = dVar;
    }

    @Override // h1.m
    public m.a a(File file, int i3, int i5, a1.j jVar) {
        File file2 = file;
        return new m.a(new w1.b(file2), new c(file2, this.f3094a));
    }

    @Override // h1.m
    public /* bridge */ /* synthetic */ boolean b(File file) {
        return true;
    }
}
