package I0;

import android.os.Build;
import android.text.StaticLayout;

/* loaded from: classes.dex */
public final class q implements v {
    @Override // I0.v
    public StaticLayout a(w wVar) {
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(wVar.f3058a, wVar.f3059b, wVar.f3060c, wVar.f3061d, wVar.f3062e);
        obtain.setTextDirection(wVar.f3063f);
        obtain.setAlignment(wVar.f3064g);
        obtain.setMaxLines(wVar.f3065h);
        obtain.setEllipsize(wVar.f3066i);
        obtain.setEllipsizedWidth(wVar.f3067j);
        obtain.setLineSpacing(wVar.f3069l, wVar.f3068k);
        obtain.setIncludePad(wVar.f3071n);
        obtain.setBreakStrategy(wVar.f3073p);
        obtain.setHyphenationFrequency(wVar.f3076s);
        obtain.setIndents(wVar.f3077t, wVar.f3078u);
        int i5 = Build.VERSION.SDK_INT;
        r.a(obtain, wVar.f3070m);
        if (i5 >= 28) {
            s.a(obtain, wVar.f3072o);
        }
        if (i5 >= 33) {
            t.b(obtain, wVar.f3074q, wVar.f3075r);
        }
        return obtain.build();
    }
}
