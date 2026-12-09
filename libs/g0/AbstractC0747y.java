package g0;

import android.graphics.ColorSpace;
import h0.AbstractC0760c;
import h0.C0761d;
import h0.C0773p;
import h0.C0774q;
import h0.C0775r;
import h0.C0776s;
import h0.InterfaceC0766i;
import java.util.function.DoubleUnaryOperator;

/* renamed from: g0.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0747y {
    public static final ColorSpace a(AbstractC0760c abstractC0760c) {
        C0774q c0774q;
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (C3.l.a(abstractC0760c, C0761d.f9802c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9814o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9815p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9812m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9807h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9806g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9817r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9816q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9808i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9809j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9804e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9805f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9803d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9810k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9813n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (C3.l.a(abstractC0760c, C0761d.f9811l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(abstractC0760c instanceof C0774q)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C0774q c0774q2 = (C0774q) abstractC0760c;
        float[] a5 = c0774q2.f9848d.a();
        C0775r c0775r = c0774q2.f9851g;
        if (c0775r != null) {
            c0774q = c0774q2;
            transferParameters = new ColorSpace.Rgb.TransferParameters(c0775r.f9863b, c0775r.f9864c, c0775r.f9865d, c0775r.f9866e, c0775r.f9867f, c0775r.f9868g, c0775r.f9862a);
        } else {
            c0774q = c0774q2;
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(abstractC0760c.f9797a, c0774q.f9852h, a5, transferParameters);
        } else {
            C0774q c0774q3 = c0774q;
            String str = abstractC0760c.f9797a;
            final C0773p c0773p = c0774q3.f9856l;
            final int i5 = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator(c0773p, i5) { // from class: g0.w

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f9690a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ B3.c f9691b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f9690a = i5;
                    this.f9691b = (B3.c) c0773p;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d5) {
                    switch (this.f9690a) {
                        case 0:
                            return ((Number) this.f9691b.invoke(Double.valueOf(d5))).doubleValue();
                        default:
                            return ((Number) this.f9691b.invoke(Double.valueOf(d5))).doubleValue();
                    }
                }
            };
            final C0773p c0773p2 = c0774q3.f9859o;
            final int i6 = 1;
            C0774q c0774q4 = (C0774q) abstractC0760c;
            rgb = new ColorSpace.Rgb(str, c0774q3.f9852h, a5, doubleUnaryOperator, new DoubleUnaryOperator(c0773p2, i6) { // from class: g0.w

                /* renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f9690a;

                /* renamed from: b, reason: collision with root package name */
                public final /* synthetic */ B3.c f9691b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.f9690a = i6;
                    this.f9691b = (B3.c) c0773p2;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d5) {
                    switch (this.f9690a) {
                        case 0:
                            return ((Number) this.f9691b.invoke(Double.valueOf(d5))).doubleValue();
                        default:
                            return ((Number) this.f9691b.invoke(Double.valueOf(d5))).doubleValue();
                    }
                }
            }, c0774q4.f9849e, c0774q4.f9850f);
        }
        return rgb;
    }

    public static final AbstractC0760c b(final ColorSpace colorSpace) {
        C0776s c0776s;
        C0776s c0776s2;
        C0775r c0775r;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return C0761d.f9802c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return C0761d.f9814o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return C0761d.f9815p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return C0761d.f9812m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return C0761d.f9807h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return C0761d.f9806g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return C0761d.f9817r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return C0761d.f9816q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return C0761d.f9808i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return C0761d.f9809j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return C0761d.f9804e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return C0761d.f9805f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return C0761d.f9803d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return C0761d.f9810k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return C0761d.f9813n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return C0761d.f9811l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return C0761d.f9802c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f5 = rgb.getWhitePoint()[0];
            float f6 = rgb.getWhitePoint()[1];
            float f7 = f5 + f6 + rgb.getWhitePoint()[2];
            c0776s = new C0776s(f5 / f7, f6 / f7);
        } else {
            c0776s = new C0776s(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        C0776s c0776s3 = c0776s;
        if (transferParameters != null) {
            c0776s2 = c0776s3;
            c0775r = new C0775r(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f);
        } else {
            c0776s2 = c0776s3;
            c0775r = null;
        }
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i5 = 0;
        InterfaceC0766i interfaceC0766i = new InterfaceC0766i() { // from class: g0.x
            @Override // h0.InterfaceC0766i
            public final double g(double d5) {
                switch (i5) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d5);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d5);
                }
            }
        };
        final int i6 = 1;
        return new C0774q(name, primaries, c0776s2, transform, interfaceC0766i, new InterfaceC0766i() { // from class: g0.x
            @Override // h0.InterfaceC0766i
            public final double g(double d5) {
                switch (i6) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d5);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d5);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), c0775r, rgb.getId());
    }
}
