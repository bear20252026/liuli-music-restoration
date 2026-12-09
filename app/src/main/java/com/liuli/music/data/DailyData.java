/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.DailyData
 */
package com.liuli.music.data;

import B1.s;
import C3.l;
import a4.C0483c;
import a4.S;
import a4.b0;
import f1.AbstractC0703a;
import java.util.List;

@W3.e
/* loaded from: classes.dex */
public final class DailyData {
    private final String basedOn;
    private final String date;
    private final List<Song> songs;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final W3.a[] $childSerializers = {null, new C0483c(Song$$serializer.INSTANCE), null};

    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public final W3.a serializer() {
            return DailyData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C3.g gVar) {
            this();
        }
    }

    public /* synthetic */ DailyData(int i5, String str, List list, String str2, b0 b0Var) {
        if (7 != (i5 & 7)) {
            S.g(i5, 7, DailyData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.date = str;
        this.songs = list;
        this.basedOn = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyData copy$default(DailyData dailyData, String str, List list, String str2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = dailyData.date;
        }
        if ((i5 & 2) != 0) {
            list = dailyData.songs;
        }
        if ((i5 & 4) != 0) {
            str2 = dailyData.basedOn;
        }
        return dailyData.copy(str, list, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(DailyData dailyData, Z3.b bVar, Y3.g gVar) {
        W3.a[] aVarArr = $childSerializers;
        J2.a aVar = (J2.a) bVar;
        aVar.Z(gVar, 0, dailyData.date);
        aVar.Y(gVar, 1, aVarArr[1], dailyData.songs);
        aVar.Z(gVar, 2, dailyData.basedOn);
    }

    public final String component1() {
        return this.date;
    }

    public final List<Song> component2() {
        return this.songs;
    }

    public final String component3() {
        return this.basedOn;
    }

    public final DailyData copy(String str, List<Song> list, String str2) {
        l.f(str, "date");
        l.f(list, "songs");
        l.f(str2, "basedOn");
        return new DailyData(str, list, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DailyData)) {
            return false;
        }
        DailyData dailyData = (DailyData) obj;
        return l.a(this.date, dailyData.date) && l.a(this.songs, dailyData.songs) && l.a(this.basedOn, dailyData.basedOn);
    }

    public final String getBasedOn() {
        return this.basedOn;
    }

    public final String getDate() {
        return this.date;
    }

    public final List<Song> getSongs() {
        return this.songs;
    }

    public int hashCode() {
        return this.basedOn.hashCode() + AbstractC0703a.c(this.date.hashCode() * 31, 31, this.songs);
    }

    public String toString() {
        String str = this.date;
        List<Song> list = this.songs;
        String str2 = this.basedOn;
        StringBuilder sb = new StringBuilder("DailyData(date=");
        sb.append(str);
        sb.append(", songs=");
        sb.append(list);
        sb.append(", basedOn=");
        return s.l(sb, str2, ")");
    }

    public DailyData(String str, List<Song> list, String str2) {
        l.f(str, "date");
        l.f(list, "songs");
        l.f(str2, "basedOn");
        this.date = str;
        this.songs = list;
        this.basedOn = str2;
    }
}
