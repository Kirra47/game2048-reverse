package b3;

import android.widget.NumberPicker;

/* JADX INFO: loaded from: classes.dex */
public final class x implements NumberPicker.Formatter {
    @Override // android.widget.NumberPicker.Formatter
    public String format(int i3) {
        return String.valueOf(1 << i3);
    }
}
