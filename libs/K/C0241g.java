package K;

import java.util.ArrayList;
import p3.AbstractC1306n;
import w0.InterfaceC1616J;
import w0.InterfaceC1618L;

/* renamed from: K.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0241g implements InterfaceC1616J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3937a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f3938b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f3939c;

    public C0241g() {
        float f5 = AbstractC0253k.f4018c;
        float f6 = AbstractC0253k.f4019d;
        this.f3938b = f5;
        this.f3939c = f6;
    }

    public static final void c(ArrayList arrayList, C3.u uVar, InterfaceC1618L interfaceC1618L, float f5, ArrayList arrayList2, ArrayList arrayList3, C3.u uVar2, ArrayList arrayList4, C3.u uVar3, C3.u uVar4) {
        if (!arrayList.isEmpty()) {
            uVar.f1299n = interfaceC1618L.Q(f5) + uVar.f1299n;
        }
        arrayList.add(0, AbstractC1306n.F0(arrayList2));
        arrayList3.add(Integer.valueOf(uVar2.f1299n));
        arrayList4.add(Integer.valueOf(uVar.f1299n));
        uVar.f1299n += uVar2.f1299n;
        uVar3.f1299n = Math.max(uVar3.f1299n, uVar4.f1299n);
        arrayList2.clear();
        uVar4.f1299n = 0;
        uVar2.f1299n = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0152 A[SYNTHETIC] */
    @Override // w0.InterfaceC1616J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final w0.InterfaceC1617K b(w0.InterfaceC1618L r25, java.util.List r26, long r27) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K.C0241g.b(w0.L, java.util.List, long):w0.K");
    }

    public C0241g(float f5, float f6) {
        this.f3938b = f5;
        this.f3939c = f6;
    }
}
