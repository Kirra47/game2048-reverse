package b3;

import android.media.AudioAttributes;
import android.media.SoundPool;
import com.tencent.mmkv.MMKV;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final SoundPool f1573b = new SoundPool.Builder().setMaxStreams(16).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(2).build()).build();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static HashMap<Integer, Integer> f1572a = new HashMap<>();

    public static void a(int i3) {
        if (MMKV.b().a("music", true) || i3 != 5) {
            if (MMKV.b().a("music_kit", false) || i3 != 4) {
                f1573b.play(f1572a.get(Integer.valueOf(i3)).intValue(), 1.0f, 1.0f, 1, 0, 1.0f);
            }
        }
    }
}
