package t0;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.magicalstory.game2048.R;
import t0.g;

/* JADX INFO: loaded from: classes.dex */
public abstract class w extends g {
    public static final String[] D = {"android:visibility:visibility", "android:visibility:parent"};
    public int C = 3;

    public static class a extends AnimatorListenerAdapter implements g.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f3938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3939b;
        public final ViewGroup c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f3940d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3941e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f3942f = false;

        public a(View view, int i3, boolean z4) {
            this.f3938a = view;
            this.f3939b = i3;
            this.c = (ViewGroup) view.getParent();
            this.f3940d = z4;
            g(true);
        }

        @Override // t0.g.d
        public void a(g gVar) {
            g(false);
        }

        @Override // t0.g.d
        public void b(g gVar) {
            f();
            gVar.v(this);
        }

        @Override // t0.g.d
        public void c(g gVar) {
            g(true);
        }

        @Override // t0.g.d
        public void d(g gVar) {
        }

        @Override // t0.g.d
        public void e(g gVar) {
        }

        public final void f() {
            if (!this.f3942f) {
                p.f3933a.U(this.f3938a, this.f3939b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            g(false);
        }

        public final void g(boolean z4) {
            ViewGroup viewGroup;
            if (!this.f3940d || this.f3941e == z4 || (viewGroup = this.c) == null) {
                return;
            }
            this.f3941e = z4;
            o.a(viewGroup, z4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f3942f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.f3942f) {
                return;
            }
            p.f3933a.U(this.f3938a, this.f3939b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.f3942f) {
                return;
            }
            p.f3933a.U(this.f3938a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f3943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f3944b;
        public int c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f3945d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public ViewGroup f3946e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ViewGroup f3947f;
    }

    public final void H(n nVar) {
        nVar.f3930a.put("android:visibility:visibility", Integer.valueOf(nVar.f3931b.getVisibility()));
        nVar.f3930a.put("android:visibility:parent", nVar.f3931b.getParent());
        int[] iArr = new int[2];
        nVar.f3931b.getLocationOnScreen(iArr);
        nVar.f3930a.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r9 == 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
    
        if (r0.f3946e == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        if (r0.c == 0) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b I(n nVar, n nVar2) {
        b bVar = new b();
        bVar.f3943a = false;
        bVar.f3944b = false;
        if (nVar == null || !nVar.f3930a.containsKey("android:visibility:visibility")) {
            bVar.c = -1;
            bVar.f3946e = null;
        } else {
            bVar.c = ((Integer) nVar.f3930a.get("android:visibility:visibility")).intValue();
            bVar.f3946e = (ViewGroup) nVar.f3930a.get("android:visibility:parent");
        }
        if (nVar2 == null || !nVar2.f3930a.containsKey("android:visibility:visibility")) {
            bVar.f3945d = -1;
            bVar.f3947f = null;
        } else {
            bVar.f3945d = ((Integer) nVar2.f3930a.get("android:visibility:visibility")).intValue();
            bVar.f3947f = (ViewGroup) nVar2.f3930a.get("android:visibility:parent");
        }
        if (nVar == null || nVar2 == null) {
            if (nVar != null || bVar.f3945d != 0) {
                if (nVar2 == null) {
                }
                return bVar;
            }
            bVar.f3944b = true;
        } else {
            int i3 = bVar.c;
            int i5 = bVar.f3945d;
            if (i3 == i5 && bVar.f3946e == bVar.f3947f) {
                return bVar;
            }
            if (i3 != i5) {
                if (i3 != 0) {
                }
                bVar.f3944b = false;
            } else {
                if (bVar.f3947f != null) {
                }
                bVar.f3944b = false;
            }
        }
        bVar.f3943a = true;
        return bVar;
    }

    public abstract Animator J(ViewGroup viewGroup, View view, n nVar, n nVar2);

    @Override // t0.g
    public void d(n nVar) {
        H(nVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0041, code lost:
    
        if (I(n(r1, false), q(r1, false)).f3943a != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ed  */
    @Override // t0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Animator k(ViewGroup viewGroup, n nVar, n nVar2) {
        boolean z4;
        int i3;
        View view;
        boolean z5;
        boolean zIsAttachedToWindow;
        boolean z6;
        ViewGroup viewGroup2;
        int i5;
        int iRound;
        Bitmap bitmapCreateBitmap;
        Animator animator;
        w wVar;
        g.d vVar;
        Float f5;
        b bVarI = I(nVar, nVar2);
        if (!bVarI.f3943a || (bVarI.f3946e == null && bVarI.f3947f == null)) {
            return null;
        }
        boolean z7 = true;
        if (bVarI.f3944b) {
            if ((this.C & 1) == 1 && nVar2 != null) {
                if (nVar == null) {
                    View view2 = (View) nVar2.f3931b.getParent();
                }
                View view3 = nVar2.f3931b;
                c cVar = (c) this;
                float fFloatValue = (nVar == null || (f5 = (Float) nVar.f3930a.get("android:fade:transitionAlpha")) == null) ? 0.0f : f5.floatValue();
                return cVar.K(view3, fFloatValue != 1.0f ? fFloatValue : 0.0f, 1.0f);
            }
            return null;
        }
        int i6 = bVarI.f3945d;
        if ((this.C & 2) == 2 && nVar != null) {
            View view4 = nVar.f3931b;
            View view5 = nVar2 != null ? nVar2.f3931b : null;
            View view6 = (View) view4.getTag(R.id.save_overlay_view);
            if (view6 != null) {
                i3 = i6;
                view5 = null;
            } else {
                if (view5 == null || view5.getParent() == null) {
                    if (view5 != null) {
                        view6 = view5;
                        view5 = null;
                        z4 = false;
                    }
                    view5 = null;
                    view6 = null;
                    z4 = true;
                } else {
                    if (i6 == 4 || view4 == view5) {
                        view6 = null;
                        z4 = false;
                    }
                    view5 = null;
                    view6 = null;
                    z4 = true;
                }
                if (!z4) {
                    i3 = i6;
                    view = view5;
                    view5 = view;
                    z7 = false;
                } else if (view4.getParent() == null) {
                    i3 = i6;
                    view6 = view4;
                    z7 = false;
                } else {
                    if (view4.getParent() instanceof View) {
                        View view7 = (View) view4.getParent();
                        if (I(q(view7, true), n(view7, true)).f3943a) {
                            i3 = i6;
                            view = view5;
                            int id = view7.getId();
                            if (view7.getParent() == null && id != -1) {
                                viewGroup.findViewById(id);
                            }
                        } else {
                            boolean z8 = m.f3928a;
                            Matrix matrix = new Matrix();
                            matrix.setTranslate(-view7.getScrollX(), -view7.getScrollY());
                            v2.e eVar = p.f3933a;
                            eVar.Z(view4, matrix);
                            eVar.a0(viewGroup, matrix);
                            RectF rectF = new RectF(0.0f, 0.0f, view4.getWidth(), view4.getHeight());
                            matrix.mapRect(rectF);
                            int iRound2 = Math.round(rectF.left);
                            int iRound3 = Math.round(rectF.top);
                            int iRound4 = Math.round(rectF.right);
                            int iRound5 = Math.round(rectF.bottom);
                            ImageView imageView = new ImageView(view4.getContext());
                            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            if (m.f3928a) {
                                z5 = !view4.isAttachedToWindow();
                                if (viewGroup != null) {
                                    zIsAttachedToWindow = viewGroup.isAttachedToWindow();
                                }
                                z6 = m.f3929b;
                                if (z6 || !z5) {
                                    view = view5;
                                    viewGroup2 = null;
                                    i5 = 0;
                                } else if (zIsAttachedToWindow) {
                                    ViewGroup viewGroup3 = (ViewGroup) view4.getParent();
                                    int iIndexOfChild = viewGroup3.indexOfChild(view4);
                                    viewGroup.getOverlay().add(view4);
                                    viewGroup2 = viewGroup3;
                                    view = view5;
                                    i5 = iIndexOfChild;
                                } else {
                                    i3 = i6;
                                    view = view5;
                                    bitmapCreateBitmap = null;
                                    if (bitmapCreateBitmap != null) {
                                        imageView.setImageBitmap(bitmapCreateBitmap);
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                    imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                    view6 = imageView;
                                }
                                i3 = i6;
                                iRound = Math.round(rectF.width());
                                int iRound6 = Math.round(rectF.height());
                                if (iRound > 0 || iRound6 <= 0) {
                                    bitmapCreateBitmap = null;
                                } else {
                                    float fMin = Math.min(1.0f, 1048576.0f / (iRound * iRound6));
                                    int iRound7 = Math.round(iRound * fMin);
                                    int iRound8 = Math.round(iRound6 * fMin);
                                    matrix.postTranslate(-rectF.left, -rectF.top);
                                    matrix.postScale(fMin, fMin);
                                    if (m.c) {
                                        Picture picture = new Picture();
                                        Canvas canvasBeginRecording = picture.beginRecording(iRound7, iRound8);
                                        canvasBeginRecording.concat(matrix);
                                        view4.draw(canvasBeginRecording);
                                        picture.endRecording();
                                        bitmapCreateBitmap = Bitmap.createBitmap(picture);
                                    } else {
                                        bitmapCreateBitmap = Bitmap.createBitmap(iRound7, iRound8, Bitmap.Config.ARGB_8888);
                                        Canvas canvas = new Canvas(bitmapCreateBitmap);
                                        canvas.concat(matrix);
                                        view4.draw(canvas);
                                    }
                                }
                                if (z6 && z5) {
                                    viewGroup.getOverlay().remove(view4);
                                    viewGroup2.addView(view4, i5);
                                }
                                if (bitmapCreateBitmap != null) {
                                }
                                imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                view6 = imageView;
                            } else {
                                z5 = false;
                            }
                            zIsAttachedToWindow = false;
                            z6 = m.f3929b;
                            if (z6) {
                                view = view5;
                                viewGroup2 = null;
                                i5 = 0;
                                i3 = i6;
                                iRound = Math.round(rectF.width());
                                int iRound62 = Math.round(rectF.height());
                                if (iRound > 0) {
                                    bitmapCreateBitmap = null;
                                    if (z6) {
                                        viewGroup.getOverlay().remove(view4);
                                        viewGroup2.addView(view4, i5);
                                    }
                                    if (bitmapCreateBitmap != null) {
                                    }
                                    imageView.measure(View.MeasureSpec.makeMeasureSpec(iRound4 - iRound2, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound5 - iRound3, 1073741824));
                                    imageView.layout(iRound2, iRound3, iRound4, iRound5);
                                    view6 = imageView;
                                }
                            }
                        }
                    }
                    view5 = view;
                    z7 = false;
                }
            }
            if (view6 != null) {
                if (!z7) {
                    int[] iArr = (int[]) nVar.f3930a.get("android:visibility:screenLocation");
                    int i7 = iArr[0];
                    int i8 = iArr[1];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr2);
                    view6.offsetLeftAndRight((i7 - iArr2[0]) - view6.getLeft());
                    view6.offsetTopAndBottom((i8 - iArr2[1]) - view6.getTop());
                    viewGroup.getOverlay().add(view6);
                }
                w wVar2 = this;
                Animator animatorJ = wVar2.J(viewGroup, view6, nVar, nVar2);
                if (z7) {
                    return animatorJ;
                }
                if (animatorJ == null) {
                    viewGroup.getOverlay().remove(view6);
                    return animatorJ;
                }
                view4.setTag(R.id.save_overlay_view, view6);
                vVar = new v(wVar2, viewGroup, view6, view4);
                wVar = wVar2;
                animator = animatorJ;
            } else {
                w wVar3 = this;
                if (view5 != null) {
                    int visibility = view5.getVisibility();
                    v2.e eVar2 = p.f3933a;
                    eVar2.U(view5, 0);
                    Animator animatorJ2 = wVar3.J(viewGroup, view5, nVar, nVar2);
                    if (animatorJ2 == null) {
                        eVar2.U(view5, visibility);
                        return animatorJ2;
                    }
                    a aVar = new a(view5, i3, true);
                    animatorJ2.addListener(aVar);
                    animatorJ2.addPauseListener(aVar);
                    vVar = aVar;
                    wVar = wVar3;
                    animator = animatorJ2;
                }
            }
            wVar.a(vVar);
            return animator;
        }
        return null;
    }

    @Override // t0.g
    public String[] p() {
        return D;
    }

    @Override // t0.g
    public boolean r(n nVar, n nVar2) {
        if (nVar == null && nVar2 == null) {
            return false;
        }
        if (nVar != null && nVar2 != null && nVar2.f3930a.containsKey("android:visibility:visibility") != nVar.f3930a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b bVarI = I(nVar, nVar2);
        if (bVarI.f3943a) {
            return bVarI.c == 0 || bVarI.f3945d == 0;
        }
        return false;
    }
}
