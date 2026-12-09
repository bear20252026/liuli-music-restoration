package h1;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.liuli.music.R;
import f1.AbstractC0703a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: h1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0802s {

    /* renamed from: d, reason: collision with root package name */
    public static final ArrayList f9932d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f9933a;

    /* renamed from: b, reason: collision with root package name */
    public SparseArray f9934b;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f9935c;

    public final View a(View view) {
        int size;
        WeakHashMap weakHashMap = this.f9933a;
        if (weakHashMap != null && weakHashMap.containsKey(view)) {
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                    View a5 = a(viewGroup.getChildAt(childCount));
                    if (a5 != null) {
                        return a5;
                    }
                }
            }
            ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_unhandled_key_listeners);
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                AbstractC0703a.p(arrayList.get(size));
                throw null;
            }
        }
        return null;
    }
}
