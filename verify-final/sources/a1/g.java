package a1;

import a1.f;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import k1.o;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static int a(List<f> list, InputStream inputStream, e1.b bVar) throws IOException {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new o(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                int iC = list.get(i3).c(inputStream, bVar);
                if (iC != -1) {
                    return iC;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    public static f.a b(List<f> list, InputStream inputStream, e1.b bVar) throws IOException {
        f.a aVar = f.a.UNKNOWN;
        if (inputStream == null) {
            return aVar;
        }
        if (!inputStream.markSupported()) {
            inputStream = new o(inputStream, bVar);
        }
        inputStream.mark(5242880);
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            try {
                f.a aVarB = list.get(i3).b(inputStream);
                if (aVarB != aVar) {
                    return aVarB;
                }
            } finally {
                inputStream.reset();
            }
        }
        return aVar;
    }
}
