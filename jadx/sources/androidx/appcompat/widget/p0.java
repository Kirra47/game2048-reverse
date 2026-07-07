package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.widget.j;
import com.magicalstory.game2048.R;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class p0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static p0 f570i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, n.h<ColorStateList>> f572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n.g<String, e> f573b;
    public n.h<String> c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap<Context, n.d<WeakReference<Drawable.ConstantState>>> f574d = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public TypedValue f575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f576f;
    public f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PorterDuff.Mode f569h = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f571j = new c(6);

    public static class a implements e {
        @Override // androidx.appcompat.widget.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return f.a.g(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e5) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e5);
                return null;
            }
        }
    }

    public static class b implements e {
        @Override // androidx.appcompat.widget.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                Resources resources = context.getResources();
                u0.b bVar = new u0.b(context, null, null);
                bVar.inflate(resources, xmlPullParser, attributeSet, theme);
                return bVar;
            } catch (Exception e5) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e5);
                return null;
            }
        }
    }

    public static class c extends n.e<Integer, PorterDuffColorFilter> {
        public c(int i3) {
            super(i3);
        }
    }

    public static class d implements e {
        @Override // androidx.appcompat.widget.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute == null) {
                return null;
            }
            try {
                Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                drawable.inflate(context.getResources(), xmlPullParser, attributeSet, theme);
                return drawable;
            } catch (Exception e5) {
                Log.e("DrawableDelegate", "Exception while inflating <drawable>", e5);
                return null;
            }
        }
    }

    public interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
    }

    public static class g implements e {
        @Override // androidx.appcompat.widget.p0.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return u0.f.a(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e5) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e5);
                return null;
            }
        }
    }

    public static synchronized p0 d() {
        if (f570i == null) {
            p0 p0Var = new p0();
            f570i = p0Var;
            j(p0Var);
        }
        return f570i;
    }

    public static synchronized PorterDuffColorFilter h(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = f571j;
        Objects.requireNonNull(cVar);
        int i5 = (i3 + 31) * 31;
        porterDuffColorFilterA = cVar.a(Integer.valueOf(mode.hashCode() + i5));
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i3, mode);
            Objects.requireNonNull(cVar);
            cVar.b(Integer.valueOf(mode.hashCode() + i5), porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    public static void j(p0 p0Var) {
        if (Build.VERSION.SDK_INT < 24) {
            p0Var.a("vector", new g());
            p0Var.a("animated-vector", new b());
            p0Var.a("animated-selector", new a());
            p0Var.a("drawable", new d());
        }
    }

    public final void a(String str, e eVar) {
        if (this.f573b == null) {
            this.f573b = new n.g<>();
        }
        this.f573b.put(str, eVar);
    }

    public final synchronized boolean b(Context context, long j3, Drawable drawable) {
        boolean z4;
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (constantState != null) {
            n.d<WeakReference<Drawable.ConstantState>> dVar = this.f574d.get(context);
            if (dVar == null) {
                dVar = new n.d<>();
                this.f574d.put(context, dVar);
            }
            dVar.g(j3, new WeakReference<>(constantState));
            z4 = true;
        } else {
            z4 = false;
        }
        return z4;
    }

    public final Drawable c(Context context, int i3) {
        int i5;
        if (this.f575e == null) {
            this.f575e = new TypedValue();
        }
        TypedValue typedValue = this.f575e;
        context.getResources().getValue(i3, typedValue, true);
        long j3 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j3);
        if (drawableE != null) {
            return drawableE;
        }
        f fVar = this.g;
        LayerDrawable layerDrawableC = null;
        if (fVar != null) {
            j.a aVar = (j.a) fVar;
            if (i3 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{f(context, R.drawable.abc_cab_background_internal_bg), f(context, R.drawable.abc_cab_background_top_mtrl_alpha)});
            } else {
                if (i3 == R.drawable.abc_ratingbar_material) {
                    i5 = R.dimen.abc_star_big;
                } else if (i3 == R.drawable.abc_ratingbar_indicator_material) {
                    i5 = R.dimen.abc_star_medium;
                } else if (i3 == R.drawable.abc_ratingbar_small_material) {
                    i5 = R.dimen.abc_star_small;
                }
                layerDrawableC = aVar.c(this, context, i5);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, j3, layerDrawableC);
        }
        return layerDrawableC;
    }

    public final synchronized Drawable e(Context context, long j3) {
        n.d<WeakReference<Drawable.ConstantState>> dVar = this.f574d.get(context);
        if (dVar == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReferenceF = dVar.f(j3, null);
        if (weakReferenceF != null) {
            Drawable.ConstantState constantState = weakReferenceF.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            int iJ = v2.e.j(dVar.g, dVar.f3432i, j3);
            if (iJ >= 0) {
                Object[] objArr = dVar.f3431h;
                Object obj = objArr[iJ];
                Object obj2 = n.d.f3429j;
                if (obj != obj2) {
                    objArr[iJ] = obj2;
                    dVar.f3430f = true;
                }
            }
        }
        return null;
    }

    public synchronized Drawable f(Context context, int i3) {
        return g(context, i3, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        if (r0 != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Drawable g(Context context, int i3, boolean z4) {
        Drawable drawableK;
        if (!this.f576f) {
            boolean z5 = true;
            this.f576f = true;
            Drawable drawableF = f(context, R.drawable.abc_vector_test);
            if (drawableF != null) {
                if (!(drawableF instanceof u0.f) && !"android.graphics.drawable.VectorDrawable".equals(drawableF.getClass().getName())) {
                    z5 = false;
                }
            }
            this.f576f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
        drawableK = k(context, i3);
        if (drawableK == null) {
            drawableK = c(context, i3);
        }
        if (drawableK == null) {
            Object obj = x.a.f4225a;
            drawableK = context.getDrawable(i3);
        }
        if (drawableK != null) {
            drawableK = l(context, i3, z4, drawableK);
        }
        if (drawableK != null) {
            g0.b(drawableK);
        }
        return drawableK;
    }

    public synchronized ColorStateList i(Context context, int i3) {
        ColorStateList colorStateListD;
        n.h<ColorStateList> hVar;
        WeakHashMap<Context, n.h<ColorStateList>> weakHashMap = this.f572a;
        ColorStateList colorStateListD2 = null;
        colorStateListD = (weakHashMap == null || (hVar = weakHashMap.get(context)) == null) ? null : hVar.d(i3, null);
        if (colorStateListD == null) {
            f fVar = this.g;
            if (fVar != null) {
                colorStateListD2 = ((j.a) fVar).d(context, i3);
            }
            if (colorStateListD2 != null) {
                if (this.f572a == null) {
                    this.f572a = new WeakHashMap<>();
                }
                n.h<ColorStateList> hVar2 = this.f572a.get(context);
                if (hVar2 == null) {
                    hVar2 = new n.h<>();
                    this.f572a.put(context, hVar2);
                }
                hVar2.a(i3, colorStateListD2);
            }
            colorStateListD = colorStateListD2;
        }
        return colorStateListD;
    }

    public final Drawable k(Context context, int i3) {
        int next;
        n.g<String, e> gVar = this.f573b;
        if (gVar == null || gVar.isEmpty()) {
            return null;
        }
        n.h<String> hVar = this.c;
        if (hVar != null) {
            String strD = hVar.d(i3, null);
            if ("appcompat_skip_skip".equals(strD) || (strD != null && this.f573b.getOrDefault(strD, null) == null)) {
                return null;
            }
        } else {
            this.c = new n.h<>();
        }
        if (this.f575e == null) {
            this.f575e = new TypedValue();
        }
        TypedValue typedValue = this.f575e;
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        long j3 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        Drawable drawableE = e(context, j3);
        if (drawableE != null) {
            return drawableE;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i3);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.c.a(i3, name);
                e eVar = this.f573b.get(name);
                if (eVar != null) {
                    drawableE = eVar.a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableE != null) {
                    drawableE.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, j3, drawableE);
                }
            } catch (Exception e5) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e5);
            }
        }
        if (drawableE == null) {
            this.c.a(i3, "appcompat_skip_skip");
        }
        return drawableE;
    }

    public final Drawable l(Context context, int i3, boolean z4, Drawable drawable) {
        ColorStateList colorStateListI = i(context, i3);
        PorterDuff.Mode mode = null;
        if (colorStateListI != null) {
            if (g0.a(drawable)) {
                drawable = drawable.mutate();
            }
            Drawable drawableG = a0.a.g(drawable);
            drawableG.setTintList(colorStateListI);
            if (this.g != null && i3 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode == null) {
                return drawableG;
            }
            drawableG.setTintMode(mode);
            return drawableG;
        }
        f fVar = this.g;
        if (fVar != null) {
            j.a aVar = (j.a) fVar;
            boolean z5 = true;
            if (i3 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = u0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = j.f509b;
                aVar.e(drawableFindDrawableByLayerId, iC, mode2);
                aVar.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), u0.c(context, R.attr.colorControlNormal), mode2);
                aVar.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), u0.c(context, R.attr.colorControlActivated), mode2);
            } else if (i3 == R.drawable.abc_ratingbar_material || i3 == R.drawable.abc_ratingbar_indicator_material || i3 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = u0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = j.f509b;
                aVar.e(drawableFindDrawableByLayerId2, iB, mode3);
                aVar.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), u0.c(context, R.attr.colorControlActivated), mode3);
                aVar.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), u0.c(context, R.attr.colorControlActivated), mode3);
            } else {
                z5 = false;
            }
            if (z5) {
                return drawable;
            }
        }
        if (m(context, i3, drawable) || !z4) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m(Context context, int i3, Drawable drawable) {
        int i5;
        int iRound;
        boolean z4;
        boolean z5;
        f fVar = this.g;
        if (fVar != null) {
            j.a aVar = (j.a) fVar;
            Objects.requireNonNull(aVar);
            PorterDuff.Mode mode = j.f509b;
            boolean zA = aVar.a(aVar.f511a, i3);
            int i6 = android.R.attr.colorBackground;
            if (zA) {
                i6 = R.attr.colorControlNormal;
            } else if (aVar.a(aVar.c, i3)) {
                i6 = R.attr.colorControlActivated;
            } else if (aVar.a(aVar.f513d, i3)) {
                mode = PorterDuff.Mode.MULTIPLY;
            } else if (i3 == R.drawable.abc_list_divider_mtrl_alpha) {
                i5 = android.R.attr.colorForeground;
                iRound = Math.round(40.8f);
                z4 = true;
                if (z4) {
                    if (g0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(j.c(u0.c(context, i5), mode));
                    if (iRound != -1) {
                        drawable.setAlpha(iRound);
                    }
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    return true;
                }
            } else if (i3 != R.drawable.abc_dialog_material_background) {
                i5 = 0;
                iRound = -1;
                z4 = false;
                if (z4) {
                }
                if (z5) {
                }
            }
            i5 = i6;
            iRound = -1;
            z4 = true;
            if (z4) {
            }
            if (z5) {
            }
        }
        return false;
    }
}
