package a2;

import android.util.Property;
import android.view.ViewGroup;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends Property<ViewGroup, Float> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Property<ViewGroup, Float> f43a = new c("childrenAlpha");

    public c(String str) {
        super(Float.class, str);
    }

    @Override // android.util.Property
    public Float get(ViewGroup viewGroup) {
        Float f5 = (Float) viewGroup.getTag(R.id.mtrl_internal_children_alpha_tag);
        return f5 != null ? f5 : Float.valueOf(1.0f);
    }

    @Override // android.util.Property
    public void set(ViewGroup viewGroup, Float f5) {
        ViewGroup viewGroup2 = viewGroup;
        float fFloatValue = f5.floatValue();
        viewGroup2.setTag(R.id.mtrl_internal_children_alpha_tag, Float.valueOf(fFloatValue));
        int childCount = viewGroup2.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            viewGroup2.getChildAt(i3).setAlpha(fFloatValue);
        }
    }
}
