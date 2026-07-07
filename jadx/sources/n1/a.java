package n1;

import d1.t;
import java.io.File;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class a implements t<File> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final File f3458f;

    public a(File file) {
        Objects.requireNonNull(file, "Argument must not be null");
        this.f3458f = file;
    }

    @Override // d1.t
    public /* bridge */ /* synthetic */ void a() {
    }

    @Override // d1.t
    public final File c() {
        return this.f3458f;
    }

    @Override // d1.t
    public final /* bridge */ /* synthetic */ int d() {
        return 1;
    }

    @Override // d1.t
    public Class<File> e() {
        return this.f3458f.getClass();
    }
}
