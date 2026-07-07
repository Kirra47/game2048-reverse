package w3;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f4225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Charset f4226b;
    public static Charset c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f4227d = null;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        s.d.y(charsetForName, "Charset.forName(\"UTF-8\")");
        f4225a = charsetForName;
        s.d.y(Charset.forName("UTF-16"), "Charset.forName(\"UTF-16\")");
        s.d.y(Charset.forName("UTF-16BE"), "Charset.forName(\"UTF-16BE\")");
        s.d.y(Charset.forName("UTF-16LE"), "Charset.forName(\"UTF-16LE\")");
        s.d.y(Charset.forName("US-ASCII"), "Charset.forName(\"US-ASCII\")");
        s.d.y(Charset.forName("ISO-8859-1"), "Charset.forName(\"ISO-8859-1\")");
    }
}
