package w0;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: w0.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1608B implements InterfaceC1617K {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15999a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1617K f16000b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1612F f16001c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1617K f16003e;

    public /* synthetic */ C1608B(InterfaceC1617K interfaceC1617K, C1612F c1612f, int i5, InterfaceC1617K interfaceC1617K2, int i6) {
        this.f15999a = i6;
        this.f16001c = c1612f;
        this.f16002d = i5;
        this.f16003e = interfaceC1617K2;
        this.f16000b = interfaceC1617K;
    }

    @Override // w0.InterfaceC1617K
    public final int d() {
        switch (this.f15999a) {
            case 0:
                return this.f16000b.d();
            default:
                return this.f16000b.d();
        }
    }

    @Override // w0.InterfaceC1617K
    public final int l() {
        switch (this.f15999a) {
            case 0:
                return this.f16000b.l();
            default:
                return this.f16000b.l();
        }
    }

    @Override // w0.InterfaceC1617K
    public final Map m() {
        switch (this.f15999a) {
            case 0:
                return this.f16000b.m();
            default:
                return this.f16000b.m();
        }
    }

    @Override // w0.InterfaceC1617K
    public final void n() {
        boolean z4;
        switch (this.f15999a) {
            case 0:
                int i5 = this.f16002d;
                C1612F c1612f = this.f16001c;
                c1612f.f16015r = i5;
                this.f16003e.n();
                Set entrySet = c1612f.f16022y.entrySet();
                C3.l.f(entrySet, "<this>");
                Iterator it = entrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    InterfaceC1630Y interfaceC1630Y = (InterfaceC1630Y) entry.getValue();
                    int j5 = c1612f.f16023z.j(key);
                    if (j5 < 0 || j5 >= c1612f.f16015r) {
                        interfaceC1630Y.a();
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (Boolean.valueOf(z4).booleanValue()) {
                        it.remove();
                    }
                }
                return;
            default:
                C1612F c1612f2 = this.f16001c;
                c1612f2.f16014q = this.f16002d;
                this.f16003e.n();
                c1612f2.d(c1612f2.f16014q);
                return;
        }
    }

    @Override // w0.InterfaceC1617K
    public final B3.c o() {
        switch (this.f15999a) {
            case 0:
                return this.f16000b.o();
            default:
                return this.f16000b.o();
        }
    }
}
