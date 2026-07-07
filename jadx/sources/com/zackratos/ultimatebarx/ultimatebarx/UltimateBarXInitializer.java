package com.zackratos.ultimatebarx.ultimatebarx;

import android.content.Context;
import f3.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import m3.g;
import r0.b;
import s.d;

/* JADX INFO: loaded from: classes.dex */
public final class UltimateBarXInitializer implements b<g> {
    @Override // r0.b
    public List<Class<? extends b<?>>> a() {
        return new ArrayList();
    }

    @Override // r0.b
    public g b(Context context) {
        d.A(context, "context");
        b.a aVar = b.a.f2878b;
        f3.b bVar = b.a.f2877a;
        Objects.requireNonNull(bVar);
        bVar.f2871b = context;
        return g.f3418a;
    }
}
