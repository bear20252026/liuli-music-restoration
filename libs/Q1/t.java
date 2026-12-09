package Q1;

/* loaded from: classes.dex */
public class t implements C {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6638a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6639b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f6640c;

    public /* synthetic */ t(int i5, long j5, Object obj) {
        this.f6638a = i5;
        this.f6640c = obj;
        this.f6639b = j5;
    }

    @Override // Q1.C
    public final boolean g() {
        switch (this.f6638a) {
            case 0:
                return true;
            case 1:
                return false;
            default:
                return true;
        }
    }

    @Override // Q1.C
    public final B j(long j5) {
        switch (this.f6638a) {
            case 0:
                u uVar = (u) this.f6640c;
                x1.c.j(uVar.f6651k);
                E.v vVar = uVar.f6651k;
                long[] jArr = (long[]) vVar.f1834o;
                int e5 = x1.y.e(jArr, x1.y.j((uVar.f6645e * j5) / 1000000, 0L, uVar.f6650j - 1), false);
                long j6 = e5 == -1 ? 0L : jArr[e5];
                long[] jArr2 = (long[]) vVar.f1835p;
                long j7 = e5 != -1 ? jArr2[e5] : 0L;
                int i5 = uVar.f6645e;
                long j8 = (j6 * 1000000) / i5;
                long j9 = this.f6639b;
                D d5 = new D(j8, j7 + j9);
                if (j8 == j5 || e5 == jArr.length - 1) {
                    return new B(d5, d5);
                }
                int i6 = e5 + 1;
                return new B(d5, new D((jArr[i6] * 1000000) / i5, j9 + jArr2[i6]));
            case 1:
                return (B) this.f6640c;
            default:
                S1.b bVar = (S1.b) this.f6640c;
                B b5 = bVar.f7099i[0].b(j5);
                int i7 = 1;
                while (true) {
                    S1.e[] eVarArr = bVar.f7099i;
                    if (i7 >= eVarArr.length) {
                        return b5;
                    }
                    B b6 = eVarArr[i7].b(j5);
                    if (b6.f6519a.f6523b < b5.f6519a.f6523b) {
                        b5 = b6;
                    }
                    i7++;
                }
        }
    }

    @Override // Q1.C
    public final long l() {
        switch (this.f6638a) {
            case 0:
                return ((u) this.f6640c).b();
            case 1:
                return this.f6639b;
            default:
                return this.f6639b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(long j5) {
        this(j5, 0L);
        this.f6638a = 1;
    }

    public t(long j5, long j6) {
        this.f6638a = 1;
        this.f6639b = j5;
        D d5 = j6 == 0 ? D.f6521c : new D(0L, j6);
        this.f6640c = new B(d5, d5);
    }
}
