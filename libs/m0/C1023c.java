package m0;

import java.util.ArrayList;
import java.util.List;
import p3.C1314v;

/* renamed from: m0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1023c {

    /* renamed from: a, reason: collision with root package name */
    public final String f11718a;

    /* renamed from: b, reason: collision with root package name */
    public final float f11719b;

    /* renamed from: c, reason: collision with root package name */
    public final float f11720c;

    /* renamed from: d, reason: collision with root package name */
    public final float f11721d;

    /* renamed from: e, reason: collision with root package name */
    public final float f11722e;

    /* renamed from: f, reason: collision with root package name */
    public final float f11723f;

    /* renamed from: g, reason: collision with root package name */
    public final float f11724g;

    /* renamed from: h, reason: collision with root package name */
    public final float f11725h;

    /* renamed from: i, reason: collision with root package name */
    public final List f11726i;

    /* renamed from: j, reason: collision with root package name */
    public final List f11727j;

    public C1023c(String str, float f5, float f6, float f7, float f8, float f9, float f10, float f11, List list, int i5) {
        str = (i5 & 1) != 0 ? "" : str;
        f5 = (i5 & 2) != 0 ? 0.0f : f5;
        f6 = (i5 & 4) != 0 ? 0.0f : f6;
        f7 = (i5 & 8) != 0 ? 0.0f : f7;
        f8 = (i5 & 16) != 0 ? 1.0f : f8;
        f9 = (i5 & 32) != 0 ? 1.0f : f9;
        f10 = (i5 & 64) != 0 ? 0.0f : f10;
        f11 = (i5 & 128) != 0 ? 0.0f : f11;
        if ((i5 & 256) != 0) {
            int i6 = AbstractC1017F.f11676a;
            list = C1314v.f13647n;
        }
        ArrayList arrayList = new ArrayList();
        this.f11718a = str;
        this.f11719b = f5;
        this.f11720c = f6;
        this.f11721d = f7;
        this.f11722e = f8;
        this.f11723f = f9;
        this.f11724g = f10;
        this.f11725h = f11;
        this.f11726i = list;
        this.f11727j = arrayList;
    }
}
