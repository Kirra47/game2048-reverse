package k0;

import android.database.Cursor;
import android.util.Log;
import android.widget.Filter;
import androidx.appcompat.widget.t0;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class b extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f3316a;

    public interface a {
    }

    public b(a aVar) {
        this.f3316a = aVar;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return ((t0) this.f3316a).c((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorG;
        t0 t0Var = (t0) this.f3316a;
        Objects.requireNonNull(t0Var);
        String string = charSequence == null ? "" : charSequence.toString();
        if (t0Var.f591q.getVisibility() == 0 && t0Var.f591q.getWindowVisibility() == 0) {
            try {
                cursorG = t0Var.g(t0Var.f592r, string, 50);
                if (cursorG != null) {
                    cursorG.getCount();
                }
            } catch (RuntimeException e5) {
                Log.w("SuggestionsAdapter", "Search suggestions query threw an exception.", e5);
            }
        } else {
            cursorG = null;
        }
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorG != null) {
            filterResults.count = cursorG.getCount();
            filterResults.values = cursorG;
        } else {
            filterResults.count = 0;
            filterResults.values = null;
        }
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        a aVar = this.f3316a;
        Cursor cursor = ((k0.a) aVar).f3309h;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((t0) aVar).b((Cursor) obj);
    }
}
