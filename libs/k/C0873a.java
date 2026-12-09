package k;

import e3.g;
import java.util.concurrent.Executors;

/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0873a extends g {

    /* renamed from: b, reason: collision with root package name */
    public static volatile C0873a f10537b;

    /* renamed from: a, reason: collision with root package name */
    public final Object f10538a;

    public C0873a(int i5) {
        switch (i5) {
            case 1:
                this.f10538a = new Object();
                Executors.newFixedThreadPool(4, new ThreadFactoryC0874b());
                return;
            default:
                this.f10538a = new C0873a(1);
                return;
        }
    }
}
