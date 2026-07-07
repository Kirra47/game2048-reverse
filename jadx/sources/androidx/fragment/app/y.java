package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class y implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a0 f1104f;

    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ g0 f1105f;

        public a(g0 g0Var) {
            this.f1105f = g0Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            g0 g0Var = this.f1105f;
            m mVar = g0Var.c;
            g0Var.k();
            y0.f((ViewGroup) mVar.J.getParent(), y.this.f1104f).e();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public y(a0 a0Var) {
        this.f1104f = a0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        g0 g0VarH;
        StringBuilder sb;
        String str2;
        if (u.class.getName().equals(str)) {
            return new u(context, attributeSet, this.f1104f);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s.d.f3813h);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue != null) {
            ClassLoader classLoader = context.getClassLoader();
            n.g<ClassLoader, n.g<String, Class<?>>> gVar = w.f1098a;
            try {
                zIsAssignableFrom = m.class.isAssignableFrom(w.b(classLoader, attributeValue));
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id = view != null ? view.getId() : 0;
                if (id == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                }
                m mVarH = resourceId != -1 ? this.f1104f.H(resourceId) : null;
                if (mVarH == null && string != null) {
                    mVarH = this.f1104f.I(string);
                }
                if (mVarH == null && id != -1) {
                    mVarH = this.f1104f.H(id);
                }
                if (mVarH == null) {
                    mVarH = this.f1104f.K().a(context.getClassLoader(), attributeValue);
                    mVarH.f1005r = true;
                    mVarH.A = resourceId != 0 ? resourceId : id;
                    mVarH.B = id;
                    mVarH.C = string;
                    mVarH.f1006s = true;
                    a0 a0Var = this.f1104f;
                    mVarH.f1008w = a0Var;
                    x<?> xVar = a0Var.f873q;
                    mVarH.f1009x = xVar;
                    mVarH.M(xVar.g, attributeSet, mVarH.g);
                    g0VarH = this.f1104f.a(mVarH);
                    if (a0.N(2)) {
                        sb = new StringBuilder();
                        sb.append("Fragment ");
                        sb.append(mVarH);
                        str2 = " has been inflated via the <fragment> tag: id=0x";
                        sb.append(str2);
                        sb.append(Integer.toHexString(resourceId));
                        Log.v("FragmentManager", sb.toString());
                    }
                } else {
                    if (mVarH.f1006s) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                    }
                    mVarH.f1006s = true;
                    a0 a0Var2 = this.f1104f;
                    mVarH.f1008w = a0Var2;
                    x<?> xVar2 = a0Var2.f873q;
                    mVarH.f1009x = xVar2;
                    mVarH.M(xVar2.g, attributeSet, mVarH.g);
                    g0VarH = this.f1104f.h(mVarH);
                    if (a0.N(2)) {
                        sb = new StringBuilder();
                        sb.append("Retained Fragment ");
                        sb.append(mVarH);
                        str2 = " has been re-attached via the <fragment> tag: id=0x";
                        sb.append(str2);
                        sb.append(Integer.toHexString(resourceId));
                        Log.v("FragmentManager", sb.toString());
                    }
                }
                mVarH.I = (ViewGroup) view;
                g0VarH.k();
                g0VarH.j();
                View view2 = mVarH.J;
                if (view2 == null) {
                    throw new IllegalStateException(androidx.activity.result.a.j("Fragment ", attributeValue, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (mVarH.J.getTag() == null) {
                    mVarH.J.setTag(string);
                }
                mVarH.J.addOnAttachStateChangeListener(new a(g0VarH));
                return mVarH.J;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
