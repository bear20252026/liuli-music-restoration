package e2;

import u1.K;

/* renamed from: e2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0683i implements K {

    /* renamed from: n, reason: collision with root package name */
    public final String f9273n;

    public AbstractC0683i(String str) {
        this.f9273n = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f9273n;
    }
}
