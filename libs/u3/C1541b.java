package u3;

import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* renamed from: u3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1541b implements InterfaceC1488d {

    /* renamed from: n, reason: collision with root package name */
    public static final C1541b f15561n = new Object();

    @Override // s3.InterfaceC1488d
    public final InterfaceC1493i getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // s3.InterfaceC1488d
    public final void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public final String toString() {
        return "This continuation is already complete";
    }
}
