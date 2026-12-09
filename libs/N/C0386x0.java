package N;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import m.C0987A;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: N.x0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0386x0 extends AbstractC1548i implements B3.f {

    /* renamed from: n, reason: collision with root package name */
    public List f5779n;

    /* renamed from: o, reason: collision with root package name */
    public List f5780o;

    /* renamed from: p, reason: collision with root package name */
    public List f5781p;

    /* renamed from: q, reason: collision with root package name */
    public C0987A f5782q;

    /* renamed from: r, reason: collision with root package name */
    public C0987A f5783r;

    /* renamed from: s, reason: collision with root package name */
    public C0987A f5784s;

    /* renamed from: t, reason: collision with root package name */
    public Set f5785t;

    /* renamed from: u, reason: collision with root package name */
    public C0987A f5786u;

    /* renamed from: v, reason: collision with root package name */
    public int f5787v;

    /* renamed from: w, reason: collision with root package name */
    public /* synthetic */ W f5788w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ C0388y0 f5789x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0386x0(C0388y0 c0388y0, InterfaceC1488d interfaceC1488d) {
        super(3, interfaceC1488d);
        this.f5789x = c0388y0;
    }

    public static final void j(C0388y0 c0388y0, List list, List list2, List list3, C0987A c0987a, C0987A c0987a2, C0987A c0987a3, C0987A c0987a4) {
        synchronized (c0388y0.f5794b) {
            try {
                list.clear();
                list2.clear();
                int size = list3.size();
                for (int i5 = 0; i5 < size; i5++) {
                    C0381v c0381v = (C0381v) list3.get(i5);
                    c0381v.b();
                    c0388y0.D(c0381v);
                }
                list3.clear();
                Object[] objArr = c0987a.f11533b;
                long[] jArr = c0987a.f11532a;
                int length = jArr.length - 2;
                long j5 = -9187201950435737472L;
                if (length >= 0) {
                    int i6 = 0;
                    while (true) {
                        long j6 = jArr[i6];
                        long[] jArr2 = jArr;
                        if ((((~j6) << 7) & j6 & j5) != j5) {
                            int i7 = 8 - ((~(i6 - length)) >>> 31);
                            for (int i8 = 0; i8 < i7; i8++) {
                                if ((j6 & 255) < 128) {
                                    C0381v c0381v2 = (C0381v) objArr[(i6 << 3) + i8];
                                    c0381v2.b();
                                    c0388y0.D(c0381v2);
                                }
                                j6 >>= 8;
                            }
                            if (i7 != 8) {
                                break;
                            }
                        }
                        if (i6 == length) {
                            break;
                        }
                        i6++;
                        jArr = jArr2;
                        j5 = -9187201950435737472L;
                    }
                }
                c0987a.b();
                Object[] objArr2 = c0987a2.f11533b;
                long[] jArr3 = c0987a2.f11532a;
                int length2 = jArr3.length - 2;
                if (length2 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j7 = jArr3[i9];
                        if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j7 & 255) < 128) {
                                    ((C0381v) objArr2[(i9 << 3) + i11]).i();
                                }
                                j7 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length2) {
                            break;
                        } else {
                            i9++;
                        }
                    }
                }
                c0987a2.b();
                c0987a3.b();
                Object[] objArr3 = c0987a4.f11533b;
                long[] jArr4 = c0987a4.f11532a;
                int length3 = jArr4.length - 2;
                if (length3 >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j8 = jArr4[i12];
                        if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length3)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j8 & 255) < 128) {
                                    C0381v c0381v3 = (C0381v) objArr3[(i12 << 3) + i14];
                                    c0381v3.b();
                                    c0388y0.D(c0381v3);
                                }
                                j8 >>= 8;
                            }
                            if (i13 != 8) {
                                break;
                            }
                        }
                        if (i12 == length3) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                }
                c0987a4.b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void l(List list, C0388y0 c0388y0) {
        list.clear();
        synchronized (c0388y0.f5794b) {
            try {
                ArrayList arrayList = c0388y0.f5802j;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    list.add((Y) arrayList.get(i5));
                }
                c0388y0.f5802j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B3.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        C0386x0 c0386x0 = new C0386x0(this.f5789x, (InterfaceC1488d) obj3);
        c0386x0.f5788w = (W) obj2;
        c0386x0.invokeSuspend(o3.z.f13166a);
        return t3.a.f14864n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0158 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r15v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x014c -> B:6:0x0153). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x01fd -> B:24:0x0094). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N.C0386x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
