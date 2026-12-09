package z2;

import android.os.Bundle;
import java.util.Arrays;

/* renamed from: z2.s0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1912s0 {

    /* renamed from: a, reason: collision with root package name */
    public final A2.k0 f18230a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18231b;

    /* renamed from: c, reason: collision with root package name */
    public final int f18232c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC1910r0 f18233d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f18234e;

    public C1912s0(A2.k0 k0Var, int i5, int i6, boolean z4, InterfaceC1910r0 interfaceC1910r0, Bundle bundle) {
        this.f18230a = k0Var;
        this.f18231b = i5;
        this.f18232c = i6;
        this.f18233d = interfaceC1910r0;
        this.f18234e = bundle;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1912s0)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C1912s0 c1912s0 = (C1912s0) obj;
        InterfaceC1910r0 interfaceC1910r0 = this.f18233d;
        return (interfaceC1910r0 == null && c1912s0.f18233d == null) ? this.f18230a.equals(c1912s0.f18230a) : x1.y.a(interfaceC1910r0, c1912s0.f18233d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18233d, this.f18230a});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControllerInfo {pkg=");
        A2.k0 k0Var = this.f18230a;
        sb.append(k0Var.f239a.f234a);
        sb.append(", uid=");
        sb.append(k0Var.f239a.f236c);
        sb.append("}");
        return sb.toString();
    }
}
