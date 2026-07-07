package u0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import u0.f;
import y.g;

/* JADX INFO: loaded from: classes.dex */
public class b extends e implements Animatable {
    public C0084b g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f3982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArgbEvaluator f3983i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable.Callback f3984j;

    public class a implements Drawable.Callback {
        public a() {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
            b.this.invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j3) {
            b.this.scheduleSelf(runnable, j3);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            b.this.unscheduleSelf(runnable);
        }
    }

    /* JADX INFO: renamed from: u0.b$b, reason: collision with other inner class name */
    public static class C0084b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3986a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f3987b;
        public AnimatorSet c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public ArrayList<Animator> f3988d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public n.a<Animator, String> f3989e;

        public C0084b(C0084b c0084b, Drawable.Callback callback, Resources resources) {
            if (c0084b != null) {
                this.f3986a = c0084b.f3986a;
                f fVar = c0084b.f3987b;
                if (fVar != null) {
                    Drawable.ConstantState constantState = fVar.getConstantState();
                    f fVar2 = (f) (resources != null ? constantState.newDrawable(resources) : constantState.newDrawable());
                    this.f3987b = fVar2;
                    fVar2.mutate();
                    this.f3987b = fVar2;
                    fVar2.setCallback(callback);
                    this.f3987b.setBounds(c0084b.f3987b.getBounds());
                    this.f3987b.f3997k = false;
                }
                ArrayList<Animator> arrayList = c0084b.f3988d;
                if (arrayList != null) {
                    int size = arrayList.size();
                    this.f3988d = new ArrayList<>(size);
                    this.f3989e = new n.a<>(size);
                    for (int i3 = 0; i3 < size; i3++) {
                        Animator animator = c0084b.f3988d.get(i3);
                        Animator animatorClone = animator.clone();
                        String orDefault = c0084b.f3989e.getOrDefault(animator, null);
                        animatorClone.setTarget(this.f3987b.g.f4036b.f4034p.getOrDefault(orDefault, null));
                        this.f3988d.add(animatorClone);
                        this.f3989e.put(animatorClone, orDefault);
                    }
                    if (this.c == null) {
                        this.c = new AnimatorSet();
                    }
                    this.c.playTogether(this.f3988d);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3986a;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            throw new IllegalStateException("No constant state support for SDK < 24.");
        }
    }

    public b() {
        this(null, null, null);
    }

    public b(Context context, C0084b c0084b, Resources resources) {
        this.f3983i = null;
        a aVar = new a();
        this.f3984j = aVar;
        this.f3982h = context;
        this.g = new C0084b(null, aVar, null);
    }

    @Override // u0.e, android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        this.g.f3987b.draw(canvas);
        if (this.g.c.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.getAlpha() : this.g.f3987b.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.g.f3986a;
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.getColorFilter() : this.g.f3987b.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        if (this.f3993f == null || Build.VERSION.SDK_INT < 24) {
            return null;
        }
        return new c(this.f3993f.getConstantState());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.getIntrinsicHeight() : this.g.f3987b.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.getIntrinsicWidth() : this.g.f3987b.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.getOpacity() : this.g.f3987b.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        inflate(resources, xmlPullParser, attributeSet, null);
    }

    @Override // android.graphics.drawable.Drawable
    public void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        XmlResourceParser animation;
        Animator animatorA;
        f fVarA;
        int next;
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (eventType != 1 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayD = g.d(resources, theme, attributeSet, u0.a.f3976e);
                    int resourceId = typedArrayD.getResourceId(0, 0);
                    if (resourceId != 0) {
                        PorterDuff.Mode mode = f.o;
                        if (Build.VERSION.SDK_INT >= 24) {
                            fVarA = new f();
                            fVarA.f3993f = resources.getDrawable(resourceId, theme);
                            new f.i(fVarA.f3993f.getConstantState());
                        } else {
                            try {
                                XmlResourceParser xml = resources.getXml(resourceId);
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
                                fVarA = f.a(resources, xml, attributeSetAsAttributeSet, theme);
                            } catch (IOException | XmlPullParserException e5) {
                                Log.e("VectorDrawableCompat", "parser error", e5);
                                fVarA = null;
                            }
                        }
                        fVarA.f3997k = false;
                        fVarA.setCallback(this.f3984j);
                        f fVar = this.g.f3987b;
                        if (fVar != null) {
                            fVar.setCallback(null);
                        }
                        this.g.f3987b = fVarA;
                    }
                    typedArrayD.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, u0.a.f3977f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f3982h;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        if (Build.VERSION.SDK_INT >= 24) {
                            animatorA = AnimatorInflater.loadAnimator(context, resourceId2);
                        } else {
                            Resources resources2 = context.getResources();
                            Resources.Theme theme2 = context.getTheme();
                            try {
                                try {
                                    animation = resources2.getAnimation(resourceId2);
                                } catch (Throwable th) {
                                    th = th;
                                    animation = null;
                                }
                            } catch (IOException e6) {
                                e = e6;
                            } catch (XmlPullParserException e7) {
                                e = e7;
                            }
                            try {
                                animatorA = u0.c.a(context, resources2, theme2, animation, Xml.asAttributeSet(animation), null, 0, 1.0f);
                                animation.close();
                            } catch (IOException e8) {
                                e = e8;
                                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                notFoundException.initCause(e);
                                throw notFoundException;
                            } catch (XmlPullParserException e9) {
                                e = e9;
                                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(resourceId2));
                                notFoundException2.initCause(e);
                                throw notFoundException2;
                            } catch (Throwable th2) {
                                th = th2;
                                if (animation != null) {
                                    animation.close();
                                }
                                throw th;
                            }
                        }
                        animatorA.setTarget(this.g.f3987b.g.f4036b.f4034p.getOrDefault(string, null));
                        C0084b c0084b = this.g;
                        if (c0084b.f3988d == null) {
                            c0084b.f3988d = new ArrayList<>();
                            this.g.f3989e = new n.a<>();
                        }
                        this.g.f3988d.add(animatorA);
                        this.g.f3989e.put(animatorA, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        C0084b c0084b2 = this.g;
        if (c0084b2.c == null) {
            c0084b2.c = new AnimatorSet();
        }
        c0084b2.c.playTogether(c0084b2.f3988d);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.isAutoMirrored() : this.g.f3987b.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Drawable drawable = this.f3993f;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.g.c.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.isStateful() : this.g.f3987b.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.g.f3987b.setBounds(rect);
        }
    }

    @Override // u0.e, android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.setLevel(i3) : this.g.f3987b.setLevel(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f3993f;
        return drawable != null ? drawable.setState(iArr) : this.g.f3987b.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else {
            this.g.f3987b.setAlpha(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z4) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.setAutoMirrored(z4);
            return;
        }
        f fVar = this.g.f3987b;
        Drawable drawable2 = fVar.f3993f;
        if (drawable2 != null) {
            drawable2.setAutoMirrored(z4);
        } else {
            fVar.g.f4038e = z4;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        f fVar = this.g.f3987b;
        Drawable drawable2 = fVar.f3993f;
        if (drawable2 != null) {
            drawable2.setColorFilter(colorFilter);
        } else {
            fVar.f3995i = colorFilter;
            fVar.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i3) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            a0.a.d(drawable, i3);
        } else {
            this.g.f3987b.setTint(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            a0.a.e(drawable, colorStateList);
        } else {
            this.g.f3987b.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            a0.a.f(drawable, mode);
        } else {
            this.g.f3987b.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z4, boolean z5) {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            return drawable.setVisible(z4, z5);
        }
        this.g.f3987b.setVisible(z4, z5);
        return super.setVisible(z4, z5);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
        } else {
            if (this.g.c.isStarted()) {
                return;
            }
            this.g.c.start();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Drawable drawable = this.f3993f;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.g.c.end();
        }
    }

    public static class c extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Drawable.ConstantState f3990a;

        public c(Drawable.ConstantState constantState) {
            this.f3990a = constantState;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            return this.f3990a.canApplyTheme();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f3990a.getChangingConfigurations();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            b bVar = new b(null, null, null);
            Drawable drawableNewDrawable = this.f3990a.newDrawable();
            bVar.f3993f = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f3984j);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            b bVar = new b(null, null, null);
            Drawable drawableNewDrawable = this.f3990a.newDrawable(resources);
            bVar.f3993f = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f3984j);
            return bVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources, Resources.Theme theme) {
            b bVar = new b(null, null, null);
            Drawable drawableNewDrawable = this.f3990a.newDrawable(resources, theme);
            bVar.f3993f = drawableNewDrawable;
            drawableNewDrawable.setCallback(bVar.f3984j);
            return bVar;
        }
    }
}
