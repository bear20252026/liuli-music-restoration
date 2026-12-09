package i1;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: i1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0816a extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final int f9983a;

    /* renamed from: b, reason: collision with root package name */
    public final C0822g f9984b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9985c;

    public C0816a(int i5, C0822g c0822g, int i6) {
        this.f9983a = i5;
        this.f9984b = c0822g;
        this.f9985c = i6;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f9983a);
        this.f9984b.f9997a.performAction(this.f9985c, bundle);
    }
}
