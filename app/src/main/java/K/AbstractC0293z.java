/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】K.AbstractC0293z
 */
package K;

import N.AbstractC0371p0;
import N.C0372q;
import com.liuli.music.data.RecommendEngine;
import g0.C0743u;
import p.AbstractC1254i;
import v.AbstractC1557c;

/* renamed from: K.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0293z {

    /* renamed from: a, reason: collision with root package name */
    public static final N.V0 f4286a = new AbstractC0371p0(C0291y.f4271p);

    /* renamed from: b, reason: collision with root package name */
    public static final N.V0 f4287b = new AbstractC0371p0(C0291y.f4272q);

    public static final long a(long j5, C0372q c0372q) {
        long j6;
        c0372q.X(-1680936624);
        C0289x c0289x = (C0289x) c0372q.l(f4286a);
        if (C0743u.d(j5, c0289x.f4238a)) {
            j6 = c0289x.f4239b;
        } else if (C0743u.d(j5, c0289x.f4243f)) {
            j6 = c0289x.f4244g;
        } else if (C0743u.d(j5, c0289x.f4247j)) {
            j6 = c0289x.f4248k;
        } else if (C0743u.d(j5, c0289x.f4251n)) {
            j6 = c0289x.f4252o;
        } else if (C0743u.d(j5, c0289x.f4260w)) {
            j6 = c0289x.f4261x;
        } else if (C0743u.d(j5, c0289x.f4240c)) {
            j6 = c0289x.f4241d;
        } else if (C0743u.d(j5, c0289x.f4245h)) {
            j6 = c0289x.f4246i;
        } else if (C0743u.d(j5, c0289x.f4249l)) {
            j6 = c0289x.f4250m;
        } else if (C0743u.d(j5, c0289x.f4262y)) {
            j6 = c0289x.f4263z;
        } else if (C0743u.d(j5, c0289x.f4258u)) {
            j6 = c0289x.f4259v;
        } else {
            boolean d5 = C0743u.d(j5, c0289x.f4253p);
            long j7 = c0289x.f4254q;
            if (!d5) {
                if (C0743u.d(j5, c0289x.f4255r)) {
                    j6 = c0289x.f4256s;
                } else if (!C0743u.d(j5, c0289x.f4228D) && !C0743u.d(j5, c0289x.f4230F) && !C0743u.d(j5, c0289x.f4231G) && !C0743u.d(j5, c0289x.H) && !C0743u.d(j5, c0289x.I) && !C0743u.d(j5, c0289x.f4232J)) {
                    j6 = C0743u.f9687g;
                }
            }
            j6 = j7;
        }
        if (j6 == 16) {
            j6 = ((C0743u) c0372q.l(D.f3474a)).f9689a;
        }
        c0372q.q(false);
        return j6;
    }

    public static final long b(C0289x c0289x, int i5) {
        switch (AbstractC1254i.c(i5)) {
            case 0:
                return c0289x.f4251n;
            case 1:
                return c0289x.f4260w;
            case 2:
                return c0289x.f4262y;
            case 3:
                return c0289x.f4259v;
            case 4:
                return c0289x.f4242e;
            case AbstractC1557c.f15657f /* 5 */:
                return c0289x.f4258u;
            case AbstractC1557c.f15655d /* 6 */:
                return c0289x.f4252o;
            case 7:
                return c0289x.f4261x;
            case 8:
                return c0289x.f4263z;
            case AbstractC1557c.f15654c /* 9 */:
                return c0289x.f4239b;
            case AbstractC1557c.f15656e /* 10 */:
                return c0289x.f4241d;
            case 11:
            case 12:
            case 15:
            case 16:
            case 21:
            case 22:
            case 27:
            case 28:
            case 32:
            case 33:
            default:
                return C0743u.f9687g;
            case 13:
                return c0289x.f4244g;
            case 14:
                return c0289x.f4246i;
            case 17:
                return c0289x.f4254q;
            case 18:
                return c0289x.f4256s;
            case 19:
                return c0289x.f4248k;
            case 20:
                return c0289x.f4250m;
            case 23:
                return c0289x.f4225A;
            case 24:
                return c0289x.f4226B;
            case 25:
                return c0289x.f4238a;
            case 26:
                return c0289x.f4240c;
            case 29:
                return c0289x.f4227C;
            case RecommendEngine.TARGET /* 30 */:
                return c0289x.f4243f;
            case 31:
                return c0289x.f4245h;
            case 34:
                return c0289x.f4253p;
            case 35:
                return c0289x.f4228D;
            case 36:
                return c0289x.f4230F;
            case 37:
                return c0289x.f4231G;
            case 38:
                return c0289x.H;
            case 39:
                return c0289x.I;
            case 40:
                return c0289x.f4232J;
            case 41:
                return c0289x.f4229E;
            case 42:
                return c0289x.f4257t;
            case 43:
                return c0289x.f4255r;
            case 44:
                return c0289x.f4247j;
            case 45:
                return c0289x.f4249l;
        }
    }

    public static final long c(int i5, C0372q c0372q) {
        return b((C0289x) c0372q.l(f4286a), i5);
    }

    public static C0289x d(long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i5) {
        long j12 = (i5 & 1) != 0 ? M.b.f5059t : j5;
        return new C0289x(j12, M.b.f5049j, M.b.f5060u, M.b.f5050k, M.b.f5044e, (i5 & 32) != 0 ? M.b.f5062w : j6, M.b.f5051l, M.b.f5063x, M.b.f5052m, M.b.H, M.b.f5055p, M.b.I, M.b.f5056q, (i5 & 8192) != 0 ? M.b.f5040a : j7, (i5 & 16384) != 0 ? M.b.f5046g : j8, (32768 & i5) != 0 ? M.b.f5064y : j9, (65536 & i5) != 0 ? M.b.f5053n : j10, (i5 & 131072) != 0 ? M.b.f5039G : j11, M.b.f5054o, j12, M.b.f5045f, M.b.f5043d, M.b.f5041b, M.b.f5047h, M.b.f5042c, M.b.f5048i, M.b.f5057r, M.b.f5058s, M.b.f5061v, M.b.f5065z, M.b.f5038F, M.b.f5033A, M.b.f5034B, M.b.f5035C, M.b.f5036D, M.b.f5037E);
    }
}
