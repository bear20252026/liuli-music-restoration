package n2;

import java.util.List;

/* renamed from: n2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1155j extends C1.h implements InterfaceC1149d {

    /* renamed from: r, reason: collision with root package name */
    public InterfaceC1149d f12741r;

    /* renamed from: s, reason: collision with root package name */
    public long f12742s;

    @Override // C1.h
    public final void e() {
        super.e();
        this.f12741r = null;
    }

    @Override // n2.InterfaceC1149d
    public final int h(long j5) {
        InterfaceC1149d interfaceC1149d = this.f12741r;
        interfaceC1149d.getClass();
        return interfaceC1149d.h(j5 - this.f12742s);
    }

    @Override // n2.InterfaceC1149d
    public final long m(int i5) {
        InterfaceC1149d interfaceC1149d = this.f12741r;
        interfaceC1149d.getClass();
        return interfaceC1149d.m(i5) + this.f12742s;
    }

    @Override // n2.InterfaceC1149d
    public final List t(long j5) {
        InterfaceC1149d interfaceC1149d = this.f12741r;
        interfaceC1149d.getClass();
        return interfaceC1149d.t(j5 - this.f12742s);
    }

    @Override // n2.InterfaceC1149d
    public final int w() {
        InterfaceC1149d interfaceC1149d = this.f12741r;
        interfaceC1149d.getClass();
        return interfaceC1149d.w();
    }
}
