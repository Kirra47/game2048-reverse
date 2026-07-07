package h0;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3081a;

    public static class a extends AccessibilityNodeProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f3082a;

        public a(c cVar) {
            this.f3082a = cVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i3) {
            h0.b bVarA = this.f3082a.a(i3);
            if (bVarA == null) {
                return null;
            }
            return bVarA.f3068a;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i3) {
            Objects.requireNonNull(this.f3082a);
            return null;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i3, int i5, Bundle bundle) {
            return this.f3082a.c(i3, i5, bundle);
        }
    }

    public static class b extends a {
        public b(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i3) {
            h0.b bVarB = this.f3082a.b(i3);
            if (bVarB == null) {
                return null;
            }
            return bVarB.f3068a;
        }
    }

    /* JADX INFO: renamed from: h0.c$c, reason: collision with other inner class name */
    public static class C0051c extends b {
        public C0051c(c cVar) {
            super(cVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i3, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            Objects.requireNonNull(this.f3082a);
        }
    }

    public c() {
        this.f3081a = Build.VERSION.SDK_INT >= 26 ? new C0051c(this) : new b(this);
    }

    public c(Object obj) {
        this.f3081a = obj;
    }

    public h0.b a(int i3) {
        return null;
    }

    public h0.b b(int i3) {
        return null;
    }

    public boolean c(int i3, int i5, Bundle bundle) {
        return false;
    }
}
