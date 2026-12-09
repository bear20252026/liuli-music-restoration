/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】UI 组件/辅助类（推断）
 * 【原始类名】com.liuli.music.data.source.MusicSource
 */
package com.liuli.music.data.source;

import com.liuli.music.data.Quality;
import com.liuli.music.data.Song;
import com.liuli.music.data.Source;
import s3.InterfaceC1488d;

/* loaded from: classes.dex */
public interface MusicSource {

    /* loaded from: classes.dex */
    public static final class DefaultImpls {
        public static Object cover(MusicSource musicSource, Song song, InterfaceC1488d interfaceC1488d) {
            return song.getCoverUrl();
        }
    }

    Object cover(Song song, InterfaceC1488d interfaceC1488d);

    String extractPlaylistId(String str, String str2);

    Source getSource();

    Object lyric(Song song, InterfaceC1488d interfaceC1488d);

    boolean owns(String str);

    Object playlist(String str, InterfaceC1488d interfaceC1488d);

    Object resolveUrl(Song song, Quality quality, InterfaceC1488d interfaceC1488d);

    Object search(String str, int i5, int i6, InterfaceC1488d interfaceC1488d);
}
