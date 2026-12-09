/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.SourceManager$search$page0$1
 */
package com.liuli.music.data.source;

import B3.e;
import N3.InterfaceC0417w;
import com.liuli.music.data.SearchPage;
import com.liuli.music.data.Song;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import o3.z;
import p3.AbstractC1306n;
import p3.AbstractC1308p;
import p3.C1314v;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;
import u3.InterfaceC1544e;

@InterfaceC1544e(c = "com.liuli.music.data.source.SourceManager$search$page0$1", f = "SourceManager.kt", l = {98, 99, 140, 141}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class SourceManager$search$page0$1 extends AbstractC1548i implements e {
    final /* synthetic */ String $keyword;
    final /* synthetic */ int $page;
    final /* synthetic */ int $pageSize;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SourceManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SourceManager$search$page0$1(SourceManager sourceManager, int i5, int i6, String str, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.this$0 = sourceManager;
        this.$pageSize = i5;
        this.$page = i6;
        this.$keyword = str;
    }

    private static final void invokeSuspend$interleaveInto(HashSet<String> hashSet, ArrayList<Song> arrayList, List<SearchPage> list, int i5) {
        Integer num;
        List<Song> list2;
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(list, 10));
        for (SearchPage searchPage : list) {
            if (searchPage == null || (list2 = searchPage.getSongs()) == null) {
                list2 = C1314v.f13647n;
            }
            arrayList2.add(list2);
        }
        Iterator it = arrayList2.iterator();
        if (it.hasNext()) {
            Integer valueOf = Integer.valueOf(((List) it.next()).size());
            while (it.hasNext()) {
                Integer valueOf2 = Integer.valueOf(((List) it.next()).size());
                if (valueOf.compareTo(valueOf2) < 0) {
                    valueOf = valueOf2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue = num != null ? num.intValue() : 0;
        for (int i6 = 0; i6 < intValue; i6++) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Song song = (Song) AbstractC1306n.o0(i6, (List) it2.next());
                if (song != null && hashSet.add(song.getKey())) {
                    arrayList.add(song);
                    if (arrayList.size() >= i5) {
                        return;
                    }
                }
            }
        }
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        SourceManager$search$page0$1 sourceManager$search$page0$1 = new SourceManager$search$page0$1(this.this$0, this.$pageSize, this.$page, this.$keyword, interfaceC1488d);
        sourceManager$search$page0$1.L$0 = obj;
        return sourceManager$search$page0$1;
    }

    @Override // B3.e
    public final Object invoke(InterfaceC0417w interfaceC0417w, InterfaceC1488d interfaceC1488d) {
        return ((SourceManager$search$page0$1) create(interfaceC0417w, interfaceC1488d)).invokeSuspend(z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x01e9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:136:0x01e1 -> B:130:0x01e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x03f7 -> B:8:0x03f9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x03c0 -> B:81:0x03c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:96:0x021a -> B:90:0x021b). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.source.SourceManager$search$page0$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
