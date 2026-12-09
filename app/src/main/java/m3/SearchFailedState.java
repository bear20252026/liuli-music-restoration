/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】搜索失败占位
 * 【判断依据】界面文案 "搜索失败"
 * 【重命名】m3.R1 → m3.SearchFailedState（语义推断，非原始命名）
 */
package m3;

import N3.InterfaceC0417w;
import com.liuli.music.data.SearchPage;
import com.liuli.music.data.Source;
import com.liuli.music.data.source.SourceManager;
import i3.ServiceLocator;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class SearchFailedState extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12137n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12138o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Source f12139p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12140q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ T1 f12141r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f12142s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFailedState(String str, Source source, int i5, T1 t12, String str2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12138o = str;
        this.f12139p = source;
        this.f12140q = i5;
        this.f12141r = t12;
        this.f12142s = str2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new SearchFailedState(this.f12138o, this.f12139p, this.f12140q, this.f12141r, this.f12142s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchFailedState) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12137n;
        T1 t12 = this.f12141r;
        try {
            try {
                try {
                    if (i5 == 0) {
                        e3.d.a0(obj);
                        SourceManager j5 = ServiceLocator.j();
                        String str = this.f12138o;
                        Source source = this.f12139p;
                        int i6 = this.f12140q;
                        this.f12137n = 1;
                        obj = j5.search(str, source, i6, 20, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i5 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        e3.d.a0(obj);
                    }
                    SearchPage searchPage = (SearchPage) obj;
                    t12.f12181j.put(this.f12142s, searchPage);
                    t12.f12177f.setValue(searchPage);
                } catch (CancellationException e5) {
                    throw e5;
                }
            } catch (Exception e6) {
                String message = e6.getMessage();
                if (message == null) {
                    message = "搜索失败";
                }
                t12.f12179h.setValue(message);
            }
            return o3.z.f13166a;
        } finally {
            t12.i(false);
        }
    }
}
