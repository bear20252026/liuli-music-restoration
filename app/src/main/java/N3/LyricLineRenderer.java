/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】歌词行渲染
 * 【重命名】N3.C0412q → N3.LyricLineRenderer（语义推断，非原始命名）
 */
package N3;

import com.liuli.music.data.LyricLine;
import com.liuli.music.data.Song;
import f1.AbstractC0703a;
import s3.InterfaceC1491g;
import s3.InterfaceC1493i;
import v.AbstractC1557c;

/* renamed from: N3.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class LyricLineRenderer implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f6088n;

    public /* synthetic */ LyricLineRenderer(int i5) {
        this.f6088n = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6088n) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                return ((InterfaceC1493i) obj).g((InterfaceC1491g) obj2);
            case 2:
                return ((InterfaceC1493i) obj).g((InterfaceC1491g) obj2);
            case 3:
                return Boolean.valueOf(C3.l.a(obj, obj2));
            case 4:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case AbstractC1557c.f15657f /* 5 */:
                InterfaceC1491g interfaceC1491g = (InterfaceC1491g) obj2;
                if (!(interfaceC1491g instanceof o0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? interfaceC1491g : Integer.valueOf(intValue + 1);
            case AbstractC1557c.f15655d /* 6 */:
                o0 o0Var = (o0) obj;
                InterfaceC1491g interfaceC1491g2 = (InterfaceC1491g) obj2;
                if (o0Var != null) {
                    return o0Var;
                }
                if (interfaceC1491g2 instanceof o0) {
                    return (o0) interfaceC1491g2;
                }
                return null;
            case 7:
                return (S3.v) obj;
            case 8:
                B1.i iVar = (B1.i) obj;
                B1.i iVar2 = (B1.i) obj2;
                long j5 = iVar.f386s;
                long j6 = iVar2.f386s;
                int i5 = j5 < j6 ? -1 : j5 == j6 ? 0 : 1;
                if (i5 == 0) {
                    i5 = iVar.compareTo(iVar2);
                }
                return Integer.valueOf(i5);
            case AbstractC1557c.f15654c /* 9 */:
                int intValue2 = ((Integer) obj).intValue();
                Song song = (Song) obj2;
                C3.l.f(song, "s");
                return intValue2 + "-" + song.getKey();
            case AbstractC1557c.f15656e /* 10 */:
                int intValue3 = ((Integer) obj).intValue();
                Song song2 = (Song) obj2;
                C3.l.f(song2, "s");
                return AbstractC0703a.e(intValue3, song2.getKey());
            case 11:
                int intValue4 = ((Integer) obj).intValue();
                LyricLine lyricLine = (LyricLine) obj2;
                C3.l.f(lyricLine, "l");
                return intValue4 + "-" + lyricLine.getTimeMs();
            case 12:
                int intValue5 = ((Integer) obj).intValue();
                Song song3 = (Song) obj2;
                C3.l.f(song3, "s");
                return intValue5 + "-" + song3.getKey();
            case 13:
                int intValue6 = ((Integer) obj).intValue();
                String str = (String) obj2;
                C3.l.f(str, "h");
                return "hot" + intValue6 + str;
            default:
                int intValue7 = ((Integer) obj).intValue();
                Song song4 = (Song) obj2;
                C3.l.f(song4, "s");
                return intValue7 + "-" + song4.getKey();
        }
    }
}
