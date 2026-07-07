package b3;

import android.content.DialogInterface;
import android.widget.NumberPicker;

/* JADX INFO: loaded from: classes.dex */
public final class v implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final NumberPicker f1644b;

    public v(n nVar, NumberPicker numberPicker) {
        this.f1643a = nVar;
        this.f1644b = numberPicker;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i3) {
        this.f1643a.p(1 << this.f1644b.getValue());
    }
}
