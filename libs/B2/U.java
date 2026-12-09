package B2;

/* loaded from: classes.dex */
public final class U extends Y {

    /* renamed from: l, reason: collision with root package name */
    public final Class f547l;

    public U(Class cls) {
        super(cls, 0);
        if (cls.isEnum()) {
            this.f547l = cls;
            return;
        }
        throw new IllegalArgumentException((cls + " is not an Enum type.").toString());
    }

    @Override // B2.Y, B2.Z
    public final String b() {
        return this.f547l.getName();
    }

    @Override // B2.Y
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final Enum d(String str) {
        Object obj;
        Class cls = this.f547l;
        Object[] enumConstants = cls.getEnumConstants();
        C3.l.e(enumConstants, "type.enumConstants");
        int length = enumConstants.length;
        int i5 = 0;
        while (true) {
            if (i5 >= length) {
                obj = null;
                break;
            }
            obj = enumConstants[i5];
            if (K3.v.Z(true, ((Enum) obj).name(), str)) {
                break;
            }
            i5++;
        }
        Enum r42 = (Enum) obj;
        if (r42 != null) {
            return r42;
        }
        throw new IllegalArgumentException("Enum value " + str + " not found for type " + cls.getName() + '.');
    }
}
