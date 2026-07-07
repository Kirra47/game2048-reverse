package y0;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f4485f;
    public final File g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final File f4486h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final File f4487i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f4488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f4489k;
    public final int l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Writer f4491n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4492p;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f4490m = 0;
    public final LinkedHashMap<String, d> o = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f4493q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ThreadPoolExecutor f4494r = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Callable<Void> f4495s = new CallableC0094a();

    /* JADX INFO: renamed from: y0.a$a, reason: collision with other inner class name */
    public class CallableC0094a implements Callable<Void> {
        public CallableC0094a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() {
            synchronized (a.this) {
                a aVar = a.this;
                if (aVar.f4491n != null) {
                    aVar.K();
                    if (a.this.D()) {
                        a.this.I();
                        a.this.f4492p = 0;
                    }
                }
            }
            return null;
        }
    }

    public static final class b implements ThreadFactory {
        public b(CallableC0094a callableC0094a) {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f4497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f4498b;
        public boolean c;

        public c(d dVar, CallableC0094a callableC0094a) {
            this.f4497a = dVar;
            this.f4498b = dVar.f4503e ? null : new boolean[a.this.l];
        }

        public void a() {
            a.y(a.this, this, false);
        }

        public File b(int i3) {
            File file;
            synchronized (a.this) {
                d dVar = this.f4497a;
                if (dVar.f4504f != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.f4503e) {
                    this.f4498b[i3] = true;
                }
                file = dVar.f4502d[i3];
                if (!a.this.f4485f.exists()) {
                    a.this.f4485f.mkdirs();
                }
            }
            return file;
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f4501b;
        public File[] c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public File[] f4502d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4503e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f4504f;
        public long g;

        public d(String str, CallableC0094a callableC0094a) {
            this.f4500a = str;
            int i3 = a.this.l;
            this.f4501b = new long[i3];
            this.c = new File[i3];
            this.f4502d = new File[i3];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i5 = 0; i5 < a.this.l; i5++) {
                sb.append(i5);
                this.c[i5] = new File(a.this.f4485f, sb.toString());
                sb.append(".tmp");
                this.f4502d[i5] = new File(a.this.f4485f, sb.toString());
                sb.setLength(length);
            }
        }

        public String a() {
            StringBuilder sb = new StringBuilder();
            for (long j3 : this.f4501b) {
                sb.append(' ');
                sb.append(j3);
            }
            return sb.toString();
        }

        public final IOException b(String[] strArr) throws IOException {
            StringBuilder sbL = androidx.activity.result.a.l("unexpected journal line: ");
            sbL.append(Arrays.toString(strArr));
            throw new IOException(sbL.toString());
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File[] f4506a;

        public e(a aVar, String str, long j3, File[] fileArr, long[] jArr, CallableC0094a callableC0094a) {
            this.f4506a = fileArr;
        }
    }

    public a(File file, int i3, int i5, long j3) {
        this.f4485f = file;
        this.f4488j = i3;
        this.g = new File(file, "journal");
        this.f4486h = new File(file, "journal.tmp");
        this.f4487i = new File(file, "journal.bkp");
        this.l = i5;
        this.f4489k = j3;
    }

    public static void A(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static a E(File file, int i3, int i5, long j3) throws IOException {
        if (j3 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i5 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                J(file2, file3, false);
            }
        }
        a aVar = new a(file, i3, i5, j3);
        if (aVar.g.exists()) {
            try {
                aVar.G();
                aVar.F();
                return aVar;
            } catch (IOException e5) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e5.getMessage() + ", removing");
                aVar.close();
                y0.c.a(aVar.f4485f);
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, i3, i5, j3);
        aVar2.I();
        return aVar2;
    }

    public static void J(File file, File file2, boolean z4) throws IOException {
        if (z4) {
            A(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0087 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6 A[Catch: all -> 0x00f7, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8 A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d5, B:37:0x00e2, B:39:0x00e8, B:34:0x00b6, B:42:0x00f1, B:43:0x00f6), top: B:47:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(a aVar, c cVar, boolean z4) {
        synchronized (aVar) {
            d dVar = cVar.f4497a;
            if (dVar.f4504f != cVar) {
                throw new IllegalStateException();
            }
            if (!z4 || dVar.f4503e) {
                for (int i3 = 0; i3 < aVar.l; i3++) {
                    File file = dVar.f4502d[i3];
                    if (!z4) {
                        A(file);
                    } else if (file.exists()) {
                        File file2 = dVar.c[i3];
                        file.renameTo(file2);
                        long j3 = dVar.f4501b[i3];
                        long length = file2.length();
                        dVar.f4501b[i3] = length;
                        aVar.f4490m = (aVar.f4490m - j3) + length;
                    }
                }
                aVar.f4492p++;
                dVar.f4504f = null;
                if (dVar.f4503e || z4) {
                    aVar.o.remove(dVar.f4500a);
                    aVar.f4491n.append((CharSequence) "REMOVE");
                    aVar.f4491n.append(' ');
                    aVar.f4491n.append((CharSequence) dVar.f4500a);
                    aVar.f4491n.append('\n');
                } else {
                    dVar.f4503e = true;
                    aVar.f4491n.append((CharSequence) "CLEAN");
                    aVar.f4491n.append(' ');
                    aVar.f4491n.append((CharSequence) dVar.f4500a);
                    aVar.f4491n.append((CharSequence) dVar.a());
                    aVar.f4491n.append('\n');
                    if (z4) {
                        long j5 = aVar.f4493q;
                        aVar.f4493q = 1 + j5;
                        dVar.g = j5;
                    }
                }
                aVar.f4491n.flush();
                if (aVar.f4490m <= aVar.f4489k || aVar.D()) {
                    aVar.f4494r.submit(aVar.f4495s);
                }
            } else {
                for (int i5 = 0; i5 < aVar.l; i5++) {
                    if (!cVar.f4498b[i5]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i5);
                    }
                    if (!dVar.f4502d[i5].exists()) {
                        cVar.a();
                        break;
                    }
                }
                while (i3 < aVar.l) {
                }
                aVar.f4492p++;
                dVar.f4504f = null;
                if (!(dVar.f4503e | z4)) {
                }
                aVar.f4491n.flush();
                if (aVar.f4490m <= aVar.f4489k) {
                    aVar.f4494r.submit(aVar.f4495s);
                }
            }
        }
    }

    public c B(String str) {
        synchronized (this) {
            z();
            d dVar = this.o.get(str);
            if (dVar == null) {
                dVar = new d(str, null);
                this.o.put(str, dVar);
            } else if (dVar.f4504f != null) {
                return null;
            }
            c cVar = new c(dVar, null);
            dVar.f4504f = cVar;
            this.f4491n.append((CharSequence) "DIRTY");
            this.f4491n.append(' ');
            this.f4491n.append((CharSequence) str);
            this.f4491n.append('\n');
            this.f4491n.flush();
            return cVar;
        }
    }

    public synchronized e C(String str) {
        z();
        d dVar = this.o.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f4503e) {
            return null;
        }
        for (File file : dVar.c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f4492p++;
        this.f4491n.append((CharSequence) "READ");
        this.f4491n.append(' ');
        this.f4491n.append((CharSequence) str);
        this.f4491n.append('\n');
        if (D()) {
            this.f4494r.submit(this.f4495s);
        }
        return new e(this, str, dVar.g, dVar.c, dVar.f4501b, null);
    }

    public final boolean D() {
        int i3 = this.f4492p;
        return i3 >= 2000 && i3 >= this.o.size();
    }

    public final void F() throws IOException {
        A(this.f4486h);
        Iterator<d> it = this.o.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            int i3 = 0;
            if (next.f4504f == null) {
                while (i3 < this.l) {
                    this.f4490m += next.f4501b[i3];
                    i3++;
                }
            } else {
                next.f4504f = null;
                while (i3 < this.l) {
                    A(next.c[i3]);
                    A(next.f4502d[i3]);
                    i3++;
                }
                it.remove();
            }
        }
    }

    public final void G() {
        y0.b bVar = new y0.b(new FileInputStream(this.g), y0.c.f4512a);
        try {
            String strZ = bVar.z();
            String strZ2 = bVar.z();
            String strZ3 = bVar.z();
            String strZ4 = bVar.z();
            String strZ5 = bVar.z();
            if (!"libcore.io.DiskLruCache".equals(strZ) || !"1".equals(strZ2) || !Integer.toString(this.f4488j).equals(strZ3) || !Integer.toString(this.l).equals(strZ4) || !"".equals(strZ5)) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ4 + ", " + strZ5 + "]");
            }
            int i3 = 0;
            while (true) {
                try {
                    H(bVar.z());
                    i3++;
                } catch (EOFException unused) {
                    this.f4492p = i3 - this.o.size();
                    if (bVar.f4510j == -1) {
                        I();
                    } else {
                        this.f4491n = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g, true), y0.c.f4512a));
                    }
                    try {
                        bVar.close();
                        return;
                    } catch (RuntimeException e5) {
                        throw e5;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                bVar.close();
            } catch (RuntimeException e6) {
                throw e6;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void H(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException(androidx.activity.result.a.i("unexpected journal line: ", str));
        }
        int i3 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i3);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i3);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.o.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i3, iIndexOf2);
        }
        d dVar = this.o.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring, null);
            this.o.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f4504f = new c(dVar, null);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException(androidx.activity.result.a.i("unexpected journal line: ", str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f4503e = true;
        dVar.f4504f = null;
        if (strArrSplit.length != a.this.l) {
            dVar.b(strArrSplit);
            throw null;
        }
        for (int i5 = 0; i5 < strArrSplit.length; i5++) {
            try {
                dVar.f4501b[i5] = Long.parseLong(strArrSplit[i5]);
            } catch (NumberFormatException unused) {
                dVar.b(strArrSplit);
                throw null;
            }
        }
    }

    public final synchronized void I() {
        Writer writer = this.f4491n;
        if (writer != null) {
            writer.close();
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f4486h), y0.c.f4512a));
        try {
            bufferedWriter.write("libcore.io.DiskLruCache");
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f4488j));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.l));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (d dVar : this.o.values()) {
                bufferedWriter.write(dVar.f4504f != null ? "DIRTY " + dVar.f4500a + '\n' : "CLEAN " + dVar.f4500a + dVar.a() + '\n');
            }
            bufferedWriter.close();
            if (this.g.exists()) {
                J(this.g, this.f4487i, true);
            }
            J(this.f4486h, this.g, false);
            this.f4487i.delete();
            this.f4491n = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.g, true), y0.c.f4512a));
        } catch (Throwable th) {
            bufferedWriter.close();
            throw th;
        }
    }

    public final void K() {
        while (this.f4490m > this.f4489k) {
            String key = this.o.entrySet().iterator().next().getKey();
            synchronized (this) {
                z();
                d dVar = this.o.get(key);
                if (dVar != null && dVar.f4504f == null) {
                    for (int i3 = 0; i3 < this.l; i3++) {
                        File file = dVar.c[i3];
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j3 = this.f4490m;
                        long[] jArr = dVar.f4501b;
                        this.f4490m = j3 - jArr[i3];
                        jArr[i3] = 0;
                    }
                    this.f4492p++;
                    this.f4491n.append((CharSequence) "REMOVE");
                    this.f4491n.append(' ');
                    this.f4491n.append((CharSequence) key);
                    this.f4491n.append('\n');
                    this.o.remove(key);
                    if (D()) {
                        this.f4494r.submit(this.f4495s);
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.f4491n == null) {
            return;
        }
        Iterator it = new ArrayList(this.o.values()).iterator();
        while (it.hasNext()) {
            c cVar = ((d) it.next()).f4504f;
            if (cVar != null) {
                cVar.a();
            }
        }
        K();
        this.f4491n.close();
        this.f4491n = null;
    }

    public final void z() {
        if (this.f4491n == null) {
            throw new IllegalStateException("cache is closed");
        }
    }
}
