package g4;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import x3.w;

/* JADX INFO: loaded from: classes.dex */
public interface k {
    boolean a(SSLSocket sSLSocket);

    boolean b(SSLSocketFactory sSLSocketFactory);

    String c(SSLSocket sSLSocket);

    X509TrustManager d(SSLSocketFactory sSLSocketFactory);

    boolean e();

    void f(SSLSocket sSLSocket, String str, List<? extends w> list);
}
