package p2;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;
import com.google.android.material.floatingactionbutton.d;

/* JADX INFO: loaded from: classes.dex */
public class a implements TypeEvaluator<Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FloatEvaluator f3571a = new FloatEvaluator();

    public a(d dVar) {
    }

    @Override // android.animation.TypeEvaluator
    public Float evaluate(float f5, Float f6, Float f7) {
        float fFloatValue = this.f3571a.evaluate(f5, (Number) f6, (Number) f7).floatValue();
        if (fFloatValue < 0.1f) {
            fFloatValue = 0.0f;
        }
        return Float.valueOf(fFloatValue);
    }
}
