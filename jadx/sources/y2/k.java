package y2;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextInputLayout f4525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f4526b;
    public CheckableImageButton c;

    public k(TextInputLayout textInputLayout) {
        this.f4525a = textInputLayout;
        this.f4526b = textInputLayout.getContext();
        this.c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i3) {
        return true;
    }

    public void c(boolean z4) {
    }
}
