package f;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.p0;
import f.b;
import f.d;
import java.io.IOException;
import n.h;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedAPI"})
public class a extends f.d implements a0.b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public c f2785u;
    public g v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f2786w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2787x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2788y;

    public static class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animatable f2789a;

        public b(Animatable animatable) {
            super(null);
            this.f2789a = animatable;
        }

        @Override // f.a.g
        public void c() {
            this.f2789a.start();
        }

        @Override // f.a.g
        public void d() {
            this.f2789a.stop();
        }
    }

    public static class c extends d.a {
        public n.d<Long> K;
        public h<Integer> L;

        public c(c cVar, a aVar, Resources resources) {
            h<Integer> hVar;
            super(cVar, aVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                hVar = cVar.L;
            } else {
                this.K = new n.d<>();
                hVar = new h<>();
            }
            this.L = hVar;
        }

        public static long h(int i3, int i5) {
            return ((long) i5) | (((long) i3) << 32);
        }

        @Override // f.d.a, f.b.c
        public void e() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        public int i(int i3) {
            if (i3 < 0) {
                return 0;
            }
            return this.L.d(i3, 0).intValue();
        }

        @Override // f.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new a(this, null);
        }

        @Override // f.d.a, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new a(this, resources);
        }
    }

    public static class d extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final u0.b f2790a;

        public d(u0.b bVar) {
            super(null);
            this.f2790a = bVar;
        }

        @Override // f.a.g
        public void c() {
            this.f2790a.start();
        }

        @Override // f.a.g
        public void d() {
            this.f2790a.stop();
        }
    }

    public static class e extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ObjectAnimator f2791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f2792b;

        public e(AnimationDrawable animationDrawable, boolean z4, boolean z5) {
            super(null);
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i3 = z4 ? numberOfFrames - 1 : 0;
            int i5 = z4 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z4);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i3, i5);
            objectAnimatorOfInt.setAutoCancel(true);
            objectAnimatorOfInt.setDuration(fVar.c);
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f2792b = z5;
            this.f2791a = objectAnimatorOfInt;
        }

        @Override // f.a.g
        public boolean a() {
            return this.f2792b;
        }

        @Override // f.a.g
        public void b() {
            this.f2791a.reverse();
        }

        @Override // f.a.g
        public void c() {
            this.f2791a.start();
        }

        @Override // f.a.g
        public void d() {
            this.f2791a.cancel();
        }
    }

    public static class f implements TimeInterpolator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f2793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f2794b;
        public int c;

        public f(AnimationDrawable animationDrawable, boolean z4) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f2794b = numberOfFrames;
            int[] iArr = this.f2793a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f2793a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f2793a;
            int i3 = 0;
            for (int i5 = 0; i5 < numberOfFrames; i5++) {
                int duration = animationDrawable.getDuration(z4 ? (numberOfFrames - i5) - 1 : i5);
                iArr2[i5] = duration;
                i3 += duration;
            }
            this.c = i3;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            int i3 = (int) ((f5 * this.c) + 0.5f);
            int i5 = this.f2794b;
            int[] iArr = this.f2793a;
            int i6 = 0;
            while (i6 < i5 && i3 >= iArr[i6]) {
                i3 -= iArr[i6];
                i6++;
            }
            return (i6 / i5) + (i6 < i5 ? i3 / this.c : 0.0f);
        }
    }

    public static abstract class g {
        public g(C0038a c0038a) {
        }

        public boolean a() {
            return false;
        }

        public void b() {
        }

        public abstract void c();

        public abstract void d();
    }

    public a() {
        this(null, null);
    }

    public a(c cVar, Resources resources) {
        super(null);
        this.f2786w = -1;
        this.f2787x = -1;
        c cVar2 = new c(cVar, this, resources);
        super.e(cVar2);
        this.f2785u = cVar2;
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0216, code lost:
    
        r5.onStateChange(r5.getState());
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x021d, code lost:
    
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a g(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int i3;
        int next;
        int next2;
        Context context2 = context;
        Resources resources2 = resources;
        String name = xmlPullParser.getName();
        if (!name.equals("animated-selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
        }
        Drawable drawableA = null;
        a aVar = new a(null, null);
        TypedArray typedArrayD = y.g.d(resources2, theme, attributeSet, v2.e.F);
        int i5 = 1;
        aVar.setVisible(typedArrayD.getBoolean(1, true), true);
        c cVar = aVar.f2785u;
        cVar.f2809d |= typedArrayD.getChangingConfigurations();
        int i6 = 2;
        cVar.f2813i = typedArrayD.getBoolean(2, cVar.f2813i);
        int i7 = 3;
        cVar.l = typedArrayD.getBoolean(3, cVar.l);
        int i8 = 4;
        cVar.A = typedArrayD.getInt(4, cVar.A);
        cVar.B = typedArrayD.getInt(5, cVar.B);
        boolean z4 = false;
        aVar.setDither(typedArrayD.getBoolean(0, cVar.f2824x));
        aVar.f2796f.f(resources2);
        typedArrayD.recycle();
        int depth2 = xmlPullParser.getDepth() + 1;
        while (true) {
            int next3 = xmlPullParser.next();
            if (next3 == i5 || ((depth = xmlPullParser.getDepth()) < depth2 && next3 == i7)) {
                break;
            }
            if (next3 == i6 && depth <= depth2) {
                if (xmlPullParser.getName().equals("item")) {
                    TypedArray typedArrayD2 = y.g.d(resources2, theme, attributeSet, v2.e.G);
                    int resourceId = typedArrayD2.getResourceId(z4 ? 1 : 0, z4 ? 1 : 0);
                    int resourceId2 = typedArrayD2.getResourceId(i5, -1);
                    if (resourceId2 > 0) {
                        drawableA = p0.d().f(context2, resourceId2);
                    }
                    typedArrayD2.recycle();
                    int attributeCount = attributeSet.getAttributeCount();
                    int[] iArr = new int[attributeCount];
                    int i9 = 0;
                    int i10 = 0;
                    while (i9 < attributeCount) {
                        int attributeNameResource = attributeSet.getAttributeNameResource(i9);
                        int i11 = depth2;
                        if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                            int i12 = i10 + 1;
                            if (!attributeSet.getAttributeBooleanValue(i9, z4)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr[i10] = attributeNameResource;
                            i10 = i12;
                        }
                        i9++;
                        depth2 = i11;
                    }
                    i3 = depth2;
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr, i10);
                    if (drawableA == null) {
                        do {
                            next2 = xmlPullParser.next();
                        } while (next2 == i8);
                        if (next2 != 2) {
                            throw new XmlPullParserException(androidx.activity.result.a.k(xmlPullParser, new StringBuilder(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                        }
                        drawableA = xmlPullParser.getName().equals("vector") ? u0.f.a(resources, xmlPullParser, attributeSet, theme) : Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                    }
                    if (drawableA == null) {
                        throw new XmlPullParserException(androidx.activity.result.a.k(xmlPullParser, new StringBuilder(), ": <item> tag requires a 'drawable' attribute or child tag defining a drawable"));
                    }
                    c cVar2 = aVar.f2785u;
                    int iA = cVar2.a(drawableA);
                    cVar2.J[iA] = iArrTrimStateSet;
                    cVar2.L.f(iA, Integer.valueOf(resourceId));
                    drawableA = null;
                    i5 = 1;
                    i6 = 2;
                    i7 = 3;
                } else {
                    i3 = depth2;
                    if (xmlPullParser.getName().equals("transition")) {
                        TypedArray typedArrayD3 = y.g.d(resources2, theme, attributeSet, v2.e.H);
                        int resourceId3 = typedArrayD3.getResourceId(2, -1);
                        int resourceId4 = typedArrayD3.getResourceId(1, -1);
                        int resourceId5 = typedArrayD3.getResourceId(z4 ? 1 : 0, -1);
                        Drawable drawableF = resourceId5 > 0 ? p0.d().f(context2, resourceId5) : null;
                        boolean z5 = typedArrayD3.getBoolean(3, z4);
                        typedArrayD3.recycle();
                        if (drawableF == null) {
                            do {
                                next = xmlPullParser.next();
                            } while (next == i8);
                            if (next != 2) {
                                throw new XmlPullParserException(androidx.activity.result.a.k(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                            }
                            if (xmlPullParser.getName().equals("animated-vector")) {
                                drawableF = new u0.b(context2, null, null);
                                drawableF.inflate(resources2, xmlPullParser, attributeSet, theme);
                            } else {
                                drawableF = Drawable.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                            }
                        }
                        if (drawableF == null) {
                            throw new XmlPullParserException(androidx.activity.result.a.k(xmlPullParser, new StringBuilder(), ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable"));
                        }
                        if (resourceId3 == -1 || resourceId4 == -1) {
                            break;
                        }
                        c cVar3 = aVar.f2785u;
                        int iA2 = cVar3.a(drawableF);
                        long jH = c.h(resourceId3, resourceId4);
                        long j3 = z5 ? 8589934592L : 0L;
                        long j5 = iA2;
                        cVar3.K.a(jH, Long.valueOf(j5 | j3));
                        if (z5) {
                            cVar3.K.a(c.h(resourceId4, resourceId3), Long.valueOf(j5 | 4294967296L | j3));
                        }
                    }
                    drawableA = null;
                    i5 = 1;
                    z4 = false;
                    i6 = 2;
                    i7 = 3;
                    i8 = 4;
                    context2 = context;
                    resources2 = resources;
                }
                depth2 = i3;
            }
        }
        throw new XmlPullParserException(androidx.activity.result.a.k(xmlPullParser, new StringBuilder(), ": <transition> tag requires 'fromId' & 'toId' attributes"));
    }

    @Override // f.d, f.b
    public b.c b() {
        return new c(this.f2785u, this, null);
    }

    @Override // f.d, f.b
    public void e(b.c cVar) {
        super.e(cVar);
        if (cVar instanceof c) {
            this.f2785u = (c) cVar;
        }
    }

    @Override // f.d
    /* JADX INFO: renamed from: f */
    public d.a b() {
        return new c(this.f2785u, this, null);
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.v;
        if (gVar != null) {
            gVar.d();
            this.v = null;
            d(this.f2786w);
            this.f2786w = -1;
            this.f2787x = -1;
        }
    }

    @Override // f.d, f.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f2788y) {
            super.mutate();
            this.f2785u.e();
            this.f2788y = true;
        }
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    @Override // f.d, f.b, android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onStateChange(int[] iArr) {
        c cVar;
        int i3;
        int i5;
        boolean z4;
        int iLongValue;
        g bVar;
        c cVar2 = this.f2785u;
        int iG = cVar2.g(iArr);
        if (iG < 0) {
            iG = cVar2.g(StateSet.WILD_CARD);
        }
        int i6 = this.l;
        boolean z5 = false;
        if (iG != i6) {
            g gVar = this.v;
            if (gVar == null) {
                this.v = null;
                this.f2787x = -1;
                this.f2786w = -1;
                cVar = this.f2785u;
                i3 = cVar.i(i6);
                i5 = cVar.i(iG);
                if (i5 != 0 && i3 != 0) {
                    iLongValue = (int) cVar.K.f(c.h(i3, i5), -1L).longValue();
                    if (iLongValue >= 0) {
                        boolean z6 = (cVar.K.f(c.h(i3, i5), -1L).longValue() & 8589934592L) != 0;
                        d(iLongValue);
                        Object obj = this.f2797h;
                        if (obj instanceof AnimationDrawable) {
                            bVar = new e((AnimationDrawable) obj, (cVar.K.f(c.h(i3, i5), -1L).longValue() & 4294967296L) != 0, z6);
                        } else if (obj instanceof u0.b) {
                            bVar = new d((u0.b) obj);
                        } else if (obj instanceof Animatable) {
                            bVar = new b((Animatable) obj);
                        }
                        bVar.c();
                        this.v = bVar;
                        this.f2787x = i6;
                        this.f2786w = iG;
                        z4 = true;
                        if (!z4 || d(iG)) {
                            z5 = true;
                        }
                    }
                }
                z4 = false;
                if (!z4) {
                    z5 = true;
                }
            } else {
                if (iG != this.f2786w) {
                    if (iG == this.f2787x && gVar.a()) {
                        gVar.b();
                        this.f2786w = this.f2787x;
                        this.f2787x = iG;
                    } else {
                        i6 = this.f2786w;
                        gVar.d();
                        this.v = null;
                        this.f2787x = -1;
                        this.f2786w = -1;
                        cVar = this.f2785u;
                        i3 = cVar.i(i6);
                        i5 = cVar.i(iG);
                        if (i5 != 0) {
                            iLongValue = (int) cVar.K.f(c.h(i3, i5), -1L).longValue();
                            if (iLongValue >= 0) {
                            }
                        }
                        z4 = false;
                        if (!z4) {
                        }
                    }
                }
                z4 = true;
                if (!z4) {
                }
            }
        }
        Drawable drawable = this.f2797h;
        return drawable != null ? z5 | drawable.setState(iArr) : z5;
    }

    @Override // f.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        boolean visible = super.setVisible(z4, z5);
        g gVar = this.v;
        if (gVar != null && (visible || z5)) {
            if (z4) {
                gVar.c();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }
}
