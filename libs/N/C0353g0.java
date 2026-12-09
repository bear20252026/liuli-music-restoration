package N;

import X.AbstractC0472g;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0353g0 extends X.C implements Parcelable, X.p, InterfaceC0341a0, U0 {
    public static final Parcelable.Creator<C0353g0> CREATOR = new C0347d0(2);

    /* renamed from: o, reason: collision with root package name */
    public J0 f5623o;

    public C0353g0(long j5) {
        J0 j02 = new J0(j5);
        if (X.n.f7748a.H() != null) {
            J0 j03 = new J0(j5);
            j03.f7685a = 1;
            j02.f7686b = j03;
        }
        this.f5623o = j02;
    }

    @Override // X.B
    public final X.D a() {
        return this.f5623o;
    }

    @Override // X.B
    public final X.D d(X.D d5, X.D d6, X.D d7) {
        if (((J0) d6).f5534c == ((J0) d7).f5534c) {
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
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f5623o = (J0) d5;
    }

    @Override // X.p
    public final L0 g() {
        return V.f5595s;
    }

    @Override // N.U0
    public Object getValue() {
        return Long.valueOf(j());
    }

    public final long j() {
        return ((J0) X.n.t(this.f5623o, this)).f5534c;
    }

    public final void k(long j5) {
        AbstractC0472g k5;
        J0 j02 = (J0) X.n.i(this.f5623o);
        if (j02.f5534c != j5) {
            J0 j03 = this.f5623o;
            synchronized (X.n.f7749b) {
                k5 = X.n.k();
                ((J0) X.n.o(j03, this, k5, j02)).f5534c = j5;
            }
            X.n.n(k5, this);
        }
    }

    @Override // N.InterfaceC0341a0
    public void setValue(Object obj) {
        k(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((J0) X.n.i(this.f5623o)).f5534c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeLong(j());
    }
}
