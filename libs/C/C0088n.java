package C;

import N.C0372q;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* renamed from: C.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0088n extends C3.m implements B3.e {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f965o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0088n(int i5) {
        super(2);
        this.f965o = i5;
    }

    @Override // B3.e
    public final Object invoke(Object obj, Object obj2) {
        int i5;
        C0372q c0372q = (C0372q) obj;
        ((Number) obj2).intValue();
        c0372q.X(-1451087197);
        int i6 = this.f965o;
        if (i6 == 0) {
            throw null;
        }
        c0372q.l(AndroidCompositionLocals_androidKt.f8489a);
        Resources resources = ((Context) c0372q.l(AndroidCompositionLocals_androidKt.f8490b)).getResources();
        if (i6 == 1) {
            i5 = R.string.cut;
        } else if (i6 == 2) {
            i5 = R.string.copy;
        } else if (i6 == 3) {
            i5 = R.string.paste;
        } else {
            if (i6 != 4) {
                throw null;
            }
            i5 = R.string.selectAll;
        }
        String string = resources.getString(i5);
        c0372q.q(false);
        return string;
    }
}
