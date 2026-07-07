package y;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import y.c;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    public static abstract class a {

        /* JADX INFO: renamed from: y.e$a$a, reason: collision with other inner class name */
        public class RunnableC0093a implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ Typeface f4481f;

            public RunnableC0093a(Typeface typeface) {
                this.f4481f = typeface;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.e(this.f4481f);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public final /* synthetic */ int f4482f;

            public b(int i3) {
                this.f4482f = i3;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.d(this.f4482f);
            }
        }

        public static Handler c(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        public final void a(int i3, Handler handler) {
            c(handler).post(new b(i3));
        }

        public final void b(Typeface typeface, Handler handler) {
            c(handler).post(new RunnableC0093a(typeface));
        }

        public abstract void d(int i3);

        public abstract void e(Typeface typeface);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface a(Context context, int i3, TypedValue typedValue, int i5, a aVar, Handler handler, boolean z4, boolean z5) {
        StringBuilder sb;
        String str;
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            StringBuilder sbL = androidx.activity.result.a.l("Resource \"");
            sbL.append(resources.getResourceName(i3));
            sbL.append("\" (");
            sbL.append(Integer.toHexString(i3));
            sbL.append(") is not a Font: ");
            sbL.append(typedValue);
            throw new Resources.NotFoundException(sbL.toString());
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            Typeface typefaceA2 = z.d.f4566b.a(z.d.c(resources, i3, i5));
            if (typefaceA2 != null) {
                if (aVar != null) {
                    aVar.b(typefaceA2, handler);
                }
            } else if (!z5) {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        c.a aVarA = c.a(resources.getXml(i3), resources);
                        if (aVarA == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (aVar != null) {
                                aVar.a(-3, handler);
                            }
                        } else {
                            typefaceA = z.d.a(context, aVarA, resources, i3, i5, aVar, handler, z4);
                        }
                    } else {
                        typefaceA2 = z.d.b(context, resources, i3, string, i5);
                        if (aVar != null) {
                            if (typefaceA2 != null) {
                                aVar.b(typefaceA2, handler);
                            } else {
                                aVar.a(-3, handler);
                            }
                        }
                    }
                } catch (IOException e5) {
                    e = e5;
                    sb = new StringBuilder();
                    str = "Failed to read xml resource ";
                    sb.append(str);
                    sb.append(string);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    if (aVar != null) {
                    }
                } catch (XmlPullParserException e6) {
                    e = e6;
                    sb = new StringBuilder();
                    str = "Failed to parse xml resource ";
                    sb.append(str);
                    sb.append(string);
                    Log.e("ResourcesCompat", sb.toString(), e);
                    if (aVar != null) {
                    }
                }
            }
            typefaceA = typefaceA2;
        } else if (aVar != null) {
            aVar.a(-3, handler);
        }
        if (typefaceA != null || aVar != null || z5) {
            return typefaceA;
        }
        StringBuilder sbL2 = androidx.activity.result.a.l("Font resource ID #0x");
        sbL2.append(Integer.toHexString(i3));
        sbL2.append(" could not be retrieved.");
        throw new Resources.NotFoundException(sbL2.toString());
    }
}
