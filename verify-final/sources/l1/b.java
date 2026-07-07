package l1;

import d1.t;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b implements t<byte[]> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f3375f;

    public b(byte[] bArr) {
        Objects.requireNonNull(bArr, "Argument must not be null");
        this.f3375f = bArr;
    }

    @Override // d1.t
    public void a() {
    }

    @Override // d1.t
    public byte[] c() {
        return this.f3375f;
    }

    @Override // d1.t
    public int d() {
        return this.f3375f.length;
    }

    @Override // d1.t
    public Class<byte[]> e() {
        return byte[].class;
    }
}
