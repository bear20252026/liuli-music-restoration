package R;

import C3.m;
import java.util.Collection;
import java.util.List;

/* loaded from: classes.dex */
public final class b extends m implements B3.c {

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f6892o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Collection f6893p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i5, Collection collection) {
        super(1);
        this.f6892o = i5;
        this.f6893p = collection;
    }

    @Override // B3.c
    public final Object invoke(Object obj) {
        switch (this.f6892o) {
            case 0:
                return Boolean.valueOf(this.f6893p.contains(obj));
            case 1:
                return Boolean.valueOf(this.f6893p.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f6893p));
        }
    }
}
