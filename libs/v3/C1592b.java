package v3;

import B1.s;
import C3.l;
import java.io.Serializable;
import p3.AbstractC1297e;

/* renamed from: v3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1592b extends AbstractC1297e implements InterfaceC1591a, Serializable {

    /* renamed from: n, reason: collision with root package name */
    public final Enum[] f15825n;

    public C1592b(Enum[] enumArr) {
        l.f(enumArr, "entries");
        this.f15825n = enumArr;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        return this.f15825n.length;
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        Enum r5 = (Enum) obj;
        l.f(r5, "element");
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f15825n;
        l.f(enumArr, "<this>");
        return ((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5;
    }

    @Override // java.util.List
    public final Object get(int i5) {
        Enum[] enumArr = this.f15825n;
        int length = enumArr.length;
        if (i5 < 0 || i5 >= length) {
            throw new IndexOutOfBoundsException(s.e(i5, length, "index: ", ", size: "));
        }
        return enumArr[i5];
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r5 = (Enum) obj;
        l.f(r5, "element");
        int ordinal = r5.ordinal();
        Enum[] enumArr = this.f15825n;
        l.f(enumArr, "<this>");
        if (((ordinal < 0 || ordinal >= enumArr.length) ? null : enumArr[ordinal]) == r5) {
            return ordinal;
        }
        return -1;
    }

    @Override // p3.AbstractC1297e, java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        Enum r22 = (Enum) obj;
        l.f(r22, "element");
        return indexOf(r22);
    }
}
