package d1;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p extends Exception {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final StackTraceElement[] f2547k = new StackTraceElement[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<Throwable> f2548f;
    public a1.h g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a1.a f2549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Class<?> f2550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2551j;

    public static final class a implements Appendable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Appendable f2552f;
        public boolean g = true;

        public a(Appendable appendable) {
            this.f2552f = appendable;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) throws IOException {
            if (this.g) {
                this.g = false;
                this.f2552f.append("  ");
            }
            this.g = c == '\n';
            this.f2552f.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            append(charSequence, 0, charSequence.length());
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(CharSequence charSequence, int i3, int i5) throws IOException {
            if (charSequence == null) {
                charSequence = "";
            }
            boolean z4 = false;
            if (this.g) {
                this.g = false;
                this.f2552f.append("  ");
            }
            if (charSequence.length() > 0 && charSequence.charAt(i5 - 1) == '\n') {
                z4 = true;
            }
            this.g = z4;
            this.f2552f.append(charSequence, i3, i5);
            return this;
        }
    }

    public p(String str) {
        List<Throwable> listEmptyList = Collections.emptyList();
        this.f2551j = str;
        setStackTrace(f2547k);
        this.f2548f = listEmptyList;
    }

    public p(String str, List<Throwable> list) {
        this.f2551j = str;
        setStackTrace(f2547k);
        this.f2548f = list;
    }

    public static void b(List<Throwable> list, Appendable appendable) {
        try {
            c(list, appendable);
        } catch (IOException e5) {
            throw new RuntimeException(e5);
        }
    }

    public static void c(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i3 = 0;
        while (i3 < size) {
            int i5 = i3 + 1;
            appendable.append("Cause (").append(String.valueOf(i5)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i3);
            if (th instanceof p) {
                ((p) th).e(appendable);
            } else {
                d(th, appendable);
            }
            i3 = i5;
        }
    }

    public static void d(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void a(Throwable th, List<Throwable> list) {
        if (!(th instanceof p)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((p) th).f2548f.iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    public final void e(Appendable appendable) {
        d(this, appendable);
        b(this.f2548f, new a(appendable));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String string;
        String string2;
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.f2551j);
        String string3 = "";
        if (this.f2550i != null) {
            StringBuilder sbL = androidx.activity.result.a.l(", ");
            sbL.append(this.f2550i);
            string = sbL.toString();
        } else {
            string = "";
        }
        sb.append(string);
        if (this.f2549h != null) {
            StringBuilder sbL2 = androidx.activity.result.a.l(", ");
            sbL2.append(this.f2549h);
            string2 = sbL2.toString();
        } else {
            string2 = "";
        }
        sb.append(string2);
        if (this.g != null) {
            StringBuilder sbL3 = androidx.activity.result.a.l(", ");
            sbL3.append(this.g);
            string3 = sbL3.toString();
        }
        sb.append(string3);
        ArrayList<Throwable> arrayList = new ArrayList();
        a(this, arrayList);
        if (arrayList.isEmpty()) {
            return sb.toString();
        }
        if (arrayList.size() == 1) {
            str = "\nThere was 1 cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(arrayList.size());
            str = " causes:";
        }
        sb.append(str);
        for (Throwable th : arrayList) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        e(System.err);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        e(printStream);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        e(printWriter);
    }

    public p(String str, Throwable th) {
        List<Throwable> listSingletonList = Collections.singletonList(th);
        this.f2551j = str;
        setStackTrace(f2547k);
        this.f2548f = listSingletonList;
    }
}
