package D1;

import android.content.Context;
import android.net.wifi.WifiManager;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f1750a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1751b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1752c;

    /* renamed from: d, reason: collision with root package name */
    public Object f1753d;

    public x0(Context context, int i5) {
        switch (i5) {
            case 1:
                this.f1750a = context.getApplicationContext();
                return;
            default:
                this.f1750a = context.getApplicationContext();
                return;
        }
    }

    public e4.k a() {
        return new e4.k(this.f1751b, this.f1752c, (String[]) this.f1750a, (String[]) this.f1753d);
    }

    public void b(e4.j... jVarArr) {
        C3.l.f(jVarArr, "cipherSuites");
        if (!this.f1751b) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }
        ArrayList arrayList = new ArrayList(jVarArr.length);
        for (e4.j jVar : jVarArr) {
            arrayList.add(jVar.f9396a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        c((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void c(String... strArr) {
        C3.l.f(strArr, "cipherSuites");
        if (!this.f1751b) {
            throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
        }
        if (!(!(strArr.length == 0))) {
            throw new IllegalArgumentException("At least one cipher suite is required".toString());
        }
        this.f1750a = (String[]) strArr.clone();
    }

    public void d(boolean z4) {
        if (z4 && ((WifiManager.WifiLock) this.f1753d) == null) {
            WifiManager wifiManager = (WifiManager) ((Context) this.f1750a).getApplicationContext().getSystemService("wifi");
            if (wifiManager == null) {
                x1.c.x("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock createWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.f1753d = createWifiLock;
                createWifiLock.setReferenceCounted(false);
            }
        }
        this.f1751b = z4;
        WifiManager.WifiLock wifiLock = (WifiManager.WifiLock) this.f1753d;
        if (wifiLock == null) {
            return;
        }
        if (z4 && this.f1752c) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void e() {
        if (!this.f1751b) {
            throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
        }
        this.f1752c = true;
    }

    public void f(e4.G... gArr) {
        if (!this.f1751b) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
        ArrayList arrayList = new ArrayList(gArr.length);
        for (e4.G g5 : gArr) {
            arrayList.add(g5.f9344n);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        g((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public void g(String... strArr) {
        C3.l.f(strArr, "tlsVersions");
        if (!this.f1751b) {
            throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
        }
        if (!(!(strArr.length == 0))) {
            throw new IllegalArgumentException("At least one TLS version is required".toString());
        }
        this.f1753d = (String[]) strArr.clone();
    }

    public x0() {
        this.f1751b = true;
    }
}
