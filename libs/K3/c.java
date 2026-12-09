package K3;

import java.util.Iterator;

/* loaded from: classes.dex */
public final class c implements J3.k {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f4675a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4676b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4677c;

    /* renamed from: d, reason: collision with root package name */
    public final B3.e f4678d;

    public c(CharSequence charSequence, int i5, int i6, B3.e eVar) {
        C3.l.f(charSequence, "input");
        this.f4675a = charSequence;
        this.f4676b = i5;
        this.f4677c = i6;
        this.f4678d = eVar;
    }

    @Override // J3.k
    public final Iterator iterator() {
        return new b(this);
    }
}
