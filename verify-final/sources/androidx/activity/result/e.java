package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f96a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<Integer, String> f97b = new HashMap();
    public final Map<String, Integer> c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, c> f98d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList<String> f99e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient Map<String, b<?>> f100f = new HashMap();
    public final Map<String, Object> g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f101h = new Bundle();

    public class a extends d {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f102f;

        public a(String str, int i3, b.a aVar) {
            this.f102f = str;
        }

        @Override // androidx.activity.result.d
        public void r() {
            e.this.c(this.f102f);
        }
    }

    public static class b<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final androidx.activity.result.c<O> f103a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b.a<?, O> f104b;

        public b(androidx.activity.result.c<O> cVar, b.a<?, O> aVar) {
            this.f103a = cVar;
            this.f104b = aVar;
        }
    }

    public static class c {
    }

    public final boolean a(int i3, int i5, Intent intent) {
        androidx.activity.result.c<?> cVar;
        String str = this.f97b.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        this.f99e.remove(str);
        b<?> bVar = this.f100f.get(str);
        if (bVar != null && (cVar = bVar.f103a) != null) {
            cVar.a(bVar.f104b.a(i5, intent));
            return true;
        }
        this.g.remove(str);
        this.f101h.putParcelable(str, new androidx.activity.result.b(i5, intent));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <I, O> d b(String str, b.a<I, O> aVar, androidx.activity.result.c<O> cVar) {
        int iIntValue;
        Integer num = this.c.get(str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int iNextInt = this.f96a.nextInt(2147418112);
            while (true) {
                iIntValue = iNextInt + 65536;
                if (!this.f97b.containsKey(Integer.valueOf(iIntValue))) {
                    break;
                }
                iNextInt = this.f96a.nextInt(2147418112);
            }
            this.f97b.put(Integer.valueOf(iIntValue), str);
            this.c.put(str, Integer.valueOf(iIntValue));
        }
        this.f100f.put(str, new b<>(cVar, aVar));
        if (this.g.containsKey(str)) {
            Object obj = this.g.get(str);
            this.g.remove(str);
            cVar.a(obj);
        }
        androidx.activity.result.b bVar = (androidx.activity.result.b) this.f101h.getParcelable(str);
        if (bVar != null) {
            this.f101h.remove(str);
            cVar.a(aVar.a(bVar.f95f, bVar.g));
        }
        return new a(str, iIntValue, aVar);
    }

    public final void c(String str) {
        Integer numRemove;
        if (!this.f99e.contains(str) && (numRemove = this.c.remove(str)) != null) {
            this.f97b.remove(numRemove);
        }
        this.f100f.remove(str);
        if (this.g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.g.get(str));
            this.g.remove(str);
        }
        if (this.f101h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f101h.getParcelable(str));
            this.f101h.remove(str);
        }
        if (this.f98d.get(str) != null) {
            throw null;
        }
    }
}
