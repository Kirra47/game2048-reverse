package h;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.z0;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f3015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f3016f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3018b;
    public Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3019d;

    public static class a implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f3021b;

        public a(Object obj, String str) {
            this.f3020a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3021b = cls.getMethod(str, c);
            } catch (Exception e5) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e5);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f3021b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f3021b.invoke(this.f3020a, menuItem)).booleanValue();
                }
                this.f3021b.invoke(this.f3020a, menuItem);
                return true;
            } catch (Exception e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    public class b {
        public CharSequence A;
        public CharSequence B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Menu f3022a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3027h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3028i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3029j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f3030k;
        public CharSequence l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3031m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f3032n;
        public int o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f3033p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3034q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3035r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f3036s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3037u;
        public int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3038w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f3039x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f3040y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public g0.b f3041z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3023b = 0;
        public int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3024d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3025e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3026f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.f3022a = menu;
        }

        public SubMenu a() {
            this.f3027h = true;
            SubMenu subMenuAddSubMenu = this.f3022a.addSubMenu(this.f3023b, this.f3028i, this.f3029j, this.f3030k);
            c(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public final <T> T b(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e5) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e5);
                return null;
            }
        }

        public final void c(MenuItem menuItem) {
            boolean z4 = false;
            menuItem.setChecked(this.f3036s).setVisible(this.t).setEnabled(this.f3037u).setCheckable(this.f3035r >= 1).setTitleCondensed(this.l).setIcon(this.f3031m);
            int i3 = this.v;
            if (i3 >= 0) {
                menuItem.setShowAsAction(i3);
            }
            if (this.f3040y != null) {
                if (f.this.c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                f fVar = f.this;
                if (fVar.f3019d == null) {
                    fVar.f3019d = fVar.a(fVar.c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.f3019d, this.f3040y));
            }
            if (this.f3035r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) menuItem;
                    gVar.f245x = (gVar.f245x & (-5)) | 4;
                } else if (menuItem instanceof i.c) {
                    i.c cVar = (i.c) menuItem;
                    try {
                        if (cVar.f3162e == null) {
                            cVar.f3162e = cVar.f3161d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f3162e.invoke(cVar.f3161d, Boolean.TRUE);
                    } catch (Exception e5) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e5);
                    }
                }
            }
            String str = this.f3039x;
            if (str != null) {
                menuItem.setActionView((View) b(str, f.f3015e, f.this.f3017a));
                z4 = true;
            }
            int i5 = this.f3038w;
            if (i5 > 0) {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i5);
                }
            }
            g0.b bVar = this.f3041z;
            if (bVar != null) {
                if (menuItem instanceof b0.b) {
                    ((b0.b) menuItem).a(bVar);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z5 = menuItem instanceof b0.b;
            if (z5) {
                ((b0.b) menuItem).setContentDescription(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z5) {
                ((b0.b) menuItem).setTooltipText(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c = this.f3032n;
            int i6 = this.o;
            if (z5) {
                ((b0.b) menuItem).setAlphabeticShortcut(c, i6);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setAlphabeticShortcut(c, i6);
            }
            char c5 = this.f3033p;
            int i7 = this.f3034q;
            if (z5) {
                ((b0.b) menuItem).setNumericShortcut(c5, i7);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setNumericShortcut(c5, i7);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z5) {
                    ((b0.b) menuItem).setIconTintMode(mode);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z5) {
                    ((b0.b) menuItem).setIconTintList(colorStateList);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f3015e = clsArr;
        f3016f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.f3017a = objArr;
        this.f3018b = objArr;
    }

    public final Object a(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        g0.b bVar;
        ColorStateList colorStateListC;
        b bVar2 = new b(menu);
        int eventType = xmlPullParser.getEventType();
        while (true) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException(androidx.activity.result.a.i("Expecting menu, got ", name));
                }
                eventType = xmlPullParser.next();
            } else {
                eventType = xmlPullParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z4 = false;
        boolean z5 = false;
        String str = null;
        while (!z4) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z5 && name2.equals(str)) {
                        str = null;
                        z5 = false;
                    } else if (name2.equals("group")) {
                        bVar2.f3023b = 0;
                        bVar2.c = 0;
                        bVar2.f3024d = 0;
                        bVar2.f3025e = 0;
                        bVar2.f3026f = true;
                        bVar2.g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.f3027h) {
                            g0.b bVar3 = bVar2.f3041z;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.f3027h = true;
                                bVar2.c(bVar2.f3022a.add(bVar2.f3023b, bVar2.f3028i, bVar2.f3029j, bVar2.f3030k));
                            } else {
                                bVar2.a();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z4 = true;
                    }
                }
            } else if (!z5) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    TypedArray typedArrayObtainStyledAttributes = f.this.c.obtainStyledAttributes(attributeSet, v2.e.t);
                    bVar2.f3023b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    bVar2.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar2.f3024d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar2.f3025e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar2.f3026f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    bVar2.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    z0 z0VarP = z0.p(f.this.c, attributeSet, v2.e.f4095u);
                    bVar2.f3028i = z0VarP.l(2, 0);
                    bVar2.f3029j = (z0VarP.j(5, bVar2.c) & (-65536)) | (z0VarP.j(6, bVar2.f3024d) & 65535);
                    bVar2.f3030k = z0VarP.n(7);
                    bVar2.l = z0VarP.n(8);
                    bVar2.f3031m = z0VarP.l(0, 0);
                    String strM = z0VarP.m(9);
                    bVar2.f3032n = strM == null ? (char) 0 : strM.charAt(0);
                    bVar2.o = z0VarP.j(16, 4096);
                    String strM2 = z0VarP.m(10);
                    bVar2.f3033p = strM2 == null ? (char) 0 : strM2.charAt(0);
                    bVar2.f3034q = z0VarP.j(20, 4096);
                    bVar2.f3035r = z0VarP.o(11) ? z0VarP.a(11, false) : bVar2.f3025e;
                    bVar2.f3036s = z0VarP.a(3, false);
                    bVar2.t = z0VarP.a(4, bVar2.f3026f);
                    bVar2.f3037u = z0VarP.a(1, bVar2.g);
                    bVar2.v = z0VarP.j(21, -1);
                    bVar2.f3040y = z0VarP.m(12);
                    bVar2.f3038w = z0VarP.l(13, 0);
                    bVar2.f3039x = z0VarP.m(15);
                    String strM3 = z0VarP.m(14);
                    boolean z6 = strM3 != null;
                    if (z6 && bVar2.f3038w == 0 && bVar2.f3039x == null) {
                        bVar = (g0.b) bVar2.b(strM3, f3016f, f.this.f3018b);
                    } else {
                        if (z6) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.f3041z = bVar;
                    bVar2.A = z0VarP.n(17);
                    bVar2.B = z0VarP.n(22);
                    if (z0VarP.o(19)) {
                        bVar2.D = g0.c(z0VarP.j(19, -1), bVar2.D);
                        colorStateListC = null;
                    } else {
                        colorStateListC = null;
                        bVar2.D = null;
                    }
                    if (z0VarP.o(18)) {
                        colorStateListC = z0VarP.c(18);
                    }
                    bVar2.C = colorStateListC;
                    z0VarP.f650b.recycle();
                    bVar2.f3027h = false;
                } else if (name3.equals("menu")) {
                    b(xmlPullParser, attributeSet, bVar2.a());
                } else {
                    z5 = true;
                    str = name3;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    @Override // android.view.MenuInflater
    public void inflate(int i3, Menu menu) {
        if (!(menu instanceof b0.a)) {
            super.inflate(i3, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i3);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e5) {
                    throw new InflateException("Error inflating menu XML", e5);
                }
            } catch (IOException e6) {
                throw new InflateException("Error inflating menu XML", e6);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
