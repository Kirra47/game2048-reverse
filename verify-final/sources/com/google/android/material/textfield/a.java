package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.magicalstory.game2048.R;
import y2.k;

/* JADX INFO: loaded from: classes.dex */
public class a extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f2158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View.OnFocusChangeListener f2159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout.f f2160f;
    public final TextInputLayout.g g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AnimatorSet f2161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueAnimator f2162i;

    /* JADX INFO: renamed from: com.google.android.material.textfield.a$a, reason: collision with other inner class name */
    public class C0020a implements TextWatcher {
        public C0020a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (a.this.f4539a.getSuffixText() != null) {
                return;
            }
            a.this.d(editable.length() > 0);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z4) {
            a.this.d((TextUtils.isEmpty(((EditText) view).getText()) ^ true) && z4);
        }
    }

    public class c implements TextInputLayout.f {
        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
        @Override // com.google.android.material.textfield.TextInputLayout.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            boolean z4 = true;
            if (editText.hasFocus()) {
                if (!(editText.getText().length() > 0)) {
                }
            } else {
                z4 = false;
            }
            textInputLayout.setEndIconVisible(z4);
            textInputLayout.setEndIconCheckable(false);
            editText.setOnFocusChangeListener(a.this.f2159e);
            editText.removeTextChangedListener(a.this.f2158d);
            editText.addTextChangedListener(a.this.f2158d);
        }
    }

    public class d implements TextInputLayout.g {

        /* JADX INFO: renamed from: com.google.android.material.textfield.a$d$a, reason: collision with other inner class name */
        public class RunnableC0021a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ EditText f2167f;

            public RunnableC0021a(EditText editText) {
                this.f2167f = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2167f.removeTextChangedListener(a.this.f2158d);
            }
        }

        public d() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i3) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i3 != 2) {
                return;
            }
            editText.post(new RunnableC0021a(editText));
            if (editText.getOnFocusChangeListener() == a.this.f2159e) {
                editText.setOnFocusChangeListener(null);
            }
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Editable text = a.this.f4539a.getEditText().getText();
            if (text != null) {
                text.clear();
            }
            a.this.f4539a.o();
        }
    }

    public a(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2158d = new C0020a();
        this.f2159e = new b();
        this.f2160f = new c();
        this.g = new d();
    }

    @Override // y2.k
    public void a() {
        this.f4539a.setEndIconDrawable(e.a.b(this.f4540b, R.drawable.mtrl_ic_cancel));
        TextInputLayout textInputLayout = this.f4539a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.clear_text_end_icon_content_description));
        this.f4539a.setEndIconOnClickListener(new e());
        this.f4539a.a(this.f2160f);
        this.f4539a.f2124k0.add(this.g);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(a2.a.f40d);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new y2.d(this));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = a2.a.f38a;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new y2.c(this));
        AnimatorSet animatorSet = new AnimatorSet();
        this.f2161h = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f2161h.addListener(new y2.a(this));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(100L);
        valueAnimatorOfFloat3.addUpdateListener(new y2.c(this));
        this.f2162i = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new y2.b(this));
    }

    @Override // y2.k
    public void c(boolean z4) {
        if (this.f4539a.getSuffixText() == null) {
            return;
        }
        d(z4);
    }

    public final void d(boolean z4) {
        boolean z5 = this.f4539a.k() == z4;
        if (z4 && !this.f2161h.isRunning()) {
            this.f2162i.cancel();
            this.f2161h.start();
            if (z5) {
                this.f2161h.end();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.f2161h.cancel();
        this.f2162i.start();
        if (z5) {
            this.f2162i.end();
        }
    }
}
