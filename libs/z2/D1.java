package z2;

import android.content.ComponentName;
import android.os.Bundle;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class D1 implements A1 {

    /* renamed from: f, reason: collision with root package name */
    public static final String f17797f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f17798g;

    /* renamed from: h, reason: collision with root package name */
    public static final String f17799h;

    /* renamed from: i, reason: collision with root package name */
    public static final String f17800i;

    /* renamed from: j, reason: collision with root package name */
    public static final String f17801j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f17802k;

    /* renamed from: a, reason: collision with root package name */
    public final int f17803a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17804b;

    /* renamed from: c, reason: collision with root package name */
    public final ComponentName f17805c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17806d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f17807e;

    static {
        int i5 = x1.y.f16720a;
        f17797f = Integer.toString(0, 36);
        f17798g = Integer.toString(1, 36);
        f17799h = Integer.toString(2, 36);
        f17800i = Integer.toString(3, 36);
        f17801j = Integer.toString(4, 36);
        f17802k = Integer.toString(5, 36);
    }

    public D1(ComponentName componentName, int i5) {
        String packageName = componentName.getPackageName();
        Bundle bundle = Bundle.EMPTY;
        this.f17803a = i5;
        this.f17804b = 101;
        this.f17805c = componentName;
        this.f17806d = packageName;
        this.f17807e = bundle;
    }

    @Override // z2.A1
    public final int a() {
        return this.f17804b != 101 ? 0 : 2;
    }

    @Override // z2.A1
    public final int b() {
        return this.f17803a;
    }

    @Override // z2.A1
    public final boolean c() {
        return true;
    }

    @Override // z2.A1
    public final ComponentName d() {
        return this.f17805c;
    }

    @Override // z2.A1
    public final Object e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof D1)) {
            return false;
        }
        D1 d12 = (D1) obj;
        int i5 = d12.f17804b;
        int i6 = this.f17804b;
        if (i6 != i5) {
            return false;
        }
        if (i6 == 100) {
            return x1.y.a(null, null);
        }
        if (i6 != 101) {
            return false;
        }
        return x1.y.a(this.f17805c, d12.f17805c);
    }

    @Override // z2.A1
    public final String f() {
        ComponentName componentName = this.f17805c;
        return componentName == null ? "" : componentName.getClassName();
    }

    @Override // z2.A1
    public final int g() {
        return 0;
    }

    @Override // z2.A1
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putBundle(f17797f, null);
        bundle.putInt(f17798g, this.f17803a);
        bundle.putInt(f17799h, this.f17804b);
        bundle.putParcelable(f17800i, this.f17805c);
        bundle.putString(f17801j, this.f17806d);
        bundle.putBundle(f17802k, this.f17807e);
        return bundle;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17804b), this.f17805c, null});
    }

    @Override // z2.A1
    public final Bundle m() {
        return new Bundle(this.f17807e);
    }

    @Override // z2.A1
    public final String n() {
        return this.f17806d;
    }

    public final String toString() {
        return "SessionToken {legacyToken=null}";
    }
}
