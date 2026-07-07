package com.google.android.material.datepicker;

import android.view.View;
import android.widget.AdapterView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.datepicker.g;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class u implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MaterialCalendarGridView f1989f;
    public final /* synthetic */ v g;

    public u(v vVar, MaterialCalendarGridView materialCalendarGridView) {
        this.g = vVar;
        this.f1989f = materialCalendarGridView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        t adapter = this.f1989f.getAdapter();
        if (i3 >= adapter.b() && i3 <= adapter.d()) {
            g.e eVar = this.g.f1992f;
            long jLongValue = this.f1989f.getAdapter().getItem(i3).longValue();
            g.d dVar = (g.d) eVar;
            if (g.this.f1944a0.f1918h.e(jLongValue)) {
                g.this.Z.g(jLongValue);
                Iterator it = g.this.X.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).a(g.this.Z.a());
                }
                g.this.f1949f0.getAdapter().f1240a.b();
                RecyclerView recyclerView = g.this.f1948e0;
                if (recyclerView != null) {
                    recyclerView.getAdapter().f1240a.b();
                }
            }
        }
    }
}
