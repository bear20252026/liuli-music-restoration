package p;

/* loaded from: classes.dex */
public final class o0 implements InterfaceC1252h {

    /* renamed from: a, reason: collision with root package name */
    public final D0 f13461a;

    /* renamed from: b, reason: collision with root package name */
    public final B0 f13462b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13463c;

    /* renamed from: d, reason: collision with root package name */
    public Object f13464d;

    /* renamed from: e, reason: collision with root package name */
    public r f13465e;

    /* renamed from: f, reason: collision with root package name */
    public r f13466f;

    /* renamed from: g, reason: collision with root package name */
    public final r f13467g;

    /* renamed from: h, reason: collision with root package name */
    public long f13468h;

    /* renamed from: i, reason: collision with root package name */
    public r f13469i;

    public o0(InterfaceC1260l interfaceC1260l, B0 b02, Object obj, Object obj2, r rVar) {
        this.f13461a = interfaceC1260l.a(b02);
        this.f13462b = b02;
        this.f13463c = obj2;
        this.f13464d = obj;
        this.f13465e = (r) b02.f13180a.invoke(obj);
        B3.c cVar = b02.f13180a;
        this.f13466f = (r) cVar.invoke(obj2);
        this.f13467g = rVar != null ? AbstractC1244d.k(rVar) : ((r) cVar.invoke(obj)).c();
        this.f13468h = -1L;
    }

    public final void a(Object obj) {
        if (C3.l.a(obj, this.f13464d)) {
            return;
        }
        this.f13464d = obj;
        this.f13465e = (r) this.f13462b.f13180a.invoke(obj);
        this.f13469i = null;
        this.f13468h = -1L;
    }

    @Override // p.InterfaceC1252h
    public final boolean b() {
        return this.f13461a.b();
    }

    @Override // p.InterfaceC1252h
    public final Object c(long j5) {
        if (h(j5)) {
            return this.f13463c;
        }
        r g5 = this.f13461a.g(j5, this.f13465e, this.f13466f, this.f13467g);
        int b5 = g5.b();
        for (int i5 = 0; i5 < b5; i5++) {
            if (!(!Float.isNaN(g5.a(i5)))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + g5 + ". Animation: " + this + ", playTimeNanos: " + j5);
            }
        }
        return this.f13462b.f13181b.invoke(g5);
    }

    @Override // p.InterfaceC1252h
    public final long d() {
        if (this.f13468h < 0) {
            this.f13468h = this.f13461a.c(this.f13465e, this.f13466f, this.f13467g);
        }
        return this.f13468h;
    }

    @Override // p.InterfaceC1252h
    public final B0 e() {
        return this.f13462b;
    }

    @Override // p.InterfaceC1252h
    public final Object f() {
        return this.f13463c;
    }

    @Override // p.InterfaceC1252h
    public final r g(long j5) {
        if (!h(j5)) {
            return this.f13461a.f(j5, this.f13465e, this.f13466f, this.f13467g);
        }
        r rVar = this.f13469i;
        if (rVar != null) {
            return rVar;
        }
        r e5 = this.f13461a.e(this.f13465e, this.f13466f, this.f13467g);
        this.f13469i = e5;
        return e5;
    }

    public final void i(Object obj) {
        if (C3.l.a(this.f13463c, obj)) {
            return;
        }
        this.f13463c = obj;
        this.f13466f = (r) this.f13462b.f13180a.invoke(obj);
        this.f13469i = null;
        this.f13468h = -1L;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.f13464d + " -> " + this.f13463c + ",initial velocity: " + this.f13467g + ", duration: " + (d() / 1000000) + " ms,animationSpec: " + this.f13461a;
    }
}
