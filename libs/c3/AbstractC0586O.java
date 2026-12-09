package c3;

import f1.AbstractC0703a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* renamed from: c3.O, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0586O extends AbstractC0577F implements Set {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f8813p = 0;

    /* renamed from: o, reason: collision with root package name */
    public transient AbstractC0582K f8814o;

    public static int i(int i5) {
        int max = Math.max(i5, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static AbstractC0586O j(int i5, Object... objArr) {
        if (i5 == 0) {
            return l0.f8887w;
        }
        if (i5 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new s0(obj);
        }
        int i6 = i(i5);
        Object[] objArr2 = new Object[i6];
        int i7 = i6 - 1;
        int i8 = 0;
        int i9 = 0;
        for (int i10 = 0; i10 < i5; i10++) {
            Object obj2 = objArr[i10];
            if (obj2 == null) {
                throw new NullPointerException(AbstractC0703a.g("at index ", i10));
            }
            int hashCode = obj2.hashCode();
            int t4 = AbstractC0614r.t(hashCode);
            while (true) {
                int i11 = t4 & i7;
                Object obj3 = objArr2[i11];
                if (obj3 == null) {
                    objArr[i9] = obj2;
                    objArr2[i11] = obj2;
                    i8 += hashCode;
                    i9++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                t4++;
            }
        }
        Arrays.fill(objArr, i9, i5, (Object) null);
        if (i9 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new s0(obj4);
        }
        if (i(i9) < i6 / 2) {
            return j(i9, objArr);
        }
        int length = objArr.length;
        if (i9 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i9);
        }
        return new l0(i8, i7, i9, objArr, objArr2);
    }

    public static AbstractC0586O k(Collection collection) {
        if ((collection instanceof AbstractC0586O) && !(collection instanceof SortedSet)) {
            AbstractC0586O abstractC0586O = (AbstractC0586O) collection;
            if (!abstractC0586O.g()) {
                return abstractC0586O;
            }
        }
        Object[] array = collection.toArray();
        return j(array.length, array);
    }

    @Override // c3.AbstractC0577F
    public AbstractC0582K a() {
        AbstractC0582K abstractC0582K = this.f8814o;
        if (abstractC0582K != null) {
            return abstractC0582K;
        }
        AbstractC0582K l5 = l();
        this.f8814o = l5;
        return l5;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC0586O) && (this instanceof l0)) {
            AbstractC0586O abstractC0586O = (AbstractC0586O) obj;
            abstractC0586O.getClass();
            if ((abstractC0586O instanceof l0) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        return AbstractC0614r.k(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC0614r.n(this);
    }

    public AbstractC0582K l() {
        Object[] array = toArray(AbstractC0577F.f8797n);
        C0580I c0580i = AbstractC0582K.f8806o;
        return AbstractC0582K.i(array.length, array);
    }
}
