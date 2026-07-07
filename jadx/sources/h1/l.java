package h1;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public class l<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x1.e<b<A>, B> f3098a;

    public class a extends x1.e<b<A>, B> {
        public a(l lVar, long j3) {
            super(j3);
        }

        @Override // x1.e
        public void c(Object obj, Object obj2) {
            ((b) obj).b();
        }
    }

    public static final class b<A> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Queue<b<?>> f3099d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3101b;
        public A c;

        static {
            char[] cArr = x1.h.f4296a;
            f3099d = new ArrayDeque(0);
        }

        public static <A> b<A> a(A a5, int i3, int i5) {
            b<A> bVar;
            Queue<b<?>> queue = f3099d;
            synchronized (queue) {
                bVar = (b) ((ArrayDeque) queue).poll();
            }
            if (bVar == null) {
                bVar = new b<>();
            }
            bVar.c = a5;
            bVar.f3101b = i3;
            bVar.f3100a = i5;
            return bVar;
        }

        public void b() {
            Queue<b<?>> queue = f3099d;
            synchronized (queue) {
                ((ArrayDeque) queue).offer(this);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3101b == bVar.f3101b && this.f3100a == bVar.f3100a && this.c.equals(bVar.c);
        }

        public int hashCode() {
            return this.c.hashCode() + (((this.f3100a * 31) + this.f3101b) * 31);
        }
    }

    public l(long j3) {
        this.f3098a = new a(this, j3);
    }
}
