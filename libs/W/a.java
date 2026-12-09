package W;

import B2.C;
import o3.z;

/* loaded from: classes.dex */
public final class a extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ b f7516o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ l f7517p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ i f7518q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f7519r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f7520s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object[] f7521t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, l lVar, i iVar, String str, Object obj, Object[] objArr) {
        super(0);
        this.f7516o = bVar;
        this.f7517p = lVar;
        this.f7518q = iVar;
        this.f7519r = str;
        this.f7520s = obj;
        this.f7521t = objArr;
    }

    @Override // B3.a
    public final Object a() {
        boolean z4;
        b bVar = this.f7516o;
        i iVar = bVar.f7523o;
        i iVar2 = this.f7518q;
        boolean z5 = true;
        if (iVar != iVar2) {
            bVar.f7523o = iVar2;
            z4 = true;
        } else {
            z4 = false;
        }
        String str = bVar.f7524p;
        String str2 = this.f7519r;
        if (C3.l.a(str, str2)) {
            z5 = z4;
        } else {
            bVar.f7524p = str2;
        }
        bVar.f7522n = this.f7517p;
        bVar.f7525q = this.f7520s;
        bVar.f7526r = this.f7521t;
        C c5 = bVar.f7527s;
        if (c5 != null && z5) {
            c5.c0();
            bVar.f7527s = null;
            bVar.c();
        }
        return z.f13166a;
    }
}
