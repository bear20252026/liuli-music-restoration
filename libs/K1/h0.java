package K1;

import c3.AbstractC0582K;

/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f4560d = new h0(new u1.h0[0]);

    /* renamed from: e, reason: collision with root package name */
    public static final String f4561e;

    /* renamed from: a, reason: collision with root package name */
    public final int f4562a;

    /* renamed from: b, reason: collision with root package name */
    public final c3.f0 f4563b;

    /* renamed from: c, reason: collision with root package name */
    public int f4564c;

    static {
        int i5 = x1.y.f16720a;
        f4561e = Integer.toString(0, 36);
    }

    public h0(u1.h0... h0VarArr) {
        this.f4563b = AbstractC0582K.l(h0VarArr);
        this.f4562a = h0VarArr.length;
        int i5 = 0;
        while (true) {
            c3.f0 f0Var = this.f4563b;
            if (i5 >= f0Var.size()) {
                return;
            }
            int i6 = i5 + 1;
            for (int i7 = i6; i7 < f0Var.size(); i7++) {
                if (((u1.h0) f0Var.get(i5)).equals(f0Var.get(i7))) {
                    x1.c.o("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i5 = i6;
        }
    }

    public final u1.h0 a(int i5) {
        return (u1.h0) this.f4563b.get(i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h0.class != obj.getClass()) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f4562a == h0Var.f4562a && this.f4563b.equals(h0Var.f4563b);
    }

    public final int hashCode() {
        if (this.f4564c == 0) {
            this.f4564c = this.f4563b.hashCode();
        }
        return this.f4564c;
    }
}
