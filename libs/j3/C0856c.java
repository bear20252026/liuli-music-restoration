package j3;

import N3.InterfaceC0417w;
import android.widget.TextView;
import s3.InterfaceC1488d;
import u3.AbstractC1548i;

/* renamed from: j3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0856c extends AbstractC1548i implements B3.e {

    /* renamed from: n, reason: collision with root package name */
    public String f10402n;

    /* renamed from: o, reason: collision with root package name */
    public int f10403o;

    /* renamed from: p, reason: collision with root package name */
    public int f10404p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f10405q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ C0860g f10406r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ TextView f10407s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ TextView f10408t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0856c(C0860g c0860g, TextView textView, TextView textView2, InterfaceC1488d interfaceC1488d) {
        super(2, interfaceC1488d);
        this.f10406r = c0860g;
        this.f10407s = textView;
        this.f10408t = textView2;
    }

    @Override // u3.AbstractC1540a
    public final InterfaceC1488d create(Object obj, InterfaceC1488d interfaceC1488d) {
        C0856c c0856c = new C0856c(this.f10406r, this.f10407s, this.f10408t, interfaceC1488d);
        c0856c.f10405q = obj;
        return c0856c;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0856c) create((InterfaceC0417w) obj, (InterfaceC1488d) obj2)).invokeSuspend(o3.z.f13166a);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0103 -> B:5:0x0015). Please report as a decompilation issue!!! */
    @Override // u3.AbstractC1540a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j3.C0856c.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
