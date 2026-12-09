package w0;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p3.AbstractC1306n;

/* renamed from: w0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1607A implements b0 {

    /* renamed from: n, reason: collision with root package name */
    public T0.k f15995n = T0.k.f7206o;

    /* renamed from: o, reason: collision with root package name */
    public float f15996o;

    /* renamed from: p, reason: collision with root package name */
    public float f15997p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ C1612F f15998q;

    public C1607A(C1612F c1612f) {
        this.f15998q = c1612f;
    }

    @Override // w0.b0
    public final List S(Object obj, B3.e eVar) {
        y0.D d5;
        C1612F c1612f = this.f15998q;
        c1612f.e();
        y0.D d6 = c1612f.f16011n;
        int i5 = d6.f16955J.f17039c;
        if (!(i5 == 1 || i5 == 3 || i5 == 2 || i5 == 4)) {
            e3.d.Y("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap hashMap = c1612f.f16017t;
        Object obj2 = hashMap.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            y0.D d7 = (y0.D) c1612f.f16020w.remove(obj);
            if (d7 != null) {
                int i6 = c1612f.f16009B;
                if (i6 <= 0) {
                    e3.d.Y("Check failed.");
                    throw null;
                }
                c1612f.f16009B = i6 - 1;
                d5 = d7;
            } else {
                y0.D j5 = c1612f.j(obj);
                if (j5 == null) {
                    int i7 = c1612f.f16014q;
                    y0.D d8 = new y0.D(2, 0, true);
                    d6.f16975x = true;
                    d6.x(i7, d8);
                    d6.f16975x = false;
                    d5 = d8;
                } else {
                    d5 = j5;
                }
            }
            hashMap.put(obj, d5);
            obj3 = d5;
        }
        y0.D d9 = (y0.D) obj3;
        if (AbstractC1306n.o0(c1612f.f16014q, d6.p()) != d9) {
            int indexOf = d6.p().indexOf(d9);
            int i8 = c1612f.f16014q;
            if (indexOf < i8) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i8 != indexOf) {
                d6.f16975x = true;
                d6.I(indexOf, i8, 1);
                d6.f16975x = false;
            }
        }
        c1612f.f16014q++;
        c1612f.h(d9, obj, eVar);
        return (i5 == 1 || i5 == 3) ? d9.m() : d9.l();
    }

    @Override // T0.b
    public final float a() {
        return this.f15996o;
    }

    @Override // w0.InterfaceC1647q
    public final T0.k getLayoutDirection() {
        return this.f15995n;
    }

    @Override // T0.b
    public final float r() {
        return this.f15997p;
    }

    @Override // w0.InterfaceC1618L
    public final InterfaceC1617K w0(int i5, int i6, Map map, B3.c cVar) {
        if ((i5 & (-16777216)) == 0 && ((-16777216) & i6) == 0) {
            return new C1656z(i5, i6, map, this, this.f15998q, cVar);
        }
        e3.d.Y("Size(" + i5 + " x " + i6 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // w0.InterfaceC1647q
    public final boolean x() {
        int i5 = this.f15998q.f16011n.f16955J.f17039c;
        return i5 == 4 || i5 == 2;
    }
}
