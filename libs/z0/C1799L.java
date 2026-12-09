package z0;

import N3.AbstractC0419y;
import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import e1.AbstractC0672c;
import p3.AbstractC1291E;
import u3.AbstractC1548i;
import v.AbstractC1557c;

/* renamed from: z0.L, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1799L extends C3.m implements B3.a {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f17411o;

    /* renamed from: p, reason: collision with root package name */
    public static final C1799L f17400p = new C1799L(0, 0);

    /* renamed from: q, reason: collision with root package name */
    public static final C1799L f17401q = new C1799L(0, 1);

    /* renamed from: r, reason: collision with root package name */
    public static final C1799L f17402r = new C1799L(0, 2);

    /* renamed from: s, reason: collision with root package name */
    public static final C1799L f17403s = new C1799L(0, 3);

    /* renamed from: t, reason: collision with root package name */
    public static final C1799L f17404t = new C1799L(0, 4);

    /* renamed from: u, reason: collision with root package name */
    public static final C1799L f17405u = new C1799L(0, 5);

    /* renamed from: v, reason: collision with root package name */
    public static final C1799L f17406v = new C1799L(0, 6);

    /* renamed from: w, reason: collision with root package name */
    public static final C1799L f17407w = new C1799L(0, 7);

    /* renamed from: x, reason: collision with root package name */
    public static final C1799L f17408x = new C1799L(0, 8);

    /* renamed from: y, reason: collision with root package name */
    public static final C1799L f17409y = new C1799L(0, 9);

    /* renamed from: z, reason: collision with root package name */
    public static final C1799L f17410z = new C1799L(0, 10);

    /* renamed from: A, reason: collision with root package name */
    public static final C1799L f17384A = new C1799L(0, 11);

    /* renamed from: B, reason: collision with root package name */
    public static final C1799L f17385B = new C1799L(0, 12);

    /* renamed from: C, reason: collision with root package name */
    public static final C1799L f17386C = new C1799L(0, 13);

    /* renamed from: D, reason: collision with root package name */
    public static final C1799L f17387D = new C1799L(0, 14);

    /* renamed from: E, reason: collision with root package name */
    public static final C1799L f17388E = new C1799L(0, 15);

    /* renamed from: F, reason: collision with root package name */
    public static final C1799L f17389F = new C1799L(0, 16);

    /* renamed from: G, reason: collision with root package name */
    public static final C1799L f17390G = new C1799L(0, 17);
    public static final C1799L H = new C1799L(0, 18);
    public static final C1799L I = new C1799L(0, 19);

    /* renamed from: J, reason: collision with root package name */
    public static final C1799L f17391J = new C1799L(0, 20);

    /* renamed from: K, reason: collision with root package name */
    public static final C1799L f17392K = new C1799L(0, 21);

    /* renamed from: L, reason: collision with root package name */
    public static final C1799L f17393L = new C1799L(0, 22);

    /* renamed from: M, reason: collision with root package name */
    public static final C1799L f17394M = new C1799L(0, 23);

    /* renamed from: N, reason: collision with root package name */
    public static final C1799L f17395N = new C1799L(0, 24);

    /* renamed from: O, reason: collision with root package name */
    public static final C1799L f17396O = new C1799L(0, 25);

    /* renamed from: P, reason: collision with root package name */
    public static final C1799L f17397P = new C1799L(0, 26);

    /* renamed from: Q, reason: collision with root package name */
    public static final C1799L f17398Q = new C1799L(0, 27);

    /* renamed from: R, reason: collision with root package name */
    public static final C1799L f17399R = new C1799L(0, 28);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1799L(int i5, int i6) {
        super(i5);
        this.f17411o = i6;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [B3.e, u3.i] */
    @Override // B3.a
    public final Object a() {
        Choreographer choreographer;
        switch (this.f17411o) {
            case 0:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case 1:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case 2:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case 3:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 4:
                AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
                throw null;
            case AbstractC1557c.f15657f /* 5 */:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case AbstractC1557c.f15655d /* 6 */:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    U3.e eVar = N3.G.f6020a;
                    choreographer = (Choreographer) AbstractC0419y.w(S3.m.f7169a, new AbstractC1548i(2, null));
                }
                V v4 = new V(choreographer, AbstractC1291E.l(Looper.getMainLooper()));
                return AbstractC0672c.x(v4, v4.f17464y);
            case 7:
            case 8:
                return null;
            case AbstractC1557c.f15654c /* 9 */:
                AbstractC1819g0.b("LocalAutofillTree");
                throw null;
            case AbstractC1557c.f15656e /* 10 */:
                AbstractC1819g0.b("LocalClipboardManager");
                throw null;
            case 11:
                AbstractC1819g0.b("LocalDensity");
                throw null;
            case 12:
                AbstractC1819g0.b("LocalFocusManager");
                throw null;
            case 13:
                AbstractC1819g0.b("LocalFontFamilyResolver");
                throw null;
            case 14:
                AbstractC1819g0.b("LocalFontLoader");
                throw null;
            case 15:
                AbstractC1819g0.b("LocalGraphicsContext");
                throw null;
            case 16:
                AbstractC1819g0.b("LocalHapticFeedback");
                throw null;
            case 17:
                AbstractC1819g0.b("LocalInputManager");
                throw null;
            case 18:
                AbstractC1819g0.b("LocalLayoutDirection");
                throw null;
            case 19:
                return null;
            case 20:
                return Boolean.FALSE;
            case 21:
            case 22:
                return null;
            case 23:
                AbstractC1819g0.b("LocalTextToolbar");
                throw null;
            case 24:
                AbstractC1819g0.b("LocalUriHandler");
                throw null;
            case 25:
                AbstractC1819g0.b("LocalViewConfiguration");
                throw null;
            case 26:
                AbstractC1819g0.b("LocalWindowInfo");
                throw null;
            case 27:
                return Boolean.FALSE;
            default:
                return null;
        }
    }
}
