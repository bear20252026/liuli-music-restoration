/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.StyleDef
 */
package com.liuli.music.data;

import B1.s;
import C3.l;

/* loaded from: classes.dex */
public final class StyleDef {
    public static final int $stable = 0;
    private final String cat;
    private final int cover;
    private final String id;
    private final String name;
    private final String slogan;

    public StyleDef(String str, String str2, String str3, String str4, int i5) {
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str3, "slogan");
        l.f(str4, "cat");
        this.id = str;
        this.name = str2;
        this.slogan = str3;
        this.cat = str4;
        this.cover = i5;
    }

    public static /* synthetic */ StyleDef copy$default(StyleDef styleDef, String str, String str2, String str3, String str4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = styleDef.id;
        }
        if ((i6 & 2) != 0) {
            str2 = styleDef.name;
        }
        String str5 = str2;
        if ((i6 & 4) != 0) {
            str3 = styleDef.slogan;
        }
        String str6 = str3;
        if ((i6 & 8) != 0) {
            str4 = styleDef.cat;
        }
        String str7 = str4;
        if ((i6 & 16) != 0) {
            i5 = styleDef.cover;
        }
        return styleDef.copy(str, str5, str6, str7, i5);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.slogan;
    }

    public final String component4() {
        return this.cat;
    }

    public final int component5() {
        return this.cover;
    }

    public final StyleDef copy(String str, String str2, String str3, String str4, int i5) {
        l.f(str, "id");
        l.f(str2, "name");
        l.f(str3, "slogan");
        l.f(str4, "cat");
        return new StyleDef(str, str2, str3, str4, i5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StyleDef)) {
            return false;
        }
        StyleDef styleDef = (StyleDef) obj;
        return l.a(this.id, styleDef.id) && l.a(this.name, styleDef.name) && l.a(this.slogan, styleDef.slogan) && l.a(this.cat, styleDef.cat) && this.cover == styleDef.cover;
    }

    public final String getCat() {
        return this.cat;
    }

    public final int getCover() {
        return this.cover;
    }

    public final String getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getSlogan() {
        return this.slogan;
    }

    public int hashCode() {
        return Integer.hashCode(this.cover) + s.a(s.a(s.a(this.id.hashCode() * 31, 31, this.name), 31, this.slogan), 31, this.cat);
    }

    public String toString() {
        return "StyleDef(id=" + this.id + ", name=" + this.name + ", slogan=" + this.slogan + ", cat=" + this.cat + ", cover=" + this.cover + ")";
    }
}
