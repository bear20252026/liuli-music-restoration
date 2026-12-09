package r4;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* loaded from: classes.dex */
public final class G extends C1389e {

    /* renamed from: m, reason: collision with root package name */
    public final Socket f14127m;

    public G(Socket socket) {
        this.f14127m = socket;
    }

    @Override // r4.C1389e
    public final IOException j(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // r4.C1389e
    public final void k() {
        Socket socket = this.f14127m;
        try {
            socket.close();
        } catch (AssertionError e5) {
            if (!e3.f.v(e5)) {
                throw e5;
            }
            w.f14187a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e5);
        } catch (Exception e6) {
            w.f14187a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e6);
        }
    }
}
