package h3;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.p;
import m3.g;

/* JADX INFO: loaded from: classes.dex */
public final class a extends s3.c implements r3.b<Integer, g> {
    public final /* synthetic */ View g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f3156h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View view, p pVar) {
        super(1);
        this.g = view;
        this.f3156h = pVar;
    }

    @Override // r3.b
    public g m(Integer num) {
        WindowManager.LayoutParams attributes;
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = num.intValue();
        Window window = this.f3156h.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            int i3 = attributes.softInputMode;
            if ((i3 != ((i3 & (-17)) | 0)) && (layoutParams = this.g.getLayoutParams()) != null) {
                layoutParams.height = this.g.getHeight() - iIntValue;
                this.g.setLayoutParams(layoutParams);
            }
        }
        return g.f3432a;
    }
}
