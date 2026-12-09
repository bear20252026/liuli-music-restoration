package K3;

import X.E;
import f1.AbstractC0703a;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p3.AbstractC1297e;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class i extends AbstractC1297e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4688n = 0;

    /* renamed from: o, reason: collision with root package name */
    public final Object f4689o;

    public i(List list) {
        C3.l.f(list, "delegate");
        this.f4689o = list;
    }

    @Override // p3.AbstractC1293a
    public final int a() {
        switch (this.f4688n) {
            case 0:
                return ((j) this.f4689o).f4690a.groupCount() + 1;
            default:
                return ((List) this.f4689o).size();
        }
    }

    @Override // p3.AbstractC1293a, java.util.Collection, java.util.List
    public /* bridge */ boolean contains(Object obj) {
        switch (this.f4688n) {
            case 0:
                if (obj instanceof String) {
                    return super.contains((String) obj);
                }
                return false;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.List
    public final Object get(int i5) {
        switch (this.f4688n) {
            case 0:
                String group = ((j) this.f4689o).f4690a.group(i5);
                return group == null ? "" : group;
            default:
                if (i5 >= 0 && i5 <= AbstractC1307o.V(this)) {
                    return ((List) this.f4689o).get(AbstractC1307o.V(this) - i5);
                }
                StringBuilder j5 = AbstractC0703a.j("Element index ", i5, " must be in range [");
                j5.append(new H3.b(0, AbstractC1307o.V(this), 1));
                j5.append("].");
                throw new IndexOutOfBoundsException(j5.toString());
        }
    }

    @Override // p3.AbstractC1297e, java.util.List
    public /* bridge */ int indexOf(Object obj) {
        switch (this.f4688n) {
            case 0:
                if (obj instanceof String) {
                    return super.indexOf((String) obj);
                }
                return -1;
            default:
                return super.indexOf(obj);
        }
    }

    @Override // p3.AbstractC1297e, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        switch (this.f4688n) {
            case 1:
                return new E(this, 0);
            default:
                return super.iterator();
        }
    }

    @Override // p3.AbstractC1297e, java.util.List
    public /* bridge */ int lastIndexOf(Object obj) {
        switch (this.f4688n) {
            case 0:
                if (obj instanceof String) {
                    return super.lastIndexOf((String) obj);
                }
                return -1;
            default:
                return super.lastIndexOf(obj);
        }
    }

    @Override // p3.AbstractC1297e, java.util.List
    public ListIterator listIterator() {
        switch (this.f4688n) {
            case 1:
                return new E(this, 0);
            default:
                return super.listIterator();
        }
    }

    public i(j jVar) {
        this.f4689o = jVar;
    }

    @Override // p3.AbstractC1297e, java.util.List
    public ListIterator listIterator(int i5) {
        switch (this.f4688n) {
            case 1:
                return new E(this, i5);
            default:
                return super.listIterator(i5);
        }
    }
}
