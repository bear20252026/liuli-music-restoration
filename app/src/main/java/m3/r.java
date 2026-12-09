/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】加载失败占位
 * 【判断依据】界面文案 "加载失败"
 * 【原始类名】m3.r
 */
package m3;

import N3.InterfaceC0417w;
import com.liuli.music.data.PlaylistInfo;
import com.liuli.music.data.source.NeteaseSource;
import i3.ServiceLocator;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p3.AbstractC1306n;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class r extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f12523n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C1116s f12524o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C1116s c1116s, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12524o = c1116s;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new r(this.f12524o, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f12523n;
        boolean z4 = true;
        C1116s c1116s = this.f12524o;
        try {
            try {
                if (i5 == 0) {
                    e3.d.a0(obj);
                    NeteaseSource netease = ServiceLocator.j().getNetease();
                    String str = c1116s.f12535b;
                    int size = ((List) c1116s.f12536c.getValue()).size();
                    this.f12523n = 1;
                    obj = netease.topPlaylists(str, size, 30, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e3.d.a0(obj);
                }
                o3.j jVar = (o3.j) obj;
                List list = (List) jVar.f13145n;
                boolean booleanValue = ((Boolean) jVar.f13146o).booleanValue();
                ArrayList x02 = AbstractC1306n.x0((List) c1116s.f12536c.getValue(), list);
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                Iterator it = x02.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (hashSet.add(((PlaylistInfo) next).getId())) {
                        arrayList.add(next);
                    }
                }
                c1116s.f(arrayList);
                if (!booleanValue || !(!list.isEmpty())) {
                    z4 = false;
                }
                c1116s.f12538e.setValue(Boolean.valueOf(z4));
                c1116s.f12539f.setValue(null);
            } catch (CancellationException e5) {
                throw e5;
            } catch (Exception e6) {
                String message = e6.getMessage();
                if (message == null) {
                    message = "加载失败";
                }
                c1116s.f12539f.setValue(message);
            }
            return o3.z.f13166a;
        } finally {
            c1116s.f12537d.setValue(Boolean.FALSE);
        }
    }
}
