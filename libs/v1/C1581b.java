package v1;

import B1.s;
import java.util.Arrays;
import x1.y;

/* renamed from: v1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1581b {

    /* renamed from: e, reason: collision with root package name */
    public static final C1581b f15727e = new C1581b(-1, -1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f15728a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15729b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15730c;

    /* renamed from: d, reason: collision with root package name */
    public final int f15731d;

    public C1581b(int i5, int i6, int i7) {
        this.f15728a = i5;
        this.f15729b = i6;
        this.f15730c = i7;
        this.f15731d = y.B(i7) ? y.v(i7, i6) : -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1581b)) {
            return false;
        }
        C1581b c1581b = (C1581b) obj;
        return this.f15728a == c1581b.f15728a && this.f15729b == c1581b.f15729b && this.f15730c == c1581b.f15730c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f15728a), Integer.valueOf(this.f15729b), Integer.valueOf(this.f15730c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.f15728a);
        sb.append(", channelCount=");
        sb.append(this.f15729b);
        sb.append(", encoding=");
        return s.j(sb, this.f15730c, ']');
    }
}
