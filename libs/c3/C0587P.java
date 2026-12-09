package c3;

import b3.InterfaceC0547f;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p.AbstractC1254i;

/* renamed from: c3.P, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0587P extends u0 {

    /* renamed from: n, reason: collision with root package name */
    public int f8815n;

    /* renamed from: o, reason: collision with root package name */
    public Object f8816o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ int f8817p;

    /* renamed from: q, reason: collision with root package name */
    public final Iterator f8818q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f8819r;

    public C0587P() {
        this.f8815n = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    public final Object a() {
        Object next;
        Object next2;
        switch (this.f8817p) {
            case 0:
                do {
                    Iterator it = this.f8818q;
                    if (!it.hasNext()) {
                        this.f8815n = 3;
                        return null;
                    }
                    next = it.next();
                } while (!((InterfaceC0547f) this.f8819r).apply(next));
                return next;
            default:
                do {
                    Iterator it2 = this.f8818q;
                    if (!it2.hasNext()) {
                        this.f8815n = 3;
                        return null;
                    }
                    next2 = it2.next();
                } while (!((o0) this.f8819r).f8899o.contains(next2));
                return next2;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i5 = this.f8815n;
        if (i5 == 4) {
            throw new IllegalStateException();
        }
        int c5 = AbstractC1254i.c(i5);
        if (c5 == 0) {
            return true;
        }
        if (c5 == 2) {
            return false;
        }
        this.f8815n = 4;
        this.f8816o = a();
        if (this.f8815n == 3) {
            return false;
        }
        this.f8815n = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8815n = 2;
        Object obj = this.f8816o;
        this.f8816o = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0587P(Iterator it, InterfaceC0547f interfaceC0547f) {
        this();
        this.f8817p = 0;
        this.f8818q = it;
        this.f8819r = interfaceC0547f;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0587P(o0 o0Var) {
        this();
        this.f8817p = 1;
        this.f8819r = o0Var;
        this.f8818q = o0Var.f8898n.iterator();
    }
}
