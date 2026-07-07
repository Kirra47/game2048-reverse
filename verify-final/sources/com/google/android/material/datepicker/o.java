package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.datepicker.a;
import com.google.android.material.internal.CheckableImageButton;
import com.magicalstory.game2048.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o<S> extends androidx.fragment.app.l {
    public static final /* synthetic */ int D0 = 0;
    public CheckableImageButton A0;
    public v2.f B0;
    public Button C0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final LinkedHashSet<q<? super S>> f1975m0 = new LinkedHashSet<>();
    public final LinkedHashSet<View.OnClickListener> n0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f1976o0 = new LinkedHashSet<>();

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f1977p0 = new LinkedHashSet<>();
    public int q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public d<S> f1978r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public x<S> f1979s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public com.google.android.material.datepicker.a f1980t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public g<S> f1981u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f1982v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public CharSequence f1983w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f1984x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f1985y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public TextView f1986z0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<q<? super S>> it = o.this.f1975m0.iterator();
            while (it.hasNext()) {
                it.next().a(o.this.f1978r0.a());
            }
            o.this.g0(false, false);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator<View.OnClickListener> it = o.this.n0.iterator();
            while (it.hasNext()) {
                it.next().onClick(view);
            }
            o.this.g0(false, false);
        }
    }

    public class c extends w<S> {
        public c() {
        }

        @Override // com.google.android.material.datepicker.w
        public void a(S s4) {
            o oVar = o.this;
            int i3 = o.D0;
            oVar.n0();
            o oVar2 = o.this;
            oVar2.C0.setEnabled(oVar2.f1978r0.f());
        }
    }

    public static int j0(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Calendar calendarD = a0.d();
        calendarD.set(5, 1);
        Calendar calendarB = a0.b(calendarD);
        calendarB.get(2);
        calendarB.get(1);
        int maximum = calendarB.getMaximum(7);
        calendarB.getActualMaximum(5);
        calendarB.getTimeInMillis();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width) * maximum;
        return ((maximum - 1) * resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding)) + dimensionPixelSize + (dimensionPixelOffset * 2);
    }

    public static boolean k0(Context context) {
        return l0(context, android.R.attr.windowFullscreen);
    }

    public static boolean l0(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(s2.b.c(context, R.attr.materialCalendarStyle, g.class.getCanonicalName()), new int[]{i3});
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z4;
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.m
    public final void G(Bundle bundle) {
        super.G(bundle);
        if (bundle == null) {
            bundle = this.f1000k;
        }
        this.q0 = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f1978r0 = (d) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f1980t0 = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f1982v0 = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f1983w0 = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f1985y0 = bundle.getInt("INPUT_MODE_KEY");
    }

    @Override // androidx.fragment.app.m
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f1984x0 ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.f1984x0) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(j0(context), -2));
        } else {
            View viewFindViewById = viewInflate.findViewById(R.id.mtrl_calendar_main_pane);
            View viewFindViewById2 = viewInflate.findViewById(R.id.mtrl_calendar_frame);
            viewFindViewById.setLayoutParams(new LinearLayout.LayoutParams(j0(context), -1));
            Resources resources = W().getResources();
            int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
            int i3 = t.f1998k;
            viewFindViewById2.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i3 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i3) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f1986z0 = textView;
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        textView.setAccessibilityLiveRegion(1);
        this.A0 = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        CharSequence charSequence = this.f1983w0;
        if (charSequence != null) {
            textView2.setText(charSequence);
        } else {
            textView2.setText(this.f1982v0);
        }
        this.A0.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.A0;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, e.a.b(context, R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], e.a.b(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.A0.setChecked(this.f1985y0 != 0);
        g0.o.t(this.A0, null);
        o0(this.A0);
        this.A0.setOnClickListener(new p(this));
        this.C0 = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (this.f1978r0.f()) {
            this.C0.setEnabled(true);
        } else {
            this.C0.setEnabled(false);
        }
        this.C0.setTag("CONFIRM_BUTTON_TAG");
        this.C0.setOnClickListener(new a());
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        button.setOnClickListener(new b());
        return viewInflate;
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.m
    public final void N(Bundle bundle) {
        super.N(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.q0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f1978r0);
        a.b bVar = new a.b(this.f1980t0);
        s sVar = this.f1981u0.f1959b0;
        if (sVar != null) {
            bVar.c = Long.valueOf(sVar.f1997k);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", bVar.f1940d);
        s sVarL = s.l(bVar.f1938a);
        s sVarL2 = s.l(bVar.f1939b);
        a.c cVar = (a.c) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l = bVar.c;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new com.google.android.material.datepicker.a(sVarL, sVarL2, cVar, l == null ? null : s.l(l.longValue()), null));
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f1982v0);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f1983w0);
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.m
    public void O() {
        super.O();
        Window window = i0().getWindow();
        if (this.f1984x0) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.B0);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = x().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.B0, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new l2.a(i0(), rect));
        }
        m0();
    }

    @Override // androidx.fragment.app.l, androidx.fragment.app.m
    public void P() {
        this.f1979s0.X.clear();
        this.H = true;
        Dialog dialog = this.f985i0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.l
    public final Dialog h0(Bundle bundle) {
        Context contextW = W();
        Context contextW2 = W();
        int iC = this.q0;
        if (iC == 0) {
            iC = this.f1978r0.c(contextW2);
        }
        Dialog dialog = new Dialog(contextW, iC);
        Context context = dialog.getContext();
        this.f1984x0 = k0(context);
        int iC2 = s2.b.c(context, R.attr.colorSurface, o.class.getCanonicalName());
        v2.f fVar = new v2.f(v2.i.b(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar).a());
        this.B0 = fVar;
        fVar.f4114f.f4132b = new n2.a(context);
        fVar.w();
        this.B0.p(ColorStateList.valueOf(iC2));
        v2.f fVar2 = this.B0;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2945a;
        fVar2.o(decorView.getElevation());
        return dialog;
    }

    public final void m0() {
        x<S> rVar;
        Context contextW = W();
        int iC = this.q0;
        if (iC == 0) {
            iC = this.f1978r0.c(contextW);
        }
        d<S> dVar = this.f1978r0;
        com.google.android.material.datepicker.a aVar = this.f1980t0;
        g<S> gVar = new g<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iC);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.f1933i);
        gVar.b0(bundle);
        this.f1981u0 = gVar;
        if (this.A0.isChecked()) {
            d<S> dVar2 = this.f1978r0;
            com.google.android.material.datepicker.a aVar2 = this.f1980t0;
            rVar = new r<>();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iC);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dVar2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar2);
            rVar.b0(bundle2);
        } else {
            rVar = this.f1981u0;
        }
        this.f1979s0 = rVar;
        n0();
        androidx.fragment.app.a aVar3 = new androidx.fragment.app.a(j());
        aVar3.e(R.id.mtrl_calendar_frame, this.f1979s0, null, 2);
        if (aVar3.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar3.f858p.D(aVar3, false);
        this.f1979s0.g0(new c());
    }

    public final void n0() {
        String strB = this.f1978r0.b(k());
        this.f1986z0.setContentDescription(String.format(B(R.string.mtrl_picker_announce_current_selection), strB));
        this.f1986z0.setText(strB);
    }

    public final void o0(CheckableImageButton checkableImageButton) {
        this.A0.setContentDescription(checkableImageButton.getContext().getString(this.A0.isChecked() ? R.string.mtrl_picker_toggle_to_calendar_input_mode : R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.l, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f1976o0.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
    }

    @Override // androidx.fragment.app.l, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f1977p0.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) this.J;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }
}
