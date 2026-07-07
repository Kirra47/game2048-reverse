package e0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e0.c f2625a = new C0035d(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0.c f2626b = new C0035d(null, true);
    public static final e0.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e0.c f2627d;

    public static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f2628a = new a();

        /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
        @Override // e0.d.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int a(CharSequence charSequence, int i3, int i5) {
            int i6 = i5 + i3;
            int i7 = 2;
            while (i3 < i6 && i7 == 2) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i3));
                e0.c cVar = d.f2625a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                i7 = 2;
                                break;
                        }
                    } else {
                        i7 = 0;
                    }
                } else {
                    i7 = 1;
                }
                i3++;
            }
            return i7;
        }
    }

    public interface b {
        int a(CharSequence charSequence, int i3, int i5);
    }

    public static abstract class c implements e0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f2629a;

        public c(b bVar) {
            this.f2629a = bVar;
        }

        public abstract boolean a();

        public boolean b(CharSequence charSequence, int i3, int i5) {
            if (i3 < 0 || i5 < 0 || charSequence.length() - i5 < i3) {
                throw new IllegalArgumentException();
            }
            b bVar = this.f2629a;
            if (bVar == null) {
                return a();
            }
            int iA = bVar.a(charSequence, i3, i5);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: e0.d$d, reason: collision with other inner class name */
    public static class C0035d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2630b;

        public C0035d(b bVar, boolean z4) {
            super(bVar);
            this.f2630b = z4;
        }

        @Override // e0.d.c
        public boolean a() {
            return this.f2630b;
        }
    }

    static {
        a aVar = a.f2628a;
        c = new C0035d(aVar, false);
        f2627d = new C0035d(aVar, true);
    }
}
