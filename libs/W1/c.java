package W1;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import x1.r;

/* loaded from: classes.dex */
public final class c extends d {

    /* renamed from: b, reason: collision with root package name */
    public long f7651b;

    /* renamed from: c, reason: collision with root package name */
    public long[] f7652c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f7653d;

    public static Serializable c1(int i5, r rVar) {
        if (i5 == 0) {
            return Double.valueOf(Double.longBitsToDouble(rVar.o()));
        }
        if (i5 == 1) {
            return Boolean.valueOf(rVar.u() == 1);
        }
        if (i5 == 2) {
            return e1(rVar);
        }
        if (i5 != 3) {
            if (i5 == 8) {
                return d1(rVar);
            }
            if (i5 != 10) {
                if (i5 != 11) {
                    return null;
                }
                Date date = new Date((long) Double.longBitsToDouble(rVar.o()));
                rVar.H(2);
                return date;
            }
            int y2 = rVar.y();
            ArrayList arrayList = new ArrayList(y2);
            for (int i6 = 0; i6 < y2; i6++) {
                Serializable c12 = c1(rVar.u(), rVar);
                if (c12 != null) {
                    arrayList.add(c12);
                }
            }
            return arrayList;
        }
        HashMap hashMap = new HashMap();
        while (true) {
            String e12 = e1(rVar);
            int u4 = rVar.u();
            if (u4 == 9) {
                return hashMap;
            }
            Serializable c13 = c1(u4, rVar);
            if (c13 != null) {
                hashMap.put(e12, c13);
            }
        }
    }

    public static HashMap d1(r rVar) {
        int y2 = rVar.y();
        HashMap hashMap = new HashMap(y2);
        for (int i5 = 0; i5 < y2; i5++) {
            String e12 = e1(rVar);
            Serializable c12 = c1(rVar.u(), rVar);
            if (c12 != null) {
                hashMap.put(e12, c12);
            }
        }
        return hashMap;
    }

    public static String e1(r rVar) {
        int A4 = rVar.A();
        int i5 = rVar.f16707b;
        rVar.H(A4);
        return new String(rVar.f16706a, i5, A4);
    }

    public final boolean b1(long j5, r rVar) {
        if (rVar.u() != 2 || !"onMetaData".equals(e1(rVar)) || rVar.a() == 0 || rVar.u() != 8) {
            return false;
        }
        HashMap d12 = d1(rVar);
        Object obj = d12.get("duration");
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f7651b = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = d12.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f7652c = new long[size];
                this.f7653d = new long[size];
                for (int i5 = 0; i5 < size; i5++) {
                    Object obj5 = list.get(i5);
                    Object obj6 = list2.get(i5);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f7652c = new long[0];
                        this.f7653d = new long[0];
                        break;
                    }
                    this.f7652c[i5] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f7653d[i5] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }
}
