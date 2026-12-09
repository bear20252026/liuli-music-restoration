/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】网易云 weapi 参数加密
 * 【原始类名】com.liuli.music.data.source.Weapi
 */
package com.liuli.music.data.source;

import C3.l;
import F3.e;
import H3.c;
import K3.o;
import android.util.Base64;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import o3.j;
import p3.AbstractC1287A;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public final class Weapi {
    public static final int $stable = 0;
    private static final String CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    public static final Weapi INSTANCE = new Weapi();
    private static final String IV = "0102030405060708";
    private static final String MODULUS = "00e0b509f6259df8642dbc35662901477df22677ec152b5ff68ace615bb7b725152b3ab17a876aea8a5aa76d2e417629ec4ee341f56135fccf695280104e0312ecbda92557c93870114af6c9d05c4f7f0c3685b7a46bee255932575cce10b424d813cfe4875d3e82047b97ddef52741d546b8e289dc6935b3ece0462db0a22b8e7";
    private static final String PRESET_KEY = "0CoJUm6Qyw8W8jud";
    private static final String PUB = "010001";

    private Weapi() {
    }

    private final String aes(String str, String str2) {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        Charset charset = K3.a.f4666a;
        byte[] bytes = str2.getBytes(charset);
        l.e(bytes, "getBytes(...)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
        byte[] bytes2 = IV.getBytes(charset);
        l.e(bytes2, "getBytes(...)");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bytes2));
        byte[] bytes3 = str.getBytes(charset);
        l.e(bytes3, "getBytes(...)");
        String encodeToString = Base64.encodeToString(cipher.doFinal(bytes3), 2);
        l.e(encodeToString, "encodeToString(...)");
        return encodeToString;
    }

    private final String rsa(String str) {
        byte[] bytes = str.getBytes(K3.a.f4666a);
        l.e(bytes, "getBytes(...)");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        int i5 = 0;
        for (byte b5 : bytes) {
            i5++;
            if (i5 > 1) {
                sb.append((CharSequence) "");
            }
            sb.append(rsa$lambda$0(Byte.valueOf(b5).byteValue()));
        }
        sb.append((CharSequence) "");
        String sb2 = sb.toString();
        l.e(sb2, "toString(...)");
        String bigInteger = new BigInteger(sb2, 16).modPow(new BigInteger(PUB, 16), new BigInteger(MODULUS, 16)).toString(16);
        l.e(bigInteger, "toString(...)");
        return o.z0(256, bigInteger);
    }

    private static final CharSequence rsa$lambda$0(byte b5) {
        return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b5)}, 1));
    }

    public final Map<String, String> encrypt(String str) {
        l.f(str, "json");
        H3.b bVar = new H3.b(1, 16, 1);
        ArrayList arrayList = new ArrayList(AbstractC1308p.c0(bVar, 10));
        Iterator it = bVar.iterator();
        while (((c) it).f3029p) {
            ((AbstractC1287A) it).a();
            e.f2497n.getClass();
            arrayList.add(Character.valueOf(CHARS.charAt(e.f2498o.c(62))));
        }
        String s02 = AbstractC1306n.s0(arrayList, "", null, null, null, 62);
        j jVar = new j("params", aes(aes(str, PRESET_KEY), s02));
        StringBuilder reverse = new StringBuilder((CharSequence) s02).reverse();
        l.e(reverse, "reverse(...)");
        return AbstractC1288B.H(jVar, new j("encSecKey", rsa(reverse.toString())));
    }
}
