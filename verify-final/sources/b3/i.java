package b3;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class i implements View.OnTouchListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f1581f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1582h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1584j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1585k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f1586m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1587n;
    public int o = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1588p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1589q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1590r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Context f1591s;

    public i(o oVar, Context context) {
        this.f1591s = context;
        this.f1581f = oVar;
    }

    public final boolean a(int i3, int i5) {
        return c(1) && b((float) i3, this.g, (float) (i3 + this.f1581f.f1625s)) && b((float) i5, this.f1582h, (float) (i5 + this.f1581f.f1625s));
    }

    public final boolean b(float f5, float f6, float f7) {
        return f5 <= f6 && f6 <= f7;
    }

    public final boolean c(int i3) {
        float fD = d();
        int i5 = this.f1581f.f1625s;
        return fD <= ((float) ((i5 * i5) * i3));
    }

    public final float d() {
        float f5 = this.g;
        float f6 = this.f1586m;
        float f7 = (f5 - f6) * (f5 - f6);
        float f8 = this.f1582h;
        float f9 = this.f1587n;
        return androidx.activity.result.a.d(f8, f9, f8 - f9, f7);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 7 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Found unreachable blocks
        	at jadx.core.dex.visitors.blocks.DominatorTree.sortBlocks(DominatorTree.java:34)
        	at jadx.core.dex.visitors.blocks.DominatorTree.compute(DominatorTree.java:24)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.computeDominators(BlockProcessor.java:253)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:56)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(android.view.View r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instruction units count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.i.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
