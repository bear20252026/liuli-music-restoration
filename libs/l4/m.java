package l4;

import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class m extends h4.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11443e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f11444f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11445g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f11446h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, p pVar, int i5, List list) {
        super(str, true);
        this.f11444f = pVar;
        this.f11445g = i5;
        this.f11446h = list;
    }

    @Override // h4.a
    public final long a() {
        switch (this.f11443e) {
            case 0:
                A a5 = this.f11444f.f11476y;
                List list = this.f11446h;
                a5.getClass();
                C3.l.f(list, "responseHeaders");
                try {
                    this.f11444f.f11462L.j(this.f11445g, 9);
                    synchronized (this.f11444f) {
                        this.f11444f.f11464N.remove(Integer.valueOf(this.f11445g));
                    }
                    return -1L;
                } catch (IOException unused) {
                    return -1L;
                }
            default:
                A a6 = this.f11444f.f11476y;
                List list2 = this.f11446h;
                a6.getClass();
                C3.l.f(list2, "requestHeaders");
                try {
                    this.f11444f.f11462L.j(this.f11445g, 9);
                    synchronized (this.f11444f) {
                        this.f11444f.f11464N.remove(Integer.valueOf(this.f11445g));
                    }
                    return -1L;
                } catch (IOException unused2) {
                    return -1L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, p pVar, int i5, List list, boolean z4) {
        super(str, true);
        this.f11444f = pVar;
        this.f11445g = i5;
        this.f11446h = list;
    }
}
