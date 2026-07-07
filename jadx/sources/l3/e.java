package l3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {
    public final /* synthetic */ int c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FrameLayout frameLayout, f fVar, boolean z4) {
        super(fVar, z4);
        s.d.A(frameLayout, "frameLayout");
        s.d.A(fVar, "tag");
        this.f3369d = frameLayout;
    }

    public View a(Context context, boolean z4) {
        int iA;
        int i3;
        int iA2;
        int i5;
        int iA3 = -1;
        switch (this.c) {
            case 0:
                View viewFindViewWithTag = ((FrameLayout) this.f3369d).findViewWithTag(this.f3366a.a());
                if (this.f3367b) {
                    i5 = 5;
                    iA3 = f3.a.a();
                    iA2 = -1;
                } else {
                    iA2 = f3.a.a();
                    i5 = 80;
                }
                if (viewFindViewWithTag == null) {
                    viewFindViewWithTag = new View(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iA3, iA2);
                    layoutParams.gravity = i5;
                    viewFindViewWithTag.setLayoutParams(layoutParams);
                    viewFindViewWithTag.setTag(this.f3366a.a());
                    ((FrameLayout) this.f3369d).addView(viewFindViewWithTag);
                }
                ViewGroup.LayoutParams layoutParams2 = viewFindViewWithTag.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new m3.e("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                if (this.f3367b) {
                    layoutParams3.rightMargin = z4 ? -f3.a.a() : 0;
                } else {
                    layoutParams3.bottomMargin = z4 ? -f3.a.a() : 0;
                }
                viewFindViewWithTag.setLayoutParams(layoutParams3);
                return viewFindViewWithTag;
            default:
                View viewFindViewWithTag2 = ((RelativeLayout) this.f3369d).findViewWithTag(this.f3366a.a());
                if (this.f3367b) {
                    i3 = 11;
                    iA3 = f3.a.a();
                    iA = -1;
                } else {
                    iA = f3.a.a();
                    i3 = 12;
                }
                if (viewFindViewWithTag2 == null) {
                    viewFindViewWithTag2 = new View(context);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iA3, iA);
                    layoutParams4.addRule(i3);
                    viewFindViewWithTag2.setLayoutParams(layoutParams4);
                    viewFindViewWithTag2.setTag(this.f3366a.a());
                    ((RelativeLayout) this.f3369d).addView(viewFindViewWithTag2);
                }
                ViewGroup.LayoutParams layoutParams5 = viewFindViewWithTag2.getLayoutParams();
                if (layoutParams5 == null) {
                    throw new m3.e("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                if (this.f3367b) {
                    layoutParams6.rightMargin = z4 ? -f3.a.a() : 0;
                } else {
                    layoutParams6.bottomMargin = z4 ? -f3.a.a() : 0;
                }
                viewFindViewWithTag2.setLayoutParams(layoutParams6);
                return viewFindViewWithTag2;
        }
    }

    public View b(Context context, boolean z4) {
        switch (this.c) {
            case 0:
                View viewFindViewWithTag = ((FrameLayout) this.f3369d).findViewWithTag(this.f3366a.b());
                if (viewFindViewWithTag == null) {
                    viewFindViewWithTag = new View(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, f3.a.b());
                    layoutParams.gravity = 48;
                    viewFindViewWithTag.setLayoutParams(layoutParams);
                    viewFindViewWithTag.setTag(this.f3366a.b());
                    ((FrameLayout) this.f3369d).addView(viewFindViewWithTag);
                }
                ViewGroup.LayoutParams layoutParams2 = viewFindViewWithTag.getLayoutParams();
                if (layoutParams2 == null) {
                    throw new m3.e("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                }
                FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
                layoutParams3.topMargin = z4 ? -f3.a.b() : 0;
                viewFindViewWithTag.setLayoutParams(layoutParams3);
                return viewFindViewWithTag;
            default:
                View viewFindViewWithTag2 = ((RelativeLayout) this.f3369d).findViewWithTag(this.f3366a.b());
                if (viewFindViewWithTag2 == null) {
                    viewFindViewWithTag2 = new View(context);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, f3.a.b());
                    layoutParams4.addRule(10);
                    viewFindViewWithTag2.setLayoutParams(layoutParams4);
                    viewFindViewWithTag2.setTag(this.f3366a.b());
                    ((RelativeLayout) this.f3369d).addView(viewFindViewWithTag2);
                }
                ViewGroup.LayoutParams layoutParams5 = viewFindViewWithTag2.getLayoutParams();
                if (layoutParams5 == null) {
                    throw new m3.e("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                layoutParams6.topMargin = z4 ? -f3.a.b() : 0;
                viewFindViewWithTag2.setLayoutParams(layoutParams6);
                return viewFindViewWithTag2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(RelativeLayout relativeLayout, f fVar, boolean z4) {
        super(fVar, z4);
        s.d.A(relativeLayout, "relativeLayout");
        s.d.A(fVar, "tag");
        this.f3369d = relativeLayout;
    }
}
