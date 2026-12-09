package N;

import X.AbstractC0472g;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: N.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0357i0 extends X.C implements Parcelable, X.p {
    public static final Parcelable.Creator<C0357i0> CREATOR = new Object();

    /* renamed from: o, reason: collision with root package name */
    public final L0 f5633o;

    /* renamed from: p, reason: collision with root package name */
    public K0 f5634p;

    public C0357i0(Object obj, L0 l02) {
        this.f5633o = l02;
        K0 k02 = new K0(obj);
        if (X.n.f7748a.H() != null) {
            K0 k03 = new K0(obj);
            k03.f7685a = 1;
            k02.f7686b = k03;
        }
        this.f5634p = k02;
    }

    @Override // X.B
    public final X.D a() {
        return this.f5634p;
    }

    @Override // X.B
    public final X.D d(X.D d5, X.D d6, X.D d7) {
        if (this.f5633o.a(((K0) d6).f5538c, ((K0) d7).f5538c)) {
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
        C3.l.d(d5, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f5634p = (K0) d5;
    }

    @Override // X.p
    public final L0 g() {
        return this.f5633o;
    }

    @Override // N.U0
    public final Object getValue() {
        return ((K0) X.n.t(this.f5634p, this)).f5538c;
    }

    @Override // N.InterfaceC0341a0
    public final void setValue(Object obj) {
        AbstractC0472g k5;
        K0 k02 = (K0) X.n.i(this.f5634p);
        if (this.f5633o.a(k02.f5538c, obj)) {
            return;
        }
        K0 k03 = this.f5634p;
        synchronized (X.n.f7749b) {
            k5 = X.n.k();
            ((K0) X.n.o(k03, this, k5, k02)).f5538c = obj;
        }
        X.n.n(k5, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((K0) X.n.i(this.f5634p)).f5538c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int i6;
        parcel.writeValue(getValue());
        V v4 = V.f5592p;
        L0 l02 = this.f5633o;
        if (C3.l.a(l02, v4)) {
            i6 = 0;
        } else if (C3.l.a(l02, V.f5595s)) {
            i6 = 1;
        } else {
            if (!C3.l.a(l02, V.f5593q)) {
                throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
            }
            i6 = 2;
        }
        parcel.writeInt(i6);
    }
}
