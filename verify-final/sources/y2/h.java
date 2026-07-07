package y2;

import android.view.MotionEvent;
import android.view.View;
import android.widget.AutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public class h implements View.OnTouchListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AutoCompleteTextView f4536f;
    public final /* synthetic */ com.google.android.material.textfield.b g;

    public h(com.google.android.material.textfield.b bVar, AutoCompleteTextView autoCompleteTextView) {
        this.g = bVar;
        this.f4536f = autoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (this.g.i()) {
                this.g.f2173i = false;
            }
            com.google.android.material.textfield.b.g(this.g, this.f4536f);
        }
        return false;
    }
}
