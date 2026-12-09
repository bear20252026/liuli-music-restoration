package c3;

/* renamed from: c3.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0583L {

    /* renamed from: a, reason: collision with root package name */
    public final Object f8807a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8808b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f8809c;

    public C0583L(Object obj, Object obj2, Object obj3) {
        this.f8807a = obj;
        this.f8808b = obj2;
        this.f8809c = obj3;
    }

    public final IllegalArgumentException a() {
        StringBuilder sb = new StringBuilder("Multiple entries with same key: ");
        Object obj = this.f8807a;
        sb.append(obj);
        sb.append("=");
        sb.append(this.f8808b);
        sb.append(" and ");
        sb.append(obj);
        sb.append("=");
        sb.append(this.f8809c);
        return new IllegalArgumentException(sb.toString());
    }
}
