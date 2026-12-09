package z2;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class C1 implements A1 {

    /* renamed from: j, reason: collision with root package name */
    public static final String f17774j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f17775k;

    /* renamed from: l, reason: collision with root package name */
    public static final String f17776l;

    /* renamed from: m, reason: collision with root package name */
    public static final String f17777m;

    /* renamed from: n, reason: collision with root package name */
    public static final String f17778n;

    /* renamed from: o, reason: collision with root package name */
    public static final String f17779o;

    /* renamed from: p, reason: collision with root package name */
    public static final String f17780p;

    /* renamed from: q, reason: collision with root package name */
    public static final String f17781q;

    /* renamed from: r, reason: collision with root package name */
    public static final String f17782r;

    /* renamed from: a, reason: collision with root package name */
    public final int f17783a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17784b;

    /* renamed from: c, reason: collision with root package name */
    public final int f17785c;

    /* renamed from: d, reason: collision with root package name */
    public final int f17786d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17787e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17788f;

    /* renamed from: g, reason: collision with root package name */
    public final ComponentName f17789g;

    /* renamed from: h, reason: collision with root package name */
    public final IBinder f17790h;

    /* renamed from: i, reason: collision with root package name */
    public final Bundle f17791i;

    static {
        int i5 = x1.y.f16720a;
        f17774j = Integer.toString(0, 36);
        f17775k = Integer.toString(1, 36);
        f17776l = Integer.toString(2, 36);
        f17777m = Integer.toString(3, 36);
        f17778n = Integer.toString(4, 36);
        f17779o = Integer.toString(5, 36);
        f17780p = Integer.toString(6, 36);
        f17781q = Integer.toString(7, 36);
        f17782r = Integer.toString(8, 36);
    }

    public C1(int i5, int i6, int i7, int i8, String str, String str2, ComponentName componentName, IBinder iBinder, Bundle bundle) {
        this.f17783a = i5;
        this.f17784b = i6;
        this.f17785c = i7;
        this.f17786d = i8;
        this.f17787e = str;
        this.f17788f = str2;
        this.f17789g = componentName;
        this.f17790h = iBinder;
        this.f17791i = bundle;
    }

    @Override // z2.A1
    public final int a() {
        return this.f17784b;
    }

    @Override // z2.A1
    public final int b() {
        return this.f17783a;
    }

    @Override // z2.A1
    public final boolean c() {
        return false;
    }

    @Override // z2.A1
    public final ComponentName d() {
        return this.f17789g;
    }

    @Override // z2.A1
    public final Object e() {
        return this.f17790h;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1)) {
            return false;
        }
        C1 c12 = (C1) obj;
        return this.f17783a == c12.f17783a && this.f17784b == c12.f17784b && this.f17785c == c12.f17785c && this.f17786d == c12.f17786d && TextUtils.equals(this.f17787e, c12.f17787e) && TextUtils.equals(this.f17788f, c12.f17788f) && x1.y.a(this.f17789g, c12.f17789g) && x1.y.a(this.f17790h, c12.f17790h);
    }

    @Override // z2.A1
    public final String f() {
        return this.f17788f;
    }

    @Override // z2.A1
    public final int g() {
        return this.f17786d;
    }

    @Override // z2.A1
    public final Bundle h() {
        Bundle bundle = new Bundle();
        bundle.putInt(f17774j, this.f17783a);
        bundle.putInt(f17775k, this.f17784b);
        bundle.putInt(f17776l, this.f17785c);
        bundle.putString(f17777m, this.f17787e);
        bundle.putString(f17778n, this.f17788f);
        bundle.putBinder(f17780p, this.f17790h);
        bundle.putParcelable(f17779o, this.f17789g);
        bundle.putBundle(f17781q, this.f17791i);
        bundle.putInt(f17782r, this.f17786d);
        return bundle;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17783a), Integer.valueOf(this.f17784b), Integer.valueOf(this.f17785c), Integer.valueOf(this.f17786d), this.f17787e, this.f17788f, this.f17789g, this.f17790h});
    }

    @Override // z2.A1
    public final Bundle m() {
        return new Bundle(this.f17791i);
    }

    @Override // z2.A1
    public final String n() {
        return this.f17787e;
    }

    public final String toString() {
        return "SessionToken {pkg=" + this.f17787e + " type=" + this.f17784b + " libraryVersion=" + this.f17785c + " interfaceVersion=" + this.f17786d + " service=" + this.f17788f + " IMediaSession=" + this.f17790h + " extras=" + this.f17791i + "}";
    }
}
