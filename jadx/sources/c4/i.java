package c4;

import java.net.ProtocolException;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f1751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1752b;
    public final String c;

    public i(w wVar, int i3, String str) {
        this.f1751a = wVar;
        this.f1752b = i3;
        this.c = str;
    }

    public static final i a(String str) throws ProtocolException {
        String strSubstring;
        w wVar = w.HTTP_1_0;
        s.d.z(str, "statusLine");
        int i3 = 9;
        if (w3.g.v0(str, "HTTP/1.", false, 2)) {
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException(androidx.activity.result.a.i("Unexpected status line: ", str));
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt != 0) {
                if (iCharAt != 1) {
                    throw new ProtocolException(androidx.activity.result.a.i("Unexpected status line: ", str));
                }
                wVar = w.HTTP_1_1;
            }
        } else {
            if (!w3.g.v0(str, "ICY ", false, 2)) {
                throw new ProtocolException(androidx.activity.result.a.i("Unexpected status line: ", str));
            }
            i3 = 4;
        }
        int i5 = i3 + 3;
        if (str.length() < i5) {
            throw new ProtocolException(androidx.activity.result.a.i("Unexpected status line: ", str));
        }
        try {
            String strSubstring2 = str.substring(i3, i5);
            s.d.y(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int i6 = Integer.parseInt(strSubstring2);
            if (str.length() <= i5) {
                strSubstring = "";
            } else {
                if (str.charAt(i5) != ' ') {
                    throw new ProtocolException(androidx.activity.result.a.i("Unexpected status line: ", str));
                }
                strSubstring = str.substring(i3 + 4);
                s.d.y(strSubstring, "(this as java.lang.String).substring(startIndex)");
            }
            return new i(wVar, i6, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException(androidx.activity.result.a.i("Unexpected status line: ", str));
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1751a == w.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f1752b);
        sb.append(' ');
        sb.append(this.c);
        String string = sb.toString();
        s.d.y(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
