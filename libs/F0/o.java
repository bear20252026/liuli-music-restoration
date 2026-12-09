package F0;

import java.util.ArrayList;
import java.util.List;
import o3.InterfaceC1230e;
import o3.z;
import p3.AbstractC1306n;
import v.AbstractC1557c;

/* loaded from: classes.dex */
public final class o extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f2181o;

    /* renamed from: p, reason: collision with root package name */
    public static final o f2170p = new o(2, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final o f2171q = new o(2, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final o f2172r = new o(2, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final o f2173s = new o(2, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final o f2174t = new o(2, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final o f2175u = new o(2, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final o f2176v = new o(2, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final o f2177w = new o(2, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final o f2178x = new o(2, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final o f2179y = new o(2, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final o f2180z = new o(2, 10);

    /* renamed from: A, reason: collision with root package name */
    public static final o f2169A = new o(2, 11);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i5, int i6) {
        super(i5);
        this.f2181o = i6;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        String str;
        InterfaceC1230e interfaceC1230e;
        switch (this.f2181o) {
            case 0:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList G02 = AbstractC1306n.G0(list);
                G02.addAll(list2);
                return G02;
            case 1:
                return (z) obj;
            case 2:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 3:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 4:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case AbstractC1557c.f15657f /* 5 */:
                f fVar = (f) obj;
                int i5 = ((f) obj2).f2122a;
                return fVar;
            case AbstractC1557c.f15655d /* 6 */:
                return (String) obj;
            case 7:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList G03 = AbstractC1306n.G0(list3);
                G03.addAll(list4);
                return G03;
            case 8:
                Float f5 = (Float) obj;
                ((Number) obj2).floatValue();
                return f5;
            case AbstractC1557c.f15654c /* 9 */:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case AbstractC1557c.f15656e /* 10 */:
                a aVar = (a) obj;
                a aVar2 = (a) obj2;
                if (aVar == null || (str = aVar.f2111a) == null) {
                    str = aVar2.f2111a;
                }
                if (aVar == null || (interfaceC1230e = aVar.f2112b) == null) {
                    interfaceC1230e = aVar2.f2112b;
                }
                return new a(str, interfaceC1230e);
            default:
                return obj == null ? obj2 : obj;
        }
    }
}
