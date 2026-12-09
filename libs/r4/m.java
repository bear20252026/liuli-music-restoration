package r4;

import java.util.ArrayList;
import java.util.Map;
import p3.AbstractC1288B;
import p3.AbstractC1306n;
import p3.C1315w;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f14162a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f14163b;

    /* renamed from: c, reason: collision with root package name */
    public final y f14164c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f14165d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f14166e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f14167f;

    /* renamed from: g, reason: collision with root package name */
    public final Long f14168g;

    /* renamed from: h, reason: collision with root package name */
    public final Map f14169h;

    public m(boolean z4, boolean z5, y yVar, Long l5, Long l6, Long l7, Long l8, Map map) {
        C3.l.f(map, "extras");
        this.f14162a = z4;
        this.f14163b = z5;
        this.f14164c = yVar;
        this.f14165d = l5;
        this.f14166e = l6;
        this.f14167f = l7;
        this.f14168g = l8;
        this.f14169h = AbstractC1288B.L(map);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f14162a) {
            arrayList.add("isRegularFile");
        }
        if (this.f14163b) {
            arrayList.add("isDirectory");
        }
        Long l5 = this.f14165d;
        if (l5 != null) {
            arrayList.add("byteCount=" + l5);
        }
        Long l6 = this.f14166e;
        if (l6 != null) {
            arrayList.add("createdAt=" + l6);
        }
        Long l7 = this.f14167f;
        if (l7 != null) {
            arrayList.add("lastModifiedAt=" + l7);
        }
        Long l8 = this.f14168g;
        if (l8 != null) {
            arrayList.add("lastAccessedAt=" + l8);
        }
        Map map = this.f14169h;
        if (!map.isEmpty()) {
            arrayList.add("extras=" + map);
        }
        return AbstractC1306n.s0(arrayList, ", ", "FileMetadata(", ")", null, 56);
    }

    public /* synthetic */ m(boolean z4, boolean z5, y yVar, Long l5, Long l6, Long l7, Long l8) {
        this(z4, z5, yVar, l5, l6, l7, l8, C1315w.f13648n);
    }
}
