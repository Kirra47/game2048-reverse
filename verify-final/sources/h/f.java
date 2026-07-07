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
    public static final Class<?>[] f3029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f3030f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f3031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f3032b;
    public Context c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3033d;

    public static class a implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Method f3035b;

        public a(Object obj, String str) {
            this.f3034a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f3035b = cls.getMethod(str, c);
            } catch (Exception e5) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e5);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f3035b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f3035b.invoke(this.f3034a, menuItem)).booleanValue();
                }
                this.f3035b.invoke(this.f3034a, menuItem);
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
        public Menu f3036a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3041h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3042i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f3043j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f3044k;
        public CharSequence l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f3045m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f3046n;
        public int o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f3047p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f3048q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f3049r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f3050s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f3051u;
        public int v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f3052w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public String f3053x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f3054y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public g0.b f3055z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f3037b = 0;
        public int c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3038d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3039e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3040f = true;
        public boolean g = true;

        public b(Menu menu) {
            this.f3036a = menu;
        }

        public SubMenu a() {
            this.f3041h = true;
            SubMenu subMenuAddSubMenu = this.f3036a.addSubMenu(this.f3037b, this.f3042i, this.f3043j, this.f3044k);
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
            menuItem.setChecked(this.f3050s).setVisible(this.t).setEnabled(this.f3051u).setCheckable(this.f3049r >= 1).setTitleCondensed(this.l).setIcon(this.f3045m);
            int i3 = this.v;
            if (i3 >= 0) {
                menuItem.setShowAsAction(i3);
            }
            if (this.f3054y != null) {
                if (f.this.c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                f fVar = f.this;
                if (fVar.f3033d == null) {
                    fVar.f3033d = fVar.a(fVar.c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.f3033d, this.f3054y));
            }
            if (this.f3049r >= 2) {
                if (menuItem instanceof androidx.appcompat.view.menu.g) {
                    androidx.appcompat.view.menu.g gVar = (androidx.appcompat.view.menu.g) menuItem;
                    gVar.f245x = (gVar.f245x & (-5)) | 4;
                } else if (menuItem instanceof i.c) {
                    i.c cVar = (i.c) menuItem;
                    try {
                        if (cVar.f3176e == null) {
                            cVar.f3176e = cVar.f3175d.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        cVar.f3176e.invoke(cVar.f3175d, Boolean.TRUE);
                    } catch (Exception e5) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e5);
                    }
                }
            }
            String str = this.f3053x;
            if (str != null) {
                menuItem.setActionView((View) b(str, f.f3029e, f.this.f3031a));
                z4 = true;
            }
            int i5 = this.f3052w;
            if (i5 > 0) {
                if (z4) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i5);
                }
            }
            g0.b bVar = this.f3055z;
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
            char c = this.f3046n;
            int i6 = this.o;
            if (z5) {
                ((b0.b) menuItem).setAlphabeticShortcut(c, i6);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setAlphabeticShortcut(c, i6);
            }
            char c5 = this.f3047p;
            int i7 = this.f3048q;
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
        f3029e = clsArr;
        f3030f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.f3031a = objArr;
        this.f3032b = objArr;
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
                        bVar2.f3037b = 0;
                        bVar2.c = 0;
                        bVar2.f3038d = 0;
                        bVar2.f3039e = 0;
                        bVar2.f3040f = true;
                        bVar2.g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.f3041h) {
                            g0.b bVar3 = bVar2.f3055z;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.f3041h = true;
                                bVar2.c(bVar2.f3036a.add(bVar2.f3037b, bVar2.f3042i, bVar2.f3043j, bVar2.f3044k));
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
                    bVar2.f3037b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    bVar2.c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar2.f3038d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar2.f3039e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar2.f3040f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    bVar2.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    z0 z0VarP = z0.p(f.this.c, attributeSet, v2.e.f4109u);
                    bVar2.f3042i = z0VarP.l(2, 0);
                    bVar2.f3043j = (z0VarP.j(5, bVar2.c) & (-65536)) | (z0VarP.j(6, bVar2.f3038d) & 65535);
                    bVar2.f3044k = z0VarP.n(7);
                    bVar2.l = z0VarP.n(8);
                    bVar2.f3045m = z0VarP.l(0, 0);
                    String strM = z0VarP.m(9);
                    bVar2.f3046n = strM == null ? (char) 0 : strM.charAt(0);
                    bVar2.o = z0VarP.j(16, 4096);
                    String strM2 = z0VarP.m(10);
                    bVar2.f3047p = strM2 == null ? (char) 0 : strM2.charAt(0);
                    bVar2.f3048q = z0VarP.j(20, 4096);
                    bVar2.f3049r = z0VarP.o(11) ? z0VarP.a(11, false) : bVar2.f3039e;
                    bVar2.f3050s = z0VarP.a(3, false);
                    bVar2.t = z0VarP.a(4, bVar2.f3040f);
                    bVar2.f3051u = z0VarP.a(1, bVar2.g);
                    bVar2.v = z0VarP.j(21, -1);
                    bVar2.f3054y = z0VarP.m(12);
                    bVar2.f3052w = z0VarP.l(13, 0);
                    bVar2.f3053x = z0VarP.m(15);
                    String strM3 = z0VarP.m(14);
                    boolean z6 = strM3 != null;
                    if (z6 && bVar2.f3052w == 0 && bVar2.f3053x == null) {
                        bVar = (g0.b) bVar2.b(strM3, f3030f, f.this.f3032b);
                    } else {
                        if (z6) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.f3055z = bVar;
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
                    bVar2.f3041h = false;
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
