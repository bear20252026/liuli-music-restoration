/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】E2.a
 */
package E2;

import D1.h0;
import android.content.res.AssetManager;
import android.os.Build;
import com.liuli.music.data.RecommendEngine;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f1978a;

    /* renamed from: b, reason: collision with root package name */
    public final d f1979b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f1980c;

    /* renamed from: d, reason: collision with root package name */
    public final File f1981d;

    /* renamed from: e, reason: collision with root package name */
    public final String f1982e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f1983f = false;

    /* renamed from: g, reason: collision with root package name */
    public b[] f1984g;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f1985h;

    public a(AssetManager assetManager, Executor executor, d dVar, String str, File file) {
        this.f1978a = executor;
        this.f1979b = dVar;
        this.f1982e = str;
        this.f1981d = file;
        int i5 = Build.VERSION.SDK_INT;
        byte[] bArr = null;
        if (i5 <= 34) {
            switch (i5) {
                case 26:
                    bArr = e.f2002g;
                    break;
                case 27:
                    bArr = e.f2001f;
                    break;
                case 28:
                case 29:
                case RecommendEngine.TARGET /* 30 */:
                    bArr = e.f2000e;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    bArr = e.f1999d;
                    break;
            }
        }
        this.f1980c = bArr;
    }

    public final FileInputStream a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e5) {
            String message = e5.getMessage();
            if (message != null && message.contains("compressed")) {
                this.f1979b.x();
            }
            return null;
        }
    }

    public final void b(int i5, Serializable serializable) {
        this.f1978a.execute(new h0(this, i5, serializable, 1));
    }
}
