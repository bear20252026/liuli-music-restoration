package o3;

import s3.C1494j;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* renamed from: o3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1227b implements InterfaceC1488d {

    /* renamed from: n, reason: collision with root package name */
    public B3.f f13135n;

    /* renamed from: o, reason: collision with root package name */
    public Object f13136o;

    /* renamed from: p, reason: collision with root package name */
    public InterfaceC1488d f13137p;

    /* renamed from: q, reason: collision with root package name */
    public Object f13138q;

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        return C1494j.f14697n;
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        this.f13137p = null;
        this.f13138q = obj;
    }
}
