package c1;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import f1.C0705c;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import m4.l;

/* renamed from: c1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0567g extends m4.d {

    /* renamed from: m, reason: collision with root package name */
    public final Class f8773m;

    /* renamed from: n, reason: collision with root package name */
    public final Constructor f8774n;

    /* renamed from: o, reason: collision with root package name */
    public final Method f8775o;

    /* renamed from: p, reason: collision with root package name */
    public final Method f8776p;

    /* renamed from: q, reason: collision with root package name */
    public final Method f8777q;

    /* renamed from: r, reason: collision with root package name */
    public final Method f8778r;

    /* renamed from: s, reason: collision with root package name */
    public final Method f8779s;

    public C0567g() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = Y(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = Z(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e5) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e5.getClass().getName()), e5);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f8773m = cls;
        this.f8774n = constructor;
        this.f8775o = method2;
        this.f8776p = method3;
        this.f8777q = method4;
        this.f8778r = method5;
        this.f8779s = method;
    }

    public static Method Y(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    public final void T(Object obj) {
        try {
            this.f8778r.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public Typeface U(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f8773m, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f8779s.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean V(Object obj) {
        try {
            return ((Boolean) this.f8777q.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final boolean W() {
        Method method = this.f8775o;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return method != null;
    }

    public final Object X() {
        try {
            return this.f8774n.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method Z(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // m4.d
    public final Typeface w(Context context, C0705c[] c0705cArr) {
        Typeface U4;
        boolean z4;
        if (c0705cArr.length < 1) {
            return null;
        }
        if (!W()) {
            C0705c A4 = A(c0705cArr);
            try {
                ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(A4.f9531a, "r", null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(A4.f9533c).setItalic(A4.f9534d).build();
                    openFileDescriptor.close();
                    return build;
                } finally {
                }
            } catch (IOException unused) {
                return null;
            }
        }
        HashMap hashMap = new HashMap();
        for (C0705c c0705c : c0705cArr) {
            if (c0705c.f9535e == 0) {
                Uri uri = c0705c.f9531a;
                if (!hashMap.containsKey(uri)) {
                    hashMap.put(uri, l.F(context, uri));
                }
            }
        }
        Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
        Object X3 = X();
        if (X3 == null) {
            return null;
        }
        int length = c0705cArr.length;
        int i5 = 0;
        boolean z5 = false;
        while (i5 < length) {
            C0705c c0705c2 = c0705cArr[i5];
            ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(c0705c2.f9531a);
            if (byteBuffer != null) {
                try {
                    z4 = ((Boolean) this.f8776p.invoke(X3, byteBuffer, Integer.valueOf(c0705c2.f9532b), null, Integer.valueOf(c0705c2.f9533c), Integer.valueOf(c0705c2.f9534d ? 1 : 0))).booleanValue();
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                    z4 = false;
                }
                if (!z4) {
                    T(X3);
                    return null;
                }
                z5 = true;
            }
            i5++;
            z5 = z5;
        }
        if (!z5) {
            T(X3);
            return null;
        }
        if (V(X3) && (U4 = U(X3)) != null) {
            return Typeface.create(U4, 0);
        }
        return null;
    }
}
