/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】网易云 weapi 参数加密
 * 【原始类名】com.liuli.music.data.source.Weapi
 * 【Kotlin 改写】手工
 */
package com.liuli.music.data.source

import android.util.Base64
import F3.e
import java.math.BigInteger
import javax.crypto.Cipher
import javax.crypto.spec.IvParameterSpec
import javax.crypto.spec.SecretKeySpec

/**
 * 网易云音乐 weapi 加密工具（原 `Weapi`，Kotlin `object` 单例）。
 *
 * 算法严格按反编译代码还原，常量原样保留：
 * 1. 生成 16 位随机字符串作为二次 AES 密钥（字符集 [CHARS]，随机源 `F3.e.f2498o.c(62)`）；
 * 2. `params = AES-CBC-PKCS5Padding( AES-CBC-PKCS5Padding(json, PRESET_KEY), randomKey )`，Base64(NO_WRAP)；
 * 3. `encSecKey = RSA( randomKey.reversed() )`，hex 后 modPow，结果补零到 256 位 hex。
 */
object Weapi {

    private const val CHARS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"
    private const val IV = "0102030405060708"
    private const val MODULUS =
        "00e0b509f6259df8642dbc35662901477df22677ec152b5ff68ace615bb7b725152b3ab17a876aea8a5aa76d2e417629ec4ee341f56135fccf695280104e0312ecbda92557c93870114af6c9d05c4f7f0c3685b7a46bee255932575cce10b424d813cfe4875d3e82047b97ddef52741d546b8e289dc6935b3ece0462db0a22b8e7"
    private const val PRESET_KEY = "0CoJUm6Qyw8W8jud"
    private const val PUB = "010001"

    /** AES/CBC/PKCS5Padding 加密，输出 Base64（NO_WRAP）。 */
    private fun aes(str: String, key: String): String {
        val cipher = Cipher.getInstance("AES/CBC/PKCS5Padding")
        val keyBytes = key.toByteArray(Charsets.UTF_8)
        val ivBytes = IV.toByteArray(Charsets.UTF_8)
        cipher.init(Cipher.ENCRYPT_MODE, SecretKeySpec(keyBytes, "AES"), IvParameterSpec(ivBytes))
        val encrypted = cipher.doFinal(str.toByteArray(Charsets.UTF_8))
        return Base64.encodeToString(encrypted, Base64.NO_WRAP)
    }

    /** RSA 加密：明文字节转 hex → modPow(PUB, MODULUS) → 小写 hex 补零到 256 字符。 */
    private fun rsa(str: String): String {
        val hex = str.toByteArray(Charsets.UTF_8).joinToString("") { "%02x".format(it) }
        val cipherHex = BigInteger(hex, 16)
            .modPow(BigInteger(PUB, 16), BigInteger(MODULUS, 16))
            .toString(16)
        return cipherHex.padStart(256, '0')
    }

    /** 加密 weapi 请求体 JSON，返回 `params` / `encSecKey` 两个表单字段。 */
    fun encrypt(json: String): Map<String, String> {
        // 原实现：new H3.b(1, 16, 1) 迭代 16 次，每次取 CHARS[随机数 % 62]
        val randomKey = buildString {
            repeat(16) {
                append(CHARS[e.f2498o.c(62)])
            }
        }
        val params = aes(aes(json, PRESET_KEY), randomKey)
        val encSecKey = rsa(randomKey.reversed())
        return mapOf(
            "params" to params,
            "encSecKey" to encSecKey,
        )
    }
}
