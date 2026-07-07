package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.j;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f202f;
    public int g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LayoutInflater f205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f206k;

    public d(e eVar, LayoutInflater layoutInflater, boolean z4, int i3) {
        this.f204i = z4;
        this.f205j = layoutInflater;
        this.f202f = eVar;
        this.f206k = i3;
        a();
    }

    public void a() {
        e eVar = this.f202f;
        g gVar = eVar.v;
        if (gVar != null) {
            eVar.i();
            ArrayList<g> arrayList = eVar.f215j;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                if (arrayList.get(i3) == gVar) {
                    this.g = i3;
                    return;
                }
            }
        }
        this.g = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g getItem(int i3) {
        ArrayList<g> arrayListL;
        if (this.f204i) {
            e eVar = this.f202f;
            eVar.i();
            arrayListL = eVar.f215j;
        } else {
            arrayListL = this.f202f.l();
        }
        int i5 = this.g;
        if (i5 >= 0 && i3 >= i5) {
            i3++;
        }
        return arrayListL.get(i3);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<g> arrayListL;
        if (this.f204i) {
            e eVar = this.f202f;
            eVar.i();
            arrayListL = eVar.f215j;
        } else {
            arrayListL = this.f202f.l();
        }
        int i3 = this.g;
        int size = arrayListL.size();
        return i3 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f205j.inflate(this.f206k, viewGroup, false);
        }
        int i5 = getItem(i3).f229b;
        int i6 = i3 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f202f.m() && i5 != (i6 >= 0 ? getItem(i6).f229b : i5));
        j.a aVar = (j.a) view;
        if (this.f203h) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i3), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
