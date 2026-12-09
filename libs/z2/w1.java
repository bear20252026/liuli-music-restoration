package z2;

import android.os.Bundle;
import c3.AbstractC0586O;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class w1 {

    /* renamed from: b, reason: collision with root package name */
    public static final w1 f18280b = new w1(new HashSet());

    /* renamed from: c, reason: collision with root package name */
    public static final String f18281c;

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0586O f18282a;

    static {
        int i5 = x1.y.f16720a;
        f18281c = Integer.toString(0, 36);
    }

    public w1(Collection collection) {
        this.f18282a = AbstractC0586O.k(collection);
    }

    public static w1 b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f18281c);
        if (parcelableArrayList == null) {
            x1.c.x("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return f18280b;
        }
        HashSet hashSet = new HashSet();
        for (int i5 = 0; i5 < parcelableArrayList.size(); i5++) {
            hashSet.add(v1.a((Bundle) parcelableArrayList.get(i5)));
        }
        return new w1(hashSet);
    }

    public final boolean a(int i5) {
        x1.c.c("Use contains(Command) for custom command", i5 != 0);
        Iterator<E> it = this.f18282a.iterator();
        while (it.hasNext()) {
            if (((v1) it.next()).f18273a == i5) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w1) {
            return this.f18282a.equals(((w1) obj).f18282a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f18282a);
    }
}
