package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.z0;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements j.a, AbsListView.SelectionBoundsAdjuster {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f154f;
    public ImageView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RadioButton f155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CheckBox f157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public TextView f158k;
    public ImageView l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ImageView f159m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f160n;
    public Drawable o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f161p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Context f162q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f163r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f164s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LayoutInflater f165u;
    public boolean v;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        z0 z0VarQ = z0.q(getContext(), attributeSet, v2.e.v, R.attr.listMenuViewStyle, 0);
        this.o = z0VarQ.g(5);
        this.f161p = z0VarQ.l(1, -1);
        this.f163r = z0VarQ.a(7, false);
        this.f162q = context;
        this.f164s = z0VarQ.g(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.t = typedArrayObtainStyledAttributes.hasValue(0);
        z0VarQ.f650b.recycle();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f165u == null) {
            this.f165u = LayoutInflater.from(getContext());
        }
        return this.f165u;
    }

    private void setSubMenuArrowVisible(boolean z4) {
        ImageView imageView = this.l;
        if (imageView != null) {
            imageView.setVisibility(z4 ? 0 : 8);
        }
    }

    public final void a() {
        CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
        this.f157j = checkBox;
        LinearLayout linearLayout = this.f160n;
        if (linearLayout != null) {
            linearLayout.addView(checkBox, -1);
        } else {
            addView(checkBox, -1);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f159m;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f159m.getLayoutParams();
        rect.top = this.f159m.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    public final void b() {
        RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
        this.f155h = radioButton;
        LinearLayout linearLayout = this.f160n;
        if (linearLayout != null) {
            linearLayout.addView(radioButton, -1);
        } else {
            addView(radioButton, -1);
        }
    }

    @Override // androidx.appcompat.view.menu.j.a
    public void d(g gVar, int i3) {
        int i5;
        String string;
        this.f154f = gVar;
        setVisibility(gVar.isVisible() ? 0 : 8);
        setTitle(gVar.f231e);
        setCheckable(gVar.isCheckable());
        boolean zM = gVar.m();
        gVar.e();
        int i6 = (zM && this.f154f.m()) ? 0 : 8;
        if (i6 == 0) {
            TextView textView = this.f158k;
            g gVar2 = this.f154f;
            char cE = gVar2.e();
            if (cE == 0) {
                string = "";
            } else {
                Resources resources = gVar2.f238n.f208a.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(gVar2.f238n.f208a).hasPermanentMenuKey()) {
                    sb.append(resources.getString(R.string.abc_prepend_shortcut_label));
                }
                int i7 = gVar2.f238n.n() ? gVar2.f236k : gVar2.f234i;
                g.c(sb, i7, 65536, resources.getString(R.string.abc_menu_meta_shortcut_label));
                g.c(sb, i7, 4096, resources.getString(R.string.abc_menu_ctrl_shortcut_label));
                g.c(sb, i7, 2, resources.getString(R.string.abc_menu_alt_shortcut_label));
                g.c(sb, i7, 1, resources.getString(R.string.abc_menu_shift_shortcut_label));
                g.c(sb, i7, 4, resources.getString(R.string.abc_menu_sym_shortcut_label));
                g.c(sb, i7, 8, resources.getString(R.string.abc_menu_function_shortcut_label));
                if (cE == '\b') {
                    i5 = R.string.abc_menu_delete_shortcut_label;
                } else if (cE == '\n') {
                    i5 = R.string.abc_menu_enter_shortcut_label;
                } else if (cE != ' ') {
                    sb.append(cE);
                    string = sb.toString();
                } else {
                    i5 = R.string.abc_menu_space_shortcut_label;
                }
                sb.append(resources.getString(i5));
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f158k.getVisibility() != i6) {
            this.f158k.setVisibility(i6);
        }
        setIcon(gVar.getIcon());
        setEnabled(gVar.isEnabled());
        setSubMenuArrowVisible(gVar.hasSubMenu());
        setContentDescription(gVar.f240q);
    }

    @Override // androidx.appcompat.view.menu.j.a
    public g getItemData() {
        return this.f154f;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        Drawable drawable = this.o;
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        setBackground(drawable);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f156i = textView;
        int i3 = this.f161p;
        if (i3 != -1) {
            textView.setTextAppearance(this.f162q, i3);
        }
        this.f158k = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.l = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f164s);
        }
        this.f159m = (ImageView) findViewById(R.id.group_divider);
        this.f160n = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        if (this.g != null && this.f163r) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.g.getLayoutParams();
            int i6 = layoutParams.height;
            if (i6 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i6;
            }
        }
        super.onMeasure(i3, i5);
    }

    public void setCheckable(boolean z4) {
        CompoundButton compoundButton;
        CompoundButton compoundButton2;
        if (!z4 && this.f155h == null && this.f157j == null) {
            return;
        }
        if (this.f154f.h()) {
            if (this.f155h == null) {
                b();
            }
            compoundButton = this.f155h;
            compoundButton2 = this.f157j;
        } else {
            if (this.f157j == null) {
                a();
            }
            compoundButton = this.f157j;
            compoundButton2 = this.f155h;
        }
        if (z4) {
            compoundButton.setChecked(this.f154f.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (compoundButton2 == null || compoundButton2.getVisibility() == 8) {
                return;
            }
            compoundButton2.setVisibility(8);
            return;
        }
        CheckBox checkBox = this.f157j;
        if (checkBox != null) {
            checkBox.setVisibility(8);
        }
        RadioButton radioButton = this.f155h;
        if (radioButton != null) {
            radioButton.setVisibility(8);
        }
    }

    public void setChecked(boolean z4) {
        CompoundButton compoundButton;
        if (this.f154f.h()) {
            if (this.f155h == null) {
                b();
            }
            compoundButton = this.f155h;
        } else {
            if (this.f157j == null) {
                a();
            }
            compoundButton = this.f157j;
        }
        compoundButton.setChecked(z4);
    }

    public void setForceShowIcon(boolean z4) {
        this.v = z4;
        this.f163r = z4;
    }

    public void setGroupDividerEnabled(boolean z4) {
        ImageView imageView = this.f159m;
        if (imageView != null) {
            imageView.setVisibility((this.t || !z4) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        Objects.requireNonNull(this.f154f.f238n);
        boolean z4 = this.v;
        if (z4 || this.f163r) {
            ImageView imageView = this.g;
            if (imageView == null && drawable == null && !this.f163r) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.g = imageView2;
                LinearLayout linearLayout = this.f160n;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f163r) {
                this.g.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.g;
            if (!z4) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.g.getVisibility() != 0) {
                this.g.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        int i3;
        TextView textView;
        if (charSequence != null) {
            this.f156i.setText(charSequence);
            if (this.f156i.getVisibility() == 0) {
                return;
            }
            textView = this.f156i;
            i3 = 0;
        } else {
            i3 = 8;
            if (this.f156i.getVisibility() == 8) {
                return;
            } else {
                textView = this.f156i;
            }
        }
        textView.setVisibility(i3);
    }
}
