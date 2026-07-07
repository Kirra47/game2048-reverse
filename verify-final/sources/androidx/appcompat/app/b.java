package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.widget.k0;
import androidx.core.widget.NestedScrollView;
import d.c;
import d.d;
import d.e;
import d.p;
import g0.o;
import g0.q;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class b extends p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AlertController f142h;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.b f143a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f144b;

        public a(Context context) {
            int iC = b.c(context, 0);
            this.f143a = new AlertController.b(new ContextThemeWrapper(context, b.c(context, iC)));
            this.f144b = iC;
        }

        public a(Context context, int i3) {
            this.f143a = new AlertController.b(new ContextThemeWrapper(context, b.c(context, i3)));
            this.f144b = i3;
        }

        public b a() {
            b bVar = new b(this.f143a.f127a, this.f144b);
            AlertController.b bVar2 = this.f143a;
            AlertController alertController = bVar.f142h;
            View view = bVar2.f130e;
            if (view != null) {
                alertController.G = view;
            } else {
                CharSequence charSequence = bVar2.f129d;
                if (charSequence != null) {
                    alertController.f108e = charSequence;
                    TextView textView = alertController.E;
                    if (textView != null) {
                        textView.setText(charSequence);
                    }
                }
                Drawable drawable = bVar2.c;
                if (drawable != null) {
                    alertController.C = drawable;
                    alertController.B = 0;
                    ImageView imageView = alertController.D;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                        alertController.D.setImageDrawable(drawable);
                    }
                }
            }
            CharSequence charSequence2 = bVar2.f131f;
            if (charSequence2 != null) {
                alertController.f109f = charSequence2;
                TextView textView2 = alertController.F;
                if (textView2 != null) {
                    textView2.setText(charSequence2);
                }
            }
            CharSequence charSequence3 = bVar2.g;
            if (charSequence3 != null) {
                alertController.e(-1, charSequence3, bVar2.f132h, null, null);
            }
            CharSequence charSequence4 = bVar2.f133i;
            if (charSequence4 != null) {
                alertController.e(-2, charSequence4, bVar2.f134j, null, null);
            }
            CharSequence charSequence5 = bVar2.f135k;
            if (charSequence5 != null) {
                alertController.e(-3, charSequence5, bVar2.l, null, null);
            }
            if (bVar2.f137n != null) {
                AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) bVar2.f128b.inflate(alertController.L, (ViewGroup) null);
                int i3 = bVar2.f138p ? alertController.N : alertController.O;
                ListAdapter dVar = bVar2.f137n;
                if (dVar == null) {
                    dVar = new AlertController.d(bVar2.f127a, i3, R.id.text1, null);
                }
                alertController.H = dVar;
                alertController.I = bVar2.f139q;
                if (bVar2.o != null) {
                    recycleListView.setOnItemClickListener(new androidx.appcompat.app.a(bVar2, alertController));
                }
                if (bVar2.f138p) {
                    recycleListView.setChoiceMode(1);
                }
                alertController.g = recycleListView;
            }
            Objects.requireNonNull(this.f143a);
            bVar.setCancelable(true);
            Objects.requireNonNull(this.f143a);
            bVar.setCanceledOnTouchOutside(true);
            Objects.requireNonNull(this.f143a);
            bVar.setOnCancelListener(null);
            Objects.requireNonNull(this.f143a);
            bVar.setOnDismissListener(null);
            DialogInterface.OnKeyListener onKeyListener = this.f143a.f136m;
            if (onKeyListener != null) {
                bVar.setOnKeyListener(onKeyListener);
            }
            return bVar;
        }
    }

    public b(Context context, int i3) {
        super(context, c(context, i3));
        this.f142h = new AlertController(getContext(), this, getWindow());
    }

    public static int c(Context context, int i3) {
        if (((i3 >>> 24) & 255) >= 1) {
            return i3;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x02f0 A[PHI: r3
      0x02f0: PHI (r3v7 android.view.View) = (r3v6 android.view.View), (r3v22 android.view.View) binds: [B:128:0x02ee, B:125:0x02e4] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // d.p, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        int i3;
        View view;
        View viewFindViewById;
        ListAdapter listAdapter;
        View view2;
        View viewFindViewById2;
        Button button;
        super.onCreate(bundle);
        AlertController alertController = this.f142h;
        int i5 = alertController.K;
        alertController.f106b.setContentView(alertController.J);
        View viewFindViewById3 = alertController.c.findViewById(com.magicalstory.game2048.R.id.parentPanel);
        View viewFindViewById4 = viewFindViewById3.findViewById(com.magicalstory.game2048.R.id.topPanel);
        View viewFindViewById5 = viewFindViewById3.findViewById(com.magicalstory.game2048.R.id.contentPanel);
        View viewFindViewById6 = viewFindViewById3.findViewById(com.magicalstory.game2048.R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById3.findViewById(com.magicalstory.game2048.R.id.customPanel);
        View viewInflate = alertController.f110h;
        if (viewInflate == null) {
            viewInflate = alertController.f111i != 0 ? LayoutInflater.from(alertController.f105a).inflate(alertController.f111i, viewGroup, false) : null;
        }
        boolean z4 = viewInflate != null;
        if (!z4 || !AlertController.a(viewInflate)) {
            alertController.c.setFlags(131072, 131072);
        }
        if (z4) {
            FrameLayout frameLayout = (FrameLayout) alertController.c.findViewById(com.magicalstory.game2048.R.id.custom);
            frameLayout.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
            if (alertController.f115n) {
                frameLayout.setPadding(alertController.f112j, alertController.f113k, alertController.l, alertController.f114m);
            }
            if (alertController.g != null) {
                ((LinearLayout.LayoutParams) ((k0.a) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById7 = viewGroup.findViewById(com.magicalstory.game2048.R.id.topPanel);
        View viewFindViewById8 = viewGroup.findViewById(com.magicalstory.game2048.R.id.contentPanel);
        View viewFindViewById9 = viewGroup.findViewById(com.magicalstory.game2048.R.id.buttonPanel);
        ViewGroup viewGroupD = alertController.d(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupD2 = alertController.d(viewFindViewById8, viewFindViewById5);
        ViewGroup viewGroupD3 = alertController.d(viewFindViewById9, viewFindViewById6);
        NestedScrollView nestedScrollView = (NestedScrollView) alertController.c.findViewById(com.magicalstory.game2048.R.id.scrollView);
        alertController.A = nestedScrollView;
        nestedScrollView.setFocusable(false);
        alertController.A.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupD2.findViewById(R.id.message);
        alertController.F = textView;
        if (textView != null) {
            CharSequence charSequence = alertController.f109f;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                alertController.A.removeView(alertController.F);
                if (alertController.g != null) {
                    ViewGroup viewGroup2 = (ViewGroup) alertController.A.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(alertController.A);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(alertController.g, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupD2.setVisibility(8);
                }
            }
        }
        Button button2 = (Button) viewGroupD3.findViewById(R.id.button1);
        alertController.o = button2;
        button2.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.f116p) && alertController.f118r == null) {
            alertController.o.setVisibility(8);
            i3 = 0;
        } else {
            alertController.o.setText(alertController.f116p);
            Drawable drawable = alertController.f118r;
            if (drawable != null) {
                int i6 = alertController.f107d;
                drawable.setBounds(0, 0, i6, i6);
                alertController.o.setCompoundDrawables(alertController.f118r, null, null, null);
            }
            alertController.o.setVisibility(0);
            i3 = 1;
        }
        Button button3 = (Button) viewGroupD3.findViewById(R.id.button2);
        alertController.f119s = button3;
        button3.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.t) && alertController.v == null) {
            alertController.f119s.setVisibility(8);
        } else {
            alertController.f119s.setText(alertController.t);
            Drawable drawable2 = alertController.v;
            if (drawable2 != null) {
                int i7 = alertController.f107d;
                drawable2.setBounds(0, 0, i7, i7);
                alertController.f119s.setCompoundDrawables(alertController.v, null, null, null);
            }
            alertController.f119s.setVisibility(0);
            i3 |= 2;
        }
        Button button4 = (Button) viewGroupD3.findViewById(R.id.button3);
        alertController.f121w = button4;
        button4.setOnClickListener(alertController.R);
        if (TextUtils.isEmpty(alertController.f122x) && alertController.f124z == null) {
            alertController.f121w.setVisibility(8);
            view = null;
        } else {
            alertController.f121w.setText(alertController.f122x);
            Drawable drawable3 = alertController.f124z;
            if (drawable3 != null) {
                int i8 = alertController.f107d;
                drawable3.setBounds(0, 0, i8, i8);
                view = null;
                alertController.f121w.setCompoundDrawables(alertController.f124z, null, null, null);
            } else {
                view = null;
            }
            alertController.f121w.setVisibility(0);
            i3 |= 4;
        }
        Context context = alertController.f105a;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(com.magicalstory.game2048.R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i3 == 1) {
                button = alertController.o;
            } else if (i3 == 2) {
                button = alertController.f119s;
            } else if (i3 == 4) {
                button = alertController.f121w;
            }
            alertController.b(button);
        }
        if (!(i3 != 0)) {
            viewGroupD3.setVisibility(8);
        }
        if (alertController.G != null) {
            viewGroupD.addView(alertController.G, 0, new ViewGroup.LayoutParams(-1, -2));
            alertController.c.findViewById(com.magicalstory.game2048.R.id.title_template).setVisibility(8);
        } else {
            alertController.D = (ImageView) alertController.c.findViewById(R.id.icon);
            if ((!TextUtils.isEmpty(alertController.f108e)) && alertController.P) {
                TextView textView2 = (TextView) alertController.c.findViewById(com.magicalstory.game2048.R.id.alertTitle);
                alertController.E = textView2;
                textView2.setText(alertController.f108e);
                int i9 = alertController.B;
                if (i9 != 0) {
                    alertController.D.setImageResource(i9);
                } else {
                    Drawable drawable4 = alertController.C;
                    if (drawable4 != null) {
                        alertController.D.setImageDrawable(drawable4);
                    } else {
                        alertController.E.setPadding(alertController.D.getPaddingLeft(), alertController.D.getPaddingTop(), alertController.D.getPaddingRight(), alertController.D.getPaddingBottom());
                        alertController.D.setVisibility(8);
                    }
                }
            } else {
                alertController.c.findViewById(com.magicalstory.game2048.R.id.title_template).setVisibility(8);
                alertController.D.setVisibility(8);
                viewGroupD.setVisibility(8);
            }
        }
        boolean z5 = viewGroup.getVisibility() != 8;
        int i10 = (viewGroupD == null || viewGroupD.getVisibility() == 8) ? 0 : 1;
        boolean z6 = viewGroupD3.getVisibility() != 8;
        if (!z6 && (viewFindViewById2 = viewGroupD2.findViewById(com.magicalstory.game2048.R.id.textSpacerNoButtons)) != null) {
            viewFindViewById2.setVisibility(0);
        }
        if (i10 != 0) {
            NestedScrollView nestedScrollView2 = alertController.A;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            viewFindViewById = (alertController.f109f == null && alertController.g == null) ? view : viewGroupD.findViewById(com.magicalstory.game2048.R.id.titleDividerNoCustom);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(0);
            }
        } else {
            viewFindViewById = viewGroupD2.findViewById(com.magicalstory.game2048.R.id.textSpacerNoTitle);
            if (viewFindViewById != null) {
            }
        }
        ListView listView = alertController.g;
        if (listView instanceof AlertController.RecycleListView) {
            AlertController.RecycleListView recycleListView = (AlertController.RecycleListView) listView;
            Objects.requireNonNull(recycleListView);
            if (!z6 || i10 == 0) {
                recycleListView.setPadding(recycleListView.getPaddingLeft(), i10 != 0 ? recycleListView.getPaddingTop() : recycleListView.f125f, recycleListView.getPaddingRight(), z6 ? recycleListView.getPaddingBottom() : recycleListView.g);
            }
        }
        if (!z5) {
            View view3 = alertController.g;
            if (view3 == null) {
                view3 = alertController.A;
            }
            if (view3 != null) {
                int i11 = i10 | (z6 ? 2 : 0);
                View viewFindViewById10 = alertController.c.findViewById(com.magicalstory.game2048.R.id.scrollIndicatorUp);
                View viewFindViewById11 = alertController.c.findViewById(com.magicalstory.game2048.R.id.scrollIndicatorDown);
                int i12 = Build.VERSION.SDK_INT;
                if (i12 >= 23) {
                    WeakHashMap<View, q> weakHashMap = o.f2945a;
                    if (i12 >= 23) {
                        view3.setScrollIndicators(i11, 3);
                    }
                    if (viewFindViewById10 != null) {
                        viewGroupD2.removeView(viewFindViewById10);
                    }
                    if (viewFindViewById11 != null) {
                        viewGroupD2.removeView(viewFindViewById11);
                    }
                } else {
                    if (viewFindViewById10 != null && (i11 & 1) == 0) {
                        viewGroupD2.removeView(viewFindViewById10);
                        viewFindViewById10 = view;
                    }
                    if (viewFindViewById11 == null || (i11 & 2) != 0) {
                        view2 = viewFindViewById11;
                    } else {
                        viewGroupD2.removeView(viewFindViewById11);
                        view2 = view;
                    }
                    if (viewFindViewById10 != null || view2 != null) {
                        if (alertController.f109f != null) {
                            alertController.A.setOnScrollChangeListener(new d.b(alertController, viewFindViewById10, view2));
                            alertController.A.post(new c(alertController, viewFindViewById10, view2));
                        } else {
                            ListView listView2 = alertController.g;
                            if (listView2 != null) {
                                listView2.setOnScrollListener(new d(alertController, viewFindViewById10, view2));
                                alertController.g.post(new e(alertController, viewFindViewById10, view2));
                            } else {
                                if (viewFindViewById10 != null) {
                                    viewGroupD2.removeView(viewFindViewById10);
                                }
                                if (view2 != null) {
                                    viewFindViewById11 = view2;
                                    viewGroupD2.removeView(viewFindViewById11);
                                }
                            }
                        }
                    }
                }
            }
        }
        ListView listView3 = alertController.g;
        if (listView3 == null || (listAdapter = alertController.H) == null) {
            return;
        }
        listView3.setAdapter(listAdapter);
        int i13 = alertController.I;
        if (i13 > -1) {
            listView3.setItemChecked(i13, true);
            listView3.setSelection(i13);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f142h.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyDown(i3, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f142h.A;
        if (nestedScrollView != null && nestedScrollView.l(keyEvent)) {
            return true;
        }
        return super.onKeyUp(i3, keyEvent);
    }

    @Override // d.p, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        AlertController alertController = this.f142h;
        alertController.f108e = charSequence;
        TextView textView = alertController.E;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
