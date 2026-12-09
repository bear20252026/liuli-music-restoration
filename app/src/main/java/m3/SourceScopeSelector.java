/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】搜索范围选择：已启用平台 / 全部平台 / 全部已启用
 * 【判断依据】界面文案 "已启用平台（优先已登录）" "全部平台（优先已登录）" "全部已启用"
 * 【重命名】m3.Q1 → m3.SourceScopeSelector（语义推断，非原始命名）
 */
package m3;

import N.C0364m;
import N.C0372q;
import com.liuli.music.data.Source;
import java.util.List;
import java.util.Set;
import w.C1597d;

/* loaded from: classes.dex */
public final class SourceScopeSelector extends C3.m implements B3.g {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ List f12119o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f12120p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ boolean f12121q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Set f12122r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ T1 f12123s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourceScopeSelector(List list, List list2, boolean z4, Set set, T1 t12) {
        super(4);
        this.f12119o = list;
        this.f12120p = list2;
        this.f12121q = z4;
        this.f12122r = set;
        this.f12123s = t12;
    }

    @Override // B3.g
    public final Object i(Object obj, Object obj2, Object obj3, Object obj4) {
        int i5;
        String h5;
        Object obj5 = (C1597d) obj;
        int intValue = ((Number) obj2).intValue();
        C0372q c0372q = (C0372q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i5 = (c0372q.g(obj5) ? 4 : 2) | intValue2;
        } else {
            i5 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i5 |= c0372q.e(intValue) ? 32 : 16;
        }
        if ((i5 & 147) == 146 && c0372q.D()) {
            c0372q.S();
        } else {
            Source source = (Source) this.f12119o.get(intValue);
            c0372q.X(137710231);
            if (source == null) {
                List list = this.f12120p;
                boolean z4 = !list.isEmpty();
                boolean z5 = this.f12121q;
                h5 = (z4 && z5) ? "已启用平台（优先已登录）" : list.isEmpty() ^ true ? "全部平台（优先已登录）" : z5 ? "全部已启用" : "全部平台";
            } else {
                h5 = this.f12122r.contains(source) ? B1.s.h(source.getLabel(), " · 已登录") : source.getLabel();
            }
            String str = h5;
            T1 t12 = this.f12123s;
            boolean z6 = ((Source) t12.f12175d.getValue()) == source;
            c0372q.X(-1519563880);
            boolean i6 = c0372q.i(t12) | c0372q.g(source);
            Object N4 = c0372q.N();
            if (i6 || N4 == C0364m.f5651a) {
                N4 = new l4.k(t12, 7, source);
                c0372q.h0(N4);
            }
            c0372q.q(false);
            l3.w0.f(str, z6, null, (B3.a) N4, c0372q, 0);
            c0372q.q(false);
        }
        return o3.z.f13166a;
    }
}
