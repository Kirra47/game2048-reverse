package androidx.activity.result;

import androidx.lifecycle.d;
import androidx.lifecycle.g;

/* JADX INFO: loaded from: classes.dex */
class ActivityResultRegistry$1 implements androidx.lifecycle.e {
    @Override // androidx.lifecycle.e
    public void b(g gVar, d.b bVar) {
        if (d.b.ON_START.equals(bVar) || d.b.ON_STOP.equals(bVar) || d.b.ON_DESTROY.equals(bVar)) {
            throw null;
        }
    }
}
