package E;

import android.view.inputmethod.EditorInfo;
import p3.AbstractC1291E;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f1828a = new Object();

    public final void a(EditorInfo editorInfo) {
        editorInfo.setSupportedHandwritingGestures(AbstractC1307o.W(k.m(), k.x(), k.t(), k.v(), k.z(), k.B(), k.D()));
        editorInfo.setSupportedHandwritingGesturePreviews(AbstractC1291E.A(k.m(), k.x(), k.t(), k.v()));
    }
}
