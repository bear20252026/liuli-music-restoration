package b3;

import A2.C0032v;
import G.C0182k;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p.AbstractC1254i;

/* loaded from: classes.dex */
public final class h implements Iterator {

    /* renamed from: o, reason: collision with root package name */
    public String f8676o;

    /* renamed from: p, reason: collision with root package name */
    public final CharSequence f8677p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC0542a f8678q;

    /* renamed from: t, reason: collision with root package name */
    public int f8681t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ C0032v f8682u;

    /* renamed from: n, reason: collision with root package name */
    public int f8675n = 2;

    /* renamed from: s, reason: collision with root package name */
    public int f8680s = 0;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f8679r = false;

    public h(C0032v c0032v, C0182k c0182k, CharSequence charSequence) {
        this.f8682u = c0032v;
        this.f8678q = (AbstractC0542a) c0182k.f2631p;
        this.f8681t = c0182k.f2630o;
        this.f8677p = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String str;
        CharSequence charSequence;
        int a5;
        AbstractC0542a abstractC0542a;
        int i5 = this.f8675n;
        if (i5 == 4) {
            throw new IllegalStateException();
        }
        int c5 = AbstractC1254i.c(i5);
        if (c5 == 0) {
            return true;
        }
        if (c5 == 2) {
            return false;
        }
        this.f8675n = 4;
        int i6 = this.f8680s;
        while (true) {
            int i7 = this.f8680s;
            if (i7 == -1) {
                this.f8675n = 3;
                str = null;
                break;
            }
            AbstractC0542a abstractC0542a2 = (AbstractC0542a) this.f8682u.f311n;
            charSequence = this.f8677p;
            a5 = abstractC0542a2.a(charSequence, i7);
            if (a5 == -1) {
                a5 = charSequence.length();
                this.f8680s = -1;
            } else {
                this.f8680s = a5 + 1;
            }
            int i8 = this.f8680s;
            if (i8 == i6) {
                int i9 = i8 + 1;
                this.f8680s = i9;
                if (i9 > charSequence.length()) {
                    this.f8680s = -1;
                }
            } else {
                while (true) {
                    abstractC0542a = this.f8678q;
                    if (i6 >= a5 || !abstractC0542a.b(charSequence.charAt(i6))) {
                        break;
                    }
                    i6++;
                }
                while (a5 > i6 && abstractC0542a.b(charSequence.charAt(a5 - 1))) {
                    a5--;
                }
                if (!this.f8679r || i6 != a5) {
                    break;
                }
                i6 = this.f8680s;
            }
        }
        int i10 = this.f8681t;
        if (i10 == 1) {
            a5 = charSequence.length();
            this.f8680s = -1;
            while (a5 > i6 && abstractC0542a.b(charSequence.charAt(a5 - 1))) {
                a5--;
            }
        } else {
            this.f8681t = i10 - 1;
        }
        str = charSequence.subSequence(i6, a5).toString();
        this.f8676o = str;
        if (this.f8675n == 3) {
            return false;
        }
        this.f8675n = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f8675n = 2;
        String str = this.f8676o;
        this.f8676o = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
