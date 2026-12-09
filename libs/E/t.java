package E;

import B2.C0055t;
import C.C0081j0;
import C.R0;
import C.W;
import G.P;
import H0.C0205f;
import H0.G;
import H0.I;
import N0.C0390a;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.CancellationSignal;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import f0.C0699c;
import f0.C0700d;
import g0.L;
import w0.InterfaceC1650t;
import z0.O0;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f1831a = new Object();

    private final void C(C0081j0 c0081j0, SelectGesture selectGesture, P p4) {
        RectF selectionArea;
        int granularity;
        if (p4 != null) {
            selectionArea = selectGesture.getSelectionArea();
            C0700d I = L.I(selectionArea);
            granularity = selectGesture.getGranularity();
            long J4 = q0.c.J(c0081j0, I, G(granularity));
            C0081j0 c0081j02 = p4.f2557d;
            if (c0081j02 != null) {
                c0081j02.g(J4);
            }
            C0081j0 c0081j03 = p4.f2557d;
            if (c0081j03 != null) {
                c0081j03.f(I.f2846b);
            }
            if (I.b(J4)) {
                return;
            }
            p4.u(false);
            p4.r(W.f824n);
        }
    }

    private final void D(F f5, SelectGesture selectGesture, E e5) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        L.I(selectionArea);
        granularity = selectGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final void E(C0081j0 c0081j0, SelectRangeGesture selectRangeGesture, P p4) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        if (p4 != null) {
            selectionStartArea = selectRangeGesture.getSelectionStartArea();
            C0700d I = L.I(selectionStartArea);
            selectionEndArea = selectRangeGesture.getSelectionEndArea();
            C0700d I4 = L.I(selectionEndArea);
            granularity = selectRangeGesture.getGranularity();
            long i5 = q0.c.i(c0081j0, I, I4, G(granularity));
            C0081j0 c0081j02 = p4.f2557d;
            if (c0081j02 != null) {
                c0081j02.g(i5);
            }
            C0081j0 c0081j03 = p4.f2557d;
            if (c0081j03 != null) {
                c0081j03.f(I.f2846b);
            }
            if (I.b(i5)) {
                return;
            }
            p4.u(false);
            p4.r(W.f824n);
        }
    }

    private final void F(F f5, SelectRangeGesture selectRangeGesture, E e5) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        L.I(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        L.I(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final int G(int i5) {
        return i5 != 1 ? 0 : 1;
    }

    private final int a(F f5, HandwritingGesture handwritingGesture) {
        throw null;
    }

    private final int b(HandwritingGesture handwritingGesture, B3.c cVar) {
        String fallbackText;
        fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        cVar.invoke(new C0390a(fallbackText, 1));
        return 5;
    }

    private final int c(C0081j0 c0081j0, DeleteGesture deleteGesture, C0205f c0205f, B3.c cVar) {
        int granularity;
        RectF deletionArea;
        granularity = deleteGesture.getGranularity();
        int G4 = G(granularity);
        deletionArea = deleteGesture.getDeletionArea();
        long J4 = q0.c.J(c0081j0, L.I(deletionArea), G4);
        if (I.b(J4)) {
            return f1831a.b(q.i(deleteGesture), cVar);
        }
        h(J4, c0205f, G4 == 1, cVar);
        return 1;
    }

    private final int d(F f5, DeleteGesture deleteGesture, E e5) {
        int granularity;
        RectF deletionArea;
        granularity = deleteGesture.getGranularity();
        G(granularity);
        deletionArea = deleteGesture.getDeletionArea();
        L.I(deletionArea);
        throw null;
    }

    private final int e(C0081j0 c0081j0, DeleteRangeGesture deleteRangeGesture, C0205f c0205f, B3.c cVar) {
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        granularity = deleteRangeGesture.getGranularity();
        int G4 = G(granularity);
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        C0700d I = L.I(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        long i5 = q0.c.i(c0081j0, I, L.I(deletionEndArea), G4);
        if (I.b(i5)) {
            return f1831a.b(q.i(deleteRangeGesture), cVar);
        }
        h(i5, c0205f, G4 == 1, cVar);
        return 1;
    }

    private final int f(F f5, DeleteRangeGesture deleteRangeGesture, E e5) {
        int granularity;
        RectF deletionStartArea;
        RectF deletionEndArea;
        granularity = deleteRangeGesture.getGranularity();
        G(granularity);
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        L.I(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        L.I(deletionEndArea);
        throw null;
    }

    private final void g(F f5, long j5, boolean z4) {
        if (!z4) {
            throw null;
        }
        throw null;
    }

    private final void h(long j5, C0205f c0205f, boolean z4, B3.c cVar) {
        if (z4) {
            int i5 = I.f2847c;
            int i6 = (int) (j5 >> 32);
            int i7 = (int) (j5 & 4294967295L);
            int codePointBefore = i6 > 0 ? Character.codePointBefore(c0205f, i6) : 10;
            int codePointAt = i7 < c0205f.length() ? Character.codePointAt(c0205f, i7) : 10;
            if (q0.c.P(codePointBefore) && (q0.c.O(codePointAt) || q0.c.N(codePointAt))) {
                do {
                    i6 -= Character.charCount(codePointBefore);
                    if (i6 == 0) {
                        break;
                    } else {
                        codePointBefore = Character.codePointBefore(c0205f, i6);
                    }
                } while (q0.c.P(codePointBefore));
                j5 = J2.a.w(i6, i7);
            } else if (q0.c.P(codePointAt) && (q0.c.O(codePointBefore) || q0.c.N(codePointBefore))) {
                do {
                    i7 += Character.charCount(codePointAt);
                    if (i7 == c0205f.length()) {
                        break;
                    } else {
                        codePointAt = Character.codePointAt(c0205f, i7);
                    }
                } while (q0.c.P(codePointAt));
                j5 = J2.a.w(i6, i7);
            }
        }
        int i8 = (int) (4294967295L & j5);
        cVar.invoke(new u(new N0.i[]{new N0.x(i8, i8), new N0.g(I.c(j5), 0)}));
    }

    private final int k(C0081j0 c0081j0, InsertGesture insertGesture, O0 o02, B3.c cVar) {
        PointF insertionPoint;
        R0 d5;
        String textToInsert;
        G g5;
        G g6;
        H0.n nVar;
        InterfaceC1650t c5;
        long C4;
        int D4;
        if (o02 == null) {
            return b(q.i(insertGesture), cVar);
        }
        insertionPoint = insertGesture.getInsertionPoint();
        long r5 = e3.d.r(insertionPoint.x, insertionPoint.y);
        R0 d6 = c0081j0.d();
        int e5 = (d6 == null || (g6 = d6.f800a) == null || (nVar = g6.f2837b) == null || (c5 = c0081j0.c()) == null || (D4 = q0.c.D(nVar, (C4 = c5.C(r5)), o02)) == -1) ? -1 : nVar.e(C0699c.a(C4, (nVar.b(D4) + nVar.d(D4)) / 2.0f, 1));
        if (e5 == -1 || !((d5 = c0081j0.d()) == null || (g5 = d5.f800a) == null || !q0.c.j(g5, e5))) {
            return b(q.i(insertGesture), cVar);
        }
        textToInsert = insertGesture.getTextToInsert();
        m(e5, textToInsert, cVar);
        return 1;
    }

    private final int l(F f5, InsertGesture insertGesture, E e5, O0 o02) {
        PointF insertionPoint;
        insertionPoint = insertGesture.getInsertionPoint();
        e3.d.r(insertionPoint.x, insertionPoint.y);
        throw null;
    }

    private final void m(int i5, String str, B3.c cVar) {
        cVar.invoke(new u(new N0.i[]{new N0.x(i5, i5), new C0390a(str, 1)}));
    }

    private final int n(C0081j0 c0081j0, JoinOrSplitGesture joinOrSplitGesture, C0205f c0205f, O0 o02, B3.c cVar) {
        PointF joinOrSplitPoint;
        R0 d5;
        G g5;
        G g6;
        H0.n nVar;
        InterfaceC1650t c5;
        long C4;
        int D4;
        if (o02 == null) {
            return b(q.i(joinOrSplitGesture), cVar);
        }
        joinOrSplitPoint = joinOrSplitGesture.getJoinOrSplitPoint();
        long r5 = e3.d.r(joinOrSplitPoint.x, joinOrSplitPoint.y);
        R0 d6 = c0081j0.d();
        int e5 = (d6 == null || (g6 = d6.f800a) == null || (nVar = g6.f2837b) == null || (c5 = c0081j0.c()) == null || (D4 = q0.c.D(nVar, (C4 = c5.C(r5)), o02)) == -1) ? -1 : nVar.e(C0699c.a(C4, (nVar.b(D4) + nVar.d(D4)) / 2.0f, 1));
        if (e5 == -1 || !((d5 = c0081j0.d()) == null || (g5 = d5.f800a) == null || !q0.c.j(g5, e5))) {
            return b(q.i(joinOrSplitGesture), cVar);
        }
        int i5 = e5;
        while (i5 > 0) {
            int codePointBefore = Character.codePointBefore(c0205f, i5);
            if (!q0.c.O(codePointBefore)) {
                break;
            }
            i5 -= Character.charCount(codePointBefore);
        }
        while (e5 < c0205f.length()) {
            int codePointAt = Character.codePointAt(c0205f, e5);
            if (!q0.c.O(codePointAt)) {
                break;
            }
            e5 += Character.charCount(codePointAt);
        }
        long w4 = J2.a.w(i5, e5);
        if (I.b(w4)) {
            m((int) (w4 >> 32), " ", cVar);
        } else {
            h(w4, c0205f, false, cVar);
        }
        return 1;
    }

    private final int o(F f5, JoinOrSplitGesture joinOrSplitGesture, E e5, O0 o02) {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [C3.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [C3.u, java.lang.Object] */
    private final int p(C0081j0 c0081j0, RemoveSpaceGesture removeSpaceGesture, C0205f c0205f, O0 o02, B3.c cVar) {
        PointF startPoint;
        PointF endPoint;
        long j5;
        int i5;
        R0 d5 = c0081j0.d();
        G g5 = d5 != null ? d5.f800a : null;
        startPoint = removeSpaceGesture.getStartPoint();
        long r5 = e3.d.r(startPoint.x, startPoint.y);
        endPoint = removeSpaceGesture.getEndPoint();
        long r6 = e3.d.r(endPoint.x, endPoint.y);
        InterfaceC1650t c5 = c0081j0.c();
        if (g5 == null || c5 == null) {
            j5 = I.f2846b;
        } else {
            long C4 = c5.C(r5);
            long C5 = c5.C(r6);
            H0.n nVar = g5.f2837b;
            int D4 = q0.c.D(nVar, C4, o02);
            int D5 = q0.c.D(nVar, C5, o02);
            if (D4 != -1) {
                if (D5 != -1) {
                    D4 = Math.min(D4, D5);
                }
                D5 = D4;
            } else if (D5 == -1) {
                j5 = I.f2846b;
            }
            float b5 = (nVar.b(D5) + nVar.d(D5)) / 2;
            j5 = nVar.f(new C0700d(Math.min(C0699c.d(C4), C0699c.d(C5)), b5 - 0.1f, Math.max(C0699c.d(C4), C0699c.d(C5)), b5 + 0.1f), 0, H0.E.f2824a);
        }
        if (I.b(j5)) {
            return f1831a.b(q.i(removeSpaceGesture), cVar);
        }
        ?? obj = new Object();
        obj.f1299n = -1;
        ?? obj2 = new Object();
        obj2.f1299n = -1;
        String d6 = new K3.m("\\s+").d(c0205f.subSequence(I.e(j5), I.d(j5)).toString(), new C0055t(obj, 6, obj2));
        int i6 = obj.f1299n;
        if (i6 == -1 || (i5 = obj2.f1299n) == -1) {
            return b(q.i(removeSpaceGesture), cVar);
        }
        int i7 = (int) (j5 >> 32);
        String substring = d6.substring(i6, d6.length() - (I.c(j5) - obj2.f1299n));
        C3.l.e(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        cVar.invoke(new u(new N0.i[]{new N0.x(i7 + i6, i7 + i5), new C0390a(substring, 1)}));
        return 1;
    }

    private final int q(F f5, RemoveSpaceGesture removeSpaceGesture, E e5, O0 o02) {
        throw null;
    }

    private final int r(C0081j0 c0081j0, SelectGesture selectGesture, P p4, B3.c cVar) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        C0700d I = L.I(selectionArea);
        granularity = selectGesture.getGranularity();
        long J4 = q0.c.J(c0081j0, I, G(granularity));
        if (I.b(J4)) {
            return f1831a.b(q.i(selectGesture), cVar);
        }
        v(J4, p4, cVar);
        return 1;
    }

    private final int s(F f5, SelectGesture selectGesture, E e5) {
        RectF selectionArea;
        int granularity;
        selectionArea = selectGesture.getSelectionArea();
        L.I(selectionArea);
        granularity = selectGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final int t(C0081j0 c0081j0, SelectRangeGesture selectRangeGesture, P p4, B3.c cVar) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        C0700d I = L.I(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        C0700d I4 = L.I(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        long i5 = q0.c.i(c0081j0, I, I4, G(granularity));
        if (I.b(i5)) {
            return f1831a.b(q.i(selectRangeGesture), cVar);
        }
        v(i5, p4, cVar);
        return 1;
    }

    private final int u(F f5, SelectRangeGesture selectRangeGesture, E e5) {
        RectF selectionStartArea;
        RectF selectionEndArea;
        int granularity;
        selectionStartArea = selectRangeGesture.getSelectionStartArea();
        L.I(selectionStartArea);
        selectionEndArea = selectRangeGesture.getSelectionEndArea();
        L.I(selectionEndArea);
        granularity = selectRangeGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final void v(long j5, P p4, B3.c cVar) {
        int i5 = I.f2847c;
        cVar.invoke(new N0.x((int) (j5 >> 32), (int) (j5 & 4294967295L)));
        if (p4 != null) {
            p4.h(true);
        }
    }

    private final void w(C0081j0 c0081j0, DeleteGesture deleteGesture, P p4) {
        RectF deletionArea;
        int granularity;
        if (p4 != null) {
            deletionArea = deleteGesture.getDeletionArea();
            C0700d I = L.I(deletionArea);
            granularity = deleteGesture.getGranularity();
            long J4 = q0.c.J(c0081j0, I, G(granularity));
            C0081j0 c0081j02 = p4.f2557d;
            if (c0081j02 != null) {
                c0081j02.f(J4);
            }
            C0081j0 c0081j03 = p4.f2557d;
            if (c0081j03 != null) {
                c0081j03.g(I.f2846b);
            }
            if (I.b(J4)) {
                return;
            }
            p4.u(false);
            p4.r(W.f824n);
        }
    }

    private final void x(F f5, DeleteGesture deleteGesture, E e5) {
        RectF deletionArea;
        int granularity;
        deletionArea = deleteGesture.getDeletionArea();
        L.I(deletionArea);
        granularity = deleteGesture.getGranularity();
        G(granularity);
        throw null;
    }

    private final void y(C0081j0 c0081j0, DeleteRangeGesture deleteRangeGesture, P p4) {
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        if (p4 != null) {
            deletionStartArea = deleteRangeGesture.getDeletionStartArea();
            C0700d I = L.I(deletionStartArea);
            deletionEndArea = deleteRangeGesture.getDeletionEndArea();
            C0700d I4 = L.I(deletionEndArea);
            granularity = deleteRangeGesture.getGranularity();
            long i5 = q0.c.i(c0081j0, I, I4, G(granularity));
            C0081j0 c0081j02 = p4.f2557d;
            if (c0081j02 != null) {
                c0081j02.f(i5);
            }
            C0081j0 c0081j03 = p4.f2557d;
            if (c0081j03 != null) {
                c0081j03.g(I.f2846b);
            }
            if (I.b(i5)) {
                return;
            }
            p4.u(false);
            p4.r(W.f824n);
        }
    }

    private final void z(F f5, DeleteRangeGesture deleteRangeGesture, E e5) {
        RectF deletionStartArea;
        RectF deletionEndArea;
        int granularity;
        deletionStartArea = deleteRangeGesture.getDeletionStartArea();
        L.I(deletionStartArea);
        deletionEndArea = deleteRangeGesture.getDeletionEndArea();
        L.I(deletionEndArea);
        granularity = deleteRangeGesture.getGranularity();
        G(granularity);
        throw null;
    }

    public final boolean A(C0081j0 c0081j0, PreviewableHandwritingGesture previewableHandwritingGesture, P p4, CancellationSignal cancellationSignal) {
        G g5;
        H0.F f5;
        C0205f c0205f = c0081j0.f924j;
        if (c0205f == null) {
            return false;
        }
        R0 d5 = c0081j0.d();
        if (!c0205f.equals((d5 == null || (g5 = d5.f800a) == null || (f5 = g5.f2836a) == null) ? null : f5.f2826a)) {
            return false;
        }
        if (q.m(previewableHandwritingGesture)) {
            C(c0081j0, q.j(previewableHandwritingGesture), p4);
        } else if (k.r(previewableHandwritingGesture)) {
            w(c0081j0, k.g(previewableHandwritingGesture), p4);
        } else if (k.u(previewableHandwritingGesture)) {
            E(c0081j0, k.l(previewableHandwritingGesture), p4);
        } else {
            if (!k.w(previewableHandwritingGesture)) {
                return false;
            }
            y(c0081j0, k.h(previewableHandwritingGesture), p4);
        }
        if (cancellationSignal == null) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new r(0, p4));
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, android.os.CancellationSignal$OnCancelListener] */
    public final boolean B(F f5, PreviewableHandwritingGesture previewableHandwritingGesture, E e5, CancellationSignal cancellationSignal) {
        if (q.m(previewableHandwritingGesture)) {
            D(f5, q.j(previewableHandwritingGesture), e5);
        } else if (k.r(previewableHandwritingGesture)) {
            x(f5, k.g(previewableHandwritingGesture), e5);
        } else if (k.u(previewableHandwritingGesture)) {
            F(f5, k.l(previewableHandwritingGesture), e5);
        } else {
            if (!k.w(previewableHandwritingGesture)) {
                return false;
            }
            z(f5, k.h(previewableHandwritingGesture), e5);
        }
        if (cancellationSignal == 0) {
            return true;
        }
        cancellationSignal.setOnCancelListener(new Object());
        return true;
    }

    public final int i(C0081j0 c0081j0, HandwritingGesture handwritingGesture, P p4, O0 o02, B3.c cVar) {
        G g5;
        H0.F f5;
        C0205f c0205f = c0081j0.f924j;
        if (c0205f == null) {
            return 3;
        }
        R0 d5 = c0081j0.d();
        if (!c0205f.equals((d5 == null || (g5 = d5.f800a) == null || (f5 = g5.f2836a) == null) ? null : f5.f2826a)) {
            return 3;
        }
        if (q.m(handwritingGesture)) {
            return r(c0081j0, q.j(handwritingGesture), p4, cVar);
        }
        if (k.r(handwritingGesture)) {
            return c(c0081j0, k.g(handwritingGesture), c0205f, cVar);
        }
        if (k.u(handwritingGesture)) {
            return t(c0081j0, k.l(handwritingGesture), p4, cVar);
        }
        if (k.w(handwritingGesture)) {
            return e(c0081j0, k.h(handwritingGesture), c0205f, cVar);
        }
        if (k.C(handwritingGesture)) {
            return n(c0081j0, k.j(handwritingGesture), c0205f, o02, cVar);
        }
        if (k.y(handwritingGesture)) {
            return k(c0081j0, k.i(handwritingGesture), o02, cVar);
        }
        if (k.A(handwritingGesture)) {
            return p(c0081j0, k.k(handwritingGesture), c0205f, o02, cVar);
        }
        return 2;
    }

    public final int j(F f5, HandwritingGesture handwritingGesture, E e5, O0 o02) {
        if (q.m(handwritingGesture)) {
            return s(f5, q.j(handwritingGesture), e5);
        }
        if (k.r(handwritingGesture)) {
            return d(f5, k.g(handwritingGesture), e5);
        }
        if (k.u(handwritingGesture)) {
            return u(f5, k.l(handwritingGesture), e5);
        }
        if (k.w(handwritingGesture)) {
            return f(f5, k.h(handwritingGesture), e5);
        }
        if (k.C(handwritingGesture)) {
            return o(f5, k.j(handwritingGesture), e5, o02);
        }
        if (k.y(handwritingGesture)) {
            return l(f5, k.i(handwritingGesture), e5, o02);
        }
        if (k.A(handwritingGesture)) {
            return q(f5, k.k(handwritingGesture), e5, o02);
        }
        return 2;
    }
}
