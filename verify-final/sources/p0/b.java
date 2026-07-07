package p0;

import androidx.lifecycle.g;
import androidx.lifecycle.k;
import androidx.lifecycle.l;
import androidx.lifecycle.o;
import androidx.lifecycle.p;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import androidx.lifecycle.s;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;
import n.h;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public class b extends p0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f3578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0075b f3579b;

    public static class a<D> extends k<D> {
        @Override // androidx.lifecycle.LiveData
        public void e() {
            throw null;
        }

        @Override // androidx.lifecycle.LiveData
        public void f() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void g(l<? super D> lVar) {
            super.g(lVar);
        }

        @Override // androidx.lifecycle.k
        public void h(D d5) {
            super.h(d5);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(0);
            sb.append(" : ");
            d.t(null, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: p0.b$b, reason: collision with other inner class name */
    public static class C0075b extends o {
        public static final p c = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public h<a> f3580b = new h<>();

        /* JADX INFO: renamed from: p0.b$b$a */
        public static class a implements p {
            public <T extends o> T a(Class<T> cls) {
                return new C0075b();
            }
        }

        @Override // androidx.lifecycle.o
        public void a() {
            h<a> hVar = this.f3580b;
            int i3 = hVar.f3471h;
            if (i3 > 0) {
                Objects.requireNonNull((a) hVar.g[0]);
                throw null;
            }
            Object[] objArr = hVar.g;
            for (int i5 = 0; i5 < i3; i5++) {
                objArr[i5] = null;
            }
            hVar.f3471h = 0;
        }
    }

    public b(g gVar, s sVar) {
        this.f3578a = gVar;
        Object obj = C0075b.c;
        String canonicalName = C0075b.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strI = androidx.activity.result.a.i("androidx.lifecycle.ViewModelProvider.DefaultKey:", canonicalName);
        o oVarA = sVar.f1166a.get(strI);
        if (!C0075b.class.isInstance(oVarA)) {
            oVarA = obj instanceof q ? ((q) obj).a(strI, C0075b.class) : ((C0075b.a) obj).a(C0075b.class);
            o oVarPut = sVar.f1166a.put(strI, oVarA);
            if (oVarPut != null) {
                oVarPut.a();
            }
        } else if (obj instanceof r) {
        }
        this.f3579b = (C0075b) oVarA;
    }

    @Override // p0.a
    @Deprecated
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        C0075b c0075b = this.f3579b;
        if (c0075b.f3580b.f3471h > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String str2 = str + "    ";
            h<a> hVar = c0075b.f3580b;
            if (hVar.f3471h <= 0) {
                return;
            }
            a aVar = (a) hVar.g[0];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(c0075b.f3580b.f3470f[0]);
            printWriter.print(": ");
            printWriter.println(aVar.toString());
            printWriter.print(str2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(str2);
            printWriter.print("mLoader=");
            printWriter.println((Object) null);
            throw null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        d.t(this.f3578a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
