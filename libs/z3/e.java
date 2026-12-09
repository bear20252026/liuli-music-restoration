package z3;

import C3.l;
import J3.j;
import java.io.File;
import java.util.ArrayDeque;
import p3.AbstractC1294b;

/* loaded from: classes.dex */
public final class e extends AbstractC1294b {

    /* renamed from: p, reason: collision with root package name */
    public final ArrayDeque f18342p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ j f18343q;

    public e(j jVar) {
        this.f18343q = jVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f18342p = arrayDeque;
        if (((File) jVar.f3409b).isDirectory()) {
            arrayDeque.push(b((File) jVar.f3409b));
        } else {
            if (!((File) jVar.f3409b).isFile()) {
                this.f13632n = 2;
                return;
            }
            File file = (File) jVar.f3409b;
            l.f(file, "rootFile");
            arrayDeque.push(new f(file));
        }
    }

    @Override // p3.AbstractC1294b
    public final void a() {
        File file;
        File a5;
        while (true) {
            ArrayDeque arrayDeque = this.f18342p;
            f fVar = (f) arrayDeque.peek();
            if (fVar != null) {
                a5 = fVar.a();
                if (a5 != null) {
                    if (a5.equals(fVar.f18344a) || !a5.isDirectory()) {
                        break;
                    }
                    int size = arrayDeque.size();
                    this.f18343q.getClass();
                    if (size >= Integer.MAX_VALUE) {
                        break;
                    } else {
                        arrayDeque.push(b(a5));
                    }
                } else {
                    arrayDeque.pop();
                }
            } else {
                file = null;
                break;
            }
        }
        file = a5;
        if (file == null) {
            this.f13632n = 2;
        } else {
            this.f13633o = file;
            this.f13632n = 1;
        }
    }

    public final AbstractC1927a b(File file) {
        int ordinal = ((g) this.f18343q.f3410c).ordinal();
        if (ordinal == 0) {
            return new C1930d(this, file);
        }
        if (ordinal == 1) {
            return new C1928b(this, file);
        }
        throw new RuntimeException();
    }
}
