package androidx.activity;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f93a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CopyOnWriteArrayList<a> f94b = new CopyOnWriteArrayList<>();

    public b(boolean z4) {
        this.f93a = z4;
    }

    public abstract void a();
}
