package J;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.liuli.music.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p3.AbstractC1307o;

/* loaded from: classes.dex */
public final class r extends ViewGroup {

    /* renamed from: n, reason: collision with root package name */
    public final int f3320n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f3321o;

    /* renamed from: p, reason: collision with root package name */
    public final ArrayList f3322p;

    /* renamed from: q, reason: collision with root package name */
    public final E.v f3323q;

    /* renamed from: r, reason: collision with root package name */
    public int f3324r;

    public r(Context context) {
        super(context);
        this.f3320n = 5;
        ArrayList arrayList = new ArrayList();
        this.f3321o = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f3322p = arrayList2;
        this.f3323q = new E.v(14);
        setClipChildren(false);
        View view = new View(context);
        addView(view);
        arrayList.add(view);
        arrayList2.add(view);
        this.f3324r = 1;
        setTag(R.id.hide_in_inspector_tag, Boolean.TRUE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t a(s sVar) {
        View view;
        E.v vVar = this.f3323q;
        t tVar = (t) ((LinkedHashMap) vVar.f1834o).get(sVar);
        if (tVar != null) {
            return tVar;
        }
        ArrayList arrayList = this.f3322p;
        C3.l.f(arrayList, "<this>");
        t tVar2 = (t) (arrayList.isEmpty() ? null : arrayList.remove(0));
        LinkedHashMap linkedHashMap = (LinkedHashMap) vVar.f1834o;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) vVar.f1835p;
        t tVar3 = tVar2;
        if (tVar2 == null) {
            int i5 = this.f3324r;
            ArrayList arrayList2 = this.f3321o;
            if (i5 > AbstractC1307o.V(arrayList2)) {
                View view2 = new View(getContext());
                addView(view2);
                arrayList2.add(view2);
                view = view2;
            } else {
                t tVar4 = (t) arrayList2.get(this.f3324r);
                s sVar2 = (s) linkedHashMap2.get(tVar4);
                view = tVar4;
                if (sVar2 != null) {
                    sVar2.p0();
                    t tVar5 = (t) linkedHashMap.get(sVar2);
                    if (tVar5 != null) {
                    }
                    linkedHashMap.remove(sVar2);
                    tVar4.c();
                    view = tVar4;
                }
            }
            int i6 = this.f3324r;
            if (i6 < this.f3320n - 1) {
                this.f3324r = i6 + 1;
                tVar3 = view;
            } else {
                this.f3324r = 0;
                tVar3 = view;
            }
        }
        linkedHashMap.put(sVar, tVar3);
        linkedHashMap2.put(tVar3, sVar);
        return tVar3;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public final void onMeasure(int i5, int i6) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
    }
}
