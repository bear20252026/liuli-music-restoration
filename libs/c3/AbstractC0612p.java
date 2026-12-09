package c3;

/* renamed from: c3.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0612p {

    /* renamed from: n, reason: collision with root package name */
    public transient C0601e f8900n;

    /* renamed from: o, reason: collision with root package name */
    public transient C0611o f8901o;

    /* renamed from: p, reason: collision with root package name */
    public transient C0600d f8902p;

    public abstract C0600d a();

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC0612p) {
            return ((a0) this).a().equals(((a0) ((AbstractC0612p) obj)).a());
        }
        return false;
    }

    public final int hashCode() {
        return a().f8848p.hashCode();
    }

    public final String toString() {
        return a().f8848p.toString();
    }
}
