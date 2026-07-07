package w3;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Pattern f4222f;

    public c(String str) {
        Pattern patternCompile = Pattern.compile(str);
        s.d.y(patternCompile, "Pattern.compile(pattern)");
        this.f4222f = patternCompile;
    }

    public final boolean a(CharSequence charSequence) {
        return this.f4222f.matcher(charSequence).matches();
    }

    public String toString() {
        String string = this.f4222f.toString();
        s.d.y(string, "nativePattern.toString()");
        return string;
    }
}
