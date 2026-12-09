package k3;

import K.C0262n;
import K.O1;
import N.C0372q;
import a.AbstractC0474a;
import g0.C0743u;
import m0.AbstractC1017F;
import m0.C1024d;
import m0.C1025e;
import n3.C1159d;
import v.AbstractC1557c;

/* renamed from: k3.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0935y implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f10957n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1159d f10958o;

    public /* synthetic */ C0935y(C1159d c1159d, int i5) {
        this.f10957n = i5;
        this.f10958o = c1159d;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        Z.l lVar = Z.l.f7932b;
        o3.z zVar = o3.z.f13166a;
        C1159d c1159d = this.f10958o;
        switch (this.f10957n) {
            case 0:
                C0372q c0372q = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q.D()) {
                    c0372q.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.v(), "播放队列", null, c1159d.f12771d, c0372q, 48, 4);
                }
                return zVar;
            case 1:
                C0372q c0372q2 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    K.L.a(q0.c.K(), "搜索", androidx.compose.foundation.layout.d.k(lVar, 20), c1159d.f12772e, c0372q2, 432, 0);
                }
                return zVar;
            case 2:
                C0372q c0372q3 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    K.L.a(E3.a.T(), "设置", androidx.compose.foundation.layout.d.k(lVar, 20), c1159d.f12772e, c0372q3, 432, 0);
                }
                return zVar;
            case 3:
                C0372q c0372q4 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q4.D()) {
                    c0372q4.S();
                } else {
                    K.L.a(m4.d.H(), "上一首", androidx.compose.foundation.layout.d.k(lVar, 30), c1159d.f12771d, c0372q4, 432, 0);
                }
                return zVar;
            case 4:
                C0372q c0372q5 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q5.D()) {
                    c0372q5.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.x(), "下一首", androidx.compose.foundation.layout.d.k(lVar, 30), c1159d.f12771d, c0372q5, 432, 0);
                }
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                C0372q c0372q6 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q6.D()) {
                    c0372q6.S();
                } else {
                    O1.b("收藏夹名称", null, c1159d.f12773f, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q6, 6, 0, 131066);
                }
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                C0372q c0372q7 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q7.D()) {
                    c0372q7.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.r(), "确定", null, c1159d.f12769b, c0372q7, 48, 4);
                }
                return zVar;
            case 7:
                C0372q c0372q8 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q8.D()) {
                    c0372q8.S();
                } else {
                    K.L.a(AbstractC0474a.u(), "清空", null, c1159d.f12772e, c0372q8, 48, 4);
                }
                return zVar;
            case 8:
                C0372q c0372q9 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q9.D()) {
                    c0372q9.S();
                } else {
                    K.L.a(m4.d.C(), "移除", androidx.compose.foundation.layout.d.k(lVar, 18), c1159d.f12773f, c0372q9, 432, 0);
                }
                return zVar;
            case AbstractC1557c.f15654c /* 9 */:
                C0372q c0372q10 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q10.D()) {
                    c0372q10.S();
                } else {
                    C0262n.f4062a.a(null, 0.0f, 0.0f, null, c1159d.f12773f, c0372q10, 196608, 15);
                }
                return zVar;
            case AbstractC1557c.f15656e /* 10 */:
                C0372q c0372q11 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q11.D()) {
                    c0372q11.S();
                } else {
                    C1025e c1025e = m4.d.f12662a;
                    if (c1025e == null) {
                        C1024d c1024d = new C1024d("AutoMirrored.Rounded.VolumeOff", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i5 = AbstractC1017F.f11676a;
                        g0.U u4 = new g0.U(C0743u.f9682b);
                        L1.c b5 = B1.s.b(3.63f, 3.63f);
                        b5.l(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                        b5.p(7.29f, 8.7f);
                        b5.p(7.0f, 9.0f);
                        b5.p(4.0f, 9.0f);
                        b5.l(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        b5.w(4.0f);
                        b5.l(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                        b5.o(3.0f);
                        b5.q(3.29f, 3.29f);
                        b5.l(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
                        b5.w(-4.17f);
                        b5.q(4.18f, 4.18f);
                        b5.l(-0.49f, 0.37f, -1.02f, 0.68f, -1.6f, 0.91f);
                        b5.l(-0.36f, 0.15f, -0.58f, 0.53f, -0.58f, 0.92f);
                        b5.l(0.0f, 0.72f, 0.73f, 1.18f, 1.39f, 0.91f);
                        b5.l(0.8f, -0.33f, 1.55f, -0.77f, 2.22f, -1.31f);
                        b5.q(1.34f, 1.34f);
                        b5.l(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                        b5.l(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        b5.p(5.05f, 3.63f);
                        b5.l(-0.39f, -0.39f, -1.02f, -0.39f, -1.42f, 0.0f);
                        b5.j();
                        b5.r(19.0f, 12.0f);
                        b5.l(0.0f, 0.82f, -0.15f, 1.61f, -0.41f, 2.34f);
                        b5.q(1.53f, 1.53f);
                        b5.l(0.56f, -1.17f, 0.88f, -2.48f, 0.88f, -3.87f);
                        b5.l(0.0f, -3.83f, -2.4f, -7.11f, -5.78f, -8.4f);
                        b5.l(-0.59f, -0.23f, -1.22f, 0.23f, -1.22f, 0.86f);
                        b5.w(0.19f);
                        b5.l(0.0f, 0.38f, 0.25f, 0.71f, 0.61f, 0.85f);
                        b5.k(17.18f, 6.54f, 19.0f, 9.06f, 19.0f, 12.0f);
                        b5.j();
                        b5.r(10.29f, 5.71f);
                        b5.q(-0.17f, 0.17f);
                        b5.p(12.0f, 7.76f);
                        b5.p(12.0f, 6.41f);
                        b5.l(0.0f, -0.89f, -1.08f, -1.33f, -1.71f, -0.7f);
                        b5.j();
                        b5.r(16.5f, 12.0f);
                        b5.l(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
                        b5.w(1.79f);
                        b5.q(2.48f, 2.48f);
                        b5.l(0.01f, -0.08f, 0.02f, -0.16f, 0.02f, -0.24f);
                        b5.j();
                        C1024d.a(c1024d, b5.f4874n, u4);
                        c1025e = c1024d.b();
                        m4.d.f12662a = c1025e;
                    }
                    K.L.a(c1025e, "静音", null, c1159d.f12772e, c0372q11, 48, 4);
                }
                return zVar;
            case 11:
                C0372q c0372q12 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q12.D()) {
                    c0372q12.S();
                } else {
                    C1025e c1025e2 = AbstractC0474a.f8040f;
                    if (c1025e2 == null) {
                        C1024d c1024d2 = new C1024d("Rounded.MoreVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i6 = AbstractC1017F.f11676a;
                        g0.U u5 = new g0.U(C0743u.f9682b);
                        L1.c b6 = B1.s.b(12.0f, 8.0f);
                        b6.l(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        b6.t(-0.9f, -2.0f, -2.0f, -2.0f);
                        b6.t(-2.0f, 0.9f, -2.0f, 2.0f);
                        b6.t(0.9f, 2.0f, 2.0f, 2.0f);
                        b6.j();
                        b6.r(12.0f, 10.0f);
                        b6.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        b6.t(0.9f, 2.0f, 2.0f, 2.0f);
                        b6.t(2.0f, -0.9f, 2.0f, -2.0f);
                        b6.t(-0.9f, -2.0f, -2.0f, -2.0f);
                        b6.j();
                        b6.r(12.0f, 16.0f);
                        b6.l(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        b6.t(0.9f, 2.0f, 2.0f, 2.0f);
                        b6.t(2.0f, -0.9f, 2.0f, -2.0f);
                        b6.t(-0.9f, -2.0f, -2.0f, -2.0f);
                        b6.j();
                        C1024d.a(c1024d2, b6.f4874n, u5);
                        c1025e2 = c1024d2.b();
                        AbstractC0474a.f8040f = c1025e2;
                    }
                    K.L.a(c1025e2, "更多", null, c1159d.f12773f, c0372q12, 48, 4);
                }
                return zVar;
            case 12:
                C0372q c0372q13 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q13.D()) {
                    c0372q13.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q13, 48, 4);
                }
                return zVar;
            case 13:
                C0372q c0372q14 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q14.D()) {
                    c0372q14.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q14, 48, 4);
                }
                return zVar;
            case 14:
                C0372q c0372q15 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q15.D()) {
                    c0372q15.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q15, 48, 4);
                }
                return zVar;
            case 15:
                C0372q c0372q16 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q16.D()) {
                    c0372q16.S();
                } else {
                    K.L.a(AbstractC0474a.u(), "清除已结束", null, c1159d.f12772e, c0372q16, 48, 4);
                }
                return zVar;
            case 16:
                C0372q c0372q17 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q17.D()) {
                    c0372q17.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.w(), "重试", null, c1159d.f12771d, c0372q17, 48, 4);
                }
                return zVar;
            case 17:
                C0372q c0372q18 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q18.D()) {
                    c0372q18.S();
                } else {
                    K.L.a(m4.d.C(), "取消", null, c1159d.f12773f, c0372q18, 48, 4);
                }
                return zVar;
            case 18:
                C0372q c0372q19 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q19.D()) {
                    c0372q19.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q19, 48, 4);
                }
                return zVar;
            case 19:
                C0372q c0372q20 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q20.D()) {
                    c0372q20.S();
                } else {
                    O1.b("例如：分享XXX创建的歌单「…」https://…", null, c1159d.f12773f, E3.a.V(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, c0372q20, 3078, 0, 131058);
                }
                return zVar;
            case 20:
                C0372q c0372q21 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q21.D()) {
                    c0372q21.S();
                } else {
                    K.L.a(m4.d.F(), "收起", androidx.compose.foundation.layout.d.k(lVar, 30), c1159d.f12771d, c0372q21, 432, 0);
                }
                return zVar;
            case 21:
                C0372q c0372q22 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q22.D()) {
                    c0372q22.S();
                } else {
                    K.L.a(E3.a.W(), "播放器样式", null, c1159d.f12771d, c0372q22, 48, 4);
                }
                return zVar;
            case 22:
                C0372q c0372q23 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q23.D()) {
                    c0372q23.S();
                } else {
                    K.L.a(m4.d.H(), "上一首", androidx.compose.foundation.layout.d.k(lVar, 36), c1159d.f12771d, c0372q23, 432, 0);
                }
                return zVar;
            case 23:
                C0372q c0372q24 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q24.D()) {
                    c0372q24.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.x(), "下一首", androidx.compose.foundation.layout.d.k(lVar, 36), c1159d.f12771d, c0372q24, 432, 0);
                }
                return zVar;
            case 24:
                C0372q c0372q25 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q25.D()) {
                    c0372q25.S();
                } else {
                    K.L.a(android.support.v4.media.session.b.v(), "播放队列", null, c1159d.f12771d, c0372q25, 48, 4);
                }
                return zVar;
            case 25:
                C0372q c0372q26 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q26.D()) {
                    c0372q26.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q26, 48, 4);
                }
                return zVar;
            case 26:
                C0372q c0372q27 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q27.D()) {
                    c0372q27.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q27, 48, 4);
                }
                return zVar;
            default:
                C0372q c0372q28 = (C0372q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0372q28.D()) {
                    c0372q28.S();
                } else {
                    K.L.a(m4.l.s(), "返回", null, c1159d.f12771d, c0372q28, 48, 4);
                }
                return zVar;
        }
    }
}
