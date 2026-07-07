package g4;

import android.util.Log;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f2998a = new d();

    @Override // java.util.logging.Handler
    public void close() {
    }

    @Override // java.util.logging.Handler
    public void flush() {
    }

    @Override // java.util.logging.Handler
    public void publish(LogRecord logRecord) {
        int iMin;
        s.d.z(logRecord, "record");
        c cVar = c.c;
        String loggerName = logRecord.getLoggerName();
        s.d.y(loggerName, "record.loggerName");
        int i3 = logRecord.getLevel().intValue() > Level.INFO.intValue() ? 5 : logRecord.getLevel().intValue() == Level.INFO.intValue() ? 4 : 3;
        String message = logRecord.getMessage();
        s.d.y(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String strSubstring = c.f2997b.get(loggerName);
        if (strSubstring == null) {
            int length = loggerName.length();
            strSubstring = loggerName.substring(0, 23 > length ? length : 23);
            s.d.y(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        if (Log.isLoggable(strSubstring, i3)) {
            if (thrown != null) {
                StringBuilder sbA = p.g.a(message, "\n");
                sbA.append(Log.getStackTraceString(thrown));
                message = sbA.toString();
            }
            int length2 = message.length();
            int i5 = 0;
            while (i5 < length2) {
                int iC0 = w3.j.C0(message, '\n', i5, false, 4);
                if (iC0 == -1) {
                    iC0 = length2;
                }
                while (true) {
                    iMin = Math.min(iC0, i5 + 4000);
                    String strSubstring2 = message.substring(i5, iMin);
                    s.d.y(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    Log.println(i3, strSubstring, strSubstring2);
                    if (iMin >= iC0) {
                        break;
                    } else {
                        i5 = iMin;
                    }
                }
                i5 = iMin + 1;
            }
        }
    }
}
