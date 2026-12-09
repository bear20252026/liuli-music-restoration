package N2;

import G1.A;
import java.io.IOException;
import java.util.ArrayList;
import r4.y;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f5981a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f5982b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f5983c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f5984d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5985e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f5986f;

    /* renamed from: g, reason: collision with root package name */
    public A f5987g;

    /* renamed from: h, reason: collision with root package name */
    public int f5988h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ g f5989i;

    public c(g gVar, String str) {
        this.f5989i = gVar;
        this.f5981a = str;
        gVar.getClass();
        this.f5982b = new long[2];
        gVar.getClass();
        this.f5983c = new ArrayList(2);
        gVar.getClass();
        this.f5984d = new ArrayList(2);
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        gVar.getClass();
        for (int i5 = 0; i5 < 2; i5++) {
            sb.append(i5);
            this.f5983c.add(this.f5989i.f5999n.d(sb.toString()));
            sb.append(".tmp");
            this.f5984d.add(this.f5989i.f5999n.d(sb.toString()));
            sb.setLength(length);
        }
    }

    public final d a() {
        if (!this.f5985e || this.f5987g != null || this.f5986f) {
            return null;
        }
        ArrayList arrayList = this.f5983c;
        int size = arrayList.size();
        int i5 = 0;
        while (true) {
            g gVar = this.f5989i;
            if (i5 >= size) {
                this.f5988h++;
                return new d(gVar, this);
            }
            if (!gVar.f5998C.f((y) arrayList.get(i5))) {
                try {
                    gVar.A(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i5++;
        }
    }
}
