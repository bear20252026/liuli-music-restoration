package G1;

import android.media.MediaDrm;
import b3.AbstractC0545d;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import u1.AbstractC1521h;
import u1.C1528o;

/* loaded from: classes.dex */
public final class z implements v {

    /* renamed from: q, reason: collision with root package name */
    public static final C1528o f2773q = new C1528o(16);

    /* renamed from: n, reason: collision with root package name */
    public final UUID f2774n;

    /* renamed from: o, reason: collision with root package name */
    public final MediaDrm f2775o;

    /* renamed from: p, reason: collision with root package name */
    public int f2776p;

    public z(UUID uuid) {
        uuid.getClass();
        UUID uuid2 = AbstractC1521h.f15229b;
        x1.c.c("Use C.CLEARKEY_UUID instead", !uuid2.equals(uuid));
        this.f2774n = uuid;
        MediaDrm mediaDrm = new MediaDrm((x1.y.f16720a >= 27 || !AbstractC1521h.f15230c.equals(uuid)) ? uuid : uuid2);
        this.f2775o = mediaDrm;
        this.f2776p = 1;
        if (AbstractC1521h.f15231d.equals(uuid) && "ASUS_Z00AD".equals(x1.y.f16723d)) {
            mediaDrm.setPropertyString("securityLevel", "L3");
        }
    }

    @Override // G1.v
    public final void A(final C0199d c0199d) {
        this.f2775o.setOnEventListener(new MediaDrm.OnEventListener() { // from class: G1.x
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i5, int i6, byte[] bArr2) {
                z zVar = z.this;
                C0199d c0199d2 = c0199d;
                zVar.getClass();
                A2.B b5 = c0199d2.f2723a.f2751y;
                b5.getClass();
                b5.obtainMessage(i5, bArr).sendToTarget();
            }
        });
    }

    @Override // G1.v
    public final void B(byte[] bArr, E1.l lVar) {
        if (x1.y.f16720a >= 31) {
            try {
                y.b(this.f2775o, bArr, lVar);
            } catch (UnsupportedOperationException unused) {
                x1.c.x("FrameworkMediaDrm", "setLogSessionId failed.");
            }
        }
    }

    @Override // G1.v
    public final C1.b F(byte[] bArr) {
        b();
        int i5 = x1.y.f16720a;
        UUID uuid = this.f2774n;
        if (i5 < 27 && AbstractC1521h.f15230c.equals(uuid)) {
            uuid = AbstractC1521h.f15229b;
        }
        return new w(uuid, bArr);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:1|(3:3|(2:5|(1:24)(1:13))(1:25)|(2:15|(1:22)(2:19|20)))|26|27|28|29|30|31|(2:17|22)(1:23)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x005c, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0065, code lost:
    
        if (r0 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0067, code lost:
    
        r0.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006a, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0059, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005a, code lost:
    
        r0 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005f, code lost:
    
        if (r0 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0061, code lost:
    
        r0.release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005e, code lost:
    
        r7 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // G1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I(java.lang.String r7, byte[] r8) {
        /*
            r6 = this;
            int r0 = x1.y.f16720a
            r1 = 31
            r2 = 0
            java.util.UUID r3 = r6.f2774n
            r4 = 1
            if (r0 < r1) goto L4b
            java.util.UUID r0 = u1.AbstractC1521h.f15231d
            boolean r0 = r3.equals(r0)
            android.media.MediaDrm r1 = r6.f2775o
            if (r0 == 0) goto L3e
            java.lang.String r0 = "version"
            java.lang.String r0 = r1.getPropertyString(r0)
            java.lang.String r5 = "v5."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L3c
            java.lang.String r5 = "14."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L3c
            java.lang.String r5 = "15."
            boolean r5 = r0.startsWith(r5)
            if (r5 != 0) goto L3c
            java.lang.String r5 = "16.0"
            boolean r0 = r0.startsWith(r5)
            if (r0 != 0) goto L3c
            r0 = r4
            goto L44
        L3c:
            r0 = r2
            goto L44
        L3e:
            java.util.UUID r0 = u1.AbstractC1521h.f15230c
            boolean r0 = r3.equals(r0)
        L44:
            if (r0 == 0) goto L4b
            boolean r7 = G1.y.a(r1, r7)
            goto L6b
        L4b:
            r0 = 0
            android.media.MediaCrypto r1 = new android.media.MediaCrypto     // Catch: java.lang.Throwable -> L5e android.media.MediaCryptoException -> L65
            r1.<init>(r3, r8)     // Catch: java.lang.Throwable -> L5e android.media.MediaCryptoException -> L65
            boolean r7 = r1.requiresSecureDecoderComponent(r7)     // Catch: java.lang.Throwable -> L59 android.media.MediaCryptoException -> L5c
            r1.release()
            goto L6b
        L59:
            r7 = move-exception
            r0 = r1
            goto L5f
        L5c:
            r0 = r1
            goto L65
        L5e:
            r7 = move-exception
        L5f:
            if (r0 == 0) goto L64
            r0.release()
        L64:
            throw r7
        L65:
            if (r0 == 0) goto L6a
            r0.release()
        L6a:
            r7 = r4
        L6b:
            if (r7 == 0) goto L74
            boolean r7 = r6.b()
            if (r7 != 0) goto L74
            r2 = r4
        L74:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.z.I(java.lang.String, byte[]):boolean");
    }

    @Override // G1.v
    public final byte[] J() {
        return this.f2775o.openSession();
    }

    @Override // G1.v
    public final synchronized void a() {
        int i5 = this.f2776p - 1;
        this.f2776p = i5;
        if (i5 == 0) {
            this.f2775o.release();
        }
    }

    public final boolean b() {
        return x1.y.f16720a < 21 && AbstractC1521h.f15231d.equals(this.f2774n) && "L3".equals(this.f2775o.getPropertyString("securityLevel"));
    }

    @Override // G1.v
    public final void e(byte[] bArr, byte[] bArr2) {
        this.f2775o.restoreKeys(bArr, bArr2);
    }

    @Override // G1.v
    public final Map f(byte[] bArr) {
        return this.f2775o.queryKeyStatus(bArr);
    }

    @Override // G1.v
    public final void j(byte[] bArr) {
        this.f2775o.closeSession(bArr);
    }

    @Override // G1.v
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        if (AbstractC1521h.f15230c.equals(this.f2774n) && x1.y.f16720a < 27) {
            try {
                JSONObject jSONObject = new JSONObject(x1.y.m(bArr2));
                StringBuilder sb = new StringBuilder("{\"keys\":[");
                JSONArray jSONArray = jSONObject.getJSONArray("keys");
                for (int i5 = 0; i5 < jSONArray.length(); i5++) {
                    if (i5 != 0) {
                        sb.append(",");
                    }
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i5);
                    sb.append("{\"k\":\"");
                    sb.append(jSONObject2.getString("k").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kid\":\"");
                    sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                    sb.append("\",\"kty\":\"");
                    sb.append(jSONObject2.getString("kty"));
                    sb.append("\"}");
                }
                sb.append("]}");
                bArr2 = sb.toString().getBytes(AbstractC0545d.f8670c);
            } catch (JSONException e5) {
                x1.c.o("ClearKeyUtil", "Failed to adjust response data: ".concat(x1.y.m(bArr2)), e5);
            }
        }
        return this.f2775o.provideKeyResponse(bArr, bArr2);
    }

    @Override // G1.v
    public final u s() {
        MediaDrm.ProvisionRequest provisionRequest = this.f2775o.getProvisionRequest();
        return new u(provisionRequest.getDefaultUrl(), provisionRequest.getData());
    }

    @Override // G1.v
    public final void t(byte[] bArr) {
        this.f2775o.provideProvisionResponse(bArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x0264, code lost:
    
        if (java.util.Objects.equals(r2, "aidl-1") == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01cb, code lost:
    
        if ("AFTT".equals(r7) == false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x027c  */
    @Override // G1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final G1.t v(byte[] r17, java.util.List r18, int r19, java.util.HashMap r20) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G1.z.v(byte[], java.util.List, int, java.util.HashMap):G1.t");
    }

    @Override // G1.v
    public final int y() {
        return 2;
    }
}
