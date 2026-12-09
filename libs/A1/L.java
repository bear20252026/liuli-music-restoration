package A1;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class L extends AbstractC0002c {

    /* renamed from: r, reason: collision with root package name */
    public final int f30r;

    /* renamed from: s, reason: collision with root package name */
    public final byte[] f31s;

    /* renamed from: t, reason: collision with root package name */
    public final DatagramPacket f32t;

    /* renamed from: u, reason: collision with root package name */
    public Uri f33u;

    /* renamed from: v, reason: collision with root package name */
    public DatagramSocket f34v;

    /* renamed from: w, reason: collision with root package name */
    public MulticastSocket f35w;

    /* renamed from: x, reason: collision with root package name */
    public InetAddress f36x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f37y;

    /* renamed from: z, reason: collision with root package name */
    public int f38z;

    public L() {
        super(true);
        this.f30r = 8000;
        byte[] bArr = new byte[2000];
        this.f31s = bArr;
        this.f32t = new DatagramPacket(bArr, 0, 2000);
    }

    @Override // A1.InterfaceC0007h
    public final void close() {
        this.f33u = null;
        MulticastSocket multicastSocket = this.f35w;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f36x;
                inetAddress.getClass();
                multicastSocket.leaveGroup(inetAddress);
            } catch (IOException unused) {
            }
            this.f35w = null;
        }
        DatagramSocket datagramSocket = this.f34v;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f34v = null;
        }
        this.f36x = null;
        this.f38z = 0;
        if (this.f37y) {
            this.f37y = false;
            p();
        }
    }

    @Override // A1.InterfaceC0007h
    public final long g(o oVar) {
        Uri uri = oVar.f83a;
        this.f33u = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f33u.getPort();
        q();
        try {
            this.f36x = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f36x, port);
            if (this.f36x.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f35w = multicastSocket;
                multicastSocket.joinGroup(this.f36x);
                this.f34v = this.f35w;
            } else {
                this.f34v = new DatagramSocket(inetSocketAddress);
            }
            this.f34v.setSoTimeout(this.f30r);
            this.f37y = true;
            r(oVar);
            return -1L;
        } catch (IOException e5) {
            throw new C0011l(e5, 2001);
        } catch (SecurityException e6) {
            throw new C0011l(e6, 2006);
        }
    }

    @Override // A1.InterfaceC0007h
    public final Uri h() {
        return this.f33u;
    }

    @Override // u1.InterfaceC1523j
    public final int n(byte[] bArr, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        int i7 = this.f38z;
        DatagramPacket datagramPacket = this.f32t;
        if (i7 == 0) {
            try {
                DatagramSocket datagramSocket = this.f34v;
                datagramSocket.getClass();
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f38z = length;
                k(length);
            } catch (SocketTimeoutException e5) {
                throw new C0011l(e5, 2002);
            } catch (IOException e6) {
                throw new C0011l(e6, 2001);
            }
        }
        int length2 = datagramPacket.getLength();
        int i8 = this.f38z;
        int min = Math.min(i8, i6);
        System.arraycopy(this.f31s, length2 - i8, bArr, i5, min);
        this.f38z -= min;
        return min;
    }
}
