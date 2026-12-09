/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】推荐引擎：按收藏/风格挑选每日推荐与相似歌曲
 * 【原始类名】com.liuli.music.data.RecommendEngine
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import K3.v;
import com.liuli.music.data.source.SourceManager;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class RecommendEngine {
    public static final int TARGET = 30;
    private final AccountRepo accounts;
    private final LibraryRepo library;
    private final SettingsRepo settings;
    private final SourceManager sources;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public RecommendEngine(SourceManager sourceManager, LibraryRepo libraryRepo, AccountRepo accountRepo, SettingsRepo settingsRepo) {
        l.f(sourceManager, "sources");
        l.f(libraryRepo, "library");
        l.f(accountRepo, "accounts");
        l.f(settingsRepo, "settings");
        this.sources = sourceManager;
        this.library = libraryRepo;
        this.accounts = accountRepo;
        this.settings = settingsRepo;
    }

    private static final void buildDaily$drainInterleaved(LinkedHashMap<String, Song> linkedHashMap, HashSet<String> hashSet, HashSet<String> hashSet2, HashMap<String, Integer> hashMap, List<? extends List<Song>> list) {
        Integer num;
        Iterator<T> it = list.iterator();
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
        for (int i5 = 0; i5 < intValue; i5++) {
            Iterator<? extends List<Song>> it2 = list.iterator();
            while (it2.hasNext()) {
                Song song = (Song) AbstractC1306n.o0(i5, it2.next());
                if (song != null) {
                    buildDaily$offer(hashSet, linkedHashMap, hashSet2, hashMap, song);
                }
                if (linkedHashMap.size() >= 30) {
                    return;
                }
            }
        }
    }

    public static final CharSequence buildDaily$lambda$4(Source source) {
        l.f(source, "it");
        return source.getShort();
    }

    private static final boolean buildDaily$offer(HashSet<String> hashSet, LinkedHashMap<String, Song> linkedHashMap, HashSet<String> hashSet2, HashMap<String, Integer> hashMap, Song song) {
        if (hashSet.contains(song.getKey()) || linkedHashMap.containsKey(song.getKey())) {
            return false;
        }
        String title = song.getTitle();
        Locale locale = Locale.ROOT;
        String lowerCase = title.toLowerCase(locale);
        l.e(lowerCase, "toLowerCase(...)");
        String lowerCase2 = song.getFirstArtist().toLowerCase(locale);
        l.e(lowerCase2, "toLowerCase(...)");
        if (hashSet2.contains(lowerCase + "|" + lowerCase2) || song.getOrigin() == OriginTag.INSTRUMENTAL || song.getOrigin() == OriginTag.REMIX) {
            return false;
        }
        Integer num = hashMap.get(song.getFirstArtist());
        int intValue = num != null ? num.intValue() : 0;
        if (intValue >= 4) {
            return false;
        }
        hashMap.put(song.getFirstArtist(), Integer.valueOf(intValue + 1));
        linkedHashMap.put(song.getKey(), song);
        return true;
    }

    private final boolean sameArtist(Song song, String str) {
        List E02 = o.E0(song.getArtist(), new char[]{'/', 12289, '&', ',', 65292});
        if (E02.isEmpty()) {
            return false;
        }
        Iterator it = E02.iterator();
        while (it.hasNext()) {
            if (v.Z(true, o.N0((String) it.next()).toString(), str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:40|(1:41)|42|43|44|45|(1:47)(11:48|15|16|17|18|(1:20)|21|(1:23)(3:79|(2:80|(2:82|(1:84)(1:87))(2:88|89))|85)|24|25|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x095b, code lost:
    
        if (r9.size() >= r1) goto L587;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0a51, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0a52, code lost:
    
        r2 = r3;
        r3 = r4;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0a8c, code lost:
    
        if (r6.size() >= r15) goto L647;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0022. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x096b  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x08b8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0924  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x07e6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x083e  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x086e  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x097f  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x06c3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0748  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0a62  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0a67  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x09f9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0aa1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0ae4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0a6a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0063  */
    /* JADX WARN: Type inference failed for: r10v69, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v50, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v67 */
    /* JADX WARN: Type inference failed for: r11v68 */
    /* JADX WARN: Type inference failed for: r11v70, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v71 */
    /* JADX WARN: Type inference failed for: r11v73, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v39, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r12v59 */
    /* JADX WARN: Type inference failed for: r12v65, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v68, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r12v70 */
    /* JADX WARN: Type inference failed for: r12v71 */
    /* JADX WARN: Type inference failed for: r12v72, types: [F3.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v74, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v76 */
    /* JADX WARN: Type inference failed for: r12v78, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r12v79 */
    /* JADX WARN: Type inference failed for: r12v80 */
    /* JADX WARN: Type inference failed for: r12v83 */
    /* JADX WARN: Type inference failed for: r12v84 */
    /* JADX WARN: Type inference failed for: r12v87 */
    /* JADX WARN: Type inference failed for: r12v88 */
    /* JADX WARN: Type inference failed for: r13v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v32, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r13v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v32, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r2v18, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r2v35, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r2v63, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r7v52, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v25, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r9v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v40, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v61, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v64 */
    /* JADX WARN: Type inference failed for: r9v76, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v80 */
    /* JADX WARN: Type inference failed for: r9v81 */
    /* JADX WARN: Type inference failed for: r9v82, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v84, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v88, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v89 */
    /* JADX WARN: Type inference failed for: r9v90 */
    /* JADX WARN: Type inference failed for: r9v93 */
    /* JADX WARN: Type inference failed for: r9v94 */
    /* JADX WARN: Type inference failed for: r9v97 */
    /* JADX WARN: Type inference failed for: r9v98 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0919 -> B:94:0x091b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x08b8 -> B:98:0x08cf). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x078a -> B:127:0x0798). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x05c6 -> B:191:0x0560). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x0664 -> B:190:0x066d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:220:0x0550 -> B:191:0x0560). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x09fe -> B:25:0x09a6). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0a44 -> B:15:0x0a47). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0a59 -> B:17:0x0a49). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildDaily(java.lang.String r32, s3.InterfaceC1488d r33) {
        /*
            Method dump skipped, instructions count: 2845
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.RecommendEngine.buildDaily(java.lang.String, s3.d):java.lang.Object");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0027. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0269 A[Catch: all -> 0x02f0, TRY_LEAVE, TryCatch #0 {all -> 0x02f0, blocks: (B:62:0x0263, B:64:0x0269, B:72:0x02b7, B:75:0x02bc, B:78:0x02c1, B:93:0x02f7, B:149:0x021f), top: B:148:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02c1 A[Catch: all -> 0x02f0, TryCatch #0 {all -> 0x02f0, blocks: (B:62:0x0263, B:64:0x0269, B:72:0x02b7, B:75:0x02bc, B:78:0x02c1, B:93:0x02f7, B:149:0x021f), top: B:148:0x021f }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02f7 A[Catch: all -> 0x02f0, TRY_LEAVE, TryCatch #0 {all -> 0x02f0, blocks: (B:62:0x0263, B:64:0x0269, B:72:0x02b7, B:75:0x02bc, B:78:0x02c1, B:93:0x02f7, B:149:0x021f), top: B:148:0x021f }] */
    /* JADX WARN: Type inference failed for: r12v13, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r12v17, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r12v7, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r13v22, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v24 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v28, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r2v34, types: [F3.e] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [p3.v] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:114:0x01e0 -> B:106:0x01ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x020d -> B:105:0x020f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x02c0 -> B:50:0x0263). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x02ed -> B:50:0x0263). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object buildStyle(com.liuli.music.data.StyleDef r18, java.lang.String r19, s3.InterfaceC1488d r20) {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.RecommendEngine.buildStyle(com.liuli.music.data.StyleDef, java.lang.String, s3.d):java.lang.Object");
    }
}
