/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】P0.c
 */
package P0;

import B2.C;
import C3.m;
import M0.q;
import M0.s;
import N.C0372q;
import android.graphics.Typeface;
import com.liuli.music.data.DownloadTask;
import java.util.List;
import o3.z;
import w.C1597d;

/* loaded from: classes.dex */
public final class c extends m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f6380o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f6381p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i5, Object obj) {
        super(4);
        this.f6380o = i5;
        this.f6381p = obj;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        switch (this.f6380o) {
            case 0:
                int i6 = ((M0.i) obj3).f5256a;
                int i7 = ((M0.j) obj4).f5257a;
                d dVar = (d) this.f6381p;
                s b5 = ((M0.e) dVar.f6386r).b((q) obj, (M0.k) obj2, i6, i7);
                if (b5 instanceof s) {
                    Object obj5 = b5.f5280n;
                    C3.l.d(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    return (Typeface) obj5;
                }
                C c5 = new C(b5, dVar.f6391w);
                dVar.f6391w = c5;
                Object obj6 = c5.f452q;
                C3.l.d(obj6, "null cannot be cast to non-null type android.graphics.Typeface");
                return (Typeface) obj6;
            case 1:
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
                    DownloadTask downloadTask = (DownloadTask) ((List) this.f6381p).get(intValue);
                    c0372q.X(1306425080);
                    e3.f.i(downloadTask, c0372q, 0);
                    c0372q.q(false);
                }
                return z.f13166a;
            default:
                C1597d c1597d2 = (C1597d) obj;
                ((Number) obj2).intValue();
                C0372q c0372q2 = (C0372q) obj3;
                int intValue3 = ((Number) obj4).intValue();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= c0372q2.g(c1597d2) ? 4 : 2;
                }
                if ((intValue3 & 131) == 130 && c0372q2.D()) {
                    c0372q2.S();
                } else {
                    ((B3.f) this.f6381p).c(c1597d2, c0372q2, Integer.valueOf(intValue3 & 14));
                }
                return z.f13166a;
        }
    }
}
