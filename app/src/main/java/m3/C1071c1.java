/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1071c1
 */
package m3;

import N3.InterfaceC0417w;
import android.content.Context;
import com.liuli.music.data.Song;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: m3.c1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1071c1 extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public /* synthetic */ Object f12308n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f12309o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Context f12310p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f12311q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Song f12312r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071c1(String str, Context context, int i5, Song song, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f12309o = str;
        this.f12310p = context;
        this.f12311q = i5;
        this.f12312r = song;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C1071c1 c1071c1 = new C1071c1(this.f12309o, this.f12310p, this.f12311q, this.f12312r, interfaceC1488d);
        c1071c1.f12308n = obj;
        return c1071c1;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C1071c1) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0148 A[Catch: all -> 0x00a2, TryCatch #2 {all -> 0x00a2, blocks: (B:61:0x0021, B:64:0x0029, B:87:0x009e, B:6:0x00b4, B:10:0x00d8, B:13:0x011d, B:15:0x0148, B:19:0x01d8, B:26:0x0185, B:30:0x018e, B:39:0x01a5, B:40:0x01a8, B:43:0x01a9, B:46:0x01c6, B:55:0x01e2, B:56:0x01e5, B:57:0x00bb, B:59:0x00c8, B:101:0x00a8, B:102:0x00ab, B:51:0x01df, B:29:0x018b, B:35:0x01a2, B:97:0x00a5, B:45:0x01c3, B:66:0x0045, B:68:0x004b, B:70:0x0053, B:73:0x0067, B:75:0x006d, B:78:0x0076, B:80:0x007c, B:84:0x0092, B:86:0x0096), top: B:60:0x0021, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01a9 A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #2 {all -> 0x00a2, blocks: (B:61:0x0021, B:64:0x0029, B:87:0x009e, B:6:0x00b4, B:10:0x00d8, B:13:0x011d, B:15:0x0148, B:19:0x01d8, B:26:0x0185, B:30:0x018e, B:39:0x01a5, B:40:0x01a8, B:43:0x01a9, B:46:0x01c6, B:55:0x01e2, B:56:0x01e5, B:57:0x00bb, B:59:0x00c8, B:101:0x00a8, B:102:0x00ab, B:51:0x01df, B:29:0x018b, B:35:0x01a2, B:97:0x00a5, B:45:0x01c3, B:66:0x0045, B:68:0x004b, B:70:0x0053, B:73:0x0067, B:75:0x006d, B:78:0x0076, B:80:0x007c, B:84:0x0092, B:86:0x0096), top: B:60:0x0021, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c8 A[Catch: all -> 0x00a2, TryCatch #2 {all -> 0x00a2, blocks: (B:61:0x0021, B:64:0x0029, B:87:0x009e, B:6:0x00b4, B:10:0x00d8, B:13:0x011d, B:15:0x0148, B:19:0x01d8, B:26:0x0185, B:30:0x018e, B:39:0x01a5, B:40:0x01a8, B:43:0x01a9, B:46:0x01c6, B:55:0x01e2, B:56:0x01e5, B:57:0x00bb, B:59:0x00c8, B:101:0x00a8, B:102:0x00ab, B:51:0x01df, B:29:0x018b, B:35:0x01a2, B:97:0x00a5, B:45:0x01c3, B:66:0x0045, B:68:0x004b, B:70:0x0053, B:73:0x0067, B:75:0x006d, B:78:0x0076, B:80:0x007c, B:84:0x0092, B:86:0x0096), top: B:60:0x0021, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x00b4 A[Catch: all -> 0x00a2, TRY_ENTER, TryCatch #2 {all -> 0x00a2, blocks: (B:61:0x0021, B:64:0x0029, B:87:0x009e, B:6:0x00b4, B:10:0x00d8, B:13:0x011d, B:15:0x0148, B:19:0x01d8, B:26:0x0185, B:30:0x018e, B:39:0x01a5, B:40:0x01a8, B:43:0x01a9, B:46:0x01c6, B:55:0x01e2, B:56:0x01e5, B:57:0x00bb, B:59:0x00c8, B:101:0x00a8, B:102:0x00ab, B:51:0x01df, B:29:0x018b, B:35:0x01a2, B:97:0x00a5, B:45:0x01c3, B:66:0x0045, B:68:0x004b, B:70:0x0053, B:73:0x0067, B:75:0x006d, B:78:0x0076, B:80:0x007c, B:84:0x0092, B:86:0x0096), top: B:60:0x0021, inners: #0, #1, #3, #4, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0096 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #6 {all -> 0x005f, blocks: (B:66:0x0045, B:68:0x004b, B:70:0x0053, B:73:0x0067, B:75:0x006d, B:78:0x0076, B:80:0x007c, B:84:0x0092, B:86:0x0096), top: B:65:0x0045, outer: #2 }] */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.C1071c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
