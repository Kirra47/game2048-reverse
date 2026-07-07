package com.google.android.material.textfield;

import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import com.magicalstory.game2048.R;
import q2.j;
import y2.k;

/* JADX INFO: loaded from: classes.dex */
public class c extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextWatcher f2173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextInputLayout.f f2174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextInputLayout.g f2175f;

    public class a extends j {
        public a() {
        }

        @Override // q2.j, android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
            c.this.c.setChecked(!c.d(r1));
        }
    }

    public class b implements TextInputLayout.f {
        public b() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            EditText editText = textInputLayout.getEditText();
            textInputLayout.setEndIconVisible(true);
            textInputLayout.setEndIconCheckable(true);
            c.this.c.setChecked(!c.d(r4));
            editText.removeTextChangedListener(c.this.f2173d);
            editText.addTextChangedListener(c.this.f2173d);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.c$c, reason: collision with other inner class name */
    public class C0024c implements TextInputLayout.g {

        /* JADX INFO: renamed from: com.google.android.material.textfield.c$c$a */
        public class a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ EditText f2179f;

            public a(EditText editText) {
                this.f2179f = editText;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2179f.removeTextChangedListener(c.this.f2173d);
            }
        }

        public C0024c() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i3) {
            EditText editText = textInputLayout.getEditText();
            if (editText == null || i3 != 1) {
                return;
            }
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            editText.post(new a(editText));
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EditText editText = c.this.f4525a.getEditText();
            if (editText == null) {
                return;
            }
            int selectionEnd = editText.getSelectionEnd();
            editText.setTransformationMethod(c.d(c.this) ? null : PasswordTransformationMethod.getInstance());
            if (selectionEnd >= 0) {
                editText.setSelection(selectionEnd);
            }
            c.this.f4525a.o();
        }
    }

    public c(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f2173d = new a();
        this.f2174e = new b();
        this.f2175f = new C0024c();
    }

    public static boolean d(c cVar) {
        EditText editText = cVar.f4525a.getEditText();
        return editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod);
    }

    @Override // y2.k
    public void a() {
        this.f4525a.setEndIconDrawable(e.a.b(this.f4526b, R.drawable.design_password_eye));
        TextInputLayout textInputLayout = this.f4525a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(R.string.password_toggle_content_description));
        this.f4525a.setEndIconOnClickListener(new d());
        this.f4525a.a(this.f2174e);
        this.f4525a.f2110k0.add(this.f2175f);
        EditText editText = this.f4525a.getEditText();
        if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
