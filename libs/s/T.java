package s;

import androidx.compose.foundation.gestures.DraggableElement;

/* loaded from: classes.dex */
public abstract class T {

    /* renamed from: a, reason: collision with root package name */
    public static final S f14359a = new S(3, null, 0);

    /* renamed from: b, reason: collision with root package name */
    public static final S f14360b = new S(3, null, 1);

    public static Z.o a(Z.o oVar, Y y2, EnumC1418c0 enumC1418c0, boolean z4, u.l lVar, boolean z5, B3.f fVar, boolean z6, int i5) {
        return oVar.i(new DraggableElement(y2, enumC1418c0, z4, (i5 & 8) != 0 ? null : lVar, z5, f14359a, fVar, (i5 & 128) != 0 ? false : z6));
    }
}
