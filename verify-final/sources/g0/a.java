package g0;

import android.os.Build;
import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.magicalstory.game2048.R;
import h0.b;
import h0.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final View.AccessibilityDelegate c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f2921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View.AccessibilityDelegate f2922b;

    /* JADX INFO: renamed from: g0.a$a, reason: collision with other inner class name */
    public static final class C0043a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f2923a;

        public C0043a(a aVar) {
            this.f2923a = aVar;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f2923a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            h0.c cVarB = this.f2923a.b(view);
            if (cVarB != null) {
                return (AccessibilityNodeProvider) cVarB.f3081a;
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2923a.c(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            Object tag;
            Object objValueOf;
            int iKeyAt;
            h0.b bVar = new h0.b(accessibilityNodeInfo);
            WeakHashMap<View, q> weakHashMap = o.f2945a;
            int i3 = Build.VERSION.SDK_INT;
            Object stateDescription = null;
            if (i3 >= 28) {
                tag = Boolean.valueOf(view.isScreenReaderFocusable());
            } else {
                tag = view.getTag(R.id.tag_screen_reader_focusable);
                if (!Boolean.class.isInstance(tag)) {
                    tag = null;
                }
            }
            Boolean bool = (Boolean) tag;
            boolean zBooleanValue = bool == null ? false : bool.booleanValue();
            if (i3 >= 28) {
                accessibilityNodeInfo.setScreenReaderFocusable(zBooleanValue);
            } else {
                bVar.h(1, zBooleanValue);
            }
            if (i3 >= 28) {
                objValueOf = Boolean.valueOf(view.isAccessibilityHeading());
            } else {
                Object tag2 = view.getTag(R.id.tag_accessibility_heading);
                objValueOf = Boolean.class.isInstance(tag2) ? tag2 : null;
            }
            Boolean bool2 = (Boolean) objValueOf;
            boolean zBooleanValue2 = bool2 == null ? false : bool2.booleanValue();
            if (i3 >= 28) {
                accessibilityNodeInfo.setHeading(zBooleanValue2);
            } else {
                bVar.h(2, zBooleanValue2);
            }
            CharSequence charSequenceI = o.i(view);
            if (i3 >= 28) {
                accessibilityNodeInfo.setPaneTitle(charSequenceI);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequenceI);
            }
            if (i3 >= 30) {
                stateDescription = view.getStateDescription();
            } else {
                Object tag3 = view.getTag(R.id.tag_state_description);
                if (CharSequence.class.isInstance(tag3)) {
                    stateDescription = tag3;
                }
            }
            CharSequence charSequence = (CharSequence) stateDescription;
            if (i3 >= 30) {
                accessibilityNodeInfo.setStateDescription(charSequence);
            } else {
                accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
            }
            this.f2923a.d(view, bVar);
            CharSequence text = accessibilityNodeInfo.getText();
            if (i3 < 26) {
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
                accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
                SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                if (sparseArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i5 = 0; i5 < sparseArray.size(); i5++) {
                        if (((WeakReference) sparseArray.valueAt(i5)).get() == null) {
                            arrayList.add(Integer.valueOf(i5));
                        }
                    }
                    for (int i6 = 0; i6 < arrayList.size(); i6++) {
                        sparseArray.remove(((Integer) arrayList.get(i6)).intValue());
                    }
                }
                ClickableSpan[] clickableSpanArrD = h0.b.d(text);
                if (clickableSpanArrD != null && clickableSpanArrD.length > 0) {
                    bVar.f().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
                    SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                    if (sparseArray2 == null) {
                        sparseArray2 = new SparseArray();
                        view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray2);
                    }
                    for (int i7 = 0; i7 < clickableSpanArrD.length; i7++) {
                        ClickableSpan clickableSpan = clickableSpanArrD[i7];
                        int i8 = 0;
                        while (true) {
                            if (i8 >= sparseArray2.size()) {
                                iKeyAt = h0.b.f3067d;
                                h0.b.f3067d = iKeyAt + 1;
                                break;
                            } else {
                                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i8)).get())) {
                                    iKeyAt = sparseArray2.keyAt(i8);
                                    break;
                                }
                                i8++;
                            }
                        }
                        sparseArray2.put(iKeyAt, new WeakReference(clickableSpanArrD[i7]));
                        ClickableSpan clickableSpan2 = clickableSpanArrD[i7];
                        Spanned spanned = (Spanned) text;
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                        bVar.b("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(iKeyAt));
                    }
                }
            }
            List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
            if (listEmptyList == null) {
                listEmptyList = Collections.emptyList();
            }
            for (int i9 = 0; i9 < listEmptyList.size(); i9++) {
                bVar.a((b.a) listEmptyList.get(i9));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f2923a.e(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f2923a.f(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i3, Bundle bundle) {
            return this.f2923a.g(view, i3, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i3) {
            this.f2923a.h(view, i3);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f2923a.i(view, accessibilityEvent);
        }
    }

    public a() {
        this.f2921a = c;
        this.f2922b = new C0043a(this);
    }

    public a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f2921a = accessibilityDelegate;
        this.f2922b = new C0043a(this);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f2921a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public h0.c b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f2921a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new h0.c(accessibilityNodeProvider);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f2921a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, h0.b bVar) {
        this.f2921a.onInitializeAccessibilityNodeInfo(view, bVar.f3068a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f2921a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f2921a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean g(View view, int i3, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        boolean z4;
        d.a aVarNewInstance;
        Exception e5;
        List listEmptyList = (List) view.getTag(R.id.tag_accessibility_actions);
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        boolean z5 = false;
        int i5 = 0;
        while (true) {
            if (i5 >= listEmptyList.size()) {
                break;
            }
            b.a aVar = (b.a) listEmptyList.get(i5);
            if (aVar.a() != i3) {
                i5++;
            } else if (aVar.f3078d != null) {
                d.a aVar2 = null;
                Class<? extends d.a> cls = aVar.c;
                if (cls != null) {
                    try {
                        aVarNewInstance = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    } catch (Exception e6) {
                        aVarNewInstance = null;
                        e5 = e6;
                    }
                    try {
                        Objects.requireNonNull(aVarNewInstance);
                    } catch (Exception e7) {
                        e5 = e7;
                        Class<? extends d.a> cls2 = aVar.c;
                        Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e5);
                    }
                    aVar2 = aVarNewInstance;
                }
                zPerformAccessibilityAction = aVar.f3078d.a(view, aVar2);
            }
        }
        zPerformAccessibilityAction = false;
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f2921a.performAccessibilityAction(view, i3, bundle);
        }
        if (zPerformAccessibilityAction || i3 != R.id.accessibility_action_clickable_span) {
            return zPerformAccessibilityAction;
        }
        int i6 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
        SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
        if (sparseArray != null && (weakReference = (WeakReference) sparseArray.get(i6)) != null) {
            ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
            if (clickableSpan != null) {
                ClickableSpan[] clickableSpanArrD = h0.b.d(view.createAccessibilityNodeInfo().getText());
                for (int i7 = 0; clickableSpanArrD != null && i7 < clickableSpanArrD.length; i7++) {
                    if (clickableSpan.equals(clickableSpanArrD[i7])) {
                        z4 = true;
                        break;
                    }
                }
                z4 = false;
                if (z4) {
                    clickableSpan.onClick(view);
                    z5 = true;
                }
            } else {
                z4 = false;
                if (z4) {
                }
            }
        }
        return z5;
    }

    public void h(View view, int i3) {
        this.f2921a.sendAccessibilityEvent(view, i3);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f2921a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
