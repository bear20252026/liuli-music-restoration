/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】l3.s0
 */
package l3;

import N.C0364m;
import N.C0372q;
import N.InterfaceC0341a0;
import N.U0;
import com.liuli.music.data.ImportedPlaylist;
import com.liuli.music.data.Song;
import java.util.List;
import m3.C1085h0;
import w.C1597d;

/* loaded from: classes.dex */
public final class s0 extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f11344o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f11345p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f11346q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(List list, Object obj, int i5) {
        super(4);
        this.f11344o = i5;
        this.f11345p = list;
        this.f11346q = obj;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        int i6;
        int i7;
        switch (this.f11344o) {
            case 0:
                C1597d c1597d = (C1597d) obj;
                int intValue = ((Number) obj2).intValue();
                C0372q c0372q = (C0372q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                if ((intValue2 & 6) == 0) {
                    i5 = (c0372q.g(c1597d) ? 4 : 2) | intValue2;
                } else {
                    i5 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i5 |= c0372q.e(intValue) ? 32 : 16;
                }
                if ((i5 & 147) == 146 && c0372q.D()) {
                    c0372q.S();
                } else {
                    float floatValue = ((Number) this.f11345p.get(intValue)).floatValue();
                    c0372q.X(-1744407952);
                    String str = floatValue + "x";
                    boolean z4 = Math.abs(((Number) ((U0) this.f11346q).getValue()).floatValue() - floatValue) < 0.01f;
                    c0372q.X(-749006335);
                    boolean d5 = c0372q.d(floatValue);
                    Object N4 = c0372q.N();
                    if (d5 || N4 == C0364m.f5651a) {
                        N4 = new r0(floatValue);
                        c0372q.h0(N4);
                    }
                    c0372q.q(false);
                    w0.f(str, z4, null, (B3.a) N4, c0372q, 0);
                    c0372q.q(false);
                }
                return o3.z.f13166a;
            case 1:
                Object obj5 = (C1597d) obj;
                int intValue3 = ((Number) obj2).intValue();
                C0372q c0372q2 = (C0372q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                if ((intValue4 & 6) == 0) {
                    i6 = (c0372q2.g(obj5) ? 4 : 2) | intValue4;
                } else {
                    i6 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    i6 |= c0372q2.e(intValue3) ? 32 : 16;
                }
                if ((i6 & 147) == 146 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    String str2 = (String) this.f11345p.get(intValue3);
                    c0372q2.X(247941361);
                    InterfaceC0341a0 interfaceC0341a0 = (InterfaceC0341a0) this.f11346q;
                    boolean a5 = C3.l.a(str2, (String) interfaceC0341a0.getValue());
                    c0372q2.X(1809113984);
                    boolean g5 = c0372q2.g(str2);
                    Object N5 = c0372q2.N();
                    if (g5 || N5 == C0364m.f5651a) {
                        N5 = new l4.k(str2, 4, interfaceC0341a0);
                        c0372q2.h0(N5);
                    }
                    c0372q2.q(false);
                    w0.f(str2, a5, null, (B3.a) N5, c0372q2, 0);
                    c0372q2.q(false);
                }
                return o3.z.f13166a;
            default:
                C1597d c1597d2 = (C1597d) obj;
                int intValue5 = ((Number) obj2).intValue();
                C0372q c0372q3 = (C0372q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                if ((intValue6 & 6) == 0) {
                    i7 = (c0372q3.g(c1597d2) ? 4 : 2) | intValue6;
                } else {
                    i7 = intValue6;
                }
                if ((intValue6 & 48) == 0) {
                    i7 |= c0372q3.e(intValue5) ? 32 : 16;
                }
                if ((i7 & 147) == 146 && c0372q3.D()) {
                    c0372q3.S();
                } else {
                    Song song = (Song) this.f11345p.get(intValue5);
                    c0372q3.X(-1362152637);
                    Integer valueOf = Integer.valueOf(intValue5 + 1);
                    c0372q3.X(-321034266);
                    ImportedPlaylist importedPlaylist = (ImportedPlaylist) this.f11346q;
                    boolean i8 = ((((i7 & 112) ^ 48) > 32 && c0372q3.e(intValue5)) || (i7 & 48) == 32) | c0372q3.i(importedPlaylist);
                    Object N6 = c0372q3.N();
                    if (i8 || N6 == C0364m.f5651a) {
                        N6 = new C1085h0(intValue5, 0, importedPlaylist);
                        c0372q3.h0(N6);
                    }
                    c0372q3.q(false);
                    e3.f.g(song, null, valueOf, false, false, false, false, null, (B3.a) N6, c0372q3, 0, 250);
                    c0372q3.q(false);
                }
                return o3.z.f13166a;
        }
    }
}
