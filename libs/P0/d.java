package P0;

import A2.C0032v;
import B2.C;
import H0.J;
import H0.s;
import I0.n;
import I0.o;
import N.U0;
import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import m1.C1049j;

/* loaded from: classes.dex */
public final class d implements s {

    /* renamed from: n, reason: collision with root package name */
    public final String f6382n;

    /* renamed from: o, reason: collision with root package name */
    public final J f6383o;

    /* renamed from: p, reason: collision with root package name */
    public final List f6384p;

    /* renamed from: q, reason: collision with root package name */
    public final List f6385q;

    /* renamed from: r, reason: collision with root package name */
    public final M0.d f6386r;

    /* renamed from: s, reason: collision with root package name */
    public final T0.b f6387s;

    /* renamed from: t, reason: collision with root package name */
    public final f f6388t;

    /* renamed from: u, reason: collision with root package name */
    public final CharSequence f6389u;

    /* renamed from: v, reason: collision with root package name */
    public final n f6390v;

    /* renamed from: w, reason: collision with root package name */
    public C f6391w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f6392x;

    /* renamed from: y, reason: collision with root package name */
    public final int f6393y;

    /* JADX WARN: Code restructure failed: missing block: B:497:0x00b8, code lost:
    
        if (r11 == 1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0609  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0911  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x068d  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:449:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x028e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00c8  */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.text.TextPaint, android.graphics.Paint, P0.f] */
    /* JADX WARN: Type inference failed for: r12v66, types: [java.lang.Object, m1.w] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v5, types: [Q0.a] */
    /* JADX WARN: Type inference failed for: r9v57, types: [java.lang.Object, B2.C] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public d(java.lang.String r40, H0.J r41, java.util.List r42, java.util.List r43, M0.d r44, T0.b r45) {
        /*
            Method dump skipped, instructions count: 2398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P0.d.<init>(java.lang.String, H0.J, java.util.List, java.util.List, M0.d, T0.b):void");
    }

    @Override // H0.s
    public final float a() {
        n nVar = this.f6390v;
        if (!Float.isNaN(nVar.f3053e)) {
            return nVar.f3053e;
        }
        TextPaint textPaint = nVar.f3050b;
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = nVar.f3049a;
        lineInstance.setText(new I0.k(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new o(0));
        int i5 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new o3.j(Integer.valueOf(i5), Integer.valueOf(next)));
            } else {
                o3.j jVar = (o3.j) priorityQueue.peek();
                if (jVar != null && ((Number) jVar.f13146o).intValue() - ((Number) jVar.f13145n).intValue() < next - i5) {
                    priorityQueue.poll();
                    priorityQueue.add(new o3.j(Integer.valueOf(i5), Integer.valueOf(next)));
                }
            }
            i5 = next;
        }
        Iterator it = priorityQueue.iterator();
        float f5 = 0.0f;
        while (it.hasNext()) {
            o3.j jVar2 = (o3.j) it.next();
            f5 = Math.max(f5, Layout.getDesiredWidth(charSequence, ((Number) jVar2.f13145n).intValue(), ((Number) jVar2.f13146o).intValue(), textPaint));
        }
        nVar.f3053e = f5;
        return f5;
    }

    @Override // H0.s
    public final boolean b() {
        C c5 = this.f6391w;
        if (!(c5 != null ? c5.T() : false)) {
            if (this.f6392x || !k.a(this.f6383o)) {
                return false;
            }
            C0032v c0032v = j.f6409a;
            C0032v c0032v2 = j.f6409a;
            U0 u02 = (U0) c0032v2.f311n;
            if (u02 == null) {
                if (C1049j.c()) {
                    u02 = c0032v2.q();
                    c0032v2.f311n = u02;
                } else {
                    u02 = k.f6410a;
                }
            }
            if (!((Boolean) u02.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // H0.s
    public final float c() {
        return this.f6390v.b();
    }
}
