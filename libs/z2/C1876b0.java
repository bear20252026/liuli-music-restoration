package z2;

import android.os.Bundle;
import java.util.Collections;
import java.util.List;

/* renamed from: z2.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1876b0 {

    /* renamed from: a, reason: collision with root package name */
    public final A2.K f17997a;

    /* renamed from: b, reason: collision with root package name */
    public final A2.r0 f17998b;

    /* renamed from: c, reason: collision with root package name */
    public final A2.S f17999c;

    /* renamed from: d, reason: collision with root package name */
    public final List f18000d;

    /* renamed from: e, reason: collision with root package name */
    public final CharSequence f18001e;

    /* renamed from: f, reason: collision with root package name */
    public final int f18002f;

    /* renamed from: g, reason: collision with root package name */
    public final int f18003g;

    /* renamed from: h, reason: collision with root package name */
    public final Bundle f18004h;

    public C1876b0() {
        this.f17997a = null;
        this.f17998b = null;
        this.f17999c = null;
        this.f18000d = Collections.emptyList();
        this.f18001e = null;
        this.f18002f = 0;
        this.f18003g = 0;
        this.f18004h = Bundle.EMPTY;
    }

    public C1876b0(A2.K k5, A2.r0 r0Var, A2.S s5, List list, CharSequence charSequence, int i5, int i6, Bundle bundle) {
        this.f17997a = k5;
        this.f17998b = r0Var;
        this.f17999c = s5;
        list.getClass();
        this.f18000d = list;
        this.f18001e = charSequence;
        this.f18002f = i5;
        this.f18003g = i6;
        this.f18004h = bundle == null ? Bundle.EMPTY : bundle;
    }

    public C1876b0(C1876b0 c1876b0) {
        this.f17997a = c1876b0.f17997a;
        this.f17998b = c1876b0.f17998b;
        this.f17999c = c1876b0.f17999c;
        this.f18000d = c1876b0.f18000d;
        this.f18001e = c1876b0.f18001e;
        this.f18002f = c1876b0.f18002f;
        this.f18003g = c1876b0.f18003g;
        this.f18004h = c1876b0.f18004h;
    }
}
