package s3;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<R> implements b<R>, Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3876f;

    public c(int i3) {
        this.f3876f = i3;
    }

    @Override // s3.b
    public int c() {
        return this.f3876f;
    }

    public String toString() {
        Objects.requireNonNull(f.f3879a);
        String string = getClass().getGenericInterfaces()[0].toString();
        if (string.startsWith("kotlin.jvm.functions.")) {
            string = string.substring(21);
        }
        s.d.y(string, "Reflection.renderLambdaToString(this)");
        return string;
    }
}
