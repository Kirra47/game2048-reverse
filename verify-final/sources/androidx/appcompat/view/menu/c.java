package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.b;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import com.magicalstory.game2048.R;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class c implements i, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Context f196f;
    public LayoutInflater g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public e f197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ExpandedMenuView f198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.a f199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f200k;

    public class a extends BaseAdapter {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f201f = -1;

        public a() {
            a();
        }

        public void a() {
            e eVar = c.this.f197h;
            g gVar = eVar.v;
            if (gVar != null) {
                eVar.i();
                ArrayList<g> arrayList = eVar.f215j;
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (arrayList.get(i3) == gVar) {
                        this.f201f = i3;
                        return;
                    }
                }
            }
            this.f201f = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public g getItem(int i3) {
            e eVar = c.this.f197h;
            eVar.i();
            ArrayList<g> arrayList = eVar.f215j;
            Objects.requireNonNull(c.this);
            int i5 = i3 + 0;
            int i6 = this.f201f;
            if (i6 >= 0 && i5 >= i6) {
                i5++;
            }
            return arrayList.get(i5);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            e eVar = c.this.f197h;
            eVar.i();
            int size = eVar.f215j.size();
            Objects.requireNonNull(c.this);
            int i3 = size + 0;
            return this.f201f < 0 ? i3 : i3 - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.Adapter
        public View getView(int i3, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = c.this.g.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
            }
            ((j.a) view).d(getItem(i3), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public c(Context context, int i3) {
        this.f196f = context;
        this.g = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f200k == null) {
            this.f200k = new a();
        }
        return this.f200k;
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z4) {
        i.a aVar = this.f199j;
        if (aVar != null) {
            aVar.b(eVar, z4);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void e(Context context, e eVar) {
        if (this.f196f != null) {
            this.f196f = context;
            if (this.g == null) {
                this.g = LayoutInflater.from(context);
            }
        }
        this.f197h = eVar;
        a aVar = this.f200k;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean f(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g(e eVar, g gVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void h(i.a aVar) {
        this.f199j = aVar;
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean i(l lVar) {
        if (!lVar.hasVisibleItems()) {
            return false;
        }
        f fVar = new f(lVar);
        b.a aVar = new b.a(lVar.f208a);
        c cVar = new c(aVar.f143a.f127a, R.layout.abc_list_menu_item_layout);
        fVar.f227h = cVar;
        cVar.f199j = fVar;
        e eVar = fVar.f226f;
        eVar.b(cVar, eVar.f208a);
        ListAdapter listAdapterA = fVar.f227h.a();
        AlertController.b bVar = aVar.f143a;
        bVar.f137n = listAdapterA;
        bVar.o = fVar;
        View view = lVar.o;
        if (view != null) {
            bVar.f130e = view;
        } else {
            bVar.c = lVar.f218n;
            bVar.f129d = lVar.f217m;
        }
        bVar.f136m = fVar;
        androidx.appcompat.app.b bVarA = aVar.a();
        fVar.g = bVarA;
        bVarA.setOnDismissListener(fVar);
        WindowManager.LayoutParams attributes = fVar.g.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        fVar.g.show();
        i.a aVar2 = this.f199j;
        if (aVar2 == null) {
            return true;
        }
        aVar2.c(lVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.i
    public void j(boolean z4) {
        a aVar = this.f200k;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i3, long j3) {
        this.f197h.r(this.f200k.getItem(i3), this, 0);
    }
}
