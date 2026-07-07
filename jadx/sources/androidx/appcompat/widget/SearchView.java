package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.AutoCompleteTextView;
import android.widget.ImageView;
import android.widget.TextView;
import com.magicalstory.game2048.R;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends k0 implements h.b {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final n f334r0;
    public final ImageView A;
    public final ImageView B;
    public final View C;
    public p D;
    public Rect E;
    public Rect F;
    public int[] G;
    public int[] H;
    public final ImageView I;
    public final Drawable J;
    public final int K;
    public final int L;
    public final Intent M;
    public final Intent N;
    public final CharSequence O;
    public l P;
    public k Q;
    public View.OnFocusChangeListener R;
    public m S;
    public View.OnClickListener T;
    public boolean U;
    public boolean V;
    public k0.a W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f335a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public CharSequence f336b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f337c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f338d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f339e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f340f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public CharSequence f341g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public CharSequence f342h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f343i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f344j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public SearchableInfo f345k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public Bundle f346l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final Runnable f347m0;
    public Runnable n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final WeakHashMap<String, Drawable.ConstantState> f348o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public View.OnKeyListener f349p0;
    public TextWatcher q0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final SearchAutoComplete f350u;
    public final View v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final View f351w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final View f352x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final ImageView f353y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ImageView f354z;

    public static class SearchAutoComplete extends androidx.appcompat.widget.d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f355i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public SearchView f356j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f357k;
        public final Runnable l;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SearchAutoComplete searchAutoComplete = SearchAutoComplete.this;
                if (searchAutoComplete.f357k) {
                    ((InputMethodManager) searchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchAutoComplete, 0);
                    searchAutoComplete.f357k = false;
                }
            }
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            super(context, attributeSet, R.attr.autoCompleteTextViewStyle);
            this.l = new a();
            this.f355i = getThreshold();
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i3 = configuration.screenWidthDp;
            int i5 = configuration.screenHeightDp;
            if (i3 >= 960 && i5 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i3 < 600) {
                return (i3 < 640 || i5 < 480) ? 160 : 192;
            }
            return 192;
        }

        public void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                setInputMethodMode(1);
                if (enoughToFilter()) {
                    showDropDown();
                    return;
                }
                return;
            }
            n nVar = SearchView.f334r0;
            Objects.requireNonNull(nVar);
            n.a();
            Method method = nVar.c;
            if (method != null) {
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f355i <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.d, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f357k) {
                removeCallbacks(this.l);
                post(this.l);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z4, int i3, Rect rect) {
            super.onFocusChanged(z4, i3, rect);
            SearchView searchView = this.f356j;
            searchView.A(searchView.V);
            searchView.post(searchView.f347m0);
            if (searchView.f350u.hasFocus()) {
                searchView.n();
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i3, KeyEvent keyEvent) {
            if (i3 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f356j.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i3, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z4) {
            super.onWindowFocusChanged(z4);
            if (z4 && this.f356j.hasFocus() && getVisibility() == 0) {
                this.f357k = true;
                Context context = getContext();
                n nVar = SearchView.f334r0;
                if (context.getResources().getConfiguration().orientation == 2) {
                    a();
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z4) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            if (!z4) {
                this.f357k = false;
                removeCallbacks(this.l);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f357k = true;
                    return;
                }
                this.f357k = false;
                removeCallbacks(this.l);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f356j = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i3) {
            super.setThreshold(i3);
            this.f355i = i3;
        }
    }

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i3, int i5, int i6) {
            SearchView searchView = SearchView.this;
            Editable text = searchView.f350u.getText();
            searchView.f342h0 = text;
            boolean z4 = !TextUtils.isEmpty(text);
            searchView.z(z4);
            searchView.B(!z4);
            searchView.v();
            searchView.y();
            if (searchView.P != null && !TextUtils.equals(charSequence, searchView.f341g0)) {
                searchView.P.a(charSequence.toString());
            }
            searchView.f341g0 = charSequence.toString();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SearchView.this.w();
        }
    }

    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.a aVar = SearchView.this.W;
            if (aVar instanceof t0) {
                aVar.b(null);
            }
        }
    }

    public class d implements View.OnFocusChangeListener {
        public d() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z4) {
            SearchView searchView = SearchView.this;
            View.OnFocusChangeListener onFocusChangeListener = searchView.R;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(searchView, z4);
            }
        }
    }

    public class e implements View.OnLayoutChangeListener {
        public e() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            SearchView searchView = SearchView.this;
            if (searchView.C.getWidth() > 1) {
                Resources resources = searchView.getContext().getResources();
                int paddingLeft = searchView.f351w.getPaddingLeft();
                Rect rect = new Rect();
                boolean zB = g1.b(searchView);
                int dimensionPixelSize = searchView.U ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                searchView.f350u.getDropDownBackground().getPadding(rect);
                searchView.f350u.setDropDownHorizontalOffset(zB ? -rect.left : paddingLeft - (rect.left + dimensionPixelSize));
                searchView.f350u.setDropDownWidth((((searchView.C.getWidth() + rect.left) + rect.right) + dimensionPixelSize) - paddingLeft);
            }
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SearchView searchView = SearchView.this;
            if (view == searchView.f353y) {
                searchView.t();
                return;
            }
            if (view == searchView.A) {
                searchView.p();
                return;
            }
            if (view == searchView.f354z) {
                searchView.u();
                return;
            }
            if (view != searchView.B) {
                if (view == searchView.f350u) {
                    searchView.n();
                    return;
                }
                return;
            }
            SearchableInfo searchableInfo = searchView.f345k0;
            if (searchableInfo == null) {
                return;
            }
            try {
                if (!searchableInfo.getVoiceSearchLaunchWebSearch()) {
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m(searchView.N, searchableInfo));
                    }
                } else {
                    Intent intent = new Intent(searchView.M);
                    ComponentName searchActivity = searchableInfo.getSearchActivity();
                    intent.putExtra("calling_package", searchActivity == null ? null : searchActivity.flattenToShortString());
                    searchView.getContext().startActivity(intent);
                }
            } catch (ActivityNotFoundException unused) {
                Log.w("SearchView", "Could not find voice search activity");
            }
        }
    }

    public class g implements View.OnKeyListener {
        public g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i3, KeyEvent keyEvent) {
            SearchView searchView = SearchView.this;
            if (searchView.f345k0 == null) {
                return false;
            }
            if (!searchView.f350u.isPopupShowing() || SearchView.this.f350u.getListSelection() == -1) {
                if ((TextUtils.getTrimmedLength(SearchView.this.f350u.getText()) == 0) || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i3 != 66) {
                    return false;
                }
                view.cancelLongPress();
                SearchView searchView2 = SearchView.this;
                searchView2.o(0, null, searchView2.f350u.getText().toString());
                return true;
            }
            SearchView searchView3 = SearchView.this;
            if (searchView3.f345k0 == null || searchView3.W == null || keyEvent.getAction() != 0 || !keyEvent.hasNoModifiers()) {
                return false;
            }
            if (i3 == 66 || i3 == 84 || i3 == 61) {
                return searchView3.q(searchView3.f350u.getListSelection());
            }
            if (i3 != 21 && i3 != 22) {
                if (i3 != 19) {
                    return false;
                }
                searchView3.f350u.getListSelection();
                return false;
            }
            searchView3.f350u.setSelection(i3 == 21 ? 0 : searchView3.f350u.length());
            searchView3.f350u.setListSelection(0);
            searchView3.f350u.clearListSelection();
            searchView3.f350u.a();
            return true;
        }
    }

    public class h implements TextView.OnEditorActionListener {
        public h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
            SearchView.this.u();
            return true;
        }
    }

    public class i implements AdapterView.OnItemClickListener {
        public i() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
            SearchView.this.q(i3);
        }
    }

    public class j implements AdapterView.OnItemSelectedListener {
        public j() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i3, long j3) {
            SearchView.this.r(i3);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    public interface k {
        boolean a();
    }

    public interface l {
        boolean a(String str);

        boolean b(String str);
    }

    public interface m {
        boolean a(int i3);

        boolean b(int i3);
    }

    public static class n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Method f369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f370b;
        public Method c;

        @SuppressLint({"DiscouragedPrivateApi", "SoonBlockedPrivateApi"})
        public n() {
            this.f369a = null;
            this.f370b = null;
            this.c = null;
            a();
            try {
                Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", new Class[0]);
                this.f369a = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            try {
                Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", new Class[0]);
                this.f370b = declaredMethod2;
                declaredMethod2.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            try {
                Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", Boolean.TYPE);
                this.c = method;
                method.setAccessible(true);
            } catch (NoSuchMethodException unused3) {
            }
        }

        public static void a() {
            if (Build.VERSION.SDK_INT >= 29) {
                throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
            }
        }
    }

    public static class o extends l0.a {
        public static final Parcelable.Creator<o> CREATOR = new a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f371h;

        public class a implements Parcelable.ClassLoaderCreator<o> {
            @Override // android.os.Parcelable.Creator
            public Object createFromParcel(Parcel parcel) {
                return new o(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public Object[] newArray(int i3) {
                return new o[i3];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public o createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new o(parcel, classLoader);
            }
        }

        public o(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f371h = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public o(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            StringBuilder sbL = androidx.activity.result.a.l("SearchView.SavedState{");
            sbL.append(Integer.toHexString(System.identityHashCode(this)));
            sbL.append(" isIconified=");
            sbL.append(this.f371h);
            sbL.append("}");
            return sbL.toString();
        }

        @Override // l0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i3) {
            parcel.writeParcelable(this.f3359f, i3);
            parcel.writeValue(Boolean.valueOf(this.f371h));
        }
    }

    public static class p extends TouchDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f372a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Rect f373b;
        public final Rect c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Rect f374d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f375e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f376f;

        public p(Rect rect, Rect rect2, View view) {
            super(rect, view);
            this.f375e = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
            this.f373b = new Rect();
            this.f374d = new Rect();
            this.c = new Rect();
            a(rect, rect2);
            this.f372a = view;
        }

        public void a(Rect rect, Rect rect2) {
            this.f373b.set(rect);
            this.f374d.set(rect);
            Rect rect3 = this.f374d;
            int i3 = this.f375e;
            rect3.inset(-i3, -i3);
            this.c.set(rect2);
        }

        @Override // android.view.TouchDelegate
        public boolean onTouchEvent(MotionEvent motionEvent) {
            boolean z4;
            float width;
            int height;
            boolean z5;
            int x4 = (int) motionEvent.getX();
            int y4 = (int) motionEvent.getY();
            int action = motionEvent.getAction();
            boolean z6 = true;
            if (action != 0) {
                if (action == 1 || action == 2) {
                    z5 = this.f376f;
                    if (z5 && !this.f374d.contains(x4, y4)) {
                        z6 = z5;
                        z4 = false;
                    }
                } else {
                    if (action == 3) {
                        z5 = this.f376f;
                        this.f376f = false;
                    }
                    z4 = true;
                    z6 = false;
                }
                z6 = z5;
                z4 = true;
            } else {
                if (this.f373b.contains(x4, y4)) {
                    this.f376f = true;
                    z4 = true;
                }
                z4 = true;
                z6 = false;
            }
            if (!z6) {
                return false;
            }
            if (!z4 || this.c.contains(x4, y4)) {
                Rect rect = this.c;
                width = x4 - rect.left;
                height = y4 - rect.top;
            } else {
                width = this.f372a.getWidth() / 2;
                height = this.f372a.getHeight() / 2;
            }
            motionEvent.setLocation(width, height);
            return this.f372a.dispatchTouchEvent(motionEvent);
        }
    }

    static {
        f334r0 = Build.VERSION.SDK_INT < 29 ? new n() : null;
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.searchViewStyle);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.E = new Rect();
        this.F = new Rect();
        this.G = new int[2];
        this.H = new int[2];
        this.f347m0 = new b();
        this.n0 = new c();
        this.f348o0 = new WeakHashMap<>();
        f fVar = new f();
        this.f349p0 = new g();
        h hVar = new h();
        i iVar = new i();
        j jVar = new j();
        this.q0 = new a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, v2.e.f4098y, i3, 0);
        z0 z0Var = new z0(context, typedArrayObtainStyledAttributes);
        LayoutInflater.from(context).inflate(z0Var.l(9, R.layout.abc_search_view), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.search_src_text);
        this.f350u = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.v = findViewById(R.id.search_edit_frame);
        View viewFindViewById = findViewById(R.id.search_plate);
        this.f351w = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.submit_area);
        this.f352x = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.search_button);
        this.f353y = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.search_go_btn);
        this.f354z = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.search_close_btn);
        this.A = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.search_voice_btn);
        this.B = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.search_mag_icon);
        this.I = imageView5;
        Drawable drawableG = z0Var.g(10);
        WeakHashMap<View, g0.q> weakHashMap = g0.o.f2931a;
        viewFindViewById.setBackground(drawableG);
        viewFindViewById2.setBackground(z0Var.g(14));
        imageView.setImageDrawable(z0Var.g(13));
        imageView2.setImageDrawable(z0Var.g(7));
        imageView3.setImageDrawable(z0Var.g(4));
        imageView4.setImageDrawable(z0Var.g(16));
        imageView5.setImageDrawable(z0Var.g(13));
        this.J = z0Var.g(12);
        c1.a(imageView, getResources().getString(R.string.abc_searchview_description_search));
        this.K = z0Var.l(15, R.layout.abc_search_dropdown_item_icons_2line);
        this.L = z0Var.l(5, 0);
        imageView.setOnClickListener(fVar);
        imageView3.setOnClickListener(fVar);
        imageView2.setOnClickListener(fVar);
        imageView4.setOnClickListener(fVar);
        searchAutoComplete.setOnClickListener(fVar);
        searchAutoComplete.addTextChangedListener(this.q0);
        searchAutoComplete.setOnEditorActionListener(hVar);
        searchAutoComplete.setOnItemClickListener(iVar);
        searchAutoComplete.setOnItemSelectedListener(jVar);
        searchAutoComplete.setOnKeyListener(this.f349p0);
        searchAutoComplete.setOnFocusChangeListener(new d());
        setIconifiedByDefault(z0Var.a(8, true));
        int iF = z0Var.f(1, -1);
        if (iF != -1) {
            setMaxWidth(iF);
        }
        this.O = z0Var.n(6);
        this.f336b0 = z0Var.n(11);
        int iJ = z0Var.j(3, -1);
        if (iJ != -1) {
            setImeOptions(iJ);
        }
        int iJ2 = z0Var.j(2, -1);
        if (iJ2 != -1) {
            setInputType(iJ2);
        }
        setFocusable(z0Var.a(0, true));
        typedArrayObtainStyledAttributes.recycle();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.M = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.N = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.C = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new e());
        }
        A(this.U);
        x();
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_height);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.abc_search_view_preferred_width);
    }

    private void setQuery(CharSequence charSequence) {
        this.f350u.setText(charSequence);
        this.f350u.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    public final void A(boolean z4) {
        this.V = z4;
        int i3 = z4 ? 0 : 8;
        boolean z5 = !TextUtils.isEmpty(this.f350u.getText());
        this.f353y.setVisibility(i3);
        z(z5);
        this.v.setVisibility(z4 ? 8 : 0);
        this.I.setVisibility((this.I.getDrawable() == null || this.U) ? 8 : 0);
        v();
        B(!z5);
        y();
    }

    public final void B(boolean z4) {
        int i3 = 8;
        if (this.f340f0 && !this.V && z4) {
            this.f354z.setVisibility(8);
            i3 = 0;
        }
        this.B.setVisibility(i3);
    }

    @Override // h.b
    public void c() {
        if (this.f343i0) {
            return;
        }
        this.f343i0 = true;
        int imeOptions = this.f350u.getImeOptions();
        this.f344j0 = imeOptions;
        this.f350u.setImeOptions(imeOptions | 33554432);
        this.f350u.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f338d0 = true;
        super.clearFocus();
        this.f350u.clearFocus();
        this.f350u.setImeVisibility(false);
        this.f338d0 = false;
    }

    @Override // h.b
    public void e() {
        this.f350u.setText("");
        SearchAutoComplete searchAutoComplete = this.f350u;
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f342h0 = "";
        clearFocus();
        A(true);
        this.f350u.setImeOptions(this.f344j0);
        this.f343i0 = false;
    }

    public int getImeOptions() {
        return this.f350u.getImeOptions();
    }

    public int getInputType() {
        return this.f350u.getInputType();
    }

    public int getMaxWidth() {
        return this.f339e0;
    }

    public CharSequence getQuery() {
        return this.f350u.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f336b0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f345k0;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.O : getContext().getText(this.f345k0.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.L;
    }

    public int getSuggestionRowLayout() {
        return this.K;
    }

    public k0.a getSuggestionsAdapter() {
        return this.W;
    }

    public final Intent l(String str, Uri uri, String str2, String str3, int i3, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f342h0);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f346l0;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i3 != 0) {
            intent.putExtra("action_key", i3);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f345k0.getSearchActivity());
        return intent;
    }

    public final Intent m(Intent intent, SearchableInfo searchableInfo) {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f346l0;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public void n() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f350u.refreshAutoCompleteResults();
            return;
        }
        n nVar = f334r0;
        SearchAutoComplete searchAutoComplete = this.f350u;
        Objects.requireNonNull(nVar);
        n.a();
        Method method = nVar.f369a;
        if (method != null) {
            try {
                method.invoke(searchAutoComplete, new Object[0]);
            } catch (Exception unused) {
            }
        }
        n nVar2 = f334r0;
        SearchAutoComplete searchAutoComplete2 = this.f350u;
        Objects.requireNonNull(nVar2);
        n.a();
        Method method2 = nVar2.f370b;
        if (method2 != null) {
            try {
                method2.invoke(searchAutoComplete2, new Object[0]);
            } catch (Exception unused2) {
            }
        }
    }

    public void o(int i3, String str, String str2) {
        getContext().startActivity(l("android.intent.action.SEARCH", null, null, str2, i3, null));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f347m0);
        post(this.n0);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.k0, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i5, int i6, int i7) {
        super.onLayout(z4, i3, i5, i6, i7);
        if (z4) {
            SearchAutoComplete searchAutoComplete = this.f350u;
            Rect rect = this.E;
            searchAutoComplete.getLocationInWindow(this.G);
            getLocationInWindow(this.H);
            int[] iArr = this.G;
            int i8 = iArr[1];
            int[] iArr2 = this.H;
            int i9 = i8 - iArr2[1];
            int i10 = iArr[0] - iArr2[0];
            rect.set(i10, i9, searchAutoComplete.getWidth() + i10, searchAutoComplete.getHeight() + i9);
            Rect rect2 = this.F;
            Rect rect3 = this.E;
            rect2.set(rect3.left, 0, rect3.right, i7 - i5);
            p pVar = this.D;
            if (pVar != null) {
                pVar.a(this.F, this.E);
                return;
            }
            p pVar2 = new p(this.F, this.E, this.f350u);
            this.D = pVar2;
            setTouchDelegate(pVar2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    @Override // androidx.appcompat.widget.k0, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i3, int i5) {
        int preferredWidth;
        int mode;
        if (this.V) {
            super.onMeasure(i3, i5);
            return;
        }
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 != Integer.MIN_VALUE) {
            if (mode2 == 0) {
                size = this.f339e0;
                if (size <= 0) {
                    size = getPreferredWidth();
                }
            } else if (mode2 == 1073741824 && (preferredWidth = this.f339e0) > 0) {
            }
            mode = View.MeasureSpec.getMode(i5);
            int size2 = View.MeasureSpec.getSize(i5);
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(getPreferredHeight(), size2);
            } else if (mode == 0) {
                size2 = getPreferredHeight();
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        }
        preferredWidth = this.f339e0;
        if (preferredWidth <= 0) {
            preferredWidth = getPreferredWidth();
        }
        size = Math.min(preferredWidth, size);
        mode = View.MeasureSpec.getMode(i5);
        int size22 = View.MeasureSpec.getSize(i5);
        if (mode != Integer.MIN_VALUE) {
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size22, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof o)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        o oVar = (o) parcelable;
        super.onRestoreInstanceState(oVar.f3359f);
        A(oVar.f371h);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        o oVar = new o(super.onSaveInstanceState());
        oVar.f371h = this.V;
        return oVar;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        post(this.f347m0);
    }

    public void p() {
        if (!TextUtils.isEmpty(this.f350u.getText())) {
            this.f350u.setText("");
            this.f350u.requestFocus();
            this.f350u.setImeVisibility(true);
        } else if (this.U) {
            k kVar = this.Q;
            if (kVar == null || !kVar.a()) {
                clearFocus();
                A(true);
            }
        }
    }

    public boolean q(int i3) {
        int position;
        String strH;
        m mVar = this.S;
        if (mVar != null && mVar.b(i3)) {
            return false;
        }
        Cursor cursor = this.W.f3295h;
        if (cursor != null && cursor.moveToPosition(i3)) {
            Intent intentL = null;
            try {
                int i5 = t0.D;
                String strH2 = t0.h(cursor, cursor.getColumnIndex("suggest_intent_action"));
                if (strH2 == null) {
                    strH2 = this.f345k0.getSuggestIntentAction();
                }
                if (strH2 == null) {
                    strH2 = "android.intent.action.SEARCH";
                }
                String str = strH2;
                String strH3 = t0.h(cursor, cursor.getColumnIndex("suggest_intent_data"));
                if (strH3 == null) {
                    strH3 = this.f345k0.getSuggestIntentData();
                }
                if (strH3 != null && (strH = t0.h(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                    strH3 = strH3 + "/" + Uri.encode(strH);
                }
                intentL = l(str, strH3 == null ? null : Uri.parse(strH3), t0.h(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), t0.h(cursor, cursor.getColumnIndex("suggest_intent_query")), 0, null);
            } catch (RuntimeException e5) {
                try {
                    position = cursor.getPosition();
                } catch (RuntimeException unused) {
                    position = -1;
                }
                Log.w("SearchView", "Search suggestions cursor at row " + position + " returned exception.", e5);
            }
            if (intentL != null) {
                try {
                    getContext().startActivity(intentL);
                } catch (RuntimeException e6) {
                    Log.e("SearchView", "Failed launch activity: " + intentL, e6);
                }
            }
        }
        this.f350u.setImeVisibility(false);
        this.f350u.dismissDropDown();
        return true;
    }

    public boolean r(int i3) {
        CharSequence charSequenceC;
        m mVar = this.S;
        if (mVar != null && mVar.a(i3)) {
            return false;
        }
        Editable text = this.f350u.getText();
        Cursor cursor = this.W.f3295h;
        if (cursor == null) {
            return true;
        }
        if (!cursor.moveToPosition(i3) || (charSequenceC = this.W.c(cursor)) == null) {
            setQuery(text);
            return true;
        }
        setQuery(charSequenceC);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i3, Rect rect) {
        if (this.f338d0 || !isFocusable()) {
            return false;
        }
        if (this.V) {
            return super.requestFocus(i3, rect);
        }
        boolean zRequestFocus = this.f350u.requestFocus(i3, rect);
        if (zRequestFocus) {
            A(false);
        }
        return zRequestFocus;
    }

    public void s(CharSequence charSequence) {
        setQuery(charSequence);
    }

    public void setAppSearchData(Bundle bundle) {
        this.f346l0 = bundle;
    }

    public void setIconified(boolean z4) {
        if (z4) {
            p();
        } else {
            t();
        }
    }

    public void setIconifiedByDefault(boolean z4) {
        if (this.U == z4) {
            return;
        }
        this.U = z4;
        A(z4);
        x();
    }

    public void setImeOptions(int i3) {
        this.f350u.setImeOptions(i3);
    }

    public void setInputType(int i3) {
        this.f350u.setInputType(i3);
    }

    public void setMaxWidth(int i3) {
        this.f339e0 = i3;
        requestLayout();
    }

    public void setOnCloseListener(k kVar) {
        this.Q = kVar;
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.R = onFocusChangeListener;
    }

    public void setOnQueryTextListener(l lVar) {
        this.P = lVar;
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.T = onClickListener;
    }

    public void setOnSuggestionListener(m mVar) {
        this.S = mVar;
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f336b0 = charSequence;
        x();
    }

    public void setQueryRefinementEnabled(boolean z4) {
        this.f337c0 = z4;
        k0.a aVar = this.W;
        if (aVar instanceof t0) {
            ((t0) aVar).v = z4 ? 2 : 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSearchableInfo(SearchableInfo searchableInfo) {
        this.f345k0 = searchableInfo;
        boolean z4 = true;
        Intent intent = null;
        if (searchableInfo != null) {
            this.f350u.setThreshold(searchableInfo.getSuggestThreshold());
            this.f350u.setImeOptions(this.f345k0.getImeOptions());
            int inputType = this.f345k0.getInputType();
            if ((inputType & 15) == 1) {
                inputType &= -65537;
                if (this.f345k0.getSuggestAuthority() != null) {
                    inputType = inputType | 65536 | 524288;
                }
            }
            this.f350u.setInputType(inputType);
            k0.a aVar = this.W;
            if (aVar != null) {
                aVar.b(null);
            }
            if (this.f345k0.getSuggestAuthority() != null) {
                t0 t0Var = new t0(getContext(), this, this.f345k0, this.f348o0);
                this.W = t0Var;
                this.f350u.setAdapter(t0Var);
                ((t0) this.W).v = this.f337c0 ? 2 : 1;
            }
            x();
        }
        SearchableInfo searchableInfo2 = this.f345k0;
        if (searchableInfo2 == null || !searchableInfo2.getVoiceSearchEnabled()) {
            z4 = false;
        } else {
            if (this.f345k0.getVoiceSearchLaunchWebSearch()) {
                intent = this.M;
            } else if (this.f345k0.getVoiceSearchLaunchRecognizer()) {
                intent = this.N;
            }
            if (intent == null || getContext().getPackageManager().resolveActivity(intent, 65536) == null) {
            }
        }
        this.f340f0 = z4;
        if (z4) {
            this.f350u.setPrivateImeOptions("nm");
        }
        A(this.V);
    }

    public void setSubmitButtonEnabled(boolean z4) {
        this.f335a0 = z4;
        A(this.V);
    }

    public void setSuggestionsAdapter(k0.a aVar) {
        this.W = aVar;
        this.f350u.setAdapter(aVar);
    }

    public void t() {
        A(false);
        this.f350u.requestFocus();
        this.f350u.setImeVisibility(true);
        View.OnClickListener onClickListener = this.T;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void u() {
        Editable text = this.f350u.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        l lVar = this.P;
        if (lVar == null || !lVar.b(text.toString())) {
            if (this.f345k0 != null) {
                o(0, null, text.toString());
            }
            this.f350u.setImeVisibility(false);
            this.f350u.dismissDropDown();
        }
    }

    public final void v() {
        boolean z4 = true;
        boolean z5 = !TextUtils.isEmpty(this.f350u.getText());
        if (!z5 && (!this.U || this.f343i0)) {
            z4 = false;
        }
        this.A.setVisibility(z4 ? 0 : 8);
        Drawable drawable = this.A.getDrawable();
        if (drawable != null) {
            drawable.setState(z5 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void w() {
        int[] iArr = this.f350u.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f351w.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f352x.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void x() {
        CharSequence queryHint = getQueryHint();
        SearchAutoComplete searchAutoComplete = this.f350u;
        CharSequence charSequence = queryHint;
        if (queryHint == null) {
            charSequence = "";
        }
        CharSequence charSequence2 = charSequence;
        if (this.U) {
            charSequence2 = charSequence;
            if (this.J != null) {
                int textSize = (int) (((double) searchAutoComplete.getTextSize()) * 1.25d);
                this.J.setBounds(0, 0, textSize, textSize);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
                spannableStringBuilder.setSpan(new ImageSpan(this.J), 1, 2, 33);
                spannableStringBuilder.append(charSequence);
                charSequence2 = spannableStringBuilder;
            }
        }
        searchAutoComplete.setHint(charSequence2);
    }

    public final void y() {
        int i3 = 0;
        if (!((this.f335a0 || this.f340f0) && !this.V) || (this.f354z.getVisibility() != 0 && this.B.getVisibility() != 0)) {
            i3 = 8;
        }
        this.f352x.setVisibility(i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(boolean z4) {
        boolean z5 = this.f335a0;
        int i3 = 0;
        if (z5) {
            if (!((z5 || this.f340f0) && !this.V) || !hasFocus() || (!z4 && this.f340f0)) {
            }
        } else {
            i3 = 8;
        }
        this.f354z.setVisibility(i3);
    }
}
