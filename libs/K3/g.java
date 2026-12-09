package K3;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f4684d;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4685a;

    /* renamed from: b, reason: collision with root package name */
    public final e f4686b;

    /* renamed from: c, reason: collision with root package name */
    public final f f4687c;

    static {
        e eVar = e.f4681a;
        f fVar = f.f4682b;
        f4684d = new g(false, eVar, fVar);
        new g(true, eVar, fVar);
    }

    public g(boolean z4, e eVar, f fVar) {
        C3.l.f(eVar, "bytes");
        C3.l.f(fVar, "number");
        this.f4685a = z4;
        this.f4686b = eVar;
        this.f4687c = fVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.f4685a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.f4686b.a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.f4687c.a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }
}
