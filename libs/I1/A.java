package I1;

import Q1.C0439k;
import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Shader;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.view.KeyEvent;
import androidx.core.graphics.drawable.IconCompat;
import c3.AbstractC0612p;
import c3.AbstractC0614r;
import c3.C0596Z;
import c3.a0;
import f1.C0705c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import m.AbstractC1004i;
import m.C1011p;
import p.AbstractC1232A;
import p.K;
import p3.AbstractC1306n;
import v.AbstractC1557c;
import z2.C1875b;
import z2.C1916u0;
import z2.v1;

/* loaded from: classes.dex */
public final class A implements z, T2.i {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3099n;

    /* renamed from: o, reason: collision with root package name */
    public int f3100o;

    /* renamed from: p, reason: collision with root package name */
    public Object f3101p;

    public A(AbstractC0614r abstractC0614r) {
        this.f3099n = 4;
        this.f3101p = abstractC0614r;
        this.f3100o = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c8, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static I1.A i(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.A.i(android.content.res.Resources, int, android.content.res.Resources$Theme):I1.A");
    }

    @Override // I1.z
    public boolean C(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override // I1.z
    public boolean H() {
        return true;
    }

    public K a(Float f5, int i5) {
        K k5 = new K(f5, AbstractC1232A.f13176b);
        k5.f13247c = 0;
        ((C1011p) this.f3101p).i(i5, k5);
        return k5;
    }

    @Override // I1.z
    public MediaCodecInfo b(int i5) {
        if (((MediaCodecInfo[]) this.f3101p) == null) {
            this.f3101p = new MediaCodecList(this.f3100o).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f3101p)[i5];
    }

    @Override // T2.i
    public synchronized void c(int i5) {
        if (i5 >= 10 && i5 != 20) {
            f();
        }
    }

    @Override // T2.i
    public synchronized T2.c d(T2.b bVar) {
        try {
            ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.f3101p).get(bVar);
            T2.c cVar = null;
            if (arrayList == null) {
                return null;
            }
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    break;
                }
                T2.g gVar = (T2.g) arrayList.get(i5);
                Bitmap bitmap = (Bitmap) gVar.f7239b.get();
                T2.c cVar2 = bitmap != null ? new T2.c(bitmap, gVar.f7240c) : null;
                if (cVar2 != null) {
                    cVar = cVar2;
                    break;
                }
                i5++;
            }
            int i6 = this.f3100o;
            this.f3100o = i6 + 1;
            if (i6 >= 10) {
                f();
            }
            return cVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [c3.a0, c3.p] */
    public a0 e() {
        Map g5 = ((AbstractC0614r) this.f3101p).g();
        C0596Z c0596z = new C0596Z(this.f3100o);
        ?? abstractC0612p = new AbstractC0612p();
        if (!g5.isEmpty()) {
            throw new IllegalArgumentException();
        }
        abstractC0612p.f8837q = g5;
        abstractC0612p.f8839s = c0596z;
        return abstractC0612p;
    }

    public void f() {
        WeakReference weakReference;
        this.f3100o = 0;
        Iterator it = ((LinkedHashMap) this.f3101p).values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = (ArrayList) it.next();
            if (arrayList.size() <= 1) {
                T2.g gVar = (T2.g) AbstractC1306n.n0(arrayList);
                if (((gVar == null || (weakReference = gVar.f7239b) == null) ? null : (Bitmap) weakReference.get()) == null) {
                    it.remove();
                }
            } else {
                int size = arrayList.size();
                int i5 = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    int i7 = i6 - i5;
                    if (((T2.g) arrayList.get(i7)).f7239b.get() == null) {
                        arrayList.remove(i7);
                        i5++;
                    }
                }
                if (arrayList.isEmpty()) {
                    it.remove();
                }
            }
        }
    }

    @Override // T2.i
    public synchronized void g() {
        this.f3100o = 0;
        ((LinkedHashMap) this.f3101p).clear();
    }

    public Z0.d h(C1916u0 c1916u0, C1875b c1875b) {
        v1 v1Var = c1875b.f17989a;
        x1.c.d(v1Var != null && v1Var.f18273a == 0);
        v1Var.getClass();
        Service service = (Service) this.f3101p;
        IconCompat a5 = IconCompat.a(service, c1875b.f17992d);
        Intent intent = new Intent("androidx.media3.session.CUSTOM_NOTIFICATION_ACTION");
        intent.setData(c1916u0.f18260a.f17742b);
        intent.setComponent(new ComponentName(service, service.getClass()));
        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION", v1Var.f18274b);
        intent.putExtra("androidx.media3.session.EXTRAS_KEY_CUSTOM_NOTIFICATION_ACTION_EXTRAS", v1Var.f18275c);
        int i5 = this.f3100o + 1;
        this.f3100o = i5;
        return new Z0.d(a5, c1875b.f17994f, PendingIntent.getService(service, i5, intent, 134217728 | (x1.y.f16720a >= 23 ? 67108864 : 0)));
    }

    public Z0.d j(C1916u0 c1916u0, IconCompat iconCompat, CharSequence charSequence, int i5) {
        return new Z0.d(iconCompat, charSequence, k(c1916u0, i5));
    }

    public PendingIntent k(C1916u0 c1916u0, long j5) {
        int i5 = (j5 == 8 || j5 == 9) ? 87 : (j5 == 6 || j5 == 7) ? 88 : j5 == 3 ? 86 : j5 == 12 ? 90 : j5 == 11 ? 89 : j5 == 1 ? 85 : 0;
        Intent intent = new Intent("android.intent.action.MEDIA_BUTTON");
        intent.setData(c1916u0.f18260a.f17742b);
        Service service = (Service) this.f3101p;
        intent.setComponent(new ComponentName(service, service.getClass()));
        intent.putExtra("android.intent.extra.KEY_EVENT", new KeyEvent(0, i5));
        int i6 = x1.y.f16720a;
        if (i6 < 26 || j5 != 1 || c1916u0.c().D()) {
            return PendingIntent.getService(service, i5, intent, i6 >= 23 ? 67108864 : 0);
        }
        return PendingIntent.getForegroundService(service, i5, intent, 67108864);
    }

    @Override // T2.i
    public synchronized void l(T2.b bVar, Bitmap bitmap, Map map, int i5) {
        try {
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.f3101p;
            Object obj = linkedHashMap.get(bVar);
            if (obj == null) {
                obj = new ArrayList();
                linkedHashMap.put(bVar, obj);
            }
            ArrayList arrayList = (ArrayList) obj;
            int identityHashCode = System.identityHashCode(bitmap);
            T2.g gVar = new T2.g(identityHashCode, new WeakReference(bitmap), map, i5);
            int size = arrayList.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    arrayList.add(gVar);
                    break;
                }
                T2.g gVar2 = (T2.g) arrayList.get(i6);
                if (i5 < gVar2.f7241d) {
                    i6++;
                } else if (gVar2.f7238a == identityHashCode && gVar2.f7239b.get() == bitmap) {
                    arrayList.set(i6, gVar);
                } else {
                    arrayList.add(i6, gVar);
                }
            }
            int i7 = this.f3100o;
            this.f3100o = i7 + 1;
            if (i7 >= 10) {
                f();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void m(int i5, int i6) {
        int i7 = i6 + i5;
        char[] cArr = (char[]) this.f3101p;
        if (cArr.length <= i7) {
            int i8 = i5 * 2;
            if (i7 < i8) {
                i7 = i8;
            }
            char[] copyOf = Arrays.copyOf(cArr, i7);
            C3.l.e(copyOf, "copyOf(...)");
            this.f3101p = copyOf;
        }
    }

    public boolean n() {
        return this.f3100o < ((List) this.f3101p).size();
    }

    public long o(C0439k c0439k) {
        x1.r rVar = (x1.r) this.f3101p;
        int i5 = 0;
        c0439k.i(rVar.f16706a, 0, 1, false);
        int i6 = rVar.f16706a[0] & 255;
        if (i6 == 0) {
            return Long.MIN_VALUE;
        }
        int i7 = 128;
        int i8 = 0;
        while ((i6 & i7) == 0) {
            i7 >>= 1;
            i8++;
        }
        int i9 = i6 & (~i7);
        c0439k.i(rVar.f16706a, 1, i8, false);
        while (i5 < i8) {
            i5++;
            i9 = (rVar.f16706a[i5] & 255) + (i9 << 8);
        }
        this.f3100o = i8 + 1 + this.f3100o;
        return i9;
    }

    public void p() {
        c4.b bVar = c4.b.f8934c;
        char[] cArr = (char[]) this.f3101p;
        bVar.getClass();
        C3.l.f(cArr, "array");
        synchronized (bVar) {
            int i5 = bVar.f8936b;
            if (cArr.length + i5 < c4.a.f8933a) {
                bVar.f8936b = i5 + cArr.length;
                bVar.f8935a.g(cArr);
            }
        }
    }

    @Override // I1.z
    public boolean q(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override // I1.z
    public int r() {
        if (((MediaCodecInfo[]) this.f3101p) == null) {
            this.f3101p = new MediaCodecList(this.f3100o).getCodecInfos();
        }
        return ((MediaCodecInfo[]) this.f3101p).length;
    }

    public void s(String str) {
        C3.l.f(str, "text");
        int length = str.length();
        if (length == 0) {
            return;
        }
        m(this.f3100o, length);
        str.getChars(0, str.length(), (char[]) this.f3101p, this.f3100o);
        this.f3100o += length;
    }

    public String toString() {
        switch (this.f3099n) {
            case AbstractC1557c.f15657f /* 5 */:
                return new String((char[]) this.f3101p, 0, this.f3100o);
            default:
                return super.toString();
        }
    }

    public A(int i5) {
        this.f3099n = i5;
        switch (i5) {
            case AbstractC1557c.f15657f /* 5 */:
                return;
            case AbstractC1557c.f15655d /* 6 */:
            case 8:
            default:
                this.f3101p = new LinkedHashMap();
                return;
            case 7:
                this.f3101p = new x1.r(8);
                return;
            case AbstractC1557c.f15654c /* 9 */:
                this.f3100o = 300;
                C1011p c1011p = AbstractC1004i.f11570a;
                this.f3101p = new C1011p();
                return;
        }
    }

    public A(Shader shader, ColorStateList colorStateList, int i5) {
        this.f3099n = 3;
        this.f3101p = shader;
        this.f3100o = i5;
    }

    public A(Service service) {
        this.f3099n = 10;
        this.f3100o = 0;
        this.f3101p = service;
    }

    public A(S.n nVar, int i5) {
        this.f3099n = 1;
        this.f3101p = nVar;
        this.f3100o = i5;
    }

    public A(ArrayList arrayList) {
        this.f3099n = 8;
        this.f3101p = arrayList;
    }

    public A(Notification notification) {
        this.f3099n = 11;
        this.f3100o = 1001;
        notification.getClass();
        this.f3101p = notification;
    }

    public A(int i5, C0705c[] c0705cArr) {
        this.f3099n = 6;
        this.f3100o = i5;
        this.f3101p = c0705cArr;
    }

    public A(boolean z4, boolean z5) {
        this.f3099n = 0;
        this.f3100o = (z4 || z5) ? 1 : 0;
    }
}
