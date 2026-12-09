package N;

import X.AbstractC0472g;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N.f0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0351f0 extends X.C implements Parcelable, X.p, InterfaceC0341a0, U0 {
    public static final Parcelable.Creator<C0351f0> CREATOR = new C0347d0(1);

    /* renamed from: o, reason: collision with root package name */
    public I0 f5620o;

    public C0351f0(int i5) {
        I0 i02 = new I0(i5);
        if (X.n.f7748a.H() != null) {
            I0 i03 = new I0(i5);
            i03.f7685a = 1;
            i02.f7686b = i03;
        }
        this.f5620o = i02;
    }

    @Override // X.B
    public final X.D a() {
        return this.f5620o;
    }

    @Override // X.B
    public final X.D d(X.D d5, X.D d6, X.D d7) {
        if (((I0) d6).f5532c == ((I0) d7).f5532c) {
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
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f5620o = (I0) d5;
    }

    @Override // X.p
    public final L0 g() {
        return V.f5595s;
    }

    @Override // N.U0
    public Object getValue() {
        return Integer.valueOf(j());
    }

    public final int j() {
        return ((I0) X.n.t(this.f5620o, this)).f5532c;
    }

    public final void k(int i5) {
        AbstractC0472g k5;
        I0 i02 = (I0) X.n.i(this.f5620o);
        if (i02.f5532c != i5) {
            I0 i03 = this.f5620o;
            synchronized (X.n.f7749b) {
                k5 = X.n.k();
                ((I0) X.n.o(i03, this, k5, i02)).f5532c = i5;
            }
            X.n.n(k5, this);
        }
    }

    @Override // N.InterfaceC0341a0
    public void setValue(Object obj) {
        k(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((I0) X.n.i(this.f5620o)).f5532c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(j());
    }
}
