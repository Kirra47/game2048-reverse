package q2;

import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class i {
    public float c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<b> f3731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public s2.d f3732f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f3728a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.activity.result.d f3729b = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3730d = true;

    public class a extends androidx.activity.result.d {
        public a() {
        }

        @Override // androidx.activity.result.d
        public void o(int i3) {
            i iVar = i.this;
            iVar.f3730d = true;
            b bVar = iVar.f3731e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // androidx.activity.result.d
        public void p(Typeface typeface, boolean z4) {
            if (z4) {
                return;
            }
            i iVar = i.this;
            iVar.f3730d = true;
            b bVar = iVar.f3731e.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public i(b bVar) {
        this.f3731e = new WeakReference<>(null);
        this.f3731e = new WeakReference<>(bVar);
    }

    public float a(String str) {
        if (!this.f3730d) {
            return this.c;
        }
        float fMeasureText = str == null ? 0.0f : this.f3728a.measureText((CharSequence) str, 0, str.length());
        this.c = fMeasureText;
        this.f3730d = false;
        return fMeasureText;
    }
}
