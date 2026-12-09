package W;

import C.C0076h;
import C.K;
import E.v;
import N.C0346d;
import N.C0364m;
import N.C0372q;
import N.C0374r0;
import java.util.LinkedHashMap;
import java.util.Map;
import o3.z;

/* loaded from: classes.dex */
public final class g implements c {

    /* renamed from: d, reason: collision with root package name */
    public static final v f7538d;

    /* renamed from: a, reason: collision with root package name */
    public final Map f7539a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f7540b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public i f7541c;

    static {
        d dVar = d.f7529p;
        e eVar = e.f7532p;
        v vVar = m.f7549a;
        f7538d = new v(dVar, 25, eVar);
    }

    public g(Map map) {
        this.f7539a = map;
    }

    @Override // W.c
    public final void a(Object obj, V.a aVar, C0372q c0372q, int i5) {
        int i6;
        c0372q.Z(-1198538093);
        if ((i5 & 6) == 0) {
            i6 = (c0372q.i(obj) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= c0372q.i(aVar) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= c0372q.i(this) ? 256 : 128;
        }
        if ((i6 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            c0372q.a0(obj);
            Object N4 = c0372q.N();
            Object obj2 = C0364m.f5651a;
            if (N4 == obj2) {
                i iVar = this.f7541c;
                if (!(iVar != null ? iVar.b(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                N4 = new f(this, obj);
                c0372q.h0(N4);
            }
            f fVar = (f) N4;
            C0346d.a(k.f7548a.a(fVar.f7537c), aVar, c0372q, (i6 & 112) | 8);
            z zVar = z.f13166a;
            boolean i7 = c0372q.i(this) | c0372q.i(obj) | c0372q.i(fVar);
            Object N5 = c0372q.N();
            if (i7 || N5 == obj2) {
                N5 = new C0076h(this, obj, fVar, 6);
                c0372q.h0(N5);
            }
            C0346d.c(zVar, (B3.c) N5, c0372q);
            if (c0372q.f5703x && c0372q.f5671F.f5477i == c0372q.f5704y) {
                c0372q.f5704y = -1;
                c0372q.f5703x = false;
            }
            c0372q.q(false);
        }
        C0374r0 u4 = c0372q.u();
        if (u4 != null) {
            u4.f5715d = new K(i5, 4, this, obj, aVar);
        }
    }

    @Override // W.c
    public final void e(Object obj) {
        f fVar = (f) this.f7540b.get(obj);
        if (fVar != null) {
            fVar.f7536b = false;
        } else {
            this.f7539a.remove(obj);
        }
    }
}
