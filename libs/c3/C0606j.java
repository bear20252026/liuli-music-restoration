package c3;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: c3.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0606j extends C0601e implements SortedSet {

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ a0 f8872p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0606j(a0 a0Var, SortedMap sortedMap) {
        super(a0Var, sortedMap);
        this.f8872p = a0Var;
    }

    public SortedMap a() {
        return (SortedMap) this.f8850n;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return a().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return a().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new C0606j(this.f8872p, a().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return a().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new C0606j(this.f8872p, a().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new C0606j(this.f8872p, a().tailMap(obj));
    }
}
