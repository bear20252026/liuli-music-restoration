package M1;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import c3.AbstractC0582K;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import u1.i0;
import u1.l0;
import u1.m0;
import x1.y;

/* loaded from: classes.dex */
public final class h extends l0 {

    /* renamed from: C, reason: collision with root package name */
    public boolean f5316C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f5317D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f5318E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f5319F;

    /* renamed from: G, reason: collision with root package name */
    public boolean f5320G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f5321J;

    /* renamed from: K, reason: collision with root package name */
    public boolean f5322K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f5323L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f5324M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f5325N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5326O;

    /* renamed from: P, reason: collision with root package name */
    public boolean f5327P;

    /* renamed from: Q, reason: collision with root package name */
    public boolean f5328Q;

    /* renamed from: R, reason: collision with root package name */
    public final SparseArray f5329R;

    /* renamed from: S, reason: collision with root package name */
    public final SparseBooleanArray f5330S;

    public h(Context context) {
        h(context);
        i(context);
        this.f5329R = new SparseArray();
        this.f5330S = new SparseBooleanArray();
        g();
    }

    @Override // u1.l0
    public final void a(i0 i0Var) {
        this.f15282A.put(i0Var.f15256a, i0Var);
    }

    @Override // u1.l0
    public final m0 b() {
        return new i(this);
    }

    @Override // u1.l0
    public final l0 c() {
        super.c();
        return this;
    }

    @Override // u1.l0
    public final l0 f(int i5, int i6) {
        super.f(i5, i6);
        return this;
    }

    public final void g() {
        this.f5316C = true;
        this.f5317D = false;
        this.f5318E = true;
        this.f5319F = false;
        this.f5320G = true;
        this.H = false;
        this.I = false;
        this.f5321J = false;
        this.f5322K = false;
        this.f5323L = true;
        this.f5324M = true;
        this.f5325N = true;
        this.f5326O = false;
        this.f5327P = true;
        this.f5328Q = false;
    }

    public final void h(Context context) {
        CaptioningManager captioningManager;
        int i5 = y.f16720a;
        if ((i5 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
            this.f15304u = 1088;
            Locale locale = captioningManager.getLocale();
            if (locale != null) {
                this.f15303t = AbstractC0582K.p(i5 >= 21 ? locale.toLanguageTag() : locale.toString());
            }
        }
    }

    public final void i(Context context) {
        Point point;
        String[] split;
        int i5 = y.f16720a;
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        Display display = displayManager != null ? displayManager.getDisplay(0) : null;
        if (display == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            windowManager.getClass();
            display = windowManager.getDefaultDisplay();
        }
        int displayId = display.getDisplayId();
        int i6 = y.f16720a;
        if (displayId == 0 && y.D(context)) {
            String x4 = i6 < 28 ? y.x("sys.display-size") : y.x("vendor.display-size");
            if (!TextUtils.isEmpty(x4)) {
                try {
                    split = x4.trim().split("x", -1);
                } catch (NumberFormatException unused) {
                }
                if (split.length == 2) {
                    int parseInt = Integer.parseInt(split[0]);
                    int parseInt2 = Integer.parseInt(split[1]);
                    if (parseInt > 0 && parseInt2 > 0) {
                        point = new Point(parseInt, parseInt2);
                        f(point.x, point.y);
                    }
                }
                x1.c.n("Util", "Invalid display size: " + x4);
            }
            if ("Sony".equals(y.f16722c) && y.f16723d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                point = new Point(3840, 2160);
                f(point.x, point.y);
            }
        }
        point = new Point();
        if (i6 >= 23) {
            Display.Mode mode = display.getMode();
            point.x = mode.getPhysicalWidth();
            point.y = mode.getPhysicalHeight();
        } else {
            display.getRealSize(point);
        }
        f(point.x, point.y);
    }

    public h(i iVar) {
        d(iVar);
        this.f5316C = iVar.f5349i0;
        this.f5317D = iVar.f5350j0;
        this.f5318E = iVar.f5351k0;
        this.f5319F = iVar.f5352l0;
        this.f5320G = iVar.f5353m0;
        this.H = iVar.f5354n0;
        this.I = iVar.f5355o0;
        this.f5321J = iVar.f5356p0;
        this.f5322K = iVar.f5357q0;
        this.f5323L = iVar.f5358r0;
        this.f5324M = iVar.f5359s0;
        this.f5325N = iVar.f5360t0;
        this.f5326O = iVar.f5361u0;
        this.f5327P = iVar.v0;
        this.f5328Q = iVar.f5362w0;
        SparseArray sparseArray = new SparseArray();
        int i5 = 0;
        while (true) {
            SparseArray sparseArray2 = iVar.f5363x0;
            if (i5 < sparseArray2.size()) {
                sparseArray.put(sparseArray2.keyAt(i5), new HashMap((Map) sparseArray2.valueAt(i5)));
                i5++;
            } else {
                this.f5329R = sparseArray;
                this.f5330S = iVar.f5364y0.clone();
                return;
            }
        }
    }

    public h() {
        this.f5329R = new SparseArray();
        this.f5330S = new SparseBooleanArray();
        g();
    }
}
