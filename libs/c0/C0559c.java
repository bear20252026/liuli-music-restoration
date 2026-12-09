package c0;

import A2.C0032v;
import C3.m;
import C3.s;
import s0.C1476k;
import y0.n0;

/* renamed from: c0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0559c extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f8762o = 0;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ s f8763p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0559c(C0032v c0032v, C0560d c0560d, s sVar) {
        super(1);
        this.f8763p = sVar;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f8762o) {
            case 0:
                C0560d c0560d = (C0560d) obj;
                if (!c0560d.f7945z) {
                    return n0.f17186o;
                }
                if (!(c0560d.f8765B == null)) {
                    e3.d.Y("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    throw null;
                }
                c0560d.f8765B = null;
                s sVar = this.f8763p;
                sVar.f1297n = sVar.f1297n;
                return n0.f17185n;
            default:
                if (!((C1476k) obj).f14632C) {
                    return n0.f17185n;
                }
                this.f8763p.f1297n = false;
                return n0.f17187p;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0559c(s sVar) {
        super(1);
        this.f8763p = sVar;
    }
}
