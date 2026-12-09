package m1;

import java.nio.ByteBuffer;
import n1.AbstractC1145c;
import n1.C1143a;
import n1.C1144b;

/* renamed from: m1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1059t {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f11882d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    public final int f11883a;

    /* renamed from: b, reason: collision with root package name */
    public final D2.a f11884b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f11885c = 0;

    public C1059t(D2.a aVar, int i5) {
        this.f11884b = aVar;
        this.f11883a = i5;
    }

    public final int a(int i5) {
        C1143a c5 = c();
        int a5 = c5.a(16);
        if (a5 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c5.f12717q;
        int i6 = a5 + c5.f12714n;
        return byteBuffer.getInt((i5 * 4) + byteBuffer.getInt(i6) + i6 + 4);
    }

    public final int b() {
        C1143a c5 = c();
        int a5 = c5.a(16);
        if (a5 == 0) {
            return 0;
        }
        int i5 = a5 + c5.f12714n;
        return ((ByteBuffer) c5.f12717q).getInt(((ByteBuffer) c5.f12717q).getInt(i5) + i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [n1.c, java.lang.Object] */
    public final C1143a c() {
        ThreadLocal threadLocal = f11882d;
        C1143a c1143a = (C1143a) threadLocal.get();
        C1143a c1143a2 = c1143a;
        if (c1143a == null) {
            ?? abstractC1145c = new AbstractC1145c();
            threadLocal.set(abstractC1145c);
            c1143a2 = abstractC1145c;
        }
        C1144b c1144b = (C1144b) this.f11884b.f1760o;
        int a5 = c1144b.a(6);
        if (a5 != 0) {
            int i5 = a5 + c1144b.f12714n;
            int i6 = (this.f11883a * 4) + ((ByteBuffer) c1144b.f12717q).getInt(i5) + i5 + 4;
            int i7 = ((ByteBuffer) c1144b.f12717q).getInt(i6) + i6;
            ByteBuffer byteBuffer = (ByteBuffer) c1144b.f12717q;
            c1143a2.f12717q = byteBuffer;
            if (byteBuffer != null) {
                c1143a2.f12714n = i7;
                int i8 = i7 - byteBuffer.getInt(i7);
                c1143a2.f12715o = i8;
                c1143a2.f12716p = ((ByteBuffer) c1143a2.f12717q).getShort(i8);
            } else {
                c1143a2.f12714n = 0;
                c1143a2.f12715o = 0;
                c1143a2.f12716p = 0;
            }
        }
        return c1143a2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        C1143a c5 = c();
        int a5 = c5.a(4);
        sb.append(Integer.toHexString(a5 != 0 ? ((ByteBuffer) c5.f12717q).getInt(a5 + c5.f12714n) : 0));
        sb.append(", codepoints:");
        int b5 = b();
        for (int i5 = 0; i5 < b5; i5++) {
            sb.append(Integer.toHexString(a(i5)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
