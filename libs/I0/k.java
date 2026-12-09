package I0;

import java.text.CharacterIterator;

/* loaded from: classes.dex */
public final class k implements CharacterIterator {

    /* renamed from: n, reason: collision with root package name */
    public final CharSequence f3041n;

    /* renamed from: p, reason: collision with root package name */
    public final int f3043p;

    /* renamed from: o, reason: collision with root package name */
    public final int f3042o = 0;

    /* renamed from: q, reason: collision with root package name */
    public int f3044q = 0;

    public k(CharSequence charSequence, int i5) {
        this.f3041n = charSequence;
        this.f3043p = i5;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i5 = this.f3044q;
        if (i5 == this.f3043p) {
            return (char) 65535;
        }
        return this.f3041n.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f3044q = this.f3042o;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return this.f3042o;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f3043p;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f3044q;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i5 = this.f3042o;
        int i6 = this.f3043p;
        if (i5 == i6) {
            this.f3044q = i6;
            return (char) 65535;
        }
        int i7 = i6 - 1;
        this.f3044q = i7;
        return this.f3041n.charAt(i7);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i5 = this.f3044q + 1;
        this.f3044q = i5;
        int i6 = this.f3043p;
        if (i5 < i6) {
            return this.f3041n.charAt(i5);
        }
        this.f3044q = i6;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i5 = this.f3044q;
        if (i5 <= this.f3042o) {
            return (char) 65535;
        }
        int i6 = i5 - 1;
        this.f3044q = i6;
        return this.f3041n.charAt(i6);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i5) {
        if (i5 > this.f3043p || this.f3042o > i5) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f3044q = i5;
        return current();
    }
}
