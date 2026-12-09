package z3;

import C3.l;
import java.io.File;

/* renamed from: z3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1928b extends AbstractC1927a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f18332b;

    /* renamed from: c, reason: collision with root package name */
    public File[] f18333c;

    /* renamed from: d, reason: collision with root package name */
    public int f18334d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f18335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f18336f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1928b(e eVar, File file) {
        super(file);
        l.f(file, "rootDir");
        this.f18336f = eVar;
    }

    @Override // z3.f
    public final File a() {
        boolean z4 = this.f18335e;
        File file = this.f18344a;
        e eVar = this.f18336f;
        if (!z4 && this.f18333c == null) {
            eVar.f18343q.getClass();
            File[] listFiles = file.listFiles();
            this.f18333c = listFiles;
            if (listFiles == null) {
                eVar.f18343q.getClass();
                this.f18335e = true;
            }
        }
        File[] fileArr = this.f18333c;
        if (fileArr != null) {
            int i5 = this.f18334d;
            l.c(fileArr);
            if (i5 < fileArr.length) {
                File[] fileArr2 = this.f18333c;
                l.c(fileArr2);
                int i6 = this.f18334d;
                this.f18334d = i6 + 1;
                return fileArr2[i6];
            }
        }
        if (this.f18332b) {
            eVar.f18343q.getClass();
            return null;
        }
        this.f18332b = true;
        return file;
    }
}
