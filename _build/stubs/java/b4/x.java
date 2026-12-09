// 由 gen_java_stubs.py 依据只读反编译源码生成：仅签名，供类型检查，不含实现。
// stub for b4.x（仅签名，供类型检查；来源 libs/b4/x.java）
package b4;

import L2.C0337c;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import p3.AbstractC1306n;

public final  class x<String, m> extends b4.m implements java.util.Map {
    public static final w Companion;
    public final Map f8751n;
    public x(Map map) {}
    @Override public final void clear() {}
    @Override public final m compute(String str, BiFunction<? super String, ? super m, ? extends m> biFunction) {}
    @Override public final m computeIfAbsent(String str, Function<? super String, ? extends m> function) {}
    @Override public final m computeIfPresent(String str, BiFunction<? super String, ? super m, ? extends m> biFunction) {}
    @Override public final boolean containsKey(Object obj) {}
    @Override public final boolean containsValue(Object obj) {}
    @Override public final Set<Map.Entry<String, m>> entrySet() {}
    @Override public final boolean equals(Object obj) {}
    @Override public final m get(Object obj) {}
    @Override public final int hashCode() {}
    @Override public final boolean isEmpty() {}
    @Override public final Set<String> keySet() {}
    @Override public final m merge(String str, m mVar, BiFunction<? super m, ? super m, ? extends m> biFunction) {}
    @Override public final m put(String str, m mVar) {}
    @Override public final void putAll(Map<? extends String, ? extends m> map) {}
    @Override public final m putIfAbsent(String str, m mVar) {}
    @Override public final m remove(Object obj) {}
    @Override public final m replace(String str, m mVar) {}
    @Override public final void replaceAll(BiFunction<? super String, ? super m, ? extends m> biFunction) {}
    @Override public final int size() {}
    public final String toString() {}
    @Override public final Collection<m> values() {}
    @Override public final boolean remove(Object obj, Object obj2) {}
    @Override public final boolean replace(String str, m mVar, m mVar2) {}
}
