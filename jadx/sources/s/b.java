package s;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray<a> f3799a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SparseArray<androidx.constraintlayout.widget.b> f3800b = new SparseArray<>();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList<C0078b> f3802b = new ArrayList<>();
        public int c;

        public a(Context context, XmlPullParser xmlPullParser) {
            this.c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), d.f3822s);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f3801a = typedArrayObtainStyledAttributes.getResourceId(index, this.f3801a);
                } else if (index == 1) {
                    this.c = typedArrayObtainStyledAttributes.getResourceId(index, this.c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.c);
                    context.getResources().getResourceName(this.c);
                    if ("layout".equals(resourceTypeName)) {
                        new androidx.constraintlayout.widget.b().b((ConstraintLayout) LayoutInflater.from(context).inflate(this.c, (ViewGroup) null));
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    public static class C0078b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3803a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3804b;
        public float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f3805d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3806e;

        public C0078b(Context context, XmlPullParser xmlPullParser) {
            this.f3803a = Float.NaN;
            this.f3804b = Float.NaN;
            this.c = Float.NaN;
            this.f3805d = Float.NaN;
            this.f3806e = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), d.f3823u);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 0) {
                    this.f3806e = typedArrayObtainStyledAttributes.getResourceId(index, this.f3806e);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f3806e);
                    context.getResources().getResourceName(this.f3806e);
                    if ("layout".equals(resourceTypeName)) {
                        new androidx.constraintlayout.widget.b().b((ConstraintLayout) LayoutInflater.from(context).inflate(this.f3806e, (ViewGroup) null));
                    }
                } else if (index == 1) {
                    this.f3805d = typedArrayObtainStyledAttributes.getDimension(index, this.f3805d);
                } else if (index == 2) {
                    this.f3804b = typedArrayObtainStyledAttributes.getDimension(index, this.f3804b);
                } else if (index == 3) {
                    this.c = typedArrayObtainStyledAttributes.getDimension(index, this.c);
                } else if (index == 4) {
                    this.f3803a = typedArrayObtainStyledAttributes.getDimension(index, this.f3803a);
                } else {
                    Log.v("ConstraintLayoutStates", "Unknown tag");
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public b(Context context, ConstraintLayout constraintLayout, int i3) {
        XmlResourceParser xml = context.getResources().getXml(i3);
        try {
            a aVar = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    byte b5 = -1;
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                b5 = 4;
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                b5 = 2;
                            }
                            break;
                        case 1382829617:
                            if (name.equals("StateSet")) {
                                b5 = 1;
                            }
                            break;
                        case 1657696882:
                            if (name.equals("layoutDescription")) {
                                b5 = 0;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b5 = 3;
                            }
                            break;
                    }
                    if (b5 != 0 && b5 != 1) {
                        if (b5 == 2) {
                            a aVar2 = new a(context, xml);
                            this.f3799a.put(aVar2.f3801a, aVar2);
                            aVar = aVar2;
                        } else if (b5 == 3) {
                            C0078b c0078b = new C0078b(context, xml);
                            if (aVar != null) {
                                aVar.f3802b.add(c0078b);
                            }
                        } else if (b5 != 4) {
                            Log.v("ConstraintLayoutStates", "unknown tag " + name);
                        } else {
                            a(context, xml);
                        }
                    }
                }
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d0, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Context context, XmlPullParser xmlPullParser) {
        int eventType;
        b.a aVar;
        b.a aVarD;
        androidx.constraintlayout.widget.b bVar = new androidx.constraintlayout.widget.b();
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i3 = 0; i3 < attributeCount; i3++) {
            if ("id".equals(xmlPullParser.getAttributeName(i3))) {
                String attributeValue = xmlPullParser.getAttributeValue(i3);
                int identifier = attributeValue.contains("/") ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                try {
                    eventType = xmlPullParser.getEventType();
                    aVar = null;
                } catch (IOException e5) {
                    e5.printStackTrace();
                } catch (XmlPullParserException e6) {
                    e6.printStackTrace();
                }
                while (eventType != 1) {
                    if (eventType != 0) {
                        byte b5 = 3;
                        if (eventType == 2) {
                            String name = xmlPullParser.getName();
                            switch (name.hashCode()) {
                                case -2025855158:
                                    b5 = name.equals("Layout") ? (byte) 5 : (byte) -1;
                                    break;
                                case -1984451626:
                                    if (name.equals("Motion")) {
                                        b5 = 6;
                                        break;
                                    }
                                    break;
                                case -1269513683:
                                    if (name.equals("PropertySet")) {
                                        break;
                                    }
                                    break;
                                case -1238332596:
                                    if (name.equals("Transform")) {
                                        b5 = 4;
                                        break;
                                    }
                                    break;
                                case -71750448:
                                    if (name.equals("Guideline")) {
                                        b5 = 1;
                                        break;
                                    }
                                    break;
                                case 1331510167:
                                    if (name.equals("Barrier")) {
                                        b5 = 2;
                                        break;
                                    }
                                    break;
                                case 1791837707:
                                    if (name.equals("CustomAttribute")) {
                                        b5 = 7;
                                        break;
                                    }
                                    break;
                                case 1803088381:
                                    if (name.equals("Constraint")) {
                                        b5 = 0;
                                        break;
                                    }
                                    break;
                                default:
                                    break;
                            }
                            switch (b5) {
                                case 0:
                                    aVarD = bVar.d(context, Xml.asAttributeSet(xmlPullParser));
                                    break;
                                case 1:
                                    aVarD = bVar.d(context, Xml.asAttributeSet(xmlPullParser));
                                    b.C0005b c0005b = aVarD.f724d;
                                    c0005b.f728a = true;
                                    c0005b.f730b = true;
                                    break;
                                case 2:
                                    aVarD = bVar.d(context, Xml.asAttributeSet(xmlPullParser));
                                    aVarD.f724d.f734d0 = 1;
                                    break;
                                case 3:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f723b.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                case 4:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f725e.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                case 5:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.f724d.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                case 6:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    aVar.c.a(context, Xml.asAttributeSet(xmlPullParser));
                                    continue;
                                    break;
                                case 7:
                                    if (aVar == null) {
                                        throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                                    }
                                    s.a.a(context, xmlPullParser, aVar.f726f);
                                    continue;
                                    break;
                            }
                            aVar = aVarD;
                        } else if (eventType != 3) {
                            continue;
                        } else {
                            String name2 = xmlPullParser.getName();
                            if ("ConstraintSet".equals(name2)) {
                                this.f3800b.put(identifier, bVar);
                                return;
                            } else if (name2.equalsIgnoreCase("Constraint")) {
                                bVar.c.put(Integer.valueOf(aVar.f722a), aVar);
                                aVar = null;
                            }
                        }
                    } else {
                        xmlPullParser.getName();
                    }
                    eventType = xmlPullParser.next();
                }
                this.f3800b.put(identifier, bVar);
                return;
            }
        }
    }
}
