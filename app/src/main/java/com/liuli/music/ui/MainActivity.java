/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】主 Activity：setContent → AppTheme → MainScreen
 * 【原始类名】com.liuli.music.ui.MainActivity
 */
package com.liuli.music.ui;

import G.C0188q;
import N.C0346d;
import N.C0357i0;
import N.V;
import V.a;
import a.AbstractC0474a;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.lifecycle.C0526v;
import androidx.lifecycle.EnumC0519n;
import androidx.lifecycle.EnumC0520o;
import androidx.lifecycle.InterfaceC0524t;
import androidx.lifecycle.r;
import d.j;
import d.l;
import d.n;
import e.AbstractC0651d;
import g.C0717e;
import g.C0719g;
import h.d;
import java.util.LinkedHashMap;
import k3.e0;
import n3.AbstractC1157b;

/* loaded from: classes.dex */
public final class MainActivity extends l {

    /* renamed from: K, reason: collision with root package name */
    public static final /* synthetic */ int f9049K = 0;
    public final C0357i0 H;
    public final C0357i0 I;

    /* renamed from: J, reason: collision with root package name */
    public final C0719g f9050J;

    public MainActivity() {
        V v4 = V.f5595s;
        this.H = C0346d.Q(null, v4);
        this.I = C0346d.Q(Boolean.FALSE, v4);
        final d dVar = new d(1);
        final C0188q c0188q = new C0188q(26);
        final j jVar = this.f9113v;
        C3.l.f(jVar, "registry");
        final String str = "activity_rq#" + this.f9112u.getAndIncrement();
        C3.l.f(str, "key");
        C0526v c0526v = this.f9105n;
        if (!(!(c0526v.f8588g.compareTo(EnumC0520o.f8580q) >= 0))) {
            throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + c0526v.f8588g + ". LifecycleOwners must call register before they are STARTED.").toString());
        }
        jVar.c(str);
        LinkedHashMap linkedHashMap = jVar.f9090c;
        C0717e c0717e = (C0717e) linkedHashMap.get(str);
        c0717e = c0717e == null ? new C0717e(c0526v) : c0717e;
        r rVar = new r() { // from class: g.c
            @Override // androidx.lifecycle.r
            public final void f(InterfaceC0524t interfaceC0524t, EnumC0519n enumC0519n) {
                d.j jVar2 = d.j.this;
                C3.l.f(jVar2, "this$0");
                String str2 = str;
                C3.l.f(str2, "$key");
                InterfaceC0714b interfaceC0714b = c0188q;
                C3.l.f(interfaceC0714b, "$callback");
                e4.l lVar = dVar;
                C3.l.f(lVar, "$contract");
                EnumC0519n enumC0519n2 = EnumC0519n.ON_START;
                LinkedHashMap linkedHashMap2 = jVar2.f9092e;
                if (enumC0519n2 != enumC0519n) {
                    if (EnumC0519n.ON_STOP == enumC0519n) {
                        linkedHashMap2.remove(str2);
                        return;
                    } else {
                        if (EnumC0519n.ON_DESTROY == enumC0519n) {
                            jVar2.d(str2);
                            return;
                        }
                        return;
                    }
                }
                linkedHashMap2.put(str2, new C0716d(interfaceC0714b, lVar));
                LinkedHashMap linkedHashMap3 = jVar2.f9093f;
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    interfaceC0714b.d(obj);
                }
                Bundle bundle = jVar2.f9094g;
                C0713a c0713a = (C0713a) q0.c.F(str2, bundle);
                if (c0713a != null) {
                    bundle.remove(str2);
                    interfaceC0714b.d(lVar.K(c0713a.f9564o, c0713a.f9563n));
                }
            }
        };
        c0717e.f9571a.a(rVar);
        c0717e.f9572b.add(rVar);
        linkedHashMap.put(str, c0717e);
        this.f9050J = new C0719g(jVar, str, dVar, 0);
    }

    public final void k(Intent intent) {
        String stringExtra;
        if (intent == null) {
            return;
        }
        if (C3.l.a(intent.getAction(), "android.intent.action.SEND") && (stringExtra = intent.getStringExtra("android.intent.extra.TEXT")) != null) {
            this.H.setValue(stringExtra);
        }
        if (intent.getBooleanExtra("open_player", false)) {
            this.I.setValue(Boolean.TRUE);
        }
    }

    @Override // d.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC1157b.a(this);
        n.a(this);
        super.onCreate(bundle);
        k(getIntent());
        if (Build.VERSION.SDK_INT >= 33 && AbstractC0474a.m(this, "android.permission.POST_NOTIFICATIONS") != 0) {
            this.f9050J.R("android.permission.POST_NOTIFICATIONS");
        }
        AbstractC0651d.a(this, new a(-1296164161, new e0(this, 1), true));
    }

    @Override // d.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        C3.l.f(intent, "intent");
        super.onNewIntent(intent);
        k(intent);
    }
}
