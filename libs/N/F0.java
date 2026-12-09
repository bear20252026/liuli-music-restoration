package N;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class F0 implements Iterable, D3.a {

    /* renamed from: n, reason: collision with root package name */
    public final E0 f5502n;

    /* renamed from: o, reason: collision with root package name */
    public final int f5503o;

    /* renamed from: p, reason: collision with root package name */
    public final int f5504p;

    public F0(E0 e02, int i5, int i6) {
        this.f5502n = e02;
        this.f5503o = i5;
        this.f5504p = i6;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i5;
        ArrayList arrayList;
        int X3;
        E0 e02 = this.f5502n;
        if (e02.f5495t != this.f5504p) {
            throw new ConcurrentModificationException();
        }
        HashMap hashMap = e02.f5497v;
        C0344c c0344c = null;
        int i6 = this.f5503o;
        if (hashMap != null) {
            if (!(!e02.f5494s)) {
                C0346d.y("use active SlotWriter to crate an anchor for location instead");
                throw null;
            }
            if (i6 >= 0 && i6 < (i5 = e02.f5490o) && (X3 = C0346d.X((arrayList = e02.f5496u), i6, i5)) >= 0) {
                c0344c = (C0344c) arrayList.get(X3);
            }
            if (c0344c != null) {
            }
        }
        return new L(e02, i6 + 1, C0346d.j(e02.f5489n, i6) + i6);
    }
}
