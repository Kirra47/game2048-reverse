package w3;

/* JADX INFO: loaded from: classes.dex */
public final class h extends s3.c implements r3.c<CharSequence, Integer, m3.c<? extends Integer, ? extends Integer>> {
    public final /* synthetic */ char[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4237h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(char[] cArr, boolean z4) {
        super(2);
        this.g = cArr;
        this.f4237h = z4;
    }

    @Override // r3.c
    public m3.c<? extends Integer, ? extends Integer> i(CharSequence charSequence, Integer num) {
        CharSequence charSequence2 = charSequence;
        int iIntValue = num.intValue();
        s.d.z(charSequence2, "$receiver");
        int iE0 = j.E0(charSequence2, this.g, iIntValue, this.f4237h);
        if (iE0 < 0) {
            return null;
        }
        return new m3.c<>(Integer.valueOf(iE0), 1);
    }
}
