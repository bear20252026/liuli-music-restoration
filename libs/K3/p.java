package K3;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p3.AbstractC1306n;
import p3.AbstractC1307o;
import p3.AbstractC1308p;

/* loaded from: classes.dex */
public abstract class p extends q0.c {
    public static String V(String str) {
        int i5;
        Comparable comparable;
        C3.l.f(str, "<this>");
        List x02 = J3.m.x0(o.y0(str));
        ArrayList arrayList = new ArrayList();
        for (Object obj : x02) {
            if (!o.u0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1308p.c0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            i5 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = str2.length();
            while (true) {
                if (i5 >= length) {
                    i5 = -1;
                    break;
                }
                if (!android.support.v4.media.session.b.z(str2.charAt(i5))) {
                    break;
                }
                i5++;
            }
            if (i5 == -1) {
                i5 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i5));
        }
        Iterator it2 = arrayList2.iterator();
        if (it2.hasNext()) {
            comparable = (Comparable) it2.next();
            while (it2.hasNext()) {
                Comparable comparable2 = (Comparable) it2.next();
                if (comparable.compareTo(comparable2) > 0) {
                    comparable = comparable2;
                }
            }
        } else {
            comparable = null;
        }
        Integer num = (Integer) comparable;
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        x02.size();
        int V4 = AbstractC1307o.V(x02);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : x02) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            String str3 = (String) obj2;
            String m02 = ((i5 == 0 || i5 == V4) && o.u0(str3)) ? null : o.m0(intValue, str3);
            if (m02 != null) {
                arrayList3.add(m02);
            }
            i5 = i6;
        }
        StringBuilder sb = new StringBuilder(length2);
        AbstractC1306n.r0(arrayList3, sb, null, 124);
        String sb2 = sb.toString();
        C3.l.e(sb2, "toString(...)");
        return sb2;
    }

    public static String W(String str) {
        C3.l.f(str, "<this>");
        if (!(!o.u0("|"))) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.".toString());
        }
        List x02 = J3.m.x0(o.y0(str));
        int length = str.length();
        x02.size();
        int V4 = AbstractC1307o.V(x02);
        ArrayList arrayList = new ArrayList();
        Iterator it = x02.iterator();
        int i5 = 0;
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                StringBuilder sb = new StringBuilder(length);
                AbstractC1306n.r0(arrayList, sb, null, 124);
                String sb2 = sb.toString();
                C3.l.e(sb2, "toString(...)");
                return sb2;
            }
            Object next = it.next();
            int i6 = i5 + 1;
            if (i5 < 0) {
                AbstractC1307o.b0();
                throw null;
            }
            String str3 = (String) next;
            if ((i5 != 0 && i5 != V4) || !o.u0(str3)) {
                int length2 = str3.length();
                int i7 = 0;
                while (true) {
                    if (i7 >= length2) {
                        i7 = -1;
                        break;
                    }
                    if (!android.support.v4.media.session.b.z(str3.charAt(i7))) {
                        break;
                    }
                    i7++;
                }
                if (i7 != -1 && v.f0(str3, "|", i7, false)) {
                    str2 = str3.substring(i7 + 1);
                    C3.l.e(str2, "substring(...)");
                }
                if (str2 == null) {
                    str2 = str3;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i5 = i6;
        }
    }
}
