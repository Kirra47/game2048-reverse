package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.b0;
import androidx.appcompat.widget.d;
import androidx.appcompat.widget.f;
import androidx.appcompat.widget.g;
import androidx.appcompat.widget.r;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textview.MaterialTextView;
import d.q;
import h2.a;
import y2.n;

/* JADX INFO: loaded from: classes.dex */
public class MaterialComponentsViewInflater extends q {
    @Override // d.q
    public d a(Context context, AttributeSet attributeSet) {
        return new n(context, attributeSet);
    }

    @Override // d.q
    public f b(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // d.q
    public g c(Context context, AttributeSet attributeSet) {
        return new a(context, attributeSet);
    }

    @Override // d.q
    public r d(Context context, AttributeSet attributeSet) {
        return new r2.a(context, attributeSet);
    }

    @Override // d.q
    public b0 e(Context context, AttributeSet attributeSet) {
        return new MaterialTextView(context, attributeSet);
    }
}
