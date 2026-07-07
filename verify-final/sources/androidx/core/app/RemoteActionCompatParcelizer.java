package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;
import v0.a;
import v0.c;

/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(a aVar) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        c cVarO = remoteActionCompat.f826a;
        if (aVar.i(1)) {
            cVarO = aVar.o();
        }
        remoteActionCompat.f826a = (IconCompat) cVarO;
        CharSequence charSequenceH = remoteActionCompat.f827b;
        if (aVar.i(2)) {
            charSequenceH = aVar.h();
        }
        remoteActionCompat.f827b = charSequenceH;
        CharSequence charSequenceH2 = remoteActionCompat.c;
        if (aVar.i(3)) {
            charSequenceH2 = aVar.h();
        }
        remoteActionCompat.c = charSequenceH2;
        remoteActionCompat.f828d = (PendingIntent) aVar.m(remoteActionCompat.f828d, 4);
        boolean zF = remoteActionCompat.f829e;
        if (aVar.i(5)) {
            zF = aVar.f();
        }
        remoteActionCompat.f829e = zF;
        boolean zF2 = remoteActionCompat.f830f;
        if (aVar.i(6)) {
            zF2 = aVar.f();
        }
        remoteActionCompat.f830f = zF2;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, a aVar) {
        Objects.requireNonNull(aVar);
        IconCompat iconCompat = remoteActionCompat.f826a;
        aVar.p(1);
        aVar.w(iconCompat);
        CharSequence charSequence = remoteActionCompat.f827b;
        aVar.p(2);
        aVar.s(charSequence);
        CharSequence charSequence2 = remoteActionCompat.c;
        aVar.p(3);
        aVar.s(charSequence2);
        PendingIntent pendingIntent = remoteActionCompat.f828d;
        aVar.p(4);
        aVar.u(pendingIntent);
        boolean z4 = remoteActionCompat.f829e;
        aVar.p(5);
        aVar.q(z4);
        boolean z5 = remoteActionCompat.f830f;
        aVar.p(6);
        aVar.q(z5);
    }
}
