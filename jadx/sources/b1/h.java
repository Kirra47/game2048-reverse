package b1;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import b1.c;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h implements c<InputStream> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f1539k = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1.f f1540f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HttpURLConnection f1541h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InputStream f1542i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f1543j;

    public static class a implements b {
    }

    public interface b {
    }

    public h(h1.f fVar, int i3) {
        this.f1540f = fVar;
        this.g = i3;
    }

    @Override // b1.c
    public Class<InputStream> a() {
        return InputStream.class;
    }

    @Override // b1.c
    public void b() {
        InputStream inputStream = this.f1542i;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f1541h;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f1541h = null;
    }

    @Override // b1.c
    public void c(x0.f fVar, c.a<? super InputStream> aVar) {
        StringBuilder sb;
        int i3 = x1.d.f4290b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            try {
                aVar.f(e(this.f1540f.d(), 0, null, this.f1540f.f3084b.a()));
            } catch (IOException e5) {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    Log.d("HttpUrlFetcher", "Failed to load data for url", e5);
                }
                aVar.e(e5);
                if (!Log.isLoggable("HttpUrlFetcher", 2)) {
                    return;
                } else {
                    sb = new StringBuilder();
                }
            }
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder();
                sb.append("Finished http url fetcher fetch in ");
                sb.append(x1.d.a(jElapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sb.toString());
            }
        } catch (Throwable th) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                StringBuilder sbL = androidx.activity.result.a.l("Finished http url fetcher fetch in ");
                sbL.append(x1.d.a(jElapsedRealtimeNanos));
                Log.v("HttpUrlFetcher", sbL.toString());
            }
            throw th;
        }
    }

    @Override // b1.c
    public void cancel() {
        this.f1543j = true;
    }

    @Override // b1.c
    public a1.a d() {
        return a1.a.REMOTE;
    }

    public final InputStream e(URL url, int i3, URL url2, Map<String, String> map) throws IOException {
        if (i3 >= 5) {
            throw new a1.e("Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new a1.e("In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        this.f1541h = (HttpURLConnection) url.openConnection();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            this.f1541h.addRequestProperty(entry.getKey(), entry.getValue());
        }
        this.f1541h.setConnectTimeout(this.g);
        this.f1541h.setReadTimeout(this.g);
        this.f1541h.setUseCaches(false);
        this.f1541h.setDoInput(true);
        this.f1541h.setInstanceFollowRedirects(false);
        this.f1541h.connect();
        this.f1542i = this.f1541h.getInputStream();
        if (this.f1543j) {
            return null;
        }
        int responseCode = this.f1541h.getResponseCode();
        int i5 = responseCode / 100;
        if (i5 == 2) {
            HttpURLConnection httpURLConnection = this.f1541h;
            if (TextUtils.isEmpty(httpURLConnection.getContentEncoding())) {
                this.f1542i = new x1.b(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
            } else {
                if (Log.isLoggable("HttpUrlFetcher", 3)) {
                    StringBuilder sbL = androidx.activity.result.a.l("Got non empty content encoding: ");
                    sbL.append(httpURLConnection.getContentEncoding());
                    Log.d("HttpUrlFetcher", sbL.toString());
                }
                this.f1542i = httpURLConnection.getInputStream();
            }
            return this.f1542i;
        }
        if (!(i5 == 3)) {
            if (responseCode == -1) {
                throw new a1.e(responseCode);
            }
            throw new a1.e(this.f1541h.getResponseMessage(), responseCode);
        }
        String headerField = this.f1541h.getHeaderField("Location");
        if (TextUtils.isEmpty(headerField)) {
            throw new a1.e("Received empty or null redirect url");
        }
        URL url3 = new URL(url, headerField);
        b();
        return e(url3, i3 + 1, url, map);
    }
}
