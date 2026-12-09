package Q3;

import N3.C0403h;
import R3.AbstractC0462b;
import R3.AbstractC0463c;
import R3.AbstractC0464d;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s3.InterfaceC1488d;
import s3.InterfaceC1493i;

/* loaded from: classes.dex */
public final class T extends AbstractC0462b implements z, InterfaceC0444e, R3.v {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6808s = AtomicReferenceFieldUpdater.newUpdater(T.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: r, reason: collision with root package name */
    public int f6809r;

    public T(Object obj) {
        this._state$volatile = obj;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0085 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007d, B:17:0x0085, B:20:0x008c, B:21:0x0090, B:25:0x0093, B:27:0x00b4, B:30:0x00c4, B:31:0x00de, B:37:0x00f0, B:33:0x00e7, B:36:0x00ed, B:46:0x0099, B:49:0x00a0, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:13:0x0039, B:15:0x007d, B:17:0x0085, B:20:0x008c, B:21:0x0090, B:25:0x0093, B:27:0x00b4, B:30:0x00c4, B:31:0x00de, B:37:0x00f0, B:33:0x00e7, B:36:0x00ed, B:46:0x0099, B:49:0x00a0, B:57:0x0053, B:59:0x005d, B:60:0x006e), top: B:7:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00c3 -> B:15:0x007d). Please report as a decompilation issue!!! */
    @Override // Q3.InterfaceC0444e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Q3.InterfaceC0445f r17, s3.InterfaceC1488d r18) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Q3.T.a(Q3.f, s3.d):java.lang.Object");
    }

    @Override // R3.v
    public final InterfaceC0444e b(InterfaceC1493i interfaceC1493i, int i5, P3.a aVar) {
        return (((i5 < 0 || i5 >= 2) && i5 != -2) || aVar != P3.a.f6449o) ? AbstractC0448i.j(this, interfaceC1493i, i5, aVar) : this;
    }

    @Override // Q3.y
    public final void d() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // R3.AbstractC0462b
    public final AbstractC0464d e() {
        return new U();
    }

    @Override // Q3.y
    public final boolean f(Object obj) {
        m(null, obj);
        return true;
    }

    @Override // Q3.InterfaceC0445f
    public final Object g(Object obj, InterfaceC1488d interfaceC1488d) {
        l(obj);
        return o3.z.f13166a;
    }

    @Override // Q3.Q
    public final Object getValue() {
        Q1.n nVar = AbstractC0463c.f6959b;
        Object obj = f6808s.get(this);
        if (obj == nVar) {
            return null;
        }
        return obj;
    }

    @Override // R3.AbstractC0462b
    public final AbstractC0464d[] h() {
        return new U[2];
    }

    public final boolean k(Object obj, Object obj2) {
        Q1.n nVar = AbstractC0463c.f6959b;
        if (obj == null) {
            obj = nVar;
        }
        if (obj2 == null) {
            obj2 = nVar;
        }
        return m(obj, obj2);
    }

    public final void l(Object obj) {
        if (obj == null) {
            obj = AbstractC0463c.f6959b;
        }
        m(null, obj);
    }

    public final boolean m(Object obj, Object obj2) {
        int i5;
        AbstractC0464d[] abstractC0464dArr;
        Q1.n nVar;
        synchronized (this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6808s;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj != null && !C3.l.a(obj3, obj)) {
                return false;
            }
            if (C3.l.a(obj3, obj2)) {
                return true;
            }
            atomicReferenceFieldUpdater.set(this, obj2);
            int i6 = this.f6809r;
            if ((i6 & 1) != 0) {
                this.f6809r = i6 + 2;
                return true;
            }
            int i7 = i6 + 1;
            this.f6809r = i7;
            AbstractC0464d[] abstractC0464dArr2 = this.f6954n;
            while (true) {
                U[] uArr = (U[]) abstractC0464dArr2;
                if (uArr != null) {
                    for (U u4 : uArr) {
                        if (u4 != null) {
                            AtomicReference atomicReference = u4.f6810a;
                            while (true) {
                                Object obj4 = atomicReference.get();
                                if (obj4 != null && obj4 != (nVar = AbstractC0448i.f6837e)) {
                                    Q1.n nVar2 = AbstractC0448i.f6836d;
                                    if (obj4 != nVar2) {
                                        while (!atomicReference.compareAndSet(obj4, nVar2)) {
                                            if (atomicReference.get() != obj4) {
                                                break;
                                            }
                                        }
                                        ((C0403h) obj4).resumeWith(o3.z.f13166a);
                                        break;
                                    }
                                    while (!atomicReference.compareAndSet(obj4, nVar)) {
                                        if (atomicReference.get() != obj4) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                synchronized (this) {
                    i5 = this.f6809r;
                    if (i5 == i7) {
                        this.f6809r = i7 + 1;
                        return true;
                    }
                    abstractC0464dArr = this.f6954n;
                }
                abstractC0464dArr2 = abstractC0464dArr;
                i7 = i5;
            }
        }
    }
}
