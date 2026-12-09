package s4;

import C3.m;
import C3.s;
import C3.v;
import C3.w;
import java.io.IOException;
import o3.z;
import r4.B;
import r4.InterfaceC1394j;

/* loaded from: classes.dex */
public final class i extends m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ s f14736o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f14737p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ v f14738q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1394j f14739r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ v f14740s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ v f14741t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ w f14742u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ w f14743v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ w f14744w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(s sVar, long j5, v vVar, B b5, v vVar2, v vVar3, w wVar, w wVar2, w wVar3) {
        super(2);
        this.f14736o = sVar;
        this.f14737p = j5;
        this.f14738q = vVar;
        this.f14739r = b5;
        this.f14740s = vVar2;
        this.f14741t = vVar3;
        this.f14742u = wVar;
        this.f14743v = wVar2;
        this.f14744w = wVar3;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int intValue = ((Number) obj).intValue();
        long longValue = ((Number) obj2).longValue();
        InterfaceC1394j interfaceC1394j = this.f14739r;
        if (intValue == 1) {
            s sVar = this.f14736o;
            if (sVar.f1297n) {
                throw new IOException("bad zip: zip64 extra repeated");
            }
            sVar.f1297n = true;
            if (longValue < this.f14737p) {
                throw new IOException("bad zip: zip64 extra too short");
            }
            v vVar = this.f14738q;
            long j5 = vVar.f1300n;
            if (j5 == 4294967295L) {
                j5 = interfaceC1394j.D();
            }
            vVar.f1300n = j5;
            v vVar2 = this.f14740s;
            vVar2.f1300n = vVar2.f1300n == 4294967295L ? interfaceC1394j.D() : 0L;
            v vVar3 = this.f14741t;
            vVar3.f1300n = vVar3.f1300n == 4294967295L ? interfaceC1394j.D() : 0L;
        } else if (intValue == 10) {
            if (longValue < 4) {
                throw new IOException("bad zip: NTFS extra too short");
            }
            interfaceC1394j.l(4L);
            B b5 = (B) interfaceC1394j;
            b.e(b5, (int) (longValue - 4), new h(this.f14742u, b5, this.f14743v, this.f14744w));
        }
        return z.f13166a;
    }
}
