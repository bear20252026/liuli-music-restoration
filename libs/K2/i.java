package K2;

import android.graphics.Bitmap;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class i extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public l f4642n;

    /* renamed from: o, reason: collision with root package name */
    public V2.a f4643o;

    /* renamed from: p, reason: collision with root package name */
    public V2.i f4644p;

    /* renamed from: q, reason: collision with root package name */
    public c f4645q;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f4646r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f4647s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ l f4648t;

    /* renamed from: u, reason: collision with root package name */
    public int f4649u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f4648t = lVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f4647s = obj;
        this.f4649u |= Integer.MIN_VALUE;
        return l.a(this.f4648t, null, 0, this);
    }
}
