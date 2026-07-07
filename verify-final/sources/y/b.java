package y;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Shader f4482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f4483b;
    public int c;

    public b(Shader shader, ColorStateList colorStateList, int i3) {
        this.f4482a = shader;
        this.f4483b = colorStateList;
        this.c = i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        if (r11 == 2) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01eb, code lost:
    
        r4 = r0.f4493a;
        r0 = r0.f4494b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f1, code lost:
    
        if (r7 == 1) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f3, code lost:
    
        if (r7 == 2) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01f5, code lost:
    
        r1 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01f8, code lost:
    
        r1 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01fb, code lost:
    
        r1 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01fd, code lost:
    
        r3 = new android.graphics.LinearGradient(r12, r26, r25, r24, r4, r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x020e, code lost:
    
        r3 = new android.graphics.SweepGradient(r21, r22, r0.f4493a, r0.f4494b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x021c, code lost:
    
        r9 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0223, code lost:
    
        if (r23 <= 0.0f) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0225, code lost:
    
        r1 = r0.f4493a;
        r0 = r0.f4494b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022c, code lost:
    
        if (r7 == 1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x022f, code lost:
    
        if (r7 == 2) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0231, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0234, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0237, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0239, code lost:
    
        r3 = new android.graphics.RadialGradient(r21, r9, r23, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0251, code lost:
    
        return new y.b(r3, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0259, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01cd, code lost:
    
        if (r15.size() <= 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cf, code lost:
    
        r0 = new y.d(r15, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01d5, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01d6, code lost:
    
        if (r0 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01dc, code lost:
    
        if (r19 == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01de, code lost:
    
        r0 = new y.d(r5, r6, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e2, code lost:
    
        r0 = new y.d(r5, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e6, code lost:
    
        if (r11 == 1) goto L109;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(Resources resources, int i3, Resources.Theme theme) {
        int next;
        float f5;
        float f6;
        float f7;
        XmlResourceParser xml = resources.getXml(i3);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        Objects.requireNonNull(name);
        if (!name.equals("gradient")) {
            if (name.equals("selector")) {
                ColorStateList colorStateListB = a.b(resources, xml, attributeSetAsAttributeSet, theme);
                return new b(null, colorStateListB, colorStateListB.getDefaultColor());
            }
            throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
        }
        String name2 = xml.getName();
        if (!name2.equals("gradient")) {
            throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
        }
        TypedArray typedArrayD = g.d(resources, theme, attributeSetAsAttributeSet, s.d.A);
        float f8 = !g.c(xml, "startX") ? 0.0f : typedArrayD.getFloat(8, 0.0f);
        float f9 = !g.c(xml, "startY") ? 0.0f : typedArrayD.getFloat(9, 0.0f);
        float f10 = !g.c(xml, "endX") ? 0.0f : typedArrayD.getFloat(10, 0.0f);
        float f11 = !g.c(xml, "endY") ? 0.0f : typedArrayD.getFloat(11, 0.0f);
        float f12 = !g.c(xml, "centerX") ? 0.0f : typedArrayD.getFloat(3, 0.0f);
        float f13 = !g.c(xml, "centerY") ? 0.0f : typedArrayD.getFloat(4, 0.0f);
        int i5 = !g.c(xml, "type") ? 0 : typedArrayD.getInt(2, 0);
        int color = !g.c(xml, "startColor") ? 0 : typedArrayD.getColor(0, 0);
        boolean zC = g.c(xml, "centerColor");
        int color2 = !g.c(xml, "centerColor") ? 0 : typedArrayD.getColor(7, 0);
        int color3 = !g.c(xml, "endColor") ? 0 : typedArrayD.getColor(1, 0);
        float f14 = f12;
        int i6 = g.c(xml, "tileMode") ? typedArrayD.getInt(6, 0) : 0;
        if (g.c(xml, "gradientRadius")) {
            f5 = f13;
            f6 = typedArrayD.getFloat(5, 0.0f);
        } else {
            f5 = f13;
            f6 = 0.0f;
        }
        typedArrayD.recycle();
        int depth = xml.getDepth() + 1;
        float f15 = f6;
        ArrayList arrayList = new ArrayList(20);
        float f16 = f11;
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next2 = xml.next();
            float f17 = f10;
            if (next2 == 1) {
                f7 = f9;
                break;
            }
            int depth2 = xml.getDepth();
            f7 = f9;
            if (depth2 < depth && next2 == 3) {
                break;
            }
            if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                TypedArray typedArrayD2 = g.d(resources, theme, attributeSetAsAttributeSet, s.d.B);
                boolean zHasValue = typedArrayD2.hasValue(0);
                boolean zHasValue2 = typedArrayD2.hasValue(1);
                if (!zHasValue || !zHasValue2) {
                    break;
                }
                int color4 = typedArrayD2.getColor(0, 0);
                float f18 = typedArrayD2.getFloat(1, 0.0f);
                typedArrayD2.recycle();
                arrayList2.add(Integer.valueOf(color4));
                arrayList.add(Float.valueOf(f18));
            }
            f10 = f17;
            f9 = f7;
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
    }

    public boolean b() {
        return this.f4482a != null;
    }

    public boolean c() {
        ColorStateList colorStateList;
        return this.f4482a == null && (colorStateList = this.f4483b) != null && colorStateList.isStateful();
    }

    public boolean d(int[] iArr) {
        if (c()) {
            ColorStateList colorStateList = this.f4483b;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != this.c) {
                this.c = colorForState;
                return true;
            }
        }
        return false;
    }
}
