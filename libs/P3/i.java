package P3;

import N3.InterfaceC0401f;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final o f6477a = new o(-1, null, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final int f6478b = S3.a.l("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);

    /* renamed from: c, reason: collision with root package name */
    public static final int f6479c = S3.a.l("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);

    /* renamed from: d, reason: collision with root package name */
    public static final Q1.n f6480d = new Q1.n("BUFFERED", 1);

    /* renamed from: e, reason: collision with root package name */
    public static final Q1.n f6481e = new Q1.n("SHOULD_BUFFER", 1);

    /* renamed from: f, reason: collision with root package name */
    public static final Q1.n f6482f = new Q1.n("S_RESUMING_BY_RCV", 1);

    /* renamed from: g, reason: collision with root package name */
    public static final Q1.n f6483g = new Q1.n("RESUMING_BY_EB", 1);

    /* renamed from: h, reason: collision with root package name */
    public static final Q1.n f6484h = new Q1.n("POISONED", 1);

    /* renamed from: i, reason: collision with root package name */
    public static final Q1.n f6485i = new Q1.n("DONE_RCV", 1);

    /* renamed from: j, reason: collision with root package name */
    public static final Q1.n f6486j = new Q1.n("INTERRUPTED_SEND", 1);

    /* renamed from: k, reason: collision with root package name */
    public static final Q1.n f6487k = new Q1.n("INTERRUPTED_RCV", 1);

    /* renamed from: l, reason: collision with root package name */
    public static final Q1.n f6488l = new Q1.n("CHANNEL_CLOSED", 1);

    /* renamed from: m, reason: collision with root package name */
    public static final Q1.n f6489m = new Q1.n("SUSPEND", 1);

    /* renamed from: n, reason: collision with root package name */
    public static final Q1.n f6490n = new Q1.n("SUSPEND_NO_WAITER", 1);

    /* renamed from: o, reason: collision with root package name */
    public static final Q1.n f6491o = new Q1.n("FAILED", 1);

    /* renamed from: p, reason: collision with root package name */
    public static final Q1.n f6492p = new Q1.n("NO_RECEIVE_RESULT", 1);

    /* renamed from: q, reason: collision with root package name */
    public static final Q1.n f6493q = new Q1.n("CLOSE_HANDLER_CLOSED", 1);

    /* renamed from: r, reason: collision with root package name */
    public static final Q1.n f6494r = new Q1.n("CLOSE_HANDLER_INVOKED", 1);

    /* renamed from: s, reason: collision with root package name */
    public static final Q1.n f6495s = new Q1.n("NO_CLOSE_CAUSE", 1);

    public static final boolean a(InterfaceC0401f interfaceC0401f, Object obj, B3.f fVar) {
        Q1.n h5 = interfaceC0401f.h(obj, fVar);
        if (h5 == null) {
            return false;
        }
        interfaceC0401f.v(h5);
        return true;
    }
}
