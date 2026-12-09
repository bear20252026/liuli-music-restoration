/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】下载队列：任务调度、进度、落盘与状态恢复
 * 【判断依据】界面文案 "琉璃音乐" "/琉璃音乐" "无法在音乐目录创建文件"
 * 【原始类名】com.liuli.music.data.DownloadRepo
 */
package com.liuli.music.data;

import C3.l;
import K3.o;
import N3.AbstractC0419y;
import N3.G;
import N3.InterfaceC0417w;
import N3.Y;
import Q3.AbstractC0448i;
import Q3.B;
import Q3.Q;
import Q3.T;
import Q3.z;
import a4.ShareCardBuilder;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import com.liuli.music.data.source.SourceManager;
import e4.x;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import p3.AbstractC1291E;
import p3.AbstractC1306n;
import p3.AbstractC1308p;
import p3.C1314v;

/* loaded from: classes.dex */
public final class DownloadRepo {
    public static final int $stable = 8;
    private final z _tasks;
    private final x client;
    private final Context context;
    private final ConcurrentHashMap<String, Y> jobs;
    private final LibraryRepo library;
    private final InterfaceC0417w scope;
    private final V3.e semaphore;
    private final SettingsRepo settings;
    private final SourceManager sources;
    private final Q tasks;

    /* loaded from: classes.dex */
    public static final class Output {
        private final B3.a abort;
        private final B3.a finish;
        private final OutputStream stream;
        private final Uri uri;

        public Output(Uri uri, OutputStream outputStream, B3.a aVar, B3.a aVar2) {
            l.f(uri, "uri");
            l.f(outputStream, "stream");
            l.f(aVar, "finish");
            l.f(aVar2, "abort");
            this.uri = uri;
            this.stream = outputStream;
            this.finish = aVar;
            this.abort = aVar2;
        }

        public final B3.a getAbort() {
            return this.abort;
        }

        public final B3.a getFinish() {
            return this.finish;
        }

        public final OutputStream getStream() {
            return this.stream;
        }

        public final Uri getUri() {
            return this.uri;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [V3.h, V3.e] */
    public DownloadRepo(Context context, x xVar, SourceManager sourceManager, LibraryRepo libraryRepo, SettingsRepo settingsRepo, InterfaceC0417w interfaceC0417w) {
        l.f(context, "context");
        l.f(xVar, "client");
        l.f(sourceManager, "sources");
        l.f(libraryRepo, "library");
        l.f(settingsRepo, "settings");
        l.f(interfaceC0417w, "scope");
        this.context = context;
        this.client = xVar;
        this.sources = sourceManager;
        this.library = libraryRepo;
        this.settings = settingsRepo;
        this.scope = interfaceC0417w;
        T b5 = AbstractC0448i.b(C1314v.f13647n);
        this._tasks = b5;
        this.tasks = new B(b5);
        int i5 = V3.j.f7509a;
        this.semaphore = new V3.h(2, 0);
        this.jobs = new ConcurrentHashMap<>();
    }

    private final void deleteFile(String str) {
        try {
            Uri parse = Uri.parse(str);
            if (l.a(parse.getScheme(), "content")) {
                this.context.getContentResolver().delete(parse, null, null);
            } else {
                String path = parse.getPath();
                if (path != null) {
                    new File(path).delete();
                }
            }
        } catch (Throwable th) {
            e3.d.J(th);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String mimeOf(java.lang.String r2) {
        /*
            r1 = this;
            int r0 = r2.hashCode()
            switch(r0) {
                case 96323: goto L35;
                case 106458: goto L2c;
                case 109967: goto L20;
                case 117484: goto L14;
                case 3145576: goto L8;
                default: goto L7;
            }
        L7:
            goto L3d
        L8:
            java.lang.String r0 = "flac"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L11
            goto L3d
        L11:
            java.lang.String r2 = "audio/flac"
            goto L42
        L14:
            java.lang.String r0 = "wav"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L1d
            goto L3d
        L1d:
            java.lang.String r2 = "audio/wav"
            goto L42
        L20:
            java.lang.String r0 = "ogg"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L29
            goto L3d
        L29:
            java.lang.String r2 = "audio/ogg"
            goto L42
        L2c:
            java.lang.String r0 = "m4a"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L40
            goto L3d
        L35:
            java.lang.String r0 = "aac"
            boolean r2 = r2.equals(r0)
            if (r2 != 0) goto L40
        L3d:
            java.lang.String r2 = "audio/mpeg"
            goto L42
        L40:
            java.lang.String r2 = "audio/mp4"
        L42:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.DownloadRepo.mimeOf(java.lang.String):java.lang.String");
    }

    private final Output openOutput(String str, String str2) {
        if (Build.VERSION.SDK_INT < 29) {
            File file = new File(this.context.getExternalFilesDir(Environment.DIRECTORY_MUSIC), "琉璃音乐");
            file.mkdirs();
            File file2 = new File(file, str);
            Uri fromFile = Uri.fromFile(file2);
            l.e(fromFile, "fromFile(...)");
            return new Output(fromFile, new FileOutputStream(file2), new c(2), new L2.j(4, file2));
        }
        ContentResolver contentResolver = this.context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        contentValues.put("relative_path", Environment.DIRECTORY_MUSIC + "/琉璃音乐");
        contentValues.put("is_pending", (Integer) 1);
        Uri insert = contentResolver.insert(MediaStore.Audio.Media.getContentUri("external_primary"), contentValues);
        if (insert == null) {
            throw new IOException("无法在音乐目录创建文件");
        }
        OutputStream openOutputStream = contentResolver.openOutputStream(insert);
        if (openOutputStream != null) {
            return new Output(insert, openOutputStream, new ShareCardBuilder(contentResolver, 3, insert), new f(this, contentResolver, insert, 0));
        }
        throw new IOException("无法写入文件");
    }

    public static final o3.z openOutput$lambda$18(ContentResolver contentResolver, Uri uri) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_pending", (Integer) 0);
        contentResolver.update(uri, contentValues, null, null);
        return o3.z.f13166a;
    }

    public static final o3.z openOutput$lambda$20(DownloadRepo downloadRepo, ContentResolver contentResolver, Uri uri) {
        try {
            contentResolver.delete(uri, null, null);
        } catch (Throwable th) {
            e3.d.J(th);
        }
        return o3.z.f13166a;
    }

    public static final o3.z openOutput$lambda$23(File file) {
        file.delete();
        return o3.z.f13166a;
    }

    private final String pickExt(String str, String str2, String str3, Quality quality) {
        String str4;
        String str5;
        if (str2 != null) {
            str4 = str2.toLowerCase(Locale.ROOT);
            l.e(str4, "toLowerCase(...)");
        } else {
            str4 = "";
        }
        String str6 = "flac";
        if (!o.l0(str4, "flac")) {
            String str7 = "mp3";
            if (!o.l0(str4, "mpeg") && !o.l0(str4, "mp3")) {
                str7 = "m4a";
                if (!o.l0(str4, "mp4") && !o.l0(str4, "m4a") && !o.l0(str4, "aac")) {
                    str6 = "ogg";
                    if (!o.l0(str4, "ogg")) {
                        str6 = "wav";
                        if (!o.l0(str4, "wav")) {
                            str6 = null;
                        }
                    }
                }
            }
            str6 = str7;
        }
        Set A4 = AbstractC1291E.A("mp3", "flac", "m4a", "ogg", "wav", "ape", "aac");
        if (str6 != null) {
            return str6;
        }
        if (str != null) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            l.e(lowerCase, "toLowerCase(...)");
            if (!A4.contains(lowerCase)) {
                lowerCase = null;
            }
            str5 = lowerCase;
        } else {
            str5 = null;
        }
        if (str5 != null) {
            return str5;
        }
        String lowerCase2 = o.I0(o.J0(str3, '?'), '.', "").toLowerCase(Locale.ROOT);
        l.e(lowerCase2, "toLowerCase(...)");
        String str8 = A4.contains(lowerCase2) ? lowerCase2 : null;
        return str8 == null ? quality.getDefaultExt() : str8;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(6:5|6|(1:(1:(23:10|11|12|13|14|15|16|17|18|(1:20)|21|22|23|(2:25|(9:27|28|(1:30)(1:40)|(1:32)(1:39)|33|34|35|36|37))|41|28|(0)(0)|(0)(0)|33|34|35|36|37)(2:75|76))(4:77|78|79|80))(4:205|206|207|(1:209)(1:210))|81|82|(2:84|(9:86|(2:89|87)|90|91|(1:93)|94|95|96|(2:98|(15:100|(1:102)|103|104|105|106|107|108|(2:109|(8:111|112|113|114|115|116|(2:124|125)(3:120|121|122)|123)(1:141))|142|143|144|145|146|(13:149|150|151|152|153|154|155|156|157|158|159|160|(1:162)(20:163|14|15|16|17|18|(0)|21|22|23|(0)|41|28|(0)(0)|(0)(0)|33|34|35|36|37))(12:148|23|(0)|41|28|(0)(0)|(0)(0)|33|34|35|36|37))(2:194|195))(2:196|197))(2:199|200))(2:201|202)))|214|6|(0)(0)|81|82|(0)(0)|(6:(0)|(1:131)|(1:48)|(1:53)|(1:186)|(1:136))) */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0101, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0102, code lost:
    
        r6 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03d7 A[Catch: Exception -> 0x0101, TryCatch #20 {Exception -> 0x0101, blocks: (B:35:0x0385, B:82:0x00c2, B:84:0x00c7, B:86:0x00cd, B:87:0x00e5, B:89:0x00eb, B:91:0x0105, B:93:0x010d, B:94:0x0114, B:199:0x03cf, B:200:0x03d6, B:201:0x03d7, B:202:0x03de), top: B:81:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02da A[Catch: all -> 0x0196, TryCatch #13 {all -> 0x0196, blocks: (B:23:0x02d2, B:25:0x02da, B:28:0x02ef, B:30:0x030c, B:32:0x0317, B:33:0x0320, B:41:0x02eb, B:96:0x0122, B:98:0x0128, B:100:0x012c, B:102:0x018e, B:103:0x019b, B:189:0x03a3, B:190:0x03a6, B:194:0x03a7, B:195:0x03ae, B:196:0x03af, B:197:0x03c7, B:185:0x03a0), top: B:95:0x0122, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x030c A[Catch: all -> 0x0196, TryCatch #13 {all -> 0x0196, blocks: (B:23:0x02d2, B:25:0x02da, B:28:0x02ef, B:30:0x030c, B:32:0x0317, B:33:0x0320, B:41:0x02eb, B:96:0x0122, B:98:0x0128, B:100:0x012c, B:102:0x018e, B:103:0x019b, B:189:0x03a3, B:190:0x03a6, B:194:0x03a7, B:195:0x03ae, B:196:0x03af, B:197:0x03c7, B:185:0x03a0), top: B:95:0x0122, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0317 A[Catch: all -> 0x0196, TryCatch #13 {all -> 0x0196, blocks: (B:23:0x02d2, B:25:0x02da, B:28:0x02ef, B:30:0x030c, B:32:0x0317, B:33:0x0320, B:41:0x02eb, B:96:0x0122, B:98:0x0128, B:100:0x012c, B:102:0x018e, B:103:0x019b, B:189:0x03a3, B:190:0x03a6, B:194:0x03a7, B:195:0x03ae, B:196:0x03af, B:197:0x03c7, B:185:0x03a0), top: B:95:0x0122, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c7 A[Catch: Exception -> 0x0101, TryCatch #20 {Exception -> 0x0101, blocks: (B:35:0x0385, B:82:0x00c2, B:84:0x00c7, B:86:0x00cd, B:87:0x00e5, B:89:0x00eb, B:91:0x0105, B:93:0x010d, B:94:0x0114, B:199:0x03cf, B:200:0x03d6, B:201:0x03d7, B:202:0x03de), top: B:81:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r5v1, types: [C3.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v24, types: [C3.w] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v32, types: [C3.w] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v4, types: [C3.w] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r8v0, types: [C3.v, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object run(com.liuli.music.data.DownloadTask r37, s3.InterfaceC1488d r38) {
        /*
            Method dump skipped, instructions count: 1052
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liuli.music.data.DownloadRepo.run(com.liuli.music.data.DownloadTask, s3.d):java.lang.Object");
    }

    private final String sanitize(String str) {
        Pattern compile = Pattern.compile("[\\\\/:*?\"<>|]");
        l.e(compile, "compile(...)");
        l.f(str, "input");
        String replaceAll = compile.matcher(str).replaceAll("_");
        l.e(replaceAll, "replaceAll(...)");
        return o.M0(120, replaceAll);
    }

    private final void set(DownloadTask downloadTask) {
        T t4;
        Object value;
        ArrayList arrayList;
        z zVar = this._tasks;
        do {
            t4 = (T) zVar;
            value = t4.getValue();
            List<DownloadTask> list = (List) value;
            arrayList = new ArrayList(AbstractC1308p.c0(list, 10));
            for (DownloadTask downloadTask2 : list) {
                if (l.a(downloadTask2.getId(), downloadTask.getId())) {
                    downloadTask2 = downloadTask;
                }
                arrayList.add(downloadTask2);
            }
        } while (!t4.k(value, arrayList));
    }

    private final void start(DownloadTask downloadTask) {
        ConcurrentHashMap<String, Y> concurrentHashMap = this.jobs;
        String id = downloadTask.getId();
        InterfaceC0417w interfaceC0417w = this.scope;
        U3.e eVar = G.f6020a;
        concurrentHashMap.put(id, AbstractC0419y.s(interfaceC0417w, U3.d.f7299p, null, new DownloadRepo$start$1(this, downloadTask, null), 2));
    }

    public final void cancel(String str) {
        T t4;
        Object value;
        ArrayList arrayList;
        l.f(str, "id");
        Y remove = this.jobs.remove(str);
        if (remove != null) {
            remove.c(null);
        }
        z zVar = this._tasks;
        do {
            t4 = (T) zVar;
            value = t4.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                if (!l.a(((DownloadTask) obj).getId(), str)) {
                    arrayList.add(obj);
                }
            }
        } while (!t4.k(value, arrayList));
    }

    public final void clearFinished() {
        T t4;
        Object value;
        ArrayList arrayList;
        z zVar = this._tasks;
        do {
            t4 = (T) zVar;
            value = t4.getValue();
            arrayList = new ArrayList();
            for (Object obj : (List) value) {
                DownloadTask downloadTask = (DownloadTask) obj;
                if (downloadTask.getState() == DlState.QUEUED || downloadTask.getState() == DlState.RUNNING) {
                    arrayList.add(obj);
                }
            }
        } while (!t4.k(value, arrayList));
    }

    public final void delete(DownloadedSong downloadedSong) {
        l.f(downloadedSong, "item");
        deleteFile(downloadedSong.getUri());
        this.library.removeDownload(downloadedSong.getSong().getKey());
    }

    public final int enqueue(List<Song> list, Quality quality) {
        T t4;
        Object value;
        l.f(list, "songs");
        l.f(quality, "quality");
        Iterable iterable = (Iterable) ((T) this._tasks).getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            DownloadTask downloadTask = (DownloadTask) obj;
            if (downloadTask.getState() == DlState.QUEUED || downloadTask.getState() == DlState.RUNNING) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((DownloadTask) it.next()).getSong().getKey());
        }
        HashSet D02 = AbstractC1306n.D0(arrayList2);
        int i5 = 0;
        for (Song song : list) {
            DownloadedSong download = this.library.download(song.getKey());
            if (download == null || download.getQuality().getRank() < quality.getRank()) {
                if (!D02.contains(song.getKey())) {
                    String uuid = UUID.randomUUID().toString();
                    l.e(uuid, "toString(...)");
                    DownloadTask downloadTask2 = new DownloadTask(uuid, song, quality, null, 0.0f, null, null, 120, null);
                    z zVar = this._tasks;
                    do {
                        t4 = (T) zVar;
                        value = t4.getValue();
                    } while (!t4.k(value, AbstractC1306n.y0((List) value, downloadTask2)));
                    start(downloadTask2);
                    i5++;
                }
            }
        }
        return i5;
    }

    public final Q getTasks() {
        return this.tasks;
    }

    public final void retry(String str) {
        Object obj;
        l.f(str, "id");
        Iterator it = ((Iterable) ((T) this._tasks).getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (l.a(((DownloadTask) obj).getId(), str)) {
                    break;
                }
            }
        }
        DownloadTask downloadTask = (DownloadTask) obj;
        if (downloadTask == null) {
            return;
        }
        DownloadTask copy$default = DownloadTask.copy$default(downloadTask, null, null, null, DlState.QUEUED, 0.0f, null, null, 71, null);
        set(copy$default);
        this.sources.invalidate(downloadTask.getSong());
        start(copy$default);
    }
}
