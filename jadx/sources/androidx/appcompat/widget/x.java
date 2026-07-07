package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class x extends Spinner {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f616n = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.appcompat.widget.e f617f;
    public final Context g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j0 f618h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SpinnerAdapter f619i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f620j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public f f621k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Rect f622m;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!x.this.getInternalPopup().c()) {
                x.this.b();
            }
            ViewTreeObserver viewTreeObserver = x.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    public class b implements f, DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public androidx.appcompat.app.b f624f;
        public ListAdapter g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public CharSequence f625h;

        public b() {
        }

        @Override // androidx.appcompat.widget.x.f
        public boolean c() {
            androidx.appcompat.app.b bVar = this.f624f;
            if (bVar != null) {
                return bVar.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.x.f
        public void d(int i3) {
            Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.x.f
        public void dismiss() {
            androidx.appcompat.app.b bVar = this.f624f;
            if (bVar != null) {
                bVar.dismiss();
                this.f624f = null;
            }
        }

        @Override // androidx.appcompat.widget.x.f
        public int e() {
            return 0;
        }

        @Override // androidx.appcompat.widget.x.f
        public void f(int i3, int i5) {
            if (this.g == null) {
                return;
            }
            b.a aVar = new b.a(x.this.getPopupContext());
            CharSequence charSequence = this.f625h;
            if (charSequence != null) {
                aVar.f143a.f129d = charSequence;
            }
            ListAdapter listAdapter = this.g;
            int selectedItemPosition = x.this.getSelectedItemPosition();
            AlertController.b bVar = aVar.f143a;
            bVar.f137n = listAdapter;
            bVar.o = this;
            bVar.f139q = selectedItemPosition;
            bVar.f138p = true;
            androidx.appcompat.app.b bVarA = aVar.a();
            this.f624f = bVarA;
            ListView listView = bVarA.f142h.g;
            listView.setTextDirection(i3);
            listView.setTextAlignment(i5);
            this.f624f.show();
        }

        @Override // androidx.appcompat.widget.x.f
        public int g() {
            return 0;
        }

        @Override // androidx.appcompat.widget.x.f
        public Drawable i() {
            return null;
        }

        @Override // androidx.appcompat.widget.x.f
        public CharSequence j() {
            return this.f625h;
        }

        @Override // androidx.appcompat.widget.x.f
        public void l(CharSequence charSequence) {
            this.f625h = charSequence;
        }

        @Override // androidx.appcompat.widget.x.f
        public void m(Drawable drawable) {
            Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.x.f
        public void n(int i3) {
            Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.x.f
        public void o(ListAdapter listAdapter) {
            this.g = listAdapter;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            x.this.setSelection(i3);
            if (x.this.getOnItemClickListener() != null) {
                x.this.performItemClick(null, i3, this.g.getItemId(i3));
            }
            androidx.appcompat.app.b bVar = this.f624f;
            if (bVar != null) {
                bVar.dismiss();
                this.f624f = null;
            }
        }

        @Override // androidx.appcompat.widget.x.f
        public void p(int i3) {
            Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }
    }

    public static class c implements ListAdapter, SpinnerAdapter {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public SpinnerAdapter f627f;
        public ListAdapter g;

        public c(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f627f = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.g = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                    ThemedSpinnerAdapter themedSpinnerAdapter = (ThemedSpinnerAdapter) spinnerAdapter;
                    if (themedSpinnerAdapter.getDropDownViewTheme() != theme) {
                        themedSpinnerAdapter.setDropDownViewTheme(theme);
                        return;
                    }
                    return;
                }
                if (spinnerAdapter instanceof v0) {
                    v0 v0Var = (v0) spinnerAdapter;
                    if (v0Var.getDropDownViewTheme() == null) {
                        v0Var.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.g;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i3, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i3) {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i3);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i3);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i3) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i3, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f627f;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i3) {
            ListAdapter listAdapter = this.g;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i3);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f627f;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    public class d extends m0 implements f {
        public CharSequence H;
        public ListAdapter I;
        public final Rect J;
        public int K;

        public class a implements AdapterView.OnItemClickListener {
            public a(x xVar) {
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
                x.this.setSelection(i3);
                if (x.this.getOnItemClickListener() != null) {
                    d dVar = d.this;
                    x.this.performItemClick(view, i3, dVar.I.getItemId(i3));
                }
                d.this.dismiss();
            }
        }

        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                d dVar = d.this;
                x xVar = x.this;
                Objects.requireNonNull(dVar);
                WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
                if (!(xVar.isAttachedToWindow() && xVar.getGlobalVisibleRect(dVar.J))) {
                    d.this.dismiss();
                } else {
                    d.this.t();
                    d.this.a();
                }
            }
        }

        public class c implements PopupWindow.OnDismissListener {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f630f;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f630f = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = x.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f630f);
                }
            }
        }

        public d(Context context, AttributeSet attributeSet, int i3) {
            super(context, attributeSet, i3, 0);
            this.J = new Rect();
            this.t = x.this;
            s(true);
            this.f554u = new a(x.this);
        }

        @Override // androidx.appcompat.widget.x.f
        public void f(int i3, int i5) {
            ViewTreeObserver viewTreeObserver;
            boolean zC = c();
            t();
            this.D.setInputMethodMode(2);
            a();
            h0 h0Var = this.f544h;
            h0Var.setChoiceMode(1);
            h0Var.setTextDirection(i3);
            h0Var.setTextAlignment(i5);
            int selectedItemPosition = x.this.getSelectedItemPosition();
            h0 h0Var2 = this.f544h;
            if (c() && h0Var2 != null) {
                h0Var2.setListSelectionHidden(false);
                h0Var2.setSelection(selectedItemPosition);
                if (h0Var2.getChoiceMode() != 0) {
                    h0Var2.setItemChecked(selectedItemPosition, true);
                }
            }
            if (zC || (viewTreeObserver = x.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            this.D.setOnDismissListener(new c(bVar));
        }

        @Override // androidx.appcompat.widget.x.f
        public CharSequence j() {
            return this.H;
        }

        @Override // androidx.appcompat.widget.x.f
        public void l(CharSequence charSequence) {
            this.H = charSequence;
        }

        @Override // androidx.appcompat.widget.m0, androidx.appcompat.widget.x.f
        public void o(ListAdapter listAdapter) {
            super.o(listAdapter);
            this.I = listAdapter;
        }

        @Override // androidx.appcompat.widget.x.f
        public void p(int i3) {
            this.K = i3;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0096  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void t() {
            int iMax;
            Drawable drawableI = i();
            int i3 = 0;
            if (drawableI != null) {
                drawableI.getPadding(x.this.f622m);
                i3 = g1.b(x.this) ? x.this.f622m.right : -x.this.f622m.left;
            } else {
                Rect rect = x.this.f622m;
                rect.right = 0;
                rect.left = 0;
            }
            int paddingLeft = x.this.getPaddingLeft();
            int paddingRight = x.this.getPaddingRight();
            int width = x.this.getWidth();
            x xVar = x.this;
            int i5 = xVar.l;
            if (i5 == -2) {
                int iA = xVar.a((SpinnerAdapter) this.I, i());
                int i6 = x.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = x.this.f622m;
                int i7 = (i6 - rect2.left) - rect2.right;
                if (iA > i7) {
                    iA = i7;
                }
                iMax = Math.max(iA, (width - paddingLeft) - paddingRight);
            } else {
                if (i5 != -1) {
                    r(i5);
                    this.f547k = !g1.b(x.this) ? (((width - paddingRight) - this.f546j) - this.K) + i3 : paddingLeft + this.K + i3;
                }
                iMax = (width - paddingLeft) - paddingRight;
            }
            r(iMax);
            this.f547k = !g1.b(x.this) ? (((width - paddingRight) - this.f546j) - this.K) + i3 : paddingLeft + this.K + i3;
        }
    }

    public static class e extends View.BaseSavedState {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f631f;

        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public e[] newArray(int i3) {
                return new e[i3];
            }
        }

        public e(Parcel parcel) {
            super(parcel);
            this.f631f = parcel.readByte() != 0;
        }

        public e(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeByte(this.f631f ? (byte) 1 : (byte) 0);
        }
    }

    public interface f {
        boolean c();

        void d(int i3);

        void dismiss();

        int e();

        void f(int i3, int i5);

        int g();

        Drawable i();

        CharSequence j();

        void l(CharSequence charSequence);

        void m(Drawable drawable);

        void n(int i3);

        void o(ListAdapter listAdapter);

        void p(int i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x(Context context, AttributeSet attributeSet, int i3) throws Throwable {
        Exception e5;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i3);
        this.f622m = new Rect();
        u0.a(this, getContext());
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, v2.e.f4099z, i3, 0);
        this.f617f = new androidx.appcompat.widget.e(this);
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            this.g = new h.c(context, resourceId);
        } else {
            this.g = context;
        }
        TypedArray typedArray = null;
        int i5 = -1;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f616n, i3, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(0)) {
                        i5 = typedArrayObtainStyledAttributes.getInt(0, 0);
                    }
                } catch (Exception e6) {
                    e5 = e6;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e5);
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    if (i5 != 0) {
                    }
                    textArray = typedArrayObtainStyledAttributes2.getTextArray(0);
                    if (textArray != null) {
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                    this.f620j = true;
                    spinnerAdapter = this.f619i;
                    if (spinnerAdapter != null) {
                    }
                    this.f617f.d(attributeSet, i3);
                }
            } catch (Throwable th) {
                th = th;
                typedArray = typedArrayObtainStyledAttributes;
                if (typedArray != null) {
                    typedArray.recycle();
                }
                throw th;
            }
        } catch (Exception e7) {
            e5 = e7;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray != null) {
            }
            throw th;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i5 != 0) {
            b bVar = new b();
            this.f621k = bVar;
            bVar.l(typedArrayObtainStyledAttributes2.getString(2));
        } else if (i5 == 1) {
            d dVar = new d(this.g, attributeSet, i3);
            z0 z0VarQ = z0.q(this.g, attributeSet, v2.e.f4099z, i3, 0);
            this.l = z0VarQ.k(3, -2);
            dVar.D.setBackgroundDrawable(z0VarQ.g(1));
            dVar.H = typedArrayObtainStyledAttributes2.getString(2);
            z0VarQ.f650b.recycle();
            this.f621k = dVar;
            this.f618h = new w(this, this, dVar);
        }
        textArray = typedArrayObtainStyledAttributes2.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.magicalstory.game2048.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.f620j = true;
        spinnerAdapter = this.f619i;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f619i = null;
        }
        this.f617f.d(attributeSet, i3);
    }

    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i3 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.f622m);
        Rect rect = this.f622m;
        return iMax2 + rect.left + rect.right;
    }

    public void b() {
        this.f621k.f(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        f fVar = this.f621k;
        return fVar != null ? fVar.e() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        f fVar = this.f621k;
        return fVar != null ? fVar.g() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f621k != null ? this.l : super.getDropDownWidth();
    }

    public final f getInternalPopup() {
        return this.f621k;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        f fVar = this.f621k;
        return fVar != null ? fVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.g;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        f fVar = this.f621k;
        return fVar != null ? fVar.j() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            return eVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            return eVar.c();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f fVar = this.f621k;
        if (fVar == null || !fVar.c()) {
            return;
        }
        this.f621k.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i3, int i5) {
        super.onMeasure(i3, i5);
        if (this.f621k == null || View.MeasureSpec.getMode(i3) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i3)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        e eVar = (e) parcelable;
        super.onRestoreInstanceState(eVar.getSuperState());
        if (!eVar.f631f || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new a());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        e eVar = new e(super.onSaveInstanceState());
        f fVar = this.f621k;
        eVar.f631f = fVar != null && fVar.c();
        return eVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        j0 j0Var = this.f618h;
        if (j0Var == null || !j0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        f fVar = this.f621k;
        if (fVar == null) {
            return super.performClick();
        }
        if (fVar.c()) {
            return true;
        }
        b();
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f620j) {
            this.f619i = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f621k != null) {
            Context context = this.g;
            if (context == null) {
                context = getContext();
            }
            this.f621k.o(new c(spinnerAdapter, context.getTheme()));
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            eVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            eVar.f(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i3) {
        f fVar = this.f621k;
        if (fVar == null) {
            super.setDropDownHorizontalOffset(i3);
        } else {
            fVar.p(i3);
            this.f621k.d(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i3) {
        f fVar = this.f621k;
        if (fVar != null) {
            fVar.n(i3);
        } else {
            super.setDropDownVerticalOffset(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i3) {
        if (this.f621k != null) {
            this.l = i3;
        } else {
            super.setDropDownWidth(i3);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        f fVar = this.f621k;
        if (fVar != null) {
            fVar.m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i3) {
        setPopupBackgroundDrawable(e.a.b(getPopupContext(), i3));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        f fVar = this.f621k;
        if (fVar != null) {
            fVar.l(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            eVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.e eVar = this.f617f;
        if (eVar != null) {
            eVar.i(mode);
        }
    }
}
