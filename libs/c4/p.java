package c4;

import java.util.LinkedHashMap;
import o3.C1227b;
import s3.InterfaceC1488d;
import u3.AbstractC1542c;

/* loaded from: classes.dex */
public final class p extends AbstractC1542c {

    /* renamed from: n, reason: collision with root package name */
    public C1227b f8955n;

    /* renamed from: o, reason: collision with root package name */
    public q f8956o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedHashMap f8957p;

    /* renamed from: q, reason: collision with root package name */
    public String f8958q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f8959r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ q f8960s;

    /* renamed from: t, reason: collision with root package name */
    public int f8961t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, InterfaceC1488d interfaceC1488d) {
        super(interfaceC1488d);
        this.f8960s = qVar;
    }

    @Override // u3.AbstractC1540a
    public final Object invokeSuspend(Object obj) {
        this.f8959r = obj;
        this.f8961t |= Integer.MIN_VALUE;
        return q.a(this.f8960s, null, this);
    }
}
