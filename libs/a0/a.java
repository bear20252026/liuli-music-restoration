package a0;

import android.view.View;
import android.view.autofill.AutofillManager;

/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final View f8044a;

    /* renamed from: b, reason: collision with root package name */
    public final f f8045b;

    /* renamed from: c, reason: collision with root package name */
    public final AutofillManager f8046c;

    public a(View view, f fVar) {
        this.f8044a = view;
        this.f8045b = fVar;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.f8046c = autofillManager;
        view.setImportantForAutofill(1);
    }
}
