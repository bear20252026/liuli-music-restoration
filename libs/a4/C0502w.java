package a4;

import java.util.Arrays;
import p3.AbstractC1291E;
import p3.AbstractC1304l;

/* renamed from: a4.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0502w implements W3.a {

    /* renamed from: a, reason: collision with root package name */
    public final Enum[] f8178a;

    /* renamed from: b, reason: collision with root package name */
    public final o3.o f8179b;

    public C0502w(String str, Enum[] enumArr) {
        C3.l.f(enumArr, "values");
        this.f8178a = enumArr;
        this.f8179b = AbstractC1291E.u(new C0501v(this, 0, str));
    }

    @Override // W3.a
    public final Object deserialize(Z3.c cVar) {
        C3.l.f(cVar, "decoder");
        int h5 = cVar.h(getDescriptor());
        Enum[] enumArr = this.f8178a;
        if (h5 >= 0 && h5 < enumArr.length) {
            return enumArr[h5];
        }
        throw new IllegalArgumentException(h5 + " is not among valid " + getDescriptor().b() + " enum values, values size is " + enumArr.length);
    }

    @Override // W3.a
    public final Y3.g getDescriptor() {
        return (Y3.g) this.f8179b.getValue();
    }

    @Override // W3.a
    public final void serialize(Z3.d dVar, Object obj) {
        Enum r5 = (Enum) obj;
        C3.l.f(dVar, "encoder");
        C3.l.f(r5, "value");
        Enum[] enumArr = this.f8178a;
        int S4 = AbstractC1304l.S(enumArr, r5);
        if (S4 != -1) {
            dVar.g(getDescriptor(), S4);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        sb.append(" is not a valid enum ");
        sb.append(getDescriptor().b());
        sb.append(", must be one of ");
        String arrays = Arrays.toString(enumArr);
        C3.l.e(arrays, "toString(...)");
        sb.append(arrays);
        throw new IllegalArgumentException(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().b() + '>';
    }
}
