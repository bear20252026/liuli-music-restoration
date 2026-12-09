package w;

import java.util.List;
import p3.AbstractC1306n;
import x.InterfaceC1711l;

/* renamed from: w.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1599f implements InterfaceC1711l {

    /* renamed from: n, reason: collision with root package name */
    public final x f15858n;

    public /* synthetic */ C1599f(x xVar) {
        this.f15858n = xVar;
    }

    @Override // x.InterfaceC1711l
    public int a() {
        return this.f15858n.g().f15930m;
    }

    @Override // x.InterfaceC1711l
    public void d(int i5, int i6) {
        this.f15858n.j(i5, i6);
    }

    @Override // x.InterfaceC1711l
    public int h() {
        return this.f15858n.f15973d.c();
    }

    @Override // x.InterfaceC1711l
    public int i() {
        q qVar = (q) AbstractC1306n.u0(this.f15858n.g().f15927j);
        if (qVar != null) {
            return qVar.f15935a;
        }
        return 0;
    }

    @Override // x.InterfaceC1711l
    public float k(int i5) {
        Object obj;
        p g5 = this.f15858n.g();
        if (g5.f15927j.isEmpty()) {
            return 0.0f;
        }
        List list = g5.f15927j;
        int size = list.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i6);
            if (((q) obj).f15935a == i5) {
                break;
            }
            i6++;
        }
        if (((q) obj) != null) {
            return r5.f15947m;
        }
        int size2 = list.size();
        int i7 = 0;
        for (int i8 = 0; i8 < size2; i8++) {
            i7 += ((q) list.get(i8)).f15948n;
        }
        return ((i5 - m()) * ((i7 / list.size()) + g5.f15933p)) - h();
    }

    @Override // x.InterfaceC1711l
    public int m() {
        return this.f15858n.f15973d.b();
    }
}
