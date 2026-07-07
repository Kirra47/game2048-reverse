package androidx.appcompat.widget;

import android.graphics.drawable.BitmapDrawable;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class y implements a1.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f635f;
    public Object g;

    public y(int i3) {
        if (i3 != 3) {
            this.f635f = new HashMap();
            this.g = new HashMap();
        } else {
            this.f635f = new AtomicReference();
            this.g = new n.a();
        }
    }

    public /* synthetic */ y(e1.d dVar, a1.l lVar) {
        this.f635f = dVar;
        this.g = lVar;
    }

    public Map a(boolean z4) {
        return (Map) (z4 ? this.g : this.f635f);
    }

    public TextClassifier b() {
        Object obj = this.g;
        if (((TextClassifier) obj) != null) {
            return (TextClassifier) obj;
        }
        TextClassificationManager textClassificationManager = (TextClassificationManager) ((TextView) this.f635f).getContext().getSystemService(TextClassificationManager.class);
        return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
    }

    @Override // a1.l
    public a1.c g(a1.j jVar) {
        return ((a1.l) this.g).g(jVar);
    }

    @Override // a1.d
    public boolean l(Object obj, File file, a1.j jVar) {
        return ((a1.l) this.g).l(new k1.c(((BitmapDrawable) ((d1.t) obj).c()).getBitmap(), (e1.d) this.f635f), file, jVar);
    }

    public y(TextView textView) {
        this.f635f = textView;
    }
}
