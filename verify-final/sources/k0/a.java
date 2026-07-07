package k0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import k0.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3308f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Cursor f3309h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Context f3310i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3311j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0064a f3312k;
    public DataSetObserver l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k0.b f3313m;

    /* JADX INFO: renamed from: k0.a$a, reason: collision with other inner class name */
    public class C0064a extends ContentObserver {
        public C0064a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z4) {
            Cursor cursor;
            a aVar = a.this;
            if (!aVar.g || (cursor = aVar.f3309h) == null || cursor.isClosed()) {
                return;
            }
            aVar.f3308f = aVar.f3309h.requery();
        }
    }

    public class b extends DataSetObserver {
        public b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f3308f = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f3308f = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z4) {
        b bVar;
        int i3 = z4 ? 1 : 2;
        if ((i3 & 1) == 1) {
            i3 |= 2;
            this.g = true;
        } else {
            this.g = false;
        }
        boolean z5 = cursor != null;
        this.f3309h = cursor;
        this.f3308f = z5;
        this.f3310i = context;
        this.f3311j = z5 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i3 & 2) == 2) {
            this.f3312k = new C0064a();
            bVar = new b();
        } else {
            bVar = null;
            this.f3312k = null;
        }
        this.l = bVar;
        if (z5) {
            C0064a c0064a = this.f3312k;
            if (c0064a != null) {
                cursor.registerContentObserver(c0064a);
            }
            DataSetObserver dataSetObserver = this.l;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract void a(View view, Context context, Cursor cursor);

    public void b(Cursor cursor) {
        Cursor cursor2 = this.f3309h;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0064a c0064a = this.f3312k;
                if (c0064a != null) {
                    cursor2.unregisterContentObserver(c0064a);
                }
                DataSetObserver dataSetObserver = this.l;
                if (dataSetObserver != null) {
                    cursor2.unregisterDataSetObserver(dataSetObserver);
                }
            }
            this.f3309h = cursor;
            if (cursor != null) {
                C0064a c0064a2 = this.f3312k;
                if (c0064a2 != null) {
                    cursor.registerContentObserver(c0064a2);
                }
                DataSetObserver dataSetObserver2 = this.l;
                if (dataSetObserver2 != null) {
                    cursor.registerDataSetObserver(dataSetObserver2);
                }
                this.f3311j = cursor.getColumnIndexOrThrow("_id");
                this.f3308f = true;
                notifyDataSetChanged();
            } else {
                this.f3311j = -1;
                this.f3308f = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    public abstract CharSequence c(Cursor cursor);

    public abstract View d(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f3308f || (cursor = this.f3309h) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f3308f) {
            return null;
        }
        this.f3309h.moveToPosition(i3);
        if (view == null) {
            c cVar = (c) this;
            view = cVar.f3318p.inflate(cVar.o, viewGroup, false);
        }
        a(view, this.f3310i, this.f3309h);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f3313m == null) {
            this.f3313m = new k0.b(this);
        }
        return this.f3313m;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i3) {
        Cursor cursor;
        if (!this.f3308f || (cursor = this.f3309h) == null) {
            return null;
        }
        cursor.moveToPosition(i3);
        return this.f3309h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        Cursor cursor;
        if (this.f3308f && (cursor = this.f3309h) != null && cursor.moveToPosition(i3)) {
            return this.f3309h.getLong(this.f3311j);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        if (!this.f3308f) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f3309h.moveToPosition(i3)) {
            throw new IllegalStateException(androidx.activity.result.a.f("couldn't move cursor to position ", i3));
        }
        if (view == null) {
            view = d(this.f3310i, this.f3309h, viewGroup);
        }
        a(view, this.f3310i, this.f3309h);
        return view;
    }
}
