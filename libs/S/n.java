package S;

import N.C0346d;
import a.AbstractC0474a;
import java.util.Arrays;
import p3.AbstractC1304l;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    public static final n f7048e = new n(0, 0, new Object[0], null);

    /* renamed from: a, reason: collision with root package name */
    public int f7049a;

    /* renamed from: b, reason: collision with root package name */
    public int f7050b;

    /* renamed from: c, reason: collision with root package name */
    public final U.b f7051c;

    /* renamed from: d, reason: collision with root package name */
    public Object[] f7052d;

    public n(int i5, int i6, Object[] objArr, U.b bVar) {
        this.f7049a = i5;
        this.f7050b = i6;
        this.f7051c = bVar;
        this.f7052d = objArr;
    }

    public static n j(int i5, Object obj, Object obj2, int i6, Object obj3, Object obj4, int i7, U.b bVar) {
        if (i7 > 30) {
            return new n(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int C4 = AbstractC0474a.C(i5, i7);
        int C5 = AbstractC0474a.C(i6, i7);
        if (C4 != C5) {
            return new n((1 << C4) | (1 << C5), 0, C4 < C5 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new n(0, 1 << C4, new Object[]{j(i5, obj, obj2, i6, obj3, obj4, i7 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i5, int i6, int i7, Object obj, Object obj2, int i8, U.b bVar) {
        Object obj3 = this.f7052d[i5];
        n j5 = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i5), i7, obj, obj2, i8 + 5, bVar);
        int t4 = t(i6);
        int i9 = t4 + 1;
        Object[] objArr = this.f7052d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC1304l.L(0, i5, 6, objArr, objArr2);
        AbstractC1304l.I(i5, i5 + 2, i9, objArr, objArr2);
        objArr2[t4 - 1] = j5;
        AbstractC1304l.I(t4, i9, objArr.length, objArr, objArr2);
        return objArr2;
    }

    public final int b() {
        if (this.f7050b == 0) {
            return this.f7052d.length / 2;
        }
        int bitCount = Integer.bitCount(this.f7049a);
        int length = this.f7052d.length;
        for (int i5 = bitCount * 2; i5 < length; i5++) {
            bitCount += s(i5).b();
        }
        return bitCount;
    }

    public final boolean c(Object obj) {
        H3.b P4 = m4.d.P(m4.d.S(0, this.f7052d.length), 2);
        int i5 = P4.f3024n;
        int i6 = P4.f3025o;
        int i7 = P4.f3026p;
        if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
            while (!C3.l.a(obj, this.f7052d[i5])) {
                if (i5 != i6) {
                    i5 += i7;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i5, int i6, Object obj) {
        int C4 = 1 << AbstractC0474a.C(i5, i6);
        if (h(C4)) {
            return C3.l.a(obj, this.f7052d[f(C4)]);
        }
        if (!i(C4)) {
            return false;
        }
        n s5 = s(t(C4));
        return i6 == 30 ? s5.c(obj) : s5.d(i5, i6 + 5, obj);
    }

    public final boolean e(n nVar) {
        if (this == nVar) {
            return true;
        }
        if (this.f7050b != nVar.f7050b || this.f7049a != nVar.f7049a) {
            return false;
        }
        int length = this.f7052d.length;
        for (int i5 = 0; i5 < length; i5++) {
            if (this.f7052d[i5] != nVar.f7052d[i5]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i5) {
        return Integer.bitCount((i5 - 1) & this.f7049a) * 2;
    }

    public final Object g(int i5, int i6, Object obj) {
        int C4 = 1 << AbstractC0474a.C(i5, i6);
        if (h(C4)) {
            int f5 = f(C4);
            if (C3.l.a(obj, this.f7052d[f5])) {
                return x(f5);
            }
            return null;
        }
        if (!i(C4)) {
            return null;
        }
        n s5 = s(t(C4));
        if (i6 != 30) {
            return s5.g(i5, i6 + 5, obj);
        }
        H3.b P4 = m4.d.P(m4.d.S(0, s5.f7052d.length), 2);
        int i7 = P4.f3024n;
        int i8 = P4.f3025o;
        int i9 = P4.f3026p;
        if ((i9 <= 0 || i7 > i8) && (i9 >= 0 || i8 > i7)) {
            return null;
        }
        while (!C3.l.a(obj, s5.f7052d[i7])) {
            if (i7 == i8) {
                return null;
            }
            i7 += i9;
        }
        return s5.x(i7);
    }

    public final boolean h(int i5) {
        return (i5 & this.f7049a) != 0;
    }

    public final boolean i(int i5) {
        return (i5 & this.f7050b) != 0;
    }

    public final n k(int i5, e eVar) {
        eVar.getClass();
        eVar.b(eVar.f7034s - 1);
        eVar.f7032q = x(i5);
        Object[] objArr = this.f7052d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f7051c != eVar.f7030o) {
            return new n(0, 0, AbstractC0474a.i(i5, objArr), eVar.f7030o);
        }
        this.f7052d = AbstractC0474a.i(i5, objArr);
        return this;
    }

    public final n l(int i5, Object obj, Object obj2, int i6, e eVar) {
        n l5;
        int C4 = 1 << AbstractC0474a.C(i5, i6);
        boolean h5 = h(C4);
        U.b bVar = this.f7051c;
        if (h5) {
            int f5 = f(C4);
            if (!C3.l.a(obj, this.f7052d[f5])) {
                eVar.getClass();
                eVar.b(eVar.f7034s + 1);
                U.b bVar2 = eVar.f7030o;
                if (bVar != bVar2) {
                    return new n(this.f7049a ^ C4, this.f7050b | C4, a(f5, C4, i5, obj, obj2, i6, bVar2), bVar2);
                }
                this.f7052d = a(f5, C4, i5, obj, obj2, i6, bVar2);
                this.f7049a ^= C4;
                this.f7050b |= C4;
                return this;
            }
            eVar.f7032q = x(f5);
            if (x(f5) == obj2) {
                return this;
            }
            if (bVar == eVar.f7030o) {
                this.f7052d[f5 + 1] = obj2;
                return this;
            }
            eVar.f7033r++;
            Object[] objArr = this.f7052d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            C3.l.e(copyOf, "copyOf(this, size)");
            copyOf[f5 + 1] = obj2;
            return new n(this.f7049a, this.f7050b, copyOf, eVar.f7030o);
        }
        if (!i(C4)) {
            eVar.getClass();
            eVar.b(eVar.f7034s + 1);
            U.b bVar3 = eVar.f7030o;
            int f6 = f(C4);
            if (bVar != bVar3) {
                return new n(this.f7049a | C4, this.f7050b, AbstractC0474a.h(this.f7052d, f6, obj, obj2), bVar3);
            }
            this.f7052d = AbstractC0474a.h(this.f7052d, f6, obj, obj2);
            this.f7049a |= C4;
            return this;
        }
        int t4 = t(C4);
        n s5 = s(t4);
        if (i6 == 30) {
            H3.b P4 = m4.d.P(m4.d.S(0, s5.f7052d.length), 2);
            int i7 = P4.f3024n;
            int i8 = P4.f3025o;
            int i9 = P4.f3026p;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (!C3.l.a(obj, s5.f7052d[i7])) {
                    if (i7 != i8) {
                        i7 += i9;
                    }
                }
                eVar.f7032q = s5.x(i7);
                if (s5.f7051c == eVar.f7030o) {
                    s5.f7052d[i7 + 1] = obj2;
                    l5 = s5;
                } else {
                    eVar.f7033r++;
                    Object[] objArr2 = s5.f7052d;
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    C3.l.e(copyOf2, "copyOf(this, size)");
                    copyOf2[i7 + 1] = obj2;
                    l5 = new n(0, 0, copyOf2, eVar.f7030o);
                }
            }
            eVar.getClass();
            eVar.b(eVar.f7034s + 1);
            l5 = new n(0, 0, AbstractC0474a.h(s5.f7052d, 0, obj, obj2), eVar.f7030o);
            break;
        }
        l5 = s5.l(i5, obj, obj2, i6 + 5, eVar);
        return s5 == l5 ? this : r(t4, l5, eVar.f7030o);
    }

    public final n m(n nVar, int i5, U.a aVar, e eVar) {
        Object[] objArr;
        int i6;
        n j5;
        if (this == nVar) {
            aVar.f7242a += b();
            return this;
        }
        int i7 = 0;
        if (i5 > 30) {
            U.b bVar = eVar.f7030o;
            int i8 = nVar.f7050b;
            Object[] objArr2 = this.f7052d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + nVar.f7052d.length);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            int length = this.f7052d.length;
            H3.b P4 = m4.d.P(m4.d.S(0, nVar.f7052d.length), 2);
            int i9 = P4.f3024n;
            int i10 = P4.f3025o;
            int i11 = P4.f3026p;
            if ((i11 > 0 && i9 <= i10) || (i11 < 0 && i10 <= i9)) {
                while (true) {
                    if (c(nVar.f7052d[i9])) {
                        aVar.f7242a++;
                    } else {
                        Object[] objArr3 = nVar.f7052d;
                        copyOf[length] = objArr3[i9];
                        copyOf[length + 1] = objArr3[i9 + 1];
                        length += 2;
                    }
                    if (i9 == i10) {
                        break;
                    }
                    i9 += i11;
                }
            }
            if (length == this.f7052d.length) {
                return this;
            }
            if (length == nVar.f7052d.length) {
                return nVar;
            }
            if (length == copyOf.length) {
                return new n(0, 0, copyOf, bVar);
            }
            Object[] copyOf2 = Arrays.copyOf(copyOf, length);
            C3.l.e(copyOf2, "copyOf(this, newSize)");
            return new n(0, 0, copyOf2, bVar);
        }
        int i12 = this.f7050b | nVar.f7050b;
        int i13 = this.f7049a;
        int i14 = nVar.f7049a;
        int i15 = (i13 ^ i14) & (~i12);
        int i16 = i13 & i14;
        int i17 = i15;
        while (i16 != 0) {
            int lowestOneBit = Integer.lowestOneBit(i16);
            if (C3.l.a(this.f7052d[f(lowestOneBit)], nVar.f7052d[nVar.f(lowestOneBit)])) {
                i17 |= lowestOneBit;
            } else {
                i12 |= lowestOneBit;
            }
            i16 ^= lowestOneBit;
        }
        if (!((i12 & i17) == 0)) {
            C0346d.b0("Check failed.");
            throw null;
        }
        n nVar2 = (C3.l.a(this.f7051c, eVar.f7030o) && this.f7049a == i17 && this.f7050b == i12) ? this : new n(i17, i12, new Object[Integer.bitCount(i12) + (Integer.bitCount(i17) * 2)], null);
        int i18 = i12;
        int i19 = 0;
        while (i18 != 0) {
            int lowestOneBit2 = Integer.lowestOneBit(i18);
            Object[] objArr4 = nVar2.f7052d;
            int length2 = (objArr4.length - 1) - i19;
            if (i(lowestOneBit2)) {
                j5 = s(t(lowestOneBit2));
                if (nVar.i(lowestOneBit2)) {
                    j5 = j5.m(nVar.s(nVar.t(lowestOneBit2)), i5 + 5, aVar, eVar);
                } else if (nVar.h(lowestOneBit2)) {
                    int f5 = nVar.f(lowestOneBit2);
                    Object obj = nVar.f7052d[f5];
                    Object x4 = nVar.x(f5);
                    int i20 = eVar.f7034s;
                    objArr = objArr4;
                    j5 = j5.l(obj != null ? obj.hashCode() : i7, obj, x4, i5 + 5, eVar);
                    if (eVar.f7034s == i20) {
                        aVar.f7242a++;
                    }
                    i6 = lowestOneBit2;
                }
                objArr = objArr4;
                i6 = lowestOneBit2;
            } else {
                objArr = objArr4;
                i6 = lowestOneBit2;
                if (nVar.i(i6)) {
                    j5 = nVar.s(nVar.t(i6));
                    if (h(i6)) {
                        int f6 = f(i6);
                        Object obj2 = this.f7052d[f6];
                        int i21 = i5 + 5;
                        if (j5.d(obj2 != null ? obj2.hashCode() : 0, i21, obj2)) {
                            aVar.f7242a++;
                        } else {
                            j5 = j5.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(f6), i21, eVar);
                        }
                    }
                } else {
                    int f7 = f(i6);
                    Object obj3 = this.f7052d[f7];
                    Object x5 = x(f7);
                    int f8 = nVar.f(i6);
                    Object obj4 = nVar.f7052d[f8];
                    j5 = j(obj3 != null ? obj3.hashCode() : 0, obj3, x5, obj4 != null ? obj4.hashCode() : 0, obj4, nVar.x(f8), i5 + 5, eVar.f7030o);
                }
            }
            objArr[length2] = j5;
            i19++;
            i18 ^= i6;
            i7 = 0;
        }
        int i22 = 0;
        while (i17 != 0) {
            int lowestOneBit3 = Integer.lowestOneBit(i17);
            int i23 = i22 * 2;
            if (nVar.h(lowestOneBit3)) {
                int f9 = nVar.f(lowestOneBit3);
                Object[] objArr5 = nVar2.f7052d;
                objArr5[i23] = nVar.f7052d[f9];
                objArr5[i23 + 1] = nVar.x(f9);
                if (h(lowestOneBit3)) {
                    aVar.f7242a++;
                }
            } else {
                int f10 = f(lowestOneBit3);
                Object[] objArr6 = nVar2.f7052d;
                objArr6[i23] = this.f7052d[f10];
                objArr6[i23 + 1] = x(f10);
            }
            i22++;
            i17 ^= lowestOneBit3;
        }
        return e(nVar2) ? this : nVar.e(nVar2) ? nVar : nVar2;
    }

    public final n n(int i5, Object obj, int i6, e eVar) {
        n n5;
        int C4 = 1 << AbstractC0474a.C(i5, i6);
        if (h(C4)) {
            int f5 = f(C4);
            return C3.l.a(obj, this.f7052d[f5]) ? p(f5, C4, eVar) : this;
        }
        if (!i(C4)) {
            return this;
        }
        int t4 = t(C4);
        n s5 = s(t4);
        if (i6 == 30) {
            H3.b P4 = m4.d.P(m4.d.S(0, s5.f7052d.length), 2);
            int i7 = P4.f3024n;
            int i8 = P4.f3025o;
            int i9 = P4.f3026p;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (!C3.l.a(obj, s5.f7052d[i7])) {
                    if (i7 != i8) {
                        i7 += i9;
                    }
                }
                n5 = s5.k(i7, eVar);
            }
            n5 = s5;
            break;
        }
        n5 = s5.n(i5, obj, i6 + 5, eVar);
        return q(s5, n5, t4, C4, eVar.f7030o);
    }

    public final n o(int i5, Object obj, Object obj2, int i6, e eVar) {
        n o5;
        int C4 = 1 << AbstractC0474a.C(i5, i6);
        if (h(C4)) {
            int f5 = f(C4);
            return (C3.l.a(obj, this.f7052d[f5]) && C3.l.a(obj2, x(f5))) ? p(f5, C4, eVar) : this;
        }
        if (!i(C4)) {
            return this;
        }
        int t4 = t(C4);
        n s5 = s(t4);
        if (i6 == 30) {
            H3.b P4 = m4.d.P(m4.d.S(0, s5.f7052d.length), 2);
            int i7 = P4.f3024n;
            int i8 = P4.f3025o;
            int i9 = P4.f3026p;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (true) {
                    if (!C3.l.a(obj, s5.f7052d[i7]) || !C3.l.a(obj2, s5.x(i7))) {
                        if (i7 == i8) {
                            break;
                        }
                        i7 += i9;
                    } else {
                        o5 = s5.k(i7, eVar);
                        break;
                    }
                }
            }
            o5 = s5;
        } else {
            o5 = s5.o(i5, obj, obj2, i6 + 5, eVar);
        }
        return q(s5, o5, t4, C4, eVar.f7030o);
    }

    public final n p(int i5, int i6, e eVar) {
        eVar.getClass();
        eVar.b(eVar.f7034s - 1);
        eVar.f7032q = x(i5);
        Object[] objArr = this.f7052d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f7051c != eVar.f7030o) {
            return new n(i6 ^ this.f7049a, this.f7050b, AbstractC0474a.i(i5, objArr), eVar.f7030o);
        }
        this.f7052d = AbstractC0474a.i(i5, objArr);
        this.f7049a ^= i6;
        return this;
    }

    public final n q(n nVar, n nVar2, int i5, int i6, U.b bVar) {
        U.b bVar2 = this.f7051c;
        if (nVar2 == null) {
            Object[] objArr = this.f7052d;
            if (objArr.length == 1) {
                return null;
            }
            if (bVar2 != bVar) {
                return new n(this.f7049a, i6 ^ this.f7050b, AbstractC0474a.j(i5, objArr), bVar);
            }
            this.f7052d = AbstractC0474a.j(i5, objArr);
            this.f7050b ^= i6;
        } else if (bVar2 == bVar || nVar != nVar2) {
            return r(i5, nVar2, bVar);
        }
        return this;
    }

    public final n r(int i5, n nVar, U.b bVar) {
        Object[] objArr = this.f7052d;
        if (objArr.length == 1 && nVar.f7052d.length == 2 && nVar.f7050b == 0) {
            nVar.f7049a = this.f7050b;
            return nVar;
        }
        if (this.f7051c == bVar) {
            objArr[i5] = nVar;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        C3.l.e(copyOf, "copyOf(this, size)");
        copyOf[i5] = nVar;
        return new n(this.f7049a, this.f7050b, copyOf, bVar);
    }

    public final n s(int i5) {
        Object obj = this.f7052d[i5];
        C3.l.d(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) obj;
    }

    public final int t(int i5) {
        return (this.f7052d.length - 1) - Integer.bitCount((i5 - 1) & this.f7050b);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final I1.A u(java.lang.Object r12, int r13, java.lang.Object r14, int r15) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: S.n.u(java.lang.Object, int, java.lang.Object, int):I1.A");
    }

    public final n v(int i5, int i6, Object obj) {
        n v4;
        int C4 = 1 << AbstractC0474a.C(i5, i6);
        if (h(C4)) {
            int f5 = f(C4);
            if (!C3.l.a(obj, this.f7052d[f5])) {
                return this;
            }
            Object[] objArr = this.f7052d;
            if (objArr.length == 2) {
                return null;
            }
            return new n(this.f7049a ^ C4, this.f7050b, AbstractC0474a.i(f5, objArr), null);
        }
        if (!i(C4)) {
            return this;
        }
        int t4 = t(C4);
        n s5 = s(t4);
        if (i6 == 30) {
            H3.b P4 = m4.d.P(m4.d.S(0, s5.f7052d.length), 2);
            int i7 = P4.f3024n;
            int i8 = P4.f3025o;
            int i9 = P4.f3026p;
            if ((i9 > 0 && i7 <= i8) || (i9 < 0 && i8 <= i7)) {
                while (!C3.l.a(obj, s5.f7052d[i7])) {
                    if (i7 != i8) {
                        i7 += i9;
                    }
                }
                Object[] objArr2 = s5.f7052d;
                v4 = objArr2.length == 2 ? null : new n(0, 0, AbstractC0474a.i(i7, objArr2), null);
            }
            v4 = s5;
            break;
        }
        v4 = s5.v(i5, i6 + 5, obj);
        if (v4 != null) {
            return s5 != v4 ? w(t4, C4, v4) : this;
        }
        Object[] objArr3 = this.f7052d;
        if (objArr3.length == 1) {
            return null;
        }
        return new n(this.f7049a, C4 ^ this.f7050b, AbstractC0474a.j(t4, objArr3), null);
    }

    public final n w(int i5, int i6, n nVar) {
        Object[] objArr = nVar.f7052d;
        if (objArr.length != 2 || nVar.f7050b != 0) {
            Object[] objArr2 = this.f7052d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            C3.l.e(copyOf, "copyOf(this, newSize)");
            copyOf[i5] = nVar;
            return new n(this.f7049a, this.f7050b, copyOf, null);
        }
        if (this.f7052d.length == 1) {
            nVar.f7049a = this.f7050b;
            return nVar;
        }
        int f5 = f(i6);
        Object[] objArr3 = this.f7052d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        C3.l.e(copyOf2, "copyOf(this, newSize)");
        AbstractC1304l.I(i5 + 2, i5 + 1, objArr3.length, copyOf2, copyOf2);
        AbstractC1304l.I(f5 + 2, f5, i5, copyOf2, copyOf2);
        copyOf2[f5] = obj;
        copyOf2[f5 + 1] = obj2;
        return new n(this.f7049a ^ i6, i6 ^ this.f7050b, copyOf2, null);
    }

    public final Object x(int i5) {
        return this.f7052d[i5 + 1];
    }
}
