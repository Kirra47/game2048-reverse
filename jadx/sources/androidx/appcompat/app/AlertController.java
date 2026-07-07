package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.magicalstory.game2048.R;
import d.p;
import java.lang.ref.WeakReference;
import v2.e;

/* JADX INFO: loaded from: classes.dex */
public class AlertController {
    public NestedScrollView A;
    public Drawable C;
    public ImageView D;
    public TextView E;
    public TextView F;
    public View G;
    public ListAdapter H;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public Handler Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f106b;
    public final Window c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f109f;
    public ListView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f113k;
    public int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f114m;
    public Button o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f117q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Drawable f118r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Button f119s;
    public CharSequence t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Message f120u;
    public Drawable v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Button f121w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f122x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Message f123y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Drawable f124z;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f115n = false;
    public int B = 0;
    public int I = -1;
    public final View.OnClickListener R = new a();

    public static class RecycleListView extends ListView {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f125f;
        public final int g;

        public RecycleListView(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.f4097x);
            this.g = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
            this.f125f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
        }
    }

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Message message;
            Message message2;
            AlertController alertController = AlertController.this;
            Message messageObtain = ((view != alertController.o || (message2 = alertController.f117q) == null) && (view != alertController.f119s || (message2 = alertController.f120u) == null)) ? (view != alertController.f121w || (message = alertController.f123y) == null) ? null : Message.obtain(message) : Message.obtain(message2);
            if (messageObtain != null) {
                messageObtain.sendToTarget();
            }
            AlertController alertController2 = AlertController.this;
            alertController2.Q.obtainMessage(1, alertController2.f106b).sendToTarget();
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final LayoutInflater f128b;
        public Drawable c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public CharSequence f129d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public View f130e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public CharSequence f131f;
        public CharSequence g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public DialogInterface.OnClickListener f132h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public CharSequence f133i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public DialogInterface.OnClickListener f134j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f135k;
        public DialogInterface.OnClickListener l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public DialogInterface.OnKeyListener f136m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public ListAdapter f137n;
        public DialogInterface.OnClickListener o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f138p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f139q = -1;

        public b(Context context) {
            this.f127a = context;
            this.f128b = (LayoutInflater) context.getSystemService("layout_inflater");
        }
    }

    public static final class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<DialogInterface> f140a;

        public c(DialogInterface dialogInterface) {
            this.f140a = new WeakReference<>(dialogInterface);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == -3 || i3 == -2 || i3 == -1) {
                ((DialogInterface.OnClickListener) message.obj).onClick(this.f140a.get(), message.what);
            } else {
                if (i3 != 1) {
                    return;
                }
                ((DialogInterface) message.obj).dismiss();
            }
        }
    }

    public static class d extends ArrayAdapter<CharSequence> {
        public d(Context context, int i3, int i5, CharSequence[] charSequenceArr) {
            super(context, i3, i5, (Object[]) null);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return true;
        }
    }

    public AlertController(Context context, p pVar, Window window) {
        this.f105a = context;
        this.f106b = pVar;
        this.c = window;
        this.Q = new c(pVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, e.f4087j, R.attr.alertDialogStyle, 0);
        this.J = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.K = typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.L = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.M = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.N = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.O = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.P = typedArrayObtainStyledAttributes.getBoolean(6, true);
        this.f107d = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        pVar.a().t(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static void c(View view, View view2, View view3) {
        if (view2 != null) {
            view2.setVisibility(view.canScrollVertically(-1) ? 0 : 4);
        }
        if (view3 != null) {
            view3.setVisibility(view.canScrollVertically(1) ? 0 : 4);
        }
    }

    public final void b(Button button) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button.getLayoutParams();
        layoutParams.gravity = 1;
        layoutParams.weight = 0.5f;
        button.setLayoutParams(layoutParams);
    }

    public final ViewGroup d(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }

    public void e(int i3, CharSequence charSequence, DialogInterface.OnClickListener onClickListener, Message message, Drawable drawable) {
        Message messageObtainMessage = onClickListener != null ? this.Q.obtainMessage(i3, onClickListener) : null;
        if (i3 == -3) {
            this.f122x = charSequence;
            this.f123y = messageObtainMessage;
            this.f124z = null;
        } else if (i3 == -2) {
            this.t = charSequence;
            this.f120u = messageObtainMessage;
            this.v = null;
        } else {
            if (i3 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f116p = charSequence;
            this.f117q = messageObtainMessage;
            this.f118r = null;
        }
    }
}
