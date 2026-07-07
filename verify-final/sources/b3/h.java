package b3;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f1580f;
    public final /* synthetic */ Object g;

    public /* synthetic */ h(Object obj, int i3) {
        this.f1580f = i3;
        this.g = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        switch (this.f1580f) {
            case 0:
                ((i) this.g).f1581f.g.i();
                break;
            default:
                c.a(com.magicalstory.game2048.a.this.f2266b, "com.magicalstory.game2048", "");
                break;
        }
    }
}
