package N;

import X.AbstractC0472g;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0349e0 extends X.C implements Parcelable, X.p, InterfaceC0341a0, U0 {
    public static final Parcelable.Creator<C0349e0> CREATOR = new C0347d0(0);

    /* renamed from: o, reason: collision with root package name */
    public H0 f5619o;

    public C0349e0(float f5) {
        H0 h02 = new H0(f5);
        if (X.n.f7748a.H() != null) {
            H0 h03 = new H0(f5);
            h03.f7685a = 1;
            h02.f7686b = h03;
        }
        this.f5619o = h02;
    }

    @Override // X.B
    public final X.D a() {
        return this.f5619o;
    }

    @Override // X.B
    public final X.D d(X.D d5, X.D d6, X.D d7) {
        if (((H0) d6).f5531c == ((H0) d7).f5531c) {
            return d6;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // X.B
    public final void e(X.D d5) {
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f5619o = (H0) d5;
    }

    @Override // X.p
    public final L0 g() {
        return V.f5595s;
    }

    @Override // N.U0
    public Object getValue() {
        return Float.valueOf(j());
    }

    public final float j() {
        return ((H0) X.n.t(this.f5619o, this)).f5531c;
    }

    public final void k(float f5) {
        AbstractC0472g k5;
        H0 h02 = (H0) X.n.i(this.f5619o);
        if (h02.f5531c == f5) {
            return;
        }
        H0 h03 = this.f5619o;
        synchronized (X.n.f7749b) {
            k5 = X.n.k();
            ((H0) X.n.o(h03, this, k5, h02)).f5531c = f5;
        }
        X.n.n(k5, this);
    }

    @Override // N.InterfaceC0341a0
    public void setValue(Object obj) {
        k(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((H0) X.n.i(this.f5619o)).f5531c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeFloat(j());
    }
}
