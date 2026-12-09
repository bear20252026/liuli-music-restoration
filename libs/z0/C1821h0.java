package z0;

import android.os.Parcel;

/* renamed from: z0.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1821h0 {

    /* renamed from: a, reason: collision with root package name */
    public Parcel f17552a;

    public long a() {
        Parcel parcel = this.f17552a;
        byte readByte = parcel.readByte();
        long j5 = readByte == 1 ? 4294967296L : readByte == 2 ? 8589934592L : 0L;
        if (!T0.n.a(j5, 0L)) {
            return E3.a.d0(parcel.readFloat(), j5);
        }
        T0.n[] nVarArr = T0.m.f7209b;
        return T0.m.f7210c;
    }

    public void b(byte b5) {
        this.f17552a.writeByte(b5);
    }

    public void c(float f5) {
        this.f17552a.writeFloat(f5);
    }

    public void d(long j5) {
        long b5 = T0.m.b(j5);
        byte b6 = 0;
        if (!T0.n.a(b5, 0L)) {
            if (T0.n.a(b5, 4294967296L)) {
                b6 = 1;
            } else if (T0.n.a(b5, 8589934592L)) {
                b6 = 2;
            }
        }
        b(b6);
        if (T0.n.a(T0.m.b(j5), 0L)) {
            return;
        }
        c(T0.m.c(j5));
    }
}
