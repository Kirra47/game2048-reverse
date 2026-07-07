package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public class k<T> extends LiveData<T> {
    public void h(T t) {
        LiveData.a("setValue");
        this.g++;
        this.f1127e = t;
        c(null);
    }
}
