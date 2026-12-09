package A1;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public class z extends C0011l {

    /* renamed from: p, reason: collision with root package name */
    public final int f130p;

    public z() {
        super(2008);
        this.f130p = 1;
    }

    public static int a(int i5, int i6) {
        if (i5 == 2000 && i6 == 1) {
            return 2001;
        }
        return i5;
    }

    public static z b(int i5, IOException iOException) {
        String message = iOException.getMessage();
        int i6 = iOException instanceof SocketTimeoutException ? 2002 : iOException instanceof InterruptedIOException ? 1004 : (message == null || !android.support.v4.media.session.b.D(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
        return i6 == 2007 ? new z("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, 2007) : new z(i6, i5, iOException);
    }

    public z(String str, int i5) {
        super(str, a(i5, 1));
        this.f130p = 1;
    }

    public z(int i5, int i6, IOException iOException) {
        super(iOException, a(i5, i6));
        this.f130p = i6;
    }

    public z(String str, IOException iOException, int i5) {
        super(a(i5, 1), str, iOException);
        this.f130p = 1;
    }
}
