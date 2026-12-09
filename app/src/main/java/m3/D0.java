/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】保存封面原图到相册
 * 【判断依据】界面文案 "封面原图已保存到相册（Pictures/琉璃音乐）" "保存失败，请检查网络或存储空间"
 * 【原始类名】m3.D0
 */
package m3;

import N.InterfaceC0341a0;
import N3.AbstractC0419y;
import N3.InterfaceC0417w;
import android.content.Context;
import com.liuli.music.data.Song;
import java.util.List;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* loaded from: classes.dex */
public final class D0 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public int f11932n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Context f11933o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Song f11934p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f11935q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11936r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ k3.w0 f11937s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11938t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0341a0 f11939u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D0(Context context, Song song, String str, int i5, k3.w0 w0Var, InterfaceC0341a0 interfaceC0341a0, InterfaceC0341a0 interfaceC0341a02, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f11933o = context;
        this.f11934p = song;
        this.f11935q = str;
        this.f11936r = i5;
        this.f11937s = w0Var;
        this.f11938t = interfaceC0341a0;
        this.f11939u = interfaceC0341a02;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        return new D0(this.f11933o, this.f11934p, this.f11935q, this.f11936r, this.f11937s, this.f11938t, this.f11939u, interfaceC1488d);
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((D0) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        t3.a aVar = t3.a.f14864n;
        int i5 = this.f11932n;
        if (i5 == 0) {
            e3.d.a0(obj);
            List list = NowPlayingScreen.f12327a;
            String str = ((Boolean) this.f11938t.getValue()).booleanValue() ? null : this.f11935q;
            this.f11932n = 1;
            U3.e eVar = N3.G.f6020a;
            obj = AbstractC0419y.B(U3.d.f7299p, new C1071c1(str, this.f11933o, this.f11936r, this.f11934p, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            e3.d.a0(obj);
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        List list2 = NowPlayingScreen.f12327a;
        this.f11939u.setValue(Boolean.FALSE);
        this.f11937s.e(booleanValue ? "封面原图已保存到相册（Pictures/琉璃音乐）" : "保存失败，请检查网络或存储空间");
        return o3.z.f13166a;
    }
}
