package a2;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes.dex */
public class b implements TypeEvaluator<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f42a = new b();

    @Override // android.animation.TypeEvaluator
    public Integer evaluate(float f5, Integer num, Integer num2) {
        int iIntValue = num.intValue();
        float f6 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = num2.intValue();
        float f7 = ((iIntValue2 >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fD = androidx.activity.result.a.d(f7, f6, f5, f6);
        float fD2 = androidx.activity.result.a.d(fPow4, fPow, f5, fPow);
        float fD3 = androidx.activity.result.a.d(fPow5, fPow2, f5, fPow2);
        float fD4 = androidx.activity.result.a.d(fPow6, fPow3, f5, fPow3);
        float fPow7 = ((float) Math.pow(fD2, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fD3, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fD4, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fD * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
