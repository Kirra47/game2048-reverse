package b3;

import android.widget.CompoundButton;
import com.magicalstory.game2048.settingActivity;
import com.tencent.mmkv.MMKV;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t implements CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ t f1635b = new t(0);
    public static final /* synthetic */ t c = new t(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ t f1636d = new t(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1637a;

    public /* synthetic */ t(int i3) {
        this.f1637a = i3;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
        switch (this.f1637a) {
            case 0:
                int i3 = settingActivity.f2285u;
                MMKV.b().c("music_kit", z4);
                break;
            case 1:
                int i5 = settingActivity.f2285u;
                MMKV.b().c("music", z4);
                break;
            default:
                int i6 = settingActivity.f2285u;
                MMKV.b().c("vibrator", z4);
                break;
        }
    }
}
