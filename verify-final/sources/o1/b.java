package o1;

import z0.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a.InterfaceC0096a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e1.d f3494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e1.b f3495b;

    public b(e1.d dVar, e1.b bVar) {
        this.f3494a = dVar;
        this.f3495b = bVar;
    }

    public byte[] a(int i3) {
        e1.b bVar = this.f3495b;
        return bVar == null ? new byte[i3] : (byte[]) bVar.e(i3, byte[].class);
    }
}
