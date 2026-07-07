package j4;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class x extends b {
    public final Socket l;

    public x(Socket socket) {
        this.l = socket;
    }

    @Override // j4.b
    public IOException j(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // j4.b
    public void k() {
        Level level;
        StringBuilder sb;
        Logger logger;
        Throwable th;
        try {
            this.l.close();
        } catch (AssertionError e5) {
            if (!s.d.N(e5)) {
                throw e5;
            }
            Logger logger2 = o.f3278a;
            level = Level.WARNING;
            sb = new StringBuilder();
            th = e5;
            logger = logger2;
            sb.append("Failed to close timed out socket ");
            sb.append(this.l);
            logger.log(level, sb.toString(), th);
        } catch (Exception e6) {
            Logger logger3 = o.f3278a;
            level = Level.WARNING;
            sb = new StringBuilder();
            th = e6;
            logger = logger3;
            sb.append("Failed to close timed out socket ");
            sb.append(this.l);
            logger.log(level, sb.toString(), th);
        }
    }
}
