package a0;

import android.view.ViewStructure;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f8047a = new Object();

    public final int a(ViewStructure viewStructure, int i5) {
        return viewStructure.addChildCount(i5);
    }

    public final ViewStructure b(ViewStructure viewStructure, int i5) {
        return viewStructure.newChild(i5);
    }

    public final void c(ViewStructure viewStructure, int i5, int i6, int i7, int i8, int i9, int i10) {
        viewStructure.setDimens(i5, i6, i7, i8, i9, i10);
    }

    public final void d(ViewStructure viewStructure, int i5, String str, String str2, String str3) {
        viewStructure.setId(i5, str, str2, str3);
    }
}
