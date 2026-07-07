package z;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import d0.l;
import java.io.IOException;
import java.io.InputStream;
import y.c;

/* JADX INFO: loaded from: classes.dex */
public class i extends j {
    @Override // z.j
    public Typeface a(Context context, c.b bVar, Resources resources, int i3) {
        try {
            c.C0092c[] c0092cArr = bVar.f4470a;
            int length = c0092cArr.length;
            FontFamily.Builder builder = null;
            int i5 = 0;
            while (true) {
                int i6 = 1;
                if (i5 >= length) {
                    break;
                }
                c.C0092c c0092c = c0092cArr[i5];
                try {
                    Font.Builder weight = new Font.Builder(resources, c0092c.f4475f).setWeight(c0092c.f4472b);
                    if (!c0092c.c) {
                        i6 = 0;
                    }
                    Font fontBuild = weight.setSlant(i6).setTtcIndex(c0092c.f4474e).setFontVariationSettings(c0092c.f4473d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
                i5++;
            }
            if (builder == null) {
                return null;
            }
            return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i3 & 1) != 0 ? 700 : 400, (i3 & 2) != 0 ? 1 : 0)).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // z.j
    public Typeface b(Context context, CancellationSignal cancellationSignal, l[] lVarArr, int i3) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            int length = lVarArr.length;
            FontFamily.Builder builder = null;
            int i5 = 0;
            while (true) {
                int i6 = 1;
                if (i5 >= length) {
                    if (builder == null) {
                        return null;
                    }
                    return new Typeface.CustomFallbackBuilder(builder.build()).setStyle(new FontStyle((i3 & 1) != 0 ? 700 : 400, (i3 & 2) != 0 ? 1 : 0)).build();
                }
                l lVar = lVarArr[i5];
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(lVar.f2417a, "r", cancellationSignal);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                    i5++;
                } else {
                    try {
                        Font.Builder weight = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(lVar.c);
                        if (!lVar.f2419d) {
                            i6 = 0;
                        }
                        Font fontBuild = weight.setSlant(i6).setTtcIndex(lVar.f2418b).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
                i5++;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // z.j
    public Typeface c(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // z.j
    public Typeface d(Context context, Resources resources, int i3, String str, int i5) {
        try {
            Font fontBuild = new Font.Builder(resources, i3).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // z.j
    public l e(l[] lVarArr, int i3) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
