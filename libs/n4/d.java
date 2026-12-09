package n4;

import K3.o;
import android.util.Log;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* loaded from: classes.dex */
public final class d extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public static final d f12787a = new Handler();

    @Override // java.util.logging.Handler
    public final void close() {
    }

    @Override // java.util.logging.Handler
    public final void flush() {
    }

    @Override // java.util.logging.Handler
    public final void publish(LogRecord logRecord) {
        int min;
        C3.l.f(logRecord, "record");
        CopyOnWriteArraySet copyOnWriteArraySet = c.f12785a;
        String loggerName = logRecord.getLoggerName();
        C3.l.e(loggerName, "record.loggerName");
        int intValue = logRecord.getLevel().intValue();
        Level level = Level.INFO;
        int i5 = intValue > level.intValue() ? 5 : logRecord.getLevel().intValue() == level.intValue() ? 4 : 3;
        String message = logRecord.getMessage();
        C3.l.e(message, "record.message");
        Throwable thrown = logRecord.getThrown();
        String str = (String) c.f12786b.get(loggerName);
        if (str == null) {
            str = o.M0(23, loggerName);
        }
        if (Log.isLoggable(str, i5)) {
            if (thrown != null) {
                message = message + '\n' + Log.getStackTraceString(thrown);
            }
            int length = message.length();
            int i6 = 0;
            while (i6 < length) {
                int r02 = o.r0(message, '\n', i6, false, 4);
                if (r02 == -1) {
                    r02 = length;
                }
                while (true) {
                    min = Math.min(r02, i6 + 4000);
                    String substring = message.substring(i6, min);
                    C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Log.println(i5, str, substring);
                    if (min >= r02) {
                        break;
                    } else {
                        i6 = min;
                    }
                }
                i6 = min + 1;
            }
        }
    }
}
