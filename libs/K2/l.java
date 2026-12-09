package K2;

import E.v;
import H0.p;
import N3.AbstractC0419y;
import N3.G;
import N3.n0;
import S3.m;
import a.AbstractC0474a;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import e1.AbstractC0672c;
import e4.s;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import o3.o;
import p3.AbstractC1306n;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Context f4657a;

    /* renamed from: b, reason: collision with root package name */
    public final V2.c f4658b;

    /* renamed from: c, reason: collision with root package name */
    public final o3.g f4659c;

    /* renamed from: d, reason: collision with root package name */
    public final o3.g f4660d;

    /* renamed from: e, reason: collision with root package name */
    public final Z2.i f4661e;

    /* renamed from: f, reason: collision with root package name */
    public final S3.c f4662f;

    /* renamed from: g, reason: collision with root package name */
    public final v f4663g;

    /* renamed from: h, reason: collision with root package name */
    public final b f4664h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f4665i;

    public l(Context context, V2.c cVar, o oVar, o oVar2, o3.g gVar, b bVar, Z2.i iVar) {
        int i5 = 3;
        int i6 = 4;
        int i7 = 5;
        int i8 = 0;
        this.f4657a = context;
        this.f4658b = cVar;
        this.f4659c = oVar;
        this.f4660d = oVar2;
        this.f4661e = iVar;
        n0 b5 = AbstractC0419y.b();
        U3.e eVar = G.f6020a;
        this.f4662f = AbstractC0419y.a(AbstractC0672c.x(b5, m.f7169a.f6357s).g(new k(this)));
        Z2.k kVar = new Z2.k(this);
        v vVar = new v(this, kVar);
        this.f4663g = vVar;
        p pVar = new p(bVar);
        pVar.e(new S2.a(2), s.class);
        pVar.e(new S2.a(i7), String.class);
        pVar.e(new S2.a(1), Uri.class);
        pVar.e(new S2.a(i6), Uri.class);
        pVar.e(new S2.a(i5), Integer.class);
        pVar.e(new S2.a(i8), byte[].class);
        Object obj = new Object();
        ArrayList arrayList = (ArrayList) pVar.f2908p;
        arrayList.add(new o3.j(obj, Uri.class));
        arrayList.add(new o3.j(new R2.a(iVar.f8021a), File.class));
        pVar.d(new P2.i(gVar, oVar2, iVar.f8023c), Uri.class);
        pVar.d(new P2.a(i7), File.class);
        pVar.d(new P2.a(i8), Uri.class);
        pVar.d(new P2.a(i5), Uri.class);
        pVar.d(new P2.a(6), Uri.class);
        pVar.d(new P2.a(i6), Drawable.class);
        pVar.d(new P2.a(1), Bitmap.class);
        pVar.d(new P2.a(2), ByteBuffer.class);
        M2.c cVar2 = new M2.c(iVar.f8024d, iVar.f8025e);
        ArrayList arrayList2 = (ArrayList) pVar.f2910r;
        arrayList2.add(cVar2);
        List J4 = AbstractC0474a.J((ArrayList) pVar.f2906n);
        this.f4664h = new b(J4, AbstractC0474a.J((ArrayList) pVar.f2907o), AbstractC0474a.J(arrayList), AbstractC0474a.J((ArrayList) pVar.f2909q), AbstractC0474a.J(arrayList2));
        this.f4665i = AbstractC1306n.y0(J4, new Q2.i(this, kVar, vVar));
        new AtomicBoolean(false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:1|(2:3|(12:5|6|(5:(1:(1:(10:11|12|13|14|15|16|(3:18|(1:20)(2:26|(1:28)(1:29))|21)(2:30|(1:32)(2:33|34))|22|23|24)(2:52|53))(7:54|55|56|57|58|59|(1:62)(7:61|15|16|(0)(0)|22|23|24)))(4:70|71|72|73)|69|39|40|(4:42|43|23|24)(2:44|45))(4:103|104|105|(3:107|(2:109|(1:111))|112)(2:113|114))|74|75|(3:77|(2:79|(1:81))(1:95)|(6:83|(1:85)(1:94)|86|(1:88)|89|(1:92)(4:91|58|59|(0)(0))))|96|(0)(0)|86|(0)|89|(0)(0)))|117|6|(0)(0)|74|75|(0)|96|(0)(0)|86|(0)|89|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x00fd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x00e4, code lost:
    
        r3 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x015f A[Catch: all -> 0x018e, TryCatch #7 {all -> 0x018e, blocks: (B:16:0x0159, B:18:0x015f, B:21:0x0185, B:26:0x016e, B:28:0x017b, B:29:0x017f, B:30:0x0190, B:32:0x0194, B:33:0x01a6, B:34:0x01ab), top: B:15:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0190 A[Catch: all -> 0x018e, TryCatch #7 {all -> 0x018e, blocks: (B:16:0x0159, B:18:0x015f, B:21:0x0185, B:26:0x016e, B:28:0x017b, B:29:0x017f, B:30:0x0190, B:32:0x0194, B:33:0x01a6, B:34:0x01ab), top: B:15:0x0159 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01bd A[Catch: all -> 0x01d2, TRY_LEAVE, TryCatch #3 {all -> 0x01d2, blocks: (B:40:0x01b9, B:42:0x01bd, B:44:0x01d4, B:45:0x01dc), top: B:39:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01d4 A[Catch: all -> 0x01d2, TRY_ENTER, TryCatch #3 {all -> 0x01d2, blocks: (B:40:0x01b9, B:42:0x01bd, B:44:0x01d4, B:45:0x01dc), top: B:39:0x01b9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:62:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d1 A[Catch: all -> 0x00fd, TryCatch #6 {all -> 0x00fd, blocks: (B:75:0x00c7, B:77:0x00d1, B:79:0x00d5, B:81:0x00dd, B:83:0x00eb, B:85:0x00f1, B:86:0x010b, B:88:0x010f, B:89:0x0112, B:94:0x00ff), top: B:74:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f1 A[Catch: all -> 0x00fd, TryCatch #6 {all -> 0x00fd, blocks: (B:75:0x00c7, B:77:0x00d1, B:79:0x00d5, B:81:0x00dd, B:83:0x00eb, B:85:0x00f1, B:86:0x010b, B:88:0x010f, B:89:0x0112, B:94:0x00ff), top: B:74:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010f A[Catch: all -> 0x00fd, TryCatch #6 {all -> 0x00fd, blocks: (B:75:0x00c7, B:77:0x00d1, B:79:0x00d5, B:81:0x00dd, B:83:0x00eb, B:85:0x00f1, B:86:0x010b, B:88:0x010f, B:89:0x0112, B:94:0x00ff), top: B:74:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ff A[Catch: all -> 0x00fd, TryCatch #6 {all -> 0x00fd, blocks: (B:75:0x00c7, B:77:0x00d1, B:79:0x00d5, B:81:0x00dd, B:83:0x00eb, B:85:0x00f1, B:86:0x010b, B:88:0x010f, B:89:0x0112, B:94:0x00ff), top: B:74:0x00c7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(K2.l r19, V2.i r20, int r21, s3.InterfaceC1488d r22) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: K2.l.a(K2.l, V2.i, int, s3.d):java.lang.Object");
    }

    public static void b(V2.e eVar, X2.a aVar, c cVar) {
        V2.i iVar = eVar.f7387b;
        if (aVar instanceof L2.s) {
            Y2.f a5 = iVar.f7453m.a((L2.s) aVar, eVar);
            if (a5 instanceof Y2.d) {
                aVar.getClass();
            } else {
                cVar.getClass();
                a5.a();
            }
        }
        cVar.getClass();
        c cVar2 = iVar.f7444d;
    }
}
