/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "解析失败"
 * 【原始类名】m3.C1088i0
 */
package m3;

import N.InterfaceC0341a0;
import N3.InterfaceC0417w;
import com.liuli.music.data.ImportedPlaylist;
import com.liuli.music.data.source.SourceManager;
import i3.ServiceLocator;
import java.util.concurrent.CancellationException;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.i0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1088i0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12418n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12419o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12420p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12421q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12422r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f12423s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1088i0(InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC0341a0 interfaceC0341a03, InterfaceC0341a0 interfaceC0341a04, InterfaceC0341a0 interfaceC0341a05, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12419o = interfaceC0341a0;
        this.f12420p = interfaceC0341a02;
        this.f12421q = interfaceC0341a03;
        this.f12422r = interfaceC0341a04;
        this.f12423s = interfaceC0341a05;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new C1088i0(this.f12419o, this.f12420p, this.f12421q, this.f12422r, this.f12423s, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1088i0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12418n;
        InterfaceC0341a0 interfaceC0341a0 = this.f12423s;
        try {
            try {
                if (i5 == 0) {
                    e3.d.a0(obj);
                    SourceManager j5 = ServiceLocator.j();
                    String str = (String) this.f12419o.getValue();
                    this.f12418n = 1;
                    obj = j5.importFromShare(str, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e3.d.a0(obj);
                }
                ImportedPlaylist importedPlaylist = (ImportedPlaylist) obj;
                this.f12420p.setValue(importedPlaylist);
                this.f12421q.setValue(importedPlaylist.getName());
            } catch (CancellationException e5) {
                throw e5;
            } catch (Exception e6) {
                InterfaceC0341a0 interfaceC0341a02 = this.f12422r;
                String message = e6.getMessage();
                if (message == null) {
                    message = "解析失败";
                }
                interfaceC0341a02.setValue(message);
            }
            return o3.z.f13166a;
        } finally {
            interfaceC0341a0.setValue(Boolean.FALSE);
        }
    }
}
