package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.util.Xml;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import p.g;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3795b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f3796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f3797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3798f;
    public int g;

    public a(String str, int i3, Object obj) {
        this.f3794a = str;
        this.f3795b = i3;
        b(obj);
    }

    public a(a aVar, Object obj) {
        this.f3794a = aVar.f3794a;
        this.f3795b = aVar.f3795b;
        b(obj);
    }

    public static void a(Context context, XmlPullParser xmlPullParser, HashMap<String, a> map) {
        int integer;
        float dimension;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), d.o);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object string2 = null;
        int i3 = 0;
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i5);
            int i6 = 1;
            if (index == 0) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == 1) {
                string2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                i3 = 6;
            } else {
                if (index == 3) {
                    i6 = 3;
                } else if (index == 2) {
                    i6 = 4;
                } else {
                    if (index == 7) {
                        dimension = TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics());
                    } else if (index == 4) {
                        dimension = typedArrayObtainStyledAttributes.getDimension(index, 0.0f);
                    } else if (index == 5) {
                        string2 = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                        i3 = 2;
                    } else if (index == 6) {
                        integer = typedArrayObtainStyledAttributes.getInteger(index, -1);
                        string2 = Integer.valueOf(integer);
                        i3 = i6;
                    } else if (index == 8) {
                        string2 = typedArrayObtainStyledAttributes.getString(index);
                        i3 = 5;
                    }
                    string2 = Float.valueOf(dimension);
                    i3 = 7;
                }
                integer = typedArrayObtainStyledAttributes.getColor(index, 0);
                string2 = Integer.valueOf(integer);
                i3 = i6;
            }
        }
        if (string != null && string2 != null) {
            map.put(string, new a(string, i3, string2));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void b(Object obj) {
        switch (g.b(this.f3795b)) {
            case 0:
                this.c = ((Integer) obj).intValue();
                break;
            case 1:
            case 6:
                this.f3796d = ((Float) obj).floatValue();
                break;
            case 2:
            case 3:
                this.g = ((Integer) obj).intValue();
                break;
            case 4:
                this.f3797e = (String) obj;
                break;
            case 5:
                this.f3798f = ((Boolean) obj).booleanValue();
                break;
        }
    }
}
