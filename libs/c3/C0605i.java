package c3;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* renamed from: c3.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0605i extends C0600d implements SortedMap {

    /* renamed from: r, reason: collision with root package name */
    public SortedSet f8868r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ a0 f8869s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0605i(a0 a0Var, SortedMap sortedMap) {
        super(a0Var, sortedMap);
        this.f8869s = a0Var;
    }

    public SortedSet b() {
        return new C0606j(this.f8869s, e());
    }

    @Override // java.util.SortedMap
    public final Comparator comparator() {
        return e().comparator();
    }

    @Override // c3.C0600d, java.util.AbstractMap, java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet keySet() {
        SortedSet sortedSet = this.f8868r;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet b5 = b();
        this.f8868r = b5;
        return b5;
    }

    public SortedMap e() {
        return (SortedMap) this.f8848p;
    }

    @Override // java.util.SortedMap
    public final Object firstKey() {
        return e().firstKey();
    }

    public SortedMap headMap(Object obj) {
        return new C0605i(this.f8869s, e().headMap(obj));
    }

    @Override // java.util.SortedMap
    public final Object lastKey() {
        return e().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new C0605i(this.f8869s, e().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new C0605i(this.f8869s, e().tailMap(obj));
    }
}
