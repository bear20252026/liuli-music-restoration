package J0;

import java.text.BreakIterator;

/* loaded from: classes.dex */
public final class e extends q0.c {

    /* renamed from: w, reason: collision with root package name */
    public final BreakIterator f3351w;

    public e(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f3351w = characterInstance;
    }

    @Override // q0.c
    public final int S(int i5) {
        return this.f3351w.following(i5);
    }

    @Override // q0.c
    public final int T(int i5) {
        return this.f3351w.preceding(i5);
    }
}
