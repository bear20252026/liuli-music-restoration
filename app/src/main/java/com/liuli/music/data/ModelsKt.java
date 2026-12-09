/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【判断依据】界面文案 "%.1f亿" "%.1f万"
 * 【原始类名】com.liuli.music.data.ModelsKt
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import K3.v;
import java.util.Arrays;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class ModelsKt {
    public static final String formatCount(long j5) {
        return j5 >= 100000000 ? String.format("%.1f亿", Arrays.copyOf(new Object[]{Float.valueOf(((float) j5) / 1.0E8f)}, 1)) : j5 >= 10000 ? String.format("%.1f万", Arrays.copyOf(new Object[]{Float.valueOf(((float) j5) / 10000.0f)}, 1)) : String.valueOf(j5);
    }

    public static final String formatDuration(long j5) {
        if (j5 <= 0) {
            return "--:--";
        }
        long j6 = j5 / 1000;
        long j7 = 60;
        return String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6 / j7), Long.valueOf(j6 % j7)}, 2));
    }

    public static final String originalCoverUrl(String str) {
        if (str == null || o.u0(str)) {
            return null;
        }
        if (v.g0(false, str, "http://") && (o.l0(str, "music.126.net") || o.l0(str, "y.gtimg.cn"))) {
            str = "https://".concat(o.B0(str, "http://"));
        }
        if (o.l0(str, "music.126.net")) {
            return o.J0(str, '?');
        }
        if (o.l0(str, "y.gtimg.cn")) {
            Pattern compile = Pattern.compile("R\\d+x\\d+");
            l.e(compile, "compile(...)");
            String replaceAll = compile.matcher(str).replaceAll("R800x800");
            l.e(replaceAll, "replaceAll(...)");
            return replaceAll;
        }
        if (o.l0(str, "kuwo.cn") && o.l0(str, "albumcover/")) {
            Pattern compile2 = Pattern.compile("albumcover/\\d+/");
            l.e(compile2, "compile(...)");
            String replaceAll2 = compile2.matcher(str).replaceAll("albumcover/500/");
            l.e(replaceAll2, "replaceAll(...)");
            return replaceAll2;
        }
        if (o.l0(str, "{size}")) {
            return v.e0(str, "{size}", "480");
        }
        if (!o.l0(str, "kugou.com")) {
            return str;
        }
        Pattern compile3 = Pattern.compile("/(150|200|240|300)/");
        l.e(compile3, "compile(...)");
        String replaceAll3 = compile3.matcher(str).replaceAll("/480/");
        l.e(replaceAll3, "replaceAll(...)");
        return replaceAll3;
    }

    public static final String sizedCover(String str, int i5) {
        if (str == null || o.u0(str)) {
            return null;
        }
        if (o.l0(str, "music.126.net")) {
            return o.J0(str, '?') + "?param=" + i5 + "y" + i5;
        }
        if (o.l0(str, "y.gtimg.cn")) {
            Pattern compile = Pattern.compile("R\\d+x\\d+");
            l.e(compile, "compile(...)");
            String replaceAll = compile.matcher(str).replaceAll(i5 > 300 ? "R800x800" : "R300x300");
            l.e(replaceAll, "replaceAll(...)");
            return replaceAll;
        }
        if (!o.l0(str, "kuwo.cn") || !o.l0(str, "albumcover/")) {
            if (o.l0(str, "{size}")) {
                return v.e0(str, "{size}", i5 > 240 ? "480" : "240");
            }
            return str;
        }
        Pattern compile2 = Pattern.compile("albumcover/\\d+/");
        l.e(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(str).replaceAll(i5 > 300 ? "albumcover/500/" : "albumcover/300/");
        l.e(replaceAll2, "replaceAll(...)");
        return replaceAll2;
    }
}
