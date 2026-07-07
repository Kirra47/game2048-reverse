package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.google.android.material.button.MaterialButton;
import com.magicalstory.game2048.R;
import g0.o;
import g0.q;
import h0.b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.TreeMap;
import java.util.WeakHashMap;
import q2.k;
import q2.n;
import v2.i;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f1850p = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<d> f1851f;
    public final c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f1852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashSet<e> f1853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Comparator<MaterialButton> f1854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer[] f1855k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1856m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1857n;
    public int o;

    public class a implements Comparator<MaterialButton> {
        public a() {
        }

        @Override // java.util.Comparator
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            MaterialButton materialButton3 = materialButton;
            MaterialButton materialButton4 = materialButton2;
            int iCompareTo = Boolean.valueOf(materialButton3.isChecked()).compareTo(Boolean.valueOf(materialButton4.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton3.isPressed()).compareTo(Boolean.valueOf(materialButton4.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton3)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton4)));
        }
    }

    public class b extends g0.a {
        public b() {
        }

        @Override // g0.a
        public void d(View view, h0.b bVar) {
            this.f2907a.onInitializeAccessibilityNodeInfo(view, bVar.f3054a);
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            int i3 = MaterialButtonToggleGroup.f1850p;
            Objects.requireNonNull(materialButtonToggleGroup);
            int i5 = -1;
            if (view instanceof MaterialButton) {
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    if (i6 >= materialButtonToggleGroup.getChildCount()) {
                        break;
                    }
                    if (materialButtonToggleGroup.getChildAt(i6) == view) {
                        i5 = i7;
                        break;
                    }
                    if ((materialButtonToggleGroup.getChildAt(i6) instanceof MaterialButton) && materialButtonToggleGroup.d(i6)) {
                        i7++;
                    }
                    i6++;
                }
            }
            bVar.j(b.c.a(0, 1, i5, 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    public class c implements MaterialButton.a {
        public c(a aVar) {
        }

        @Override // com.google.android.material.button.MaterialButton.a
        public void a(MaterialButton materialButton, boolean z4) {
            MaterialButtonToggleGroup materialButtonToggleGroup = MaterialButtonToggleGroup.this;
            if (materialButtonToggleGroup.l) {
                return;
            }
            if (materialButtonToggleGroup.f1856m) {
                materialButtonToggleGroup.o = z4 ? materialButton.getId() : -1;
            }
            if (MaterialButtonToggleGroup.this.f(materialButton.getId(), z4)) {
                MaterialButtonToggleGroup.this.b(materialButton.getId(), materialButton.isChecked());
            }
            MaterialButtonToggleGroup.this.invalidate();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final v2.c f1861e = new v2.a(0.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public v2.c f1862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public v2.c f1863b;
        public v2.c c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public v2.c f1864d;

        public d(v2.c cVar, v2.c cVar2, v2.c cVar3, v2.c cVar4) {
            this.f1862a = cVar;
            this.f1863b = cVar3;
            this.c = cVar4;
            this.f1864d = cVar2;
        }
    }

    public interface e {
        void a(MaterialButtonToggleGroup materialButtonToggleGroup, int i3, boolean z4);
    }

    public class f implements MaterialButton.b {
        public f(a aVar) {
        }
    }

    public MaterialButtonToggleGroup(Context context, AttributeSet attributeSet) {
        super(z2.a.a(context, attributeSet, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup), attributeSet, R.attr.materialButtonToggleGroupStyle);
        this.f1851f = new ArrayList();
        this.g = new c(null);
        this.f1852h = new f(null);
        this.f1853i = new LinkedHashSet<>();
        this.f1854j = new a();
        this.l = false;
        TypedArray typedArrayD = k.d(getContext(), attributeSet, s.d.O, R.attr.materialButtonToggleGroupStyle, R.style.Widget_MaterialComponents_MaterialButtonToggleGroup, new int[0]);
        setSingleSelection(typedArrayD.getBoolean(2, false));
        this.o = typedArrayD.getResourceId(0, -1);
        this.f1857n = typedArrayD.getBoolean(1, false);
        setChildrenDrawingOrderEnabled(true);
        typedArrayD.recycle();
        WeakHashMap<View, q> weakHashMap = o.f2931a;
        setImportantForAccessibility(1);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            if (d(i3)) {
                return i3;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (d(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i3 = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            if ((getChildAt(i5) instanceof MaterialButton) && d(i5)) {
                i3++;
            }
        }
        return i3;
    }

    private void setCheckedId(int i3) {
        this.o = i3;
        b(i3, true);
    }

    private void setGeneratedIdIfNeeded(MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            WeakHashMap<View, q> weakHashMap = o.f2931a;
            materialButton.setId(View.generateViewId());
        }
    }

    private void setupButtonChild(MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.f1840i.add(this.g);
        materialButton.setOnPressedChangeListenerInternal(this.f1852h);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    public final void a() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i3 = firstVisibleChildIndex + 1; i3 < getChildCount(); i3++) {
            MaterialButton materialButtonC = c(i3);
            int iMin = Math.min(materialButtonC.getStrokeWidth(), c(i3 - 1).getStrokeWidth());
            ViewGroup.LayoutParams layoutParams = materialButtonC.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
            if (getOrientation() == 0) {
                layoutParams2.setMarginEnd(0);
                layoutParams2.setMarginStart(-iMin);
                layoutParams2.topMargin = 0;
            } else {
                layoutParams2.bottomMargin = 0;
                layoutParams2.topMargin = -iMin;
                layoutParams2.setMarginStart(0);
            }
            materialButtonC.setLayoutParams(layoutParams2);
        }
        if (getChildCount() == 0 || firstVisibleChildIndex == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) ((MaterialButton) getChildAt(firstVisibleChildIndex)).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams3.topMargin = 0;
            layoutParams3.bottomMargin = 0;
        } else {
            layoutParams3.setMarginEnd(0);
            layoutParams3.setMarginStart(0);
            layoutParams3.leftMargin = 0;
            layoutParams3.rightMargin = 0;
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MaterialButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i3, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        if (materialButton.isChecked()) {
            f(materialButton.getId(), true);
            setCheckedId(materialButton.getId());
        }
        i shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f1851f.add(new d(shapeAppearanceModel.f4137e, shapeAppearanceModel.f4139h, shapeAppearanceModel.f4138f, shapeAppearanceModel.g));
        o.t(materialButton, new b());
    }

    public final void b(int i3, boolean z4) {
        Iterator<e> it = this.f1853i.iterator();
        while (it.hasNext()) {
            it.next().a(this, i3, z4);
        }
    }

    public final MaterialButton c(int i3) {
        return (MaterialButton) getChildAt(i3);
    }

    public final boolean d(int i3) {
        return getChildAt(i3).getVisibility() != 8;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        TreeMap treeMap = new TreeMap(this.f1854j);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            treeMap.put(c(i3), Integer.valueOf(i3));
        }
        this.f1855k = (Integer[]) treeMap.values().toArray(new Integer[0]);
        super.dispatchDraw(canvas);
    }

    public final void e(int i3, boolean z4) {
        View viewFindViewById = findViewById(i3);
        if (viewFindViewById instanceof MaterialButton) {
            this.l = true;
            ((MaterialButton) viewFindViewById).setChecked(z4);
            this.l = false;
        }
    }

    public final boolean f(int i3, boolean z4) {
        List<Integer> checkedButtonIds = getCheckedButtonIds();
        if (this.f1857n && checkedButtonIds.isEmpty()) {
            e(i3, true);
            this.o = i3;
            return false;
        }
        if (z4 && this.f1856m) {
            checkedButtonIds.remove(Integer.valueOf(i3));
            Iterator<Integer> it = checkedButtonIds.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                e(iIntValue, false);
                b(iIntValue, false);
            }
        }
        return true;
    }

    public void g() {
        d dVar;
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i3 = 0; i3 < childCount; i3++) {
            MaterialButton materialButtonC = c(i3);
            if (materialButtonC.getVisibility() != 8) {
                i shapeAppearanceModel = materialButtonC.getShapeAppearanceModel();
                Objects.requireNonNull(shapeAppearanceModel);
                i.b bVar = new i.b(shapeAppearanceModel);
                d dVar2 = this.f1851f.get(i3);
                if (firstVisibleChildIndex != lastVisibleChildIndex) {
                    boolean z4 = getOrientation() == 0;
                    if (i3 == firstVisibleChildIndex) {
                        if (!z4) {
                            v2.c cVar = dVar2.f1862a;
                            v2.c cVar2 = d.f1861e;
                            dVar = new d(cVar, cVar2, dVar2.f1863b, cVar2);
                        } else if (n.a(this)) {
                            v2.c cVar3 = d.f1861e;
                            dVar = new d(cVar3, cVar3, dVar2.f1863b, dVar2.c);
                        } else {
                            v2.c cVar4 = dVar2.f1862a;
                            v2.c cVar5 = dVar2.f1864d;
                            v2.c cVar6 = d.f1861e;
                            dVar = new d(cVar4, cVar5, cVar6, cVar6);
                        }
                    } else if (i3 != lastVisibleChildIndex) {
                        dVar2 = null;
                    } else if (!z4) {
                        v2.c cVar7 = d.f1861e;
                        dVar = new d(cVar7, dVar2.f1864d, cVar7, dVar2.c);
                    } else if (n.a(this)) {
                        v2.c cVar8 = dVar2.f1862a;
                        v2.c cVar9 = dVar2.f1864d;
                        v2.c cVar10 = d.f1861e;
                        dVar = new d(cVar8, cVar9, cVar10, cVar10);
                    } else {
                        v2.c cVar11 = d.f1861e;
                        dVar = new d(cVar11, cVar11, dVar2.f1863b, dVar2.c);
                    }
                    dVar2 = dVar;
                }
                if (dVar2 == null) {
                    bVar.e(0.0f);
                    bVar.f(0.0f);
                    bVar.d(0.0f);
                    bVar.c(0.0f);
                } else {
                    bVar.f4146e = dVar2.f1862a;
                    bVar.f4148h = dVar2.f1864d;
                    bVar.f4147f = dVar2.f1863b;
                    bVar.g = dVar2.c;
                }
                materialButtonC.setShapeAppearanceModel(bVar.a());
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return MaterialButtonToggleGroup.class.getName();
    }

    public int getCheckedButtonId() {
        if (this.f1856m) {
            return this.o;
        }
        return -1;
    }

    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            MaterialButton materialButtonC = c(i3);
            if (materialButtonC.isChecked()) {
                arrayList.add(Integer.valueOf(materialButtonC.getId()));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i3, int i5) {
        Integer[] numArr = this.f1855k;
        if (numArr != null && i5 < numArr.length) {
            return numArr[i5].intValue();
        }
        Log.w("MaterialButtonToggleGroup", "Child order wasn't updated");
        return i5;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i3 = this.o;
        if (i3 != -1) {
            e(i3, true);
            f(i3, true);
            setCheckedId(i3);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) b.C0050b.a(1, getVisibleButtonCount(), false, this.f1856m ? 1 : 2).f3065a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i3, int i5) {
        g();
        a();
        super.onMeasure(i3, i5);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            MaterialButton materialButton = (MaterialButton) view;
            materialButton.f1840i.remove(this.g);
            materialButton.setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f1851f.remove(iIndexOfChild);
        }
        g();
        a();
    }

    public void setSelectionRequired(boolean z4) {
        this.f1857n = z4;
    }

    public void setSingleSelection(int i3) {
        setSingleSelection(getResources().getBoolean(i3));
    }

    public void setSingleSelection(boolean z4) {
        if (this.f1856m != z4) {
            this.f1856m = z4;
            this.l = true;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                MaterialButton materialButtonC = c(i3);
                materialButtonC.setChecked(false);
                b(materialButtonC.getId(), false);
            }
            this.l = false;
            setCheckedId(-1);
        }
    }
}
