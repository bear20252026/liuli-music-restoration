package j3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1307o;

/* renamed from: j3.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0864k {

    /* renamed from: a, reason: collision with root package name */
    public static final List f10446a;

    /* renamed from: b, reason: collision with root package name */
    public static final ArrayList f10447b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f10448c;

    static {
        List W4 = AbstractC1307o.W(Float.valueOf(4.5f), Float.valueOf(4.0f), Float.valueOf(2.5f), Float.valueOf(0.5f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(0.5f), Float.valueOf(-1.5f));
        EnumC0862i enumC0862i = EnumC0862i.f10436o;
        C0863j c0863j = new C0863j("harman", "Harman 目标", "AutoEq 经典曲线：低频饱满、人声自然、高频顺滑", W4, -4.0f, enumC0862i);
        C0863j c0863j2 = new C0863j("hifi", "Hi-Fi 解析", "提升高频空气感与细节密度，适合无损与高码率音源", AbstractC1307o.W(Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(2.5f), Float.valueOf(2.5f)), -2.5f, enumC0862i);
        C0863j c0863j3 = new C0863j("df", "扩散场中性", "接近录音室监听的中性还原，三频均衡耐听", AbstractC1307o.W(Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(2.5f), Float.valueOf(1.0f), Float.valueOf(0.0f)), -2.5f, enumC0862i);
        C0863j c0863j4 = new C0863j("soundstage", "宽广声场", "微抬低频氛围与极高频泛音，让立体声场更开阔通透", AbstractC1307o.W(Float.valueOf(2.0f), Float.valueOf(1.5f), Float.valueOf(0.5f), Float.valueOf(-0.5f), Float.valueOf(-1.0f), Float.valueOf(-0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(2.5f), Float.valueOf(3.0f)), -3.0f, enumC0862i);
        C0863j c0863j5 = new C0863j("vocal", "人声清澈", "把人声结像往前推，削弱浑浊的低中频", AbstractC1307o.W(Float.valueOf(-2.0f), Float.valueOf(-1.5f), Float.valueOf(-1.0f), Float.valueOf(-0.5f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(3.0f), Float.valueOf(2.5f), Float.valueOf(1.0f), Float.valueOf(0.5f)), -3.0f, enumC0862i);
        C0863j c0863j6 = new C0863j("tws", "真无线耳机补偿", "拉平常见蓝牙耳机偏重的低频，让三频更均衡通透", AbstractC1307o.W(Float.valueOf(-3.0f), Float.valueOf(-2.5f), Float.valueOf(-1.5f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(0.5f), Float.valueOf(1.5f), Float.valueOf(2.5f), Float.valueOf(2.0f), Float.valueOf(1.0f)), -2.0f, enumC0862i);
        C0863j c0863j7 = new C0863j("speaker", "手机外放增强", "滤除外放发不出的超低频防破音，人声更清晰响亮", AbstractC1307o.W(Float.valueOf(-6.0f), Float.valueOf(-4.0f), Float.valueOf(-1.0f), Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(2.5f), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(0.0f)), -1.5f, enumC0862i);
        C0863j c0863j8 = new C0863j("night", "深夜等响补偿", "小音量听歌时补回人耳不易察觉的高低频细节", AbstractC1307o.W(Float.valueOf(4.0f), Float.valueOf(3.0f), Float.valueOf(1.5f), Float.valueOf(0.0f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f), Float.valueOf(2.0f), Float.valueOf(2.5f)), -3.5f, enumC0862i);
        ArrayList arrayList = new ArrayList(10);
        for (int i5 = 0; i5 < 10; i5++) {
            arrayList.add(Float.valueOf(0.0f));
        }
        C0863j c0863j9 = new C0863j("flat", "原声直出", "不做任何均衡处理，保持原始母带风味", arrayList, 0.0f, EnumC0862i.f10436o);
        List W5 = AbstractC1307o.W(Float.valueOf(2.0f), Float.valueOf(1.5f), Float.valueOf(0.0f), Float.valueOf(-1.0f), Float.valueOf(-0.5f), Float.valueOf(1.0f), Float.valueOf(2.5f), Float.valueOf(3.0f), Float.valueOf(2.5f), Float.valueOf(1.5f));
        EnumC0862i enumC0862i2 = EnumC0862i.f10437p;
        List W6 = AbstractC1307o.W(c0863j, c0863j2, c0863j3, c0863j4, c0863j5, c0863j6, c0863j7, c0863j8, c0863j9, new C0863j("acg", "二次元", "女声更亮、合成器更有颗粒感，适合动漫 / 虚拟歌姬", W5, -3.0f, enumC0862i2), new C0863j("guofeng", "古风国乐", "古筝、琵琶、笛箫的泛音更通透，温暖不刺耳", AbstractC1307o.W(Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(1.0f), Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(2.5f), Float.valueOf(2.5f), Float.valueOf(1.5f)), -3.0f, enumC0862i2), new C0863j("warm", "温暖低频", "厚实温暖氛围，适合 R&B、抒情慢歌", AbstractC1307o.W(Float.valueOf(4.5f), Float.valueOf(4.0f), Float.valueOf(2.5f), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(-0.5f), Float.valueOf(-1.0f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(0.5f)), -4.0f, enumC0862i2), new C0863j("edm", "电子舞曲", "下潜更深、鼓点节奏更有冲击力", AbstractC1307o.W(Float.valueOf(5.0f), Float.valueOf(4.5f), Float.valueOf(2.0f), Float.valueOf(0.0f), Float.valueOf(-1.5f), Float.valueOf(-1.0f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(3.0f), Float.valueOf(3.0f)), -4.5f, enumC0862i2), new C0863j("live", "摇滚现场", "失真吉他和鼓组更有临场力量感", AbstractC1307o.W(Float.valueOf(3.5f), Float.valueOf(2.5f), Float.valueOf(1.0f), Float.valueOf(-1.0f), Float.valueOf(-1.5f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(2.5f), Float.valueOf(3.0f), Float.valueOf(2.5f)), -3.5f, enumC0862i2), new C0863j("acoustic", "原声 / 爵士", "突出木吉他、钢琴与萨克斯的木质感", AbstractC1307o.W(Float.valueOf(2.0f), Float.valueOf(2.0f), Float.valueOf(1.5f), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(2.0f), Float.valueOf(2.0f)), -2.5f, enumC0862i2), new C0863j("hall", "古典厅堂", "宽松大气，保留交响动态层次", AbstractC1307o.W(Float.valueOf(2.5f), Float.valueOf(2.0f), Float.valueOf(1.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(2.0f)), -2.5f, enumC0862i2), new C0863j("rap", "说唱低音", "808 更有弹性，人声咬字更利落", AbstractC1307o.W(Float.valueOf(5.0f), Float.valueOf(4.5f), Float.valueOf(2.5f), Float.valueOf(0.5f), Float.valueOf(-0.5f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(1.0f), Float.valueOf(1.0f), Float.valueOf(1.5f)), -4.5f, enumC0862i2), new C0863j("podcast", "播客 / 有声书", "人声居中聚焦，去掉背景低频轰隆声", AbstractC1307o.W(Float.valueOf(-4.0f), Float.valueOf(-3.0f), Float.valueOf(-1.0f), Float.valueOf(0.0f), Float.valueOf(1.5f), Float.valueOf(2.5f), Float.valueOf(2.5f), Float.valueOf(1.5f), Float.valueOf(0.0f), Float.valueOf(-1.0f)), -2.5f, enumC0862i2));
        f10446a = W6;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : W6) {
            if (((C0863j) obj).f10445f == EnumC0862i.f10436o) {
                arrayList2.add(obj);
            }
        }
        f10447b = arrayList2;
        List list = f10446a;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            if (((C0863j) obj2).f10445f == EnumC0862i.f10437p) {
                arrayList3.add(obj2);
            }
        }
        f10448c = arrayList3;
    }

    public static C0863j a(String str) {
        Object obj;
        C3.l.f(str, "id");
        Iterator it = f10446a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (C3.l.a(((C0863j) obj).f10440a, str)) {
                break;
            }
        }
        return (C0863j) obj;
    }
}
