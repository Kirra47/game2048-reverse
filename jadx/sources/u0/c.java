package u0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import android.view.animation.AnimationUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import y.g;
import z.c;

/* JADX INFO: loaded from: classes.dex */
public class c {

    public static class a implements TypeEvaluator<c.a[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public c.a[] f3991a;

        @Override // android.animation.TypeEvaluator
        public c.a[] evaluate(float f5, c.a[] aVarArr, c.a[] aVarArr2) {
            c.a[] aVarArr3 = aVarArr;
            c.a[] aVarArr4 = aVarArr2;
            if (!z.c.a(aVarArr3, aVarArr4)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!z.c.a(this.f3991a, aVarArr3)) {
                this.f3991a = z.c.e(aVarArr3);
            }
            for (int i3 = 0; i3 < aVarArr3.length; i3++) {
                c.a aVar = this.f3991a[i3];
                c.a aVar2 = aVarArr3[i3];
                c.a aVar3 = aVarArr4[i3];
                Objects.requireNonNull(aVar);
                aVar.f4563a = aVar2.f4563a;
                int i5 = 0;
                while (true) {
                    float[] fArr = aVar2.f4564b;
                    if (i5 < fArr.length) {
                        aVar.f4564b[i5] = (aVar3.f4564b[i5] * f5) + ((1.0f - f5) * fArr[i5]);
                        i5++;
                    }
                }
            }
            return this.f3991a;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x034a, code lost:
    
        if (r26 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x034c, code lost:
    
        if (r13 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x034e, code lost:
    
        r1 = new android.animation.Animator[r13.size()];
        r2 = r13.iterator();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x035d, code lost:
    
        if (r2.hasNext() == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x035f, code lost:
    
        r1[r3] = (android.animation.Animator) r2.next();
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x036b, code lost:
    
        if (r27 != 0) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x036d, code lost:
    
        r26.playTogether(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0371, code lost:
    
        r26.playSequentially(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0374, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:135:0x025c A[PHI: r14
      0x025c: PHI (r14v12 float) = (r14v6 float), (r14v7 float) binds: [B:134:0x025a, B:137:0x0264] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Animator a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i3, float f5) throws XmlPullParserException, IOException {
        PropertyValuesHolder[] propertyValuesHolderArr;
        AttributeSet attributeSet2;
        String str;
        PropertyValuesHolder propertyValuesHolderC;
        int size;
        Keyframe keyframeOfFloat;
        Resources resources2 = resources;
        Resources.Theme theme2 = theme;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        int depth = xmlPullParser.getDepth();
        Animator animatorE = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            int i5 = 3;
            boolean z4 = false;
            if (next == 3 && xmlPullParser.getDepth() <= depth) {
                break;
            }
            int i6 = 1;
            if (next == 1) {
                break;
            }
            int i7 = 2;
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    e(context, resources, theme, attributeSet, objectAnimator, f5, xmlPullParser);
                    animatorE = objectAnimator;
                } else if (name.equals("animator")) {
                    animatorE = e(context, resources, theme, attributeSet, null, f5, xmlPullParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayD = g.d(resources2, theme2, attributeSet, u0.a.f3978h);
                    a(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, !g.c(xmlPullParser2, "ordering") ? 0 : typedArrayD.getInt(0, 0), f5);
                    typedArrayD.recycle();
                    animatorE = animatorSet2;
                } else {
                    String str2 = "propertyValuesHolder";
                    if (!name.equals("propertyValuesHolder")) {
                        StringBuilder sbL = androidx.activity.result.a.l("Unknown animator name: ");
                        sbL.append(xmlPullParser.getName());
                        throw new RuntimeException(sbL.toString());
                    }
                    AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                    ArrayList arrayList2 = null;
                    while (true) {
                        int eventType = xmlPullParser.getEventType();
                        if (eventType == i5 || eventType == i6) {
                            break;
                        }
                        if (eventType != i7) {
                            xmlPullParser.next();
                        } else {
                            if (xmlPullParser.getName().equals(str2)) {
                                TypedArray typedArrayD2 = g.d(resources2, theme2, attributeSetAsAttributeSet, u0.a.f3979i);
                                String strB = g.b(typedArrayD2, xmlPullParser2, "propertyName", i5);
                                int i8 = !g.c(xmlPullParser2, "valueType") ? 4 : typedArrayD2.getInt(i7, 4);
                                ArrayList arrayList3 = null;
                                attributeSet2 = attributeSetAsAttributeSet;
                                int i9 = i8;
                                while (true) {
                                    int next2 = xmlPullParser.next();
                                    if (next2 == i5) {
                                        break;
                                    }
                                    int i10 = i5;
                                    if (next2 == 1) {
                                        break;
                                    }
                                    if (xmlPullParser.getName().equals("keyframe")) {
                                        if (i9 == 4) {
                                            TypedArray typedArrayD3 = g.d(resources2, theme2, Xml.asAttributeSet(xmlPullParser), u0.a.f3980j);
                                            TypedValue typedValuePeekValue = !g.c(xmlPullParser2, "value") ? null : typedArrayD3.peekValue(0);
                                            i9 = ((typedValuePeekValue != null) && d(typedValuePeekValue.type)) ? 3 : 0;
                                            typedArrayD3.recycle();
                                        }
                                        String str3 = str2;
                                        TypedArray typedArrayD4 = g.d(resources2, theme2, Xml.asAttributeSet(xmlPullParser), u0.a.f3980j);
                                        float f6 = g.c(xmlPullParser2, "fraction") ? typedArrayD4.getFloat(3, -1.0f) : -1.0f;
                                        TypedValue typedValuePeekValue2 = !g.c(xmlPullParser2, "value") ? null : typedArrayD4.peekValue(0);
                                        boolean z5 = typedValuePeekValue2 != null;
                                        int i11 = i9 == 4 ? (z5 && d(typedValuePeekValue2.type)) ? 3 : 0 : i9;
                                        if (!z5) {
                                            keyframeOfFloat = i11 == 0 ? Keyframe.ofFloat(f6) : Keyframe.ofInt(f6);
                                        } else if (i11 == 0) {
                                            keyframeOfFloat = Keyframe.ofFloat(f6, !g.c(xmlPullParser2, "value") ? 0.0f : typedArrayD4.getFloat(0, 0.0f));
                                        } else if (i11 == 1 || i11 == 3) {
                                            keyframeOfFloat = Keyframe.ofInt(f6, !g.c(xmlPullParser2, "value") ? 0 : typedArrayD4.getInt(0, 0));
                                        } else {
                                            keyframeOfFloat = null;
                                        }
                                        int resourceId = !g.c(xmlPullParser2, "interpolator") ? 0 : typedArrayD4.getResourceId(1, 0);
                                        if (resourceId > 0) {
                                            keyframeOfFloat.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
                                        }
                                        typedArrayD4.recycle();
                                        if (keyframeOfFloat != null) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(keyframeOfFloat);
                                        }
                                        xmlPullParser.next();
                                        i5 = 3;
                                        resources2 = resources;
                                        theme2 = theme;
                                        str2 = str3;
                                    } else {
                                        resources2 = resources;
                                        theme2 = theme;
                                        i5 = i10;
                                    }
                                }
                                str = str2;
                                if (arrayList3 == null || (size = arrayList3.size()) <= 0) {
                                    i5 = 3;
                                    propertyValuesHolderC = null;
                                } else {
                                    Keyframe keyframe = (Keyframe) arrayList3.get(0);
                                    Keyframe keyframe2 = (Keyframe) arrayList3.get(size - 1);
                                    float fraction = keyframe2.getFraction();
                                    if (fraction < 1.0f) {
                                        if (fraction < 0.0f) {
                                            keyframe2.setFraction(1.0f);
                                        } else {
                                            arrayList3.add(arrayList3.size(), b(keyframe2, 1.0f));
                                            size++;
                                        }
                                    }
                                    float fraction2 = keyframe.getFraction();
                                    if (fraction2 != 0.0f) {
                                        if (fraction2 < 0.0f) {
                                            keyframe.setFraction(0.0f);
                                        } else {
                                            arrayList3.add(0, b(keyframe, 0.0f));
                                            size++;
                                        }
                                    }
                                    Keyframe[] keyframeArr = new Keyframe[size];
                                    arrayList3.toArray(keyframeArr);
                                    int i12 = 0;
                                    while (i12 < size) {
                                        Keyframe keyframe3 = keyframeArr[i12];
                                        float f7 = 0.0f;
                                        if (keyframe3.getFraction() < 0.0f) {
                                            if (i12 == 0) {
                                                keyframe3.setFraction(f7);
                                            } else {
                                                int i13 = size - 1;
                                                f7 = 1.0f;
                                                if (i12 != i13) {
                                                    int i14 = i12;
                                                    for (int i15 = i12 + 1; i15 < i13 && keyframeArr[i15].getFraction() < 0.0f; i15++) {
                                                        i14 = i15;
                                                    }
                                                    float fraction3 = (keyframeArr[i14 + 1].getFraction() - keyframeArr[i12 - 1].getFraction()) / ((i14 - i12) + 2);
                                                    int i16 = i12;
                                                    while (i16 <= i14) {
                                                        keyframeArr[i16].setFraction(keyframeArr[i16 - 1].getFraction() + fraction3);
                                                        i16++;
                                                        size = size;
                                                    }
                                                }
                                            }
                                        }
                                        i12++;
                                        size = size;
                                    }
                                    propertyValuesHolderC = PropertyValuesHolder.ofKeyframe(strB, keyframeArr);
                                    i5 = 3;
                                    if (i9 == 3) {
                                        propertyValuesHolderC.setEvaluator(d.f3992a);
                                    }
                                }
                                if (propertyValuesHolderC == null) {
                                    propertyValuesHolderC = c(typedArrayD2, i8, 0, 1, strB);
                                }
                                if (propertyValuesHolderC != null) {
                                    if (arrayList2 == null) {
                                        arrayList2 = new ArrayList();
                                    }
                                    arrayList2.add(propertyValuesHolderC);
                                }
                                typedArrayD2.recycle();
                                i6 = 1;
                            } else {
                                attributeSet2 = attributeSetAsAttributeSet;
                                str = str2;
                            }
                            xmlPullParser.next();
                            i7 = 2;
                            resources2 = resources;
                            theme2 = theme;
                            xmlPullParser2 = xmlPullParser;
                            attributeSetAsAttributeSet = attributeSet2;
                            str2 = str;
                        }
                    }
                    if (arrayList2 != null) {
                        int size2 = arrayList2.size();
                        propertyValuesHolderArr = new PropertyValuesHolder[size2];
                        for (int i17 = 0; i17 < size2; i17++) {
                            propertyValuesHolderArr[i17] = (PropertyValuesHolder) arrayList2.get(i17);
                        }
                    } else {
                        propertyValuesHolderArr = null;
                    }
                    if (propertyValuesHolderArr != null && (animatorE instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorE).setValues(propertyValuesHolderArr);
                    }
                    z4 = true;
                }
                if (animatorSet != null && !z4) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorE);
                }
                resources2 = resources;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
        }
    }

    public static Keyframe b(Keyframe keyframe, float f5) {
        return keyframe.getType() == Float.TYPE ? Keyframe.ofFloat(f5) : keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f5) : Keyframe.ofObject(f5);
    }

    public static PropertyValuesHolder c(TypedArray typedArray, int i3, int i5, int i6, String str) {
        PropertyValuesHolder propertyValuesHolderOfInt;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i5);
        boolean z4 = typedValuePeekValue != null;
        int i7 = z4 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i6);
        boolean z5 = typedValuePeekValue2 != null;
        int i8 = z5 ? typedValuePeekValue2.type : 0;
        if (i3 == 4) {
            i3 = ((z4 && d(i7)) || (z5 && d(i8))) ? 3 : 0;
        }
        boolean z6 = i3 == 0;
        PropertyValuesHolder propertyValuesHolder = null;
        if (i3 != 2) {
            d dVar = i3 == 3 ? d.f3992a : null;
            if (z6) {
                if (z4) {
                    float dimension = i7 == 5 ? typedArray.getDimension(i5, 0.0f) : typedArray.getFloat(i5, 0.0f);
                    if (z5) {
                        propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension, i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                    } else {
                        propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, dimension);
                    }
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofFloat(str, i8 == 5 ? typedArray.getDimension(i6, 0.0f) : typedArray.getFloat(i6, 0.0f));
                }
            } else {
                if (!z4) {
                    if (z5) {
                        propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : d(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0));
                    }
                    if (propertyValuesHolder == null && dVar != null) {
                        propertyValuesHolder.setEvaluator(dVar);
                        return propertyValuesHolder;
                    }
                }
                int dimension2 = i7 == 5 ? (int) typedArray.getDimension(i5, 0.0f) : d(i7) ? typedArray.getColor(i5, 0) : typedArray.getInt(i5, 0);
                if (z5) {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2, i8 == 5 ? (int) typedArray.getDimension(i6, 0.0f) : d(i8) ? typedArray.getColor(i6, 0) : typedArray.getInt(i6, 0));
                } else {
                    propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, dimension2);
                }
            }
            propertyValuesHolder = propertyValuesHolderOfInt;
            return propertyValuesHolder == null ? propertyValuesHolder : propertyValuesHolder;
        }
        String string = typedArray.getString(i5);
        String string2 = typedArray.getString(i6);
        c.a[] aVarArrC = z.c.c(string);
        c.a[] aVarArrC2 = z.c.c(string2);
        if (aVarArrC == null && aVarArrC2 == null) {
            return null;
        }
        if (aVarArrC == null) {
            if (aVarArrC2 != null) {
                return PropertyValuesHolder.ofObject(str, new a(), aVarArrC2);
            }
            return null;
        }
        a aVar = new a();
        if (aVarArrC2 == null) {
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC);
        } else {
            if (!z.c.a(aVarArrC, aVarArrC2)) {
                throw new InflateException(" Can't morph from " + string + " to " + string2);
            }
            propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, aVar, aVarArrC, aVarArrC2);
        }
        return propertyValuesHolderOfObject;
    }

    public static boolean d(int i3) {
        return i3 >= 28 && i3 <= 31;
    }

    public static ValueAnimator e(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f5, XmlPullParser xmlPullParser) {
        ValueAnimator valueAnimator2;
        TypedArray typedArray;
        TypedArray typedArray2;
        ValueAnimator valueAnimator3;
        TypedArray typedArrayD = g.d(resources, theme, attributeSet, u0.a.g);
        TypedArray typedArrayD2 = g.d(resources, theme, attributeSet, u0.a.f3981k);
        ValueAnimator valueAnimator4 = valueAnimator == null ? new ValueAnimator() : valueAnimator;
        long j3 = g.c(xmlPullParser, "duration") ? typedArrayD.getInt(1, 300) : 300;
        int resourceId = 0;
        long j5 = !g.c(xmlPullParser, "startOffset") ? 0 : typedArrayD.getInt(2, 0);
        int i3 = !g.c(xmlPullParser, "valueType") ? 4 : typedArrayD.getInt(7, 4);
        if (g.c(xmlPullParser, "valueFrom") && g.c(xmlPullParser, "valueTo")) {
            if (i3 == 4) {
                TypedValue typedValuePeekValue = typedArrayD.peekValue(5);
                boolean z4 = typedValuePeekValue != null;
                int i5 = z4 ? typedValuePeekValue.type : 0;
                TypedValue typedValuePeekValue2 = typedArrayD.peekValue(6);
                boolean z5 = typedValuePeekValue2 != null;
                i3 = ((z4 && d(i5)) || (z5 && d(z5 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
            }
            PropertyValuesHolder propertyValuesHolderC = c(typedArrayD, i3, 5, 6, "");
            if (propertyValuesHolderC != null) {
                valueAnimator4.setValues(propertyValuesHolderC);
            }
        }
        valueAnimator4.setDuration(j3);
        valueAnimator4.setStartDelay(j5);
        valueAnimator4.setRepeatCount(!g.c(xmlPullParser, "repeatCount") ? 0 : typedArrayD.getInt(3, 0));
        valueAnimator4.setRepeatMode(!g.c(xmlPullParser, "repeatMode") ? 1 : typedArrayD.getInt(4, 1));
        if (typedArrayD2 != null) {
            ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator4;
            String strB = g.b(typedArrayD2, xmlPullParser, "pathData", 1);
            if (strB != null) {
                String strB2 = g.b(typedArrayD2, xmlPullParser, "propertyXName", 2);
                String strB3 = g.b(typedArrayD2, xmlPullParser, "propertyYName", 3);
                if (strB2 == null && strB3 == null) {
                    throw new InflateException(typedArrayD2.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
                }
                Path pathD = z.c.d(strB);
                float f6 = 0.5f * f5;
                PathMeasure pathMeasure = new PathMeasure(pathD, false);
                ArrayList arrayList = new ArrayList();
                arrayList.add(Float.valueOf(0.0f));
                float length = 0.0f;
                do {
                    length += pathMeasure.getLength();
                    arrayList.add(Float.valueOf(length));
                } while (pathMeasure.nextContour());
                PathMeasure pathMeasure2 = new PathMeasure(pathD, false);
                int iMin = Math.min(100, ((int) (length / f6)) + 1);
                float[] fArr = new float[iMin];
                float[] fArr2 = new float[iMin];
                float[] fArr3 = new float[2];
                float f7 = length / (iMin - 1);
                valueAnimator2 = valueAnimator4;
                typedArray = typedArrayD;
                int i6 = 0;
                float f8 = 0.0f;
                while (true) {
                    if (resourceId >= iMin) {
                        break;
                    }
                    int i7 = iMin;
                    pathMeasure2.getPosTan(f8 - ((Float) arrayList.get(i6)).floatValue(), fArr3, null);
                    fArr[resourceId] = fArr3[0];
                    fArr2[resourceId] = fArr3[1];
                    f8 += f7;
                    int i8 = i6 + 1;
                    if (i8 < arrayList.size() && f8 > ((Float) arrayList.get(i8)).floatValue()) {
                        pathMeasure2.nextContour();
                        i6 = i8;
                    }
                    resourceId++;
                    iMin = i7;
                }
                PropertyValuesHolder propertyValuesHolderOfFloat = strB2 != null ? PropertyValuesHolder.ofFloat(strB2, fArr) : null;
                PropertyValuesHolder propertyValuesHolderOfFloat2 = strB3 != null ? PropertyValuesHolder.ofFloat(strB3, fArr2) : null;
                if (propertyValuesHolderOfFloat == null) {
                    resourceId = 0;
                    objectAnimator.setValues(propertyValuesHolderOfFloat2);
                } else {
                    resourceId = 0;
                    if (propertyValuesHolderOfFloat2 == null) {
                        objectAnimator.setValues(propertyValuesHolderOfFloat);
                    } else {
                        objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
                    }
                }
            } else {
                valueAnimator2 = valueAnimator4;
                typedArray = typedArrayD;
                objectAnimator.setPropertyName(g.b(typedArrayD2, xmlPullParser, "propertyName", 0));
            }
        } else {
            valueAnimator2 = valueAnimator4;
            typedArray = typedArrayD;
        }
        if (g.c(xmlPullParser, "interpolator")) {
            typedArray2 = typedArray;
            resourceId = typedArray2.getResourceId(resourceId, resourceId);
        } else {
            typedArray2 = typedArray;
        }
        if (resourceId > 0) {
            valueAnimator3 = valueAnimator2;
            valueAnimator3.setInterpolator(AnimationUtils.loadInterpolator(context, resourceId));
        } else {
            valueAnimator3 = valueAnimator2;
        }
        typedArray2.recycle();
        if (typedArrayD2 != null) {
            typedArrayD2.recycle();
        }
        return valueAnimator3;
    }
}
