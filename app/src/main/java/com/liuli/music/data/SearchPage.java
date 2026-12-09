/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.SearchPage
 */
package com.liuli.music.data;

import C3.l;
import java.util.List;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class SearchPage {
    public static final int $stable = 8;
    private final boolean hasMore;
    private final int page;
    private final List<Song> songs;
    private final int total;

    public SearchPage(List<Song> list, int i5, int i6, boolean z4) {
        l.f(list, "songs");
        this.songs = list;
        this.total = i5;
        this.page = i6;
        this.hasMore = z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchPage copy$default(SearchPage searchPage, List list, int i5, int i6, boolean z4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            list = searchPage.songs;
        }
        if ((i7 & 2) != 0) {
            i5 = searchPage.total;
        }
        if ((i7 & 4) != 0) {
            i6 = searchPage.page;
        }
        if ((i7 & 8) != 0) {
            z4 = searchPage.hasMore;
        }
        return searchPage.copy(list, i5, i6, z4);
    }

    public final List<Song> component1() {
        return this.songs;
    }

    public final int component2() {
        return this.total;
    }

    public final int component3() {
        return this.page;
    }

    public final boolean component4() {
        return this.hasMore;
    }

    public final SearchPage copy(List<Song> list, int i5, int i6, boolean z4) {
        l.f(list, "songs");
        return new SearchPage(list, i5, i6, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchPage)) {
            return false;
        }
        SearchPage searchPage = (SearchPage) obj;
        return l.a(this.songs, searchPage.songs) && this.total == searchPage.total && this.page == searchPage.page && this.hasMore == searchPage.hasMore;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final int getPage() {
        return this.page;
    }

    public final List<Song> getSongs() {
        return this.songs;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Boolean.hashCode(this.hasMore) + AbstractC1254i.a(this.page, AbstractC1254i.a(this.total, this.songs.hashCode() * 31, 31), 31);
    }

    public String toString() {
        return "SearchPage(songs=" + this.songs + ", total=" + this.total + ", page=" + this.page + ", hasMore=" + this.hasMore + ")";
    }
}
