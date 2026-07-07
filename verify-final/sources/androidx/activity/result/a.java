package androidx.activity.result;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.a0;
import androidx.fragment.app.m;
import androidx.recyclerview.widget.RecyclerView;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    public static void a(int i3, View view) {
        int i5;
        if (i3 == 0) {
            throw null;
        }
        int i6 = i3 - 1;
        if (i6 == 0) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                if (a0.N(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Removing view " + view + " from container " + viewGroup);
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (i6 == 1) {
            if (a0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to VISIBLE");
            }
            i5 = 0;
        } else if (i6 == 2) {
            if (a0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to GONE");
            }
            i5 = 8;
        } else {
            if (i6 != 3) {
                return;
            }
            if (a0.N(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Setting view " + view + " to INVISIBLE");
            }
            i5 = 4;
        }
        view.setVisibility(i5);
    }

    public static int b(int i3) {
        if (i3 == 0) {
            return 2;
        }
        if (i3 == 4) {
            return 4;
        }
        if (i3 == 8) {
            return 3;
        }
        throw new IllegalArgumentException(f("Unknown visibility ", i3));
    }

    public static int c(View view) {
        if (view.getAlpha() == 0.0f && view.getVisibility() == 0) {
            return 4;
        }
        return b(view.getVisibility());
    }

    public static float d(float f5, float f6, float f7, float f8) {
        return ((f5 - f6) * f7) + f8;
    }

    public static String e(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.A());
        return sb.toString();
    }

    public static String f(String str, int i3) {
        return str + i3;
    }

    public static String g(String str, long j3) {
        return str + j3;
    }

    public static String h(String str, m mVar, String str2) {
        return str + mVar + str2;
    }

    public static String i(String str, String str2) {
        return str + str2;
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(XmlPullParser xmlPullParser, StringBuilder sb, String str) {
        sb.append(xmlPullParser.getPositionDescription());
        sb.append(str);
        return sb.toString();
    }

    public static StringBuilder l(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static /* synthetic */ String m(int i3) {
        return i3 == 1 ? "NONE" : i3 == 2 ? "ADDING" : i3 == 3 ? "REMOVING" : "null";
    }

    public static /* synthetic */ String n(int i3) {
        return i3 == 1 ? "REMOVED" : i3 == 2 ? "VISIBLE" : i3 == 3 ? "GONE" : i3 == 4 ? "INVISIBLE" : "null";
    }

    public static /* synthetic */ String o(int i3) {
        return i3 == 1 ? "INITIALIZE" : i3 == 2 ? "SWITCH_TO_SOURCE_SERVICE" : i3 == 3 ? "DECODE_DATA" : "null";
    }

    public static /* synthetic */ String p(int i3) {
        return i3 == 1 ? "INITIALIZE" : i3 == 2 ? "RESOURCE_CACHE" : i3 == 3 ? "DATA_CACHE" : i3 == 4 ? "SOURCE" : i3 == 5 ? "ENCODE" : i3 == 6 ? "FINISHED" : "null";
    }

    public static /* synthetic */ String q(int i3) {
        return i3 == 1 ? "UNKNOWN" : i3 == 2 ? "HORIZONTAL_DIMENSION" : i3 == 3 ? "VERTICAL_DIMENSION" : i3 == 4 ? "LEFT" : i3 == 5 ? "RIGHT" : i3 == 6 ? "TOP" : i3 == 7 ? "BOTTOM" : i3 == 8 ? "BASELINE" : "null";
    }
}
