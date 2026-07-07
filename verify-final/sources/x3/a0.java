package x3;

import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a0 implements Closeable {
    public abstract u A();

    public abstract j4.g B();

    public final String C() throws IllegalAccessException, IOException, InvocationTargetException {
        j4.g gVarB = B();
        try {
            String strV = gVarB.v(y3.c.r(gVarB, y()));
            v2.e.q(gVarB, null);
            return strV;
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        y3.c.d(B());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Charset y() {
        String str;
        u uVarA = A();
        if (uVarA != null) {
            Charset charsetForName = w3.a.f4225a;
            s.d.z(uVarA.f4410b, "$this$indices");
            u3.a aVarV = v2.e.V(new u3.c(0, r2.length - 1), 2);
            int i3 = aVarV.f4077f;
            int i5 = aVarV.g;
            int i6 = aVarV.f4078h;
            if (i6 < 0 ? i3 < i5 : i3 > i5) {
                str = null;
                if (str != null) {
                    try {
                        charsetForName = Charset.forName(str);
                    } catch (IllegalArgumentException unused) {
                    }
                }
                if (charsetForName != null) {
                    return charsetForName;
                }
            } else {
                while (!w3.g.o0(uVarA.f4410b[i3], "charset", true)) {
                    if (i3 == i5) {
                        str = null;
                        break;
                    }
                    i3 += i6;
                }
                str = uVarA.f4410b[i3 + 1];
                if (str != null) {
                }
                if (charsetForName != null) {
                }
            }
        }
        return w3.a.f4225a;
    }

    public abstract long z();
}
