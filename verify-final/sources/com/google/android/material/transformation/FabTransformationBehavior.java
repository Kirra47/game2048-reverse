package com.google.android.material.transformation;

import a2.g;
import a2.h;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import j2.d;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;
import s.d;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RectF f2230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f2231e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f2232f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2233h;

    public class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f2234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ View f2235b;
        public final /* synthetic */ View c;

        public a(FabTransformationBehavior fabTransformationBehavior, boolean z4, View view, View view2) {
            this.f2234a = z4;
            this.f2235b = view;
            this.c = view2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f2234a) {
                return;
            }
            this.f2235b.setVisibility(4);
            this.c.setAlpha(1.0f);
            this.c.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f2234a) {
                this.f2235b.setVisibility(0);
                this.c.setAlpha(0.0f);
                this.c.setVisibility(4);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public g f2236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public d f2237b;
    }

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.f2230d = new RectF();
        this.f2231e = new RectF();
        this.f2232f = new int[2];
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.f2230d = new RectF();
        this.f2231e = new RectF();
        this.f2232f = new int[2];
    }

    public abstract b A(Context context, boolean z4);

    public final ViewGroup B(View view) {
        if (view instanceof ViewGroup) {
            return (ViewGroup) view;
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean b(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public void c(CoordinatorLayout.f fVar) {
        if (fVar.f816h == 0) {
            fVar.f816h = 80;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03d6 A[LOOP:0: B:117:0x03d4->B:118:0x03d6, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x018c  */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r28v0, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.google.android.material.transformation.FabTransformationBehavior] */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.google.android.material.transformation.FabTransformationBehavior] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AnimatorSet u(View view, View view2, boolean z4, boolean z5) {
        ObjectAnimator objectAnimatorOfFloat;
        ArrayList arrayList;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList2;
        boolean z6;
        b bVar;
        ArrayList arrayList3;
        j2.d dVar;
        ArrayList arrayList4;
        Animator animatorA;
        h hVar;
        ArrayList arrayList5;
        boolean z7;
        ObjectAnimator objectAnimatorOfInt;
        b bVar2;
        int i3;
        ObjectAnimator objectAnimatorOfFloat4;
        ?? r5;
        int size;
        ?? r52;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarA = A(view2.getContext(), z4);
        if (z4) {
            this.g = view.getTranslationX();
            this.f2233h = view.getTranslationY();
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        WeakHashMap<View, q> weakHashMap = o.f2945a;
        float elevation = view2.getElevation() - view.getElevation();
        if (z4) {
            if (!z5) {
                view2.setTranslationZ(-elevation);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Z, -elevation);
        }
        bVarA.f2236a.d("elevation").a(objectAnimatorOfFloat);
        arrayList6.add(objectAnimatorOfFloat);
        RectF rectF = this.f2230d;
        float fW = w(view, view2, bVarA.f2237b);
        float fX = x(view, view2, bVarA.f2237b);
        Pair<h, h> pairV = v(fW, fX, z4, bVarA);
        h hVar2 = (h) pairV.first;
        h hVar3 = (h) pairV.second;
        if (z4) {
            if (!z5) {
                view2.setTranslationX(-fW);
                view2.setTranslationY(-fX);
            }
            arrayList = arrayList7;
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Y, 0.0f);
            float fY = y(bVarA, hVar2, -fW, 0.0f);
            float fY2 = y(bVarA, hVar3, -fX, 0.0f);
            Rect rect = this.c;
            view2.getWindowVisibleDisplayFrame(rect);
            RectF rectF2 = this.f2230d;
            rectF2.set(rect);
            RectF rectF3 = this.f2231e;
            z(view2, rectF3);
            rectF3.offset(fY, fY2);
            rectF3.intersect(rectF2);
            rectF.set(rectF3);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            arrayList = arrayList7;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_X, -fW);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<??, Float>) View.TRANSLATION_Y, -fX);
        }
        hVar2.a(objectAnimatorOfFloat2);
        hVar3.a(objectAnimatorOfFloat3);
        arrayList6.add(objectAnimatorOfFloat2);
        arrayList6.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fW2 = w(view, view2, bVarA.f2237b);
        float fX2 = x(view, view2, bVarA.f2237b);
        Pair<h, h> pairV2 = v(fW2, fX2, z4, bVarA);
        h hVar4 = (h) pairV2.first;
        h hVar5 = (h) pairV2.second;
        Property property = View.TRANSLATION_X;
        float[] fArr = new float[1];
        if (!z4) {
            fW2 = this.g;
        }
        fArr[0] = fW2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        float[] fArr2 = new float[1];
        if (!z4) {
            fX2 = this.f2233h;
        }
        fArr2[0] = fX2;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        hVar4.a(objectAnimatorOfFloat7);
        hVar5.a(objectAnimatorOfFloat8);
        arrayList6.add(objectAnimatorOfFloat7);
        arrayList6.add(objectAnimatorOfFloat8);
        boolean z8 = view2 instanceof j2.d;
        if (z8 && (view instanceof ImageView)) {
            j2.d dVar2 = (j2.d) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable != null) {
                drawable.mutate();
                if (z4) {
                    if (!z5) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, a2.d.f44a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, a2.d.f44a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new com.google.android.material.transformation.a(this, view2));
                bVarA.f2236a.d("iconFade").a(objectAnimatorOfInt2);
                arrayList6.add(objectAnimatorOfInt2);
                com.google.android.material.transformation.b bVar3 = new com.google.android.material.transformation.b(this, dVar2, drawable);
                arrayList2 = arrayList;
                arrayList2.add(bVar3);
            }
        } else {
            arrayList2 = arrayList;
        }
        if (z8) {
            j2.d dVar3 = (j2.d) view2;
            d dVar4 = bVarA.f2237b;
            RectF rectF4 = this.f2230d;
            RectF rectF5 = this.f2231e;
            z(view, rectF4);
            rectF4.offset(this.g, this.f2233h);
            z(view2, rectF5);
            rectF5.offset(-w(view, view2, dVar4), 0.0f);
            float fCenterX = rectF4.centerX() - rectF5.left;
            d dVar5 = bVarA.f2237b;
            RectF rectF6 = this.f2230d;
            RectF rectF7 = this.f2231e;
            z(view, rectF6);
            z6 = z8;
            rectF6.offset(this.g, this.f2233h);
            z(view2, rectF7);
            rectF7.offset(0.0f, -x(view, view2, dVar5));
            float fCenterY = rectF6.centerY() - rectF7.top;
            ((FloatingActionButton) view).g(this.c);
            float fWidth2 = this.c.width() / 2.0f;
            h hVarD = bVarA.f2236a.d("expansion");
            if (z4) {
                if (!z5) {
                    dVar3.setRevealInfo(new d.e(fCenterX, fCenterY, fWidth2));
                }
                if (z5) {
                    fWidth2 = dVar3.getRevealInfo().c;
                }
                float fG = s.d.G(fCenterX, fCenterY, 0.0f, 0.0f);
                float fG2 = s.d.G(fCenterX, fCenterY, fWidth, 0.0f);
                float fG3 = s.d.G(fCenterX, fCenterY, fWidth, fHeight);
                float fG4 = s.d.G(fCenterX, fCenterY, 0.0f, fHeight);
                if (fG <= fG2 || fG <= fG3 || fG <= fG4) {
                    fG = (fG2 <= fG3 || fG2 <= fG4) ? fG3 > fG4 ? fG3 : fG4 : fG2;
                }
                animatorA = j2.b.a(dVar3, fCenterX, fCenterY, fG);
                animatorA.addListener(new c(this, dVar3));
                long j3 = hVarD.f50a;
                int i5 = (int) fCenterX;
                int i6 = (int) fCenterY;
                if (j3 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i5, i6, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j3);
                    arrayList6.add(animatorCreateCircularReveal);
                }
                bVar = bVarA;
                arrayList4 = arrayList6;
                arrayList3 = arrayList2;
                dVar = dVar3;
                hVar = hVarD;
            } else {
                float f5 = dVar3.getRevealInfo().c;
                Animator animatorA2 = j2.b.a(dVar3, fCenterX, fCenterY, fWidth2);
                long j5 = hVarD.f50a;
                int i7 = (int) fCenterX;
                int i8 = (int) fCenterY;
                if (j5 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i7, i8, f5, f5);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j5);
                    arrayList6.add(animatorCreateCircularReveal2);
                }
                long j6 = hVarD.f50a;
                long j7 = hVarD.f51b;
                g gVar = bVarA.f2236a;
                int i9 = gVar.f48a.f3468h;
                bVar = bVarA;
                arrayList3 = arrayList2;
                long jMax = 0;
                int i10 = 0;
                while (i10 < i9) {
                    int i11 = i9;
                    h hVarL = gVar.f48a.l(i10);
                    jMax = Math.max(jMax, hVarL.f50a + hVarL.f51b);
                    i10++;
                    i9 = i11;
                    dVar3 = dVar3;
                    hVarD = hVarD;
                    arrayList6 = arrayList6;
                }
                ArrayList arrayList8 = arrayList6;
                dVar = dVar3;
                h hVar6 = hVarD;
                long j8 = j6 + j7;
                if (j8 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i7, i8, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j8);
                    animatorCreateCircularReveal3.setDuration(jMax - j8);
                    arrayList4 = arrayList8;
                    arrayList4.add(animatorCreateCircularReveal3);
                } else {
                    arrayList4 = arrayList8;
                }
                animatorA = animatorA2;
                hVar = hVar6;
            }
            hVar.a(animatorA);
            arrayList4.add(animatorA);
            arrayList5 = arrayList3;
            arrayList5.add(new j2.a(dVar));
        } else {
            bVar = bVarA;
            arrayList4 = arrayList6;
            z6 = z8;
            arrayList5 = arrayList2;
        }
        if (z6) {
            j2.d dVar6 = (j2.d) view2;
            WeakHashMap<View, q> weakHashMap2 = o.f2945a;
            ColorStateList backgroundTintList = view.getBackgroundTintList();
            int colorForState = backgroundTintList != null ? backgroundTintList.getColorForState(view.getDrawableState(), backgroundTintList.getDefaultColor()) : 0;
            int i12 = 16777215 & colorForState;
            z7 = z4;
            if (z7) {
                if (!z5) {
                    dVar6.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar6, d.C0061d.f3250a, i12);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(dVar6, d.C0061d.f3250a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(a2.b.f42a);
            bVar2 = bVar;
            bVar2.f2236a.d("color").a(objectAnimatorOfInt);
            arrayList4.add(objectAnimatorOfInt);
        } else {
            z7 = z4;
            bVar2 = bVar;
        }
        if (view2 instanceof ViewGroup) {
            View viewFindViewById = view2.findViewById(R.id.mtrl_child_content_container);
            ?? r53 = this;
            ?? childAt = viewFindViewById;
            if (viewFindViewById == null) {
                childAt = ((view2 instanceof a3.b) || (view2 instanceof a3.a)) ? ((ViewGroup) view2).getChildAt(0) : view2;
            }
            ViewGroup viewGroupB = r53.B(childAt);
            r52 = r53;
            if (viewGroupB != null) {
                if (z7) {
                    if (!z5) {
                        a2.c.f43a.set(viewGroupB, Float.valueOf(0.0f));
                    }
                    i3 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroupB, a2.c.f43a, 1.0f);
                } else {
                    i3 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroupB, a2.c.f43a, 0.0f);
                }
                bVar2.f2236a.d("contentFade").a(objectAnimatorOfFloat4);
                arrayList4.add(objectAnimatorOfFloat4);
                r5 = r53;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            s.d.Y(animatorSet, arrayList4);
            animatorSet.addListener(new a(r5, z7, view2, view));
            size = arrayList5.size();
            while (i3 < size) {
                animatorSet.addListener((Animator.AnimatorListener) arrayList5.get(i3));
                i3++;
            }
            return animatorSet;
        }
        r52 = this;
        i3 = 0;
        r5 = r52;
        AnimatorSet animatorSet2 = new AnimatorSet();
        s.d.Y(animatorSet2, arrayList4);
        animatorSet2.addListener(new a(r5, z7, view2, view));
        size = arrayList5.size();
        while (i3 < size) {
        }
        return animatorSet2;
    }

    public final Pair<h, h> v(float f5, float f6, boolean z4, b bVar) {
        h hVarD;
        g gVar;
        String str;
        if (f5 == 0.0f || f6 == 0.0f) {
            hVarD = bVar.f2236a.d("translationXLinear");
            gVar = bVar.f2236a;
            str = "translationYLinear";
        } else if ((!z4 || f6 >= 0.0f) && (z4 || f6 <= 0.0f)) {
            hVarD = bVar.f2236a.d("translationXCurveDownwards");
            gVar = bVar.f2236a;
            str = "translationYCurveDownwards";
        } else {
            hVarD = bVar.f2236a.d("translationXCurveUpwards");
            gVar = bVar.f2236a;
            str = "translationYCurveUpwards";
        }
        return new Pair<>(hVarD, gVar.d(str));
    }

    public final float w(View view, View view2, s.d dVar) {
        RectF rectF = this.f2230d;
        RectF rectF2 = this.f2231e;
        z(view, rectF);
        rectF.offset(this.g, this.f2233h);
        z(view2, rectF2);
        Objects.requireNonNull(dVar);
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float x(View view, View view2, s.d dVar) {
        RectF rectF = this.f2230d;
        RectF rectF2 = this.f2231e;
        z(view, rectF);
        rectF.offset(this.g, this.f2233h);
        z(view2, rectF2);
        Objects.requireNonNull(dVar);
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final float y(b bVar, h hVar, float f5, float f6) {
        long j3 = hVar.f50a;
        long j5 = hVar.f51b;
        h hVarD = bVar.f2236a.d("expansion");
        float interpolation = hVar.b().getInterpolation((((hVarD.f50a + hVarD.f51b) + 17) - j3) / j5);
        TimeInterpolator timeInterpolator = a2.a.f38a;
        return androidx.activity.result.a.d(f6, f5, interpolation, f5);
    }

    public final void z(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        view.getLocationInWindow(this.f2232f);
        rectF.offsetTo(r0[0], r0[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }
}
