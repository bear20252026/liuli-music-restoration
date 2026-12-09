/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】按域名提供 Cookie 的 provider
 * 【重命名】L2.C0337c → L2.CookieProvider（语义推断，非原始命名）
 */
package L2;

import B2.C0042f;
import B2.C0044h;
import B2.C0049m;
import B2.J;
import B2.Q;
import B2.T;
import B2.Z;
import C2.H;
import N3.AbstractC0413s;
import com.liuli.music.data.Song;
import com.liuli.music.data.source.KugouSource;
import com.liuli.music.data.source.NeteaseSource;
import com.liuli.music.data.source.QianqianSource;
import com.liuli.music.data.source.Text;
import i3.ServiceLocator;
import java.util.Map;
import java.util.Set;
import k3.MainScreen;
import k3.AbstractC0894E;
import o.AbstractC1166E;
import o.C1171J;
import o.C1172K;
import o.C1185Y;
import o.C1201o;
import o.a0;
import p.A0;
import p.AbstractC1244d;
import p.B0;
import p3.AbstractC1306n;
import s3.InterfaceC1491g;
import v.AbstractC1557c;

/* renamed from: L2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class CookieProvider implements B3.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f4925n;

    public /* synthetic */ CookieProvider(int i5) {
        this.f4925n = i5;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        T t4 = Z.f560i;
        int i5 = 7;
        int i6 = 9;
        int i7 = 2;
        o3.z zVar = o3.z.f13166a;
        int i8 = 6;
        switch (this.f4925n) {
            case 0:
                return zVar;
            case 1:
                return (i) obj;
            case 2:
                InterfaceC1491g interfaceC1491g = (InterfaceC1491g) obj;
                if (interfaceC1491g instanceof AbstractC0413s) {
                    return (AbstractC0413s) interfaceC1491g;
                }
                return null;
            case 3:
                return obj;
            case 4:
                C3.l.f((Y3.a) obj, "<this>");
                return zVar;
            case AbstractC1557c.f15657f /* 5 */:
                Y3.a aVar = (Y3.a) obj;
                C3.l.f(aVar, "$this$buildSerialDescriptor");
                Y3.a.a(aVar, "JsonPrimitive", new b4.p(new K2.e(i7)));
                Y3.a.a(aVar, "JsonNull", new b4.p(new K2.e(3)));
                Y3.a.a(aVar, "JsonLiteral", new b4.p(new K2.e(4)));
                Y3.a.a(aVar, "JsonObject", new b4.p(new K2.e(5)));
                Y3.a.a(aVar, "JsonArray", new b4.p(new K2.e(i8)));
                return zVar;
            case AbstractC1557c.f15655d /* 6 */:
                Map.Entry entry = (Map.Entry) obj;
                C3.l.f(entry, "<destruct>");
                String str = (String) entry.getKey();
                b4.m mVar = (b4.m) entry.getValue();
                StringBuilder sb = new StringBuilder();
                c4.w.a(sb, str);
                sb.append(':');
                sb.append(mVar);
                String sb2 = sb.toString();
                C3.l.e(sb2, "toString(...)");
                return sb2;
            case 7:
                return KugouSource.a((Song) obj);
            case 8:
                return NeteaseSource.g((b4.y) obj);
            case AbstractC1557c.f15654c /* 9 */:
                return NeteaseSource.i((b4.y) obj);
            case AbstractC1557c.f15656e /* 10 */:
                return NeteaseSource.d((String) obj);
            case 11:
                return QianqianSource.b((Map.Entry) obj);
            case 12:
                return QianqianSource.a((Map.Entry) obj);
            case 13:
                return Text.b((K3.h) obj);
            case 14:
                return Text.a((K3.h) obj);
            case 15:
                String str2 = (String) obj;
                C3.l.f(str2, "host");
                return ServiceLocator.a().getValue().cookieFor(str2);
            case 16:
                return Integer.valueOf((-((Integer) obj).intValue()) / 6);
            case 17:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 18:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 19:
                C0044h c0044h = (C0044h) obj;
                C3.l.f(c0044h, "$this$navArgument");
                C0042f c0042f = c0044h.f587a;
                c0042f.getClass();
                c0042f.f582p = t4;
                c0044h.getClass();
                c0042f.f583q = "";
                c0042f.f581o = true;
                return zVar;
            case 20:
                C0044h c0044h2 = (C0044h) obj;
                C3.l.f(c0044h2, "$this$navArgument");
                C0042f c0042f2 = c0044h2.f587a;
                c0042f2.getClass();
                c0042f2.f582p = t4;
                c0044h2.getClass();
                c0042f2.f583q = "";
                c0042f2.f581o = true;
                return zVar;
            case 21:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 22:
                C1201o c1201o = (C1201o) obj;
                C3.l.f(c1201o, "$this$NavHost");
                Set set = MainScreen.f10704c;
                if (AbstractC1306n.i0(set, ((C0049m) c1201o.a()).f597o.f468u) && AbstractC1306n.i0(set, ((C0049m) c1201o.c()).f597o.f468u)) {
                    return AbstractC1166E.b(AbstractC1244d.r(220, 0, null, 6), 2);
                }
                A0 r5 = AbstractC1244d.r(320, 0, null, 6);
                CookieProvider c0337c = new CookieProvider(17);
                B0 b02 = AbstractC1166E.f12815a;
                return new C1171J(new a0(null, new C1185Y(new H(i5, c0337c), r5), null, null, false, null, 61)).a(AbstractC1166E.b(AbstractC1244d.r(320, 0, null, 6), 2));
            case 23:
                C1201o c1201o2 = (C1201o) obj;
                C3.l.f(c1201o2, "$this$NavHost");
                Set set2 = MainScreen.f10704c;
                if (AbstractC1306n.i0(set2, ((C0049m) c1201o2.a()).f597o.f468u) && AbstractC1306n.i0(set2, ((C0049m) c1201o2.c()).f597o.f468u)) {
                    return AbstractC1166E.c(AbstractC1244d.r(180, 0, null, 6), 2);
                }
                A0 r6 = AbstractC1244d.r(320, 0, null, 6);
                CookieProvider c0337c2 = new CookieProvider(16);
                B0 b03 = AbstractC1166E.f12815a;
                return new C1172K(new a0(null, new C1185Y(new H(i6, c0337c2), r6), null, null, false, null, 61)).a(AbstractC1166E.c(AbstractC1244d.r(250, 0, null, 6), 2));
            case 24:
                C3.l.f((C1201o) obj, "$this$NavHost");
                A0 r7 = AbstractC1244d.r(320, 0, null, 6);
                CookieProvider c0337c3 = new CookieProvider(27);
                B0 b04 = AbstractC1166E.f12815a;
                return new C1171J(new a0(null, new C1185Y(new H(i5, c0337c3), r7), null, null, false, null, 61)).a(AbstractC1166E.b(AbstractC1244d.r(320, 0, null, 6), 2));
            case 25:
                C3.l.f((C1201o) obj, "$this$NavHost");
                A0 r8 = AbstractC1244d.r(300, 0, null, 6);
                CookieProvider c0337c4 = new CookieProvider(18);
                B0 b05 = AbstractC1166E.f12815a;
                return new C1172K(new a0(null, new C1185Y(new H(i6, c0337c4), r8), null, null, false, null, 61)).a(AbstractC1166E.c(AbstractC1244d.r(250, 0, null, 6), 2));
            case 26:
                J j5 = (J) obj;
                C3.l.f(j5, "$this$NavHost");
                J2.a.J(j5, "home", null, AbstractC0894E.f10716a, 254);
                J2.a.J(j5, "category", null, AbstractC0894E.f10717b, 254);
                J2.a.J(j5, "mine", null, AbstractC0894E.f10718c, 254);
                J2.a.J(j5, "search?q={q}", e4.l.G(q0.c.R("q", new CookieProvider(19))), AbstractC0894E.f10719d, 252);
                J2.a.J(j5, "playlist/{kind}/{id}", null, AbstractC0894E.f10720e, 254);
                J2.a.J(j5, "catlist/{cat}", null, AbstractC0894E.f10721f, 254);
                J2.a.J(j5, "import?link={link}", e4.l.G(q0.c.R("link", new CookieProvider(20))), AbstractC0894E.f10722g, 252);
                J2.a.J(j5, "settings", null, AbstractC0894E.f10723h, 254);
                J2.a.J(j5, "appearance", null, AbstractC0894E.f10724i, 254);
                J2.a.J(j5, "downloads", null, AbstractC0894E.f10725j, 254);
                return zVar;
            case 27:
                return Integer.valueOf((-((Integer) obj).intValue()) / 6);
            case 28:
                C3.l.f((C1201o) obj, "$this$AnimatedContent");
                return e3.g.I(AbstractC1166E.b(AbstractC1244d.r(360, 0, null, 6), 2), AbstractC1166E.c(AbstractC1244d.r(260, 0, null, 6), 2));
            default:
                Q q5 = (Q) obj;
                C3.l.f(q5, "$this$navigate");
                q5.f541b = true;
                return zVar;
        }
    }
}
