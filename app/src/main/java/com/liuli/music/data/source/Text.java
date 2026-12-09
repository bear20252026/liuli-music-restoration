/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.Text
 */
package com.liuli.music.data.source;

import C3.l;
import K3.h;
import K3.i;
import K3.j;
import K3.m;
import K3.o;
import K3.v;
import L2.CookieProvider;
import android.util.Base64;
import e3.d;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class Text {
    public static final Text INSTANCE = new Text();
    private static final m tag = new m("<[^>]+>");
    private static final m numEntity = new m("&#(\\d+);");
    private static final m hexEntity = new m("&#x([0-9a-fA-F]+);");
    public static final int $stable = 8;

    private Text() {
    }

    public static final CharSequence clean$lambda$1(h hVar) {
        l.f(hVar, "m");
        Integer i02 = v.i0((String) ((j) hVar).a().get(1));
        if (i02 == null) {
            return "";
        }
        char[] chars = Character.toChars(i02.intValue());
        l.e(chars, "toChars(...)");
        return new String(chars);
    }

    public static final CharSequence clean$lambda$3(h hVar) {
        l.f(hVar, "m");
        Integer h02 = v.h0(16, (String) ((j) hVar).a().get(1));
        if (h02 == null) {
            return "";
        }
        char[] chars = Character.toChars(h02.intValue());
        l.e(chars, "toChars(...)");
        return new String(chars);
    }

    private static final CharSequence md5$lambda$4(byte b5) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b5)}, 1));
    }

    public final String b64decode(String str) {
        Object J4;
        if (str == null || o.u0(str)) {
            return null;
        }
        try {
            byte[] decode = Base64.decode(str, 0);
            l.e(decode, "decode(...)");
            J4 = new String(decode, K3.a.f4666a);
        } catch (Throwable th) {
            J4 = d.J(th);
        }
        return (String) (J4 instanceof o3.l ? null : J4);
    }

    public final String clean(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        m mVar = tag;
        mVar.getClass();
        String replaceAll = mVar.f4697n.matcher(str).replaceAll("");
        l.e(replaceAll, "replaceAll(...)");
        return o.N0(v.e0(v.e0(v.e0(v.e0(v.e0(v.e0(v.e0(hexEntity.d(numEntity.d(replaceAll, new CookieProvider(13)), new CookieProvider(14)), "&nbsp;", " "), "&amp;", "&"), "&quot;", "\""), "&apos;", "'"), "&#39;", "'"), "&lt;", "<"), "&gt;", ">")).toString();
    }

    public final String enc(String str) {
        l.f(str, "s");
        String encode = URLEncoder.encode(str, "UTF-8");
        l.e(encode, "encode(...)");
        return encode;
    }

    public final String extOf(String str) {
        l.f(str, "url");
        String J02 = o.J0(str, '?');
        String lowerCase = o.I0(o.I0(J02, '/', J02), '.', "").toLowerCase(Locale.ROOT);
        l.e(lowerCase, "toLowerCase(...)");
        int length = lowerCase.length();
        if (2 > length || length >= 5) {
            lowerCase = null;
        }
        return lowerCase == null ? "" : lowerCase;
    }

    public final String firstRegex(String str, String... strArr) {
        l.f(str, "text");
        l.f(strArr, "patterns");
        for (String str2 : strArr) {
            l.f(str2, "pattern");
            Pattern compile = Pattern.compile(str2);
            l.e(compile, "compile(...)");
            Matcher matcher = compile.matcher(str);
            l.e(matcher, "matcher(...)");
            j f5 = m4.l.f(matcher, 0, str);
            if (f5 != null) {
                return (String) ((i) f5.a()).get(1);
            }
        }
        return null;
    }

    public final String md5(String str) {
        l.f(str, "s");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = str.getBytes(K3.a.f4666a);
        l.e(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        l.e(digest, "digest(...)");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i5 = 0;
        for (byte b5 : digest) {
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append(md5$lambda$4(Byte.valueOf(b5).byteValue()));
        }
        sb.append((CharSequence) "");
        String sb2 = sb.toString();
        l.e(sb2, "toString(...)");
        return sb2;
    }

    public final String normTitle(String str) {
        l.f(str, "s");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        l.e(lowerCase, "toLowerCase(...)");
        Pattern compile = Pattern.compile("[(（\\[【].*?[)）\\]】]");
        l.e(compile, "compile(...)");
        String replaceAll = compile.matcher(lowerCase).replaceAll("");
        l.e(replaceAll, "replaceAll(...)");
        Pattern compile2 = Pattern.compile("[\\s\\p{Punct}·・，。！？、]");
        l.e(compile2, "compile(...)");
        String replaceAll2 = compile2.matcher(replaceAll).replaceAll("");
        l.e(replaceAll2, "replaceAll(...)");
        return replaceAll2;
    }
}
