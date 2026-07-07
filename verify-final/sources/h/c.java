package h;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.magicalstory.game2048.R;

/* JADX INFO: loaded from: classes.dex */
public class c extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f3016b;
    public LayoutInflater c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Configuration f3017d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f3018e;

    public c() {
        super(null);
    }

    public c(Context context, int i3) {
        super(context);
        this.f3015a = i3;
    }

    public void a(Configuration configuration) {
        if (this.f3018e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f3017d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f3017d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f3016b == null) {
            this.f3016b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f3016b.setTo(theme);
            }
        }
        this.f3016b.applyStyle(this.f3015a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        if (this.f3018e == null) {
            Configuration configuration = this.f3017d;
            this.f3018e = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.f3018e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.c == null) {
            this.c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f3016b;
        if (theme != null) {
            return theme;
        }
        if (this.f3015a == 0) {
            this.f3015a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f3016b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        if (this.f3015a != i3) {
            this.f3015a = i3;
            b();
        }
    }
}
