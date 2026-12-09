/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】m3.C1077e1
 */
package m3;

import com.liuli.music.data.PlayerShortcut;
import f1.AbstractC0703a;
import m0.C1025e;

/* renamed from: m3.e1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1077e1 {

    /* renamed from: a, reason: collision with root package name */
    public final PlayerShortcut f12348a;

    /* renamed from: b, reason: collision with root package name */
    public final C1025e f12349b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12350c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12351d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12352e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f12353f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f12354g;

    /* renamed from: h, reason: collision with root package name */
    public final B3.a f12355h;

    public /* synthetic */ C1077e1(PlayerShortcut playerShortcut, C1025e c1025e, String str, String str2, String str3, boolean z4, B3.a aVar, int i5) {
        this(playerShortcut, c1025e, str, str2, str3, (i5 & 32) != 0 ? false : z4, false, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1077e1)) {
            return false;
        }
        C1077e1 c1077e1 = (C1077e1) obj;
        return this.f12348a == c1077e1.f12348a && C3.l.a(this.f12349b, c1077e1.f12349b) && C3.l.a(this.f12350c, c1077e1.f12350c) && C3.l.a(this.f12351d, c1077e1.f12351d) && C3.l.a(this.f12352e, c1077e1.f12352e) && this.f12353f == c1077e1.f12353f && this.f12354g == c1077e1.f12354g && C3.l.a(this.f12355h, c1077e1.f12355h);
    }

    public final int hashCode() {
        return this.f12355h.hashCode() + AbstractC0703a.d(AbstractC0703a.d(B1.s.a(B1.s.a(B1.s.a((this.f12349b.hashCode() + (this.f12348a.hashCode() * 31)) * 31, 31, this.f12350c), 31, this.f12351d), 31, this.f12352e), 31, this.f12353f), 31, this.f12354g);
    }

    public final String toString() {
        return "PlayerToolSpec(shortcut=" + this.f12348a + ", icon=" + this.f12349b + ", shortLabel=" + this.f12350c + ", panelLabel=" + this.f12351d + ", value=" + this.f12352e + ", active=" + this.f12353f + ", isLike=" + this.f12354g + ", action=" + this.f12355h + ")";
    }

    public C1077e1(PlayerShortcut playerShortcut, C1025e c1025e, String str, String str2, String str3, boolean z4, boolean z5, B3.a aVar) {
        C3.l.f(playerShortcut, "shortcut");
        C3.l.f(str, "shortLabel");
        C3.l.f(str3, "value");
        this.f12348a = playerShortcut;
        this.f12349b = c1025e;
        this.f12350c = str;
        this.f12351d = str2;
        this.f12352e = str3;
        this.f12353f = z4;
        this.f12354g = z5;
        this.f12355h = aVar;
    }
}
