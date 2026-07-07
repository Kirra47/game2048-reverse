package o1;

import z0.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC0096a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1.d f3480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1.b f3481b;

    public b(e1.d dVar, e1.b bVar) {
        this.f3480a = dVar;
        this.f3481b = bVar;
    }

    public byte[] a(int i3) {
        e1.b bVar = this.f3481b;
        return bVar == null ? new byte[i3] : (byte[]) bVar.e(i3, byte[].class);
    }
}
