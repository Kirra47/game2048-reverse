package e0;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import e0.d;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f2612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f2613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f2614f;
    public static final a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f2615h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2617b;
    public final c c;

    /* JADX INFO: renamed from: e0.a$a, reason: collision with other inner class name */
    public static class C0034a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final byte[] f2618e = new byte[1792];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CharSequence f2619a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2620b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public char f2621d;

        static {
            for (int i3 = 0; i3 < 1792; i3++) {
                f2618e[i3] = Character.getDirectionality(i3);
            }
        }

        public C0034a(CharSequence charSequence, boolean z4) {
            this.f2619a = charSequence;
            this.f2620b = charSequence.length();
        }

        public byte a() {
            char cCharAt = this.f2619a.charAt(this.c - 1);
            this.f2621d = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f2619a, this.c);
                this.c -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.c--;
            char c = this.f2621d;
            return c < 1792 ? f2618e[c] : Character.getDirectionality(c);
        }
    }

    static {
        c cVar = d.c;
        f2612d = cVar;
        f2613e = Character.toString((char) 8206);
        f2614f = Character.toString((char) 8207);
        g = new a(false, 2, cVar);
        f2615h = new a(true, 2, cVar);
    }

    public a(boolean z4, int i3, c cVar) {
        this.f2616a = z4;
        this.f2617b = i3;
        this.c = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (r3 != 0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r4 == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0079, code lost:
    
        if (r0.c <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x007f, code lost:
    
        switch(r0.a()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0083, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0086, code lost:
    
        if (r3 != r5) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0088, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
    
        if (r3 != r5) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
    
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0091, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:?, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(CharSequence charSequence) {
        byte directionality;
        C0034a c0034a = new C0034a(charSequence, false);
        c0034a.c = 0;
        int i3 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int i7 = c0034a.c;
            if (i7 < c0034a.f2620b && i3 == 0) {
                char cCharAt = c0034a.f2619a.charAt(i7);
                c0034a.f2621d = cCharAt;
                if (Character.isHighSurrogate(cCharAt)) {
                    int iCodePointAt = Character.codePointAt(c0034a.f2619a, c0034a.c);
                    c0034a.c = Character.charCount(iCodePointAt) + c0034a.c;
                    directionality = Character.getDirectionality(iCodePointAt);
                } else {
                    c0034a.c++;
                    char c = c0034a.f2621d;
                    directionality = c < 1792 ? C0034a.f2618e[c] : Character.getDirectionality(c);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i6 == 0) {
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i6++;
                                i5 = -1;
                                continue;
                            case 16:
                            case 17:
                                i6++;
                                i5 = 1;
                                continue;
                            case 18:
                                i6--;
                                i5 = 0;
                                continue;
                        }
                    }
                } else if (i6 == 0) {
                }
                i3 = i6;
            }
        }
        return -1;
    }

    public static int b(CharSequence charSequence) {
        C0034a c0034a = new C0034a(charSequence, false);
        c0034a.c = c0034a.f2620b;
        int i3 = 0;
        int i5 = 0;
        while (c0034a.c > 0) {
            byte bA = c0034a.a();
            if (bA == 0) {
                if (i3 == 0) {
                    return -1;
                }
                if (i5 == 0) {
                    i5 = i3;
                }
            } else if (bA == 1 || bA == 2) {
                if (i3 == 0) {
                    return 1;
                }
                if (i5 == 0) {
                    i5 = i3;
                }
            } else if (bA != 9) {
                switch (bA) {
                    case 14:
                    case 15:
                        if (i5 == i3) {
                            return -1;
                        }
                        i3--;
                        break;
                    case 16:
                    case 17:
                        if (i5 == i3) {
                            return 1;
                        }
                        i3--;
                        break;
                    case 18:
                        i3++;
                        break;
                    default:
                        if (i5 == 0) {
                            i5 = i3;
                        }
                        break;
                }
            } else {
                continue;
            }
        }
        return 0;
    }

    public static a c() {
        Locale locale = Locale.getDefault();
        int i3 = e.f2631a;
        boolean z4 = TextUtils.getLayoutDirectionFromLocale(locale) == 1;
        c cVar = f2612d;
        return cVar == f2612d ? z4 ? f2615h : g : new a(z4, 2, cVar);
    }

    public CharSequence d(CharSequence charSequence, c cVar, boolean z4) {
        if (charSequence == null) {
            return null;
        }
        boolean zB = ((d.c) cVar).b(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str = "";
        if (((this.f2617b & 2) != 0) && z4) {
            boolean zB2 = ((d.c) (zB ? d.f2626b : d.f2625a)).b(charSequence, 0, charSequence.length());
            spannableStringBuilder.append((CharSequence) ((this.f2616a || !(zB2 || a(charSequence) == 1)) ? (!this.f2616a || (zB2 && a(charSequence) != -1)) ? "" : f2614f : f2613e));
        }
        if (zB != this.f2616a) {
            spannableStringBuilder.append(zB ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z4) {
            boolean zB3 = ((d.c) (zB ? d.f2626b : d.f2625a)).b(charSequence, 0, charSequence.length());
            if (!this.f2616a && (zB3 || b(charSequence) == 1)) {
                str = f2613e;
            } else if (this.f2616a && (!zB3 || b(charSequence) == -1)) {
                str = f2614f;
            }
            spannableStringBuilder.append((CharSequence) str);
        }
        return spannableStringBuilder;
    }
}
