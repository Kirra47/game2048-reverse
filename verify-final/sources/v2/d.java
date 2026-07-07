package v2;

/* JADX INFO: loaded from: classes.dex */
public class d extends e {
    @Override // v2.e
    public void B(l lVar, float f5, float f6, float f7) {
        lVar.e(0.0f, f7 * f6, 180.0f, 180.0f - f5);
        double d5 = f7;
        double d6 = f6;
        lVar.d((float) (Math.sin(Math.toRadians(f5)) * d5 * d6), (float) (Math.sin(Math.toRadians(90.0f - f5)) * d5 * d6));
    }
}
