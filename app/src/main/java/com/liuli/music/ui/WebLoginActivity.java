/*
 * 【反编译产物】jadx 1.5.0 从 classes.dex 还原，非原始源码；
 *  Compose/Kotlin 语法已被还原为等价 Java 写法（Composer、suspend 状态机等）。
 * 【推断职责】网页登录：WebView 抓 Cookie
 * 【判断依据】界面文案 "网易云音乐" "QQ音乐" "酷狗音乐"
 * 【原始类名】com.liuli.music.ui.WebLoginActivity
 */
package com.liuli.music.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.liuli.music.data.AccountRepo;
import com.liuli.music.data.CookieAccount;
import com.liuli.music.ui.WebLoginActivity;
import d.l;
import e3.d;
import i3.ServiceLocator;
import java.util.Iterator;
import java.util.Map;
import k3.z0;
import n3.AbstractC1157b;
import o3.j;
import p3.AbstractC1288B;

/* loaded from: classes.dex */
public final class WebLoginActivity extends l {

    /* renamed from: L, reason: collision with root package name */
    public static final /* synthetic */ int f9051L = 0;
    public final Map H = AbstractC1288B.H(new j("netease", new z0("网易云音乐", "https://music.163.com/login?targetUrl=%2F", "https://music.163.com")), new j("qq", new z0("QQ音乐", "https://y.qq.com/portal/profile.html", "https://y.qq.com")), new j("kugou", new z0("酷狗音乐", "https://www.kugou.com/", "https://www.kugou.com")), new j("kuwo", new z0("酷我音乐", "https://www.kuwo.cn/", "https://www.kuwo.cn")));
    public WebView I;

    /* renamed from: J, reason: collision with root package name */
    public String f9052J;

    /* renamed from: K, reason: collision with root package name */
    public z0 f9053K;

    public final int k(int i5) {
        return (int) (i5 * getResources().getDisplayMetrics().density);
    }

    @Override // d.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        AbstractC1157b.a(this);
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("platform");
        if (stringExtra == null) {
            stringExtra = "netease";
        }
        this.f9052J = stringExtra;
        Map map = this.H;
        z0 z0Var = (z0) map.get(stringExtra);
        if (z0Var == null) {
            z0Var = (z0) AbstractC1288B.E("netease", map);
        }
        this.f9053K = z0Var;
        CookieManager.getInstance().setAcceptCookie(true);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(-1);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(k(8), k(6), k(8), k(6));
        linearLayout2.setBackgroundColor(Color.rgb(255, 246, 231));
        TextView textView = new TextView(this);
        textView.setText("关闭");
        textView.setTextSize(14.0f);
        textView.setTextColor(Color.rgb(120, 82, 48));
        textView.setPadding(k(10), k(8), k(10), k(8));
        final int i5 = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: k3.y0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WebLoginActivity f10960b;

            {
                this.f10960b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj;
                WebLoginActivity webLoginActivity = this.f10960b;
                switch (i5) {
                    case 0:
                        int i6 = WebLoginActivity.f9051L;
                        webLoginActivity.finish();
                        return;
                    default:
                        int i7 = WebLoginActivity.f9051L;
                        webLoginActivity.getClass();
                        CookieManager.getInstance().flush();
                        CookieManager cookieManager = CookieManager.getInstance();
                        z0 z0Var2 = webLoginActivity.f9053K;
                        if (z0Var2 == null) {
                            C3.l.j("cfg");
                            throw null;
                        }
                        String cookie = cookieManager.getCookie(z0Var2.f10975c);
                        if (cookie == null) {
                            CookieManager cookieManager2 = CookieManager.getInstance();
                            WebView webView = webLoginActivity.I;
                            if (webView == null) {
                                C3.l.j("web");
                                throw null;
                            }
                            String url = webView.getUrl();
                            if (url == null) {
                                url = "";
                            }
                            cookie = cookieManager2.getCookie(url);
                        }
                        String obj2 = K3.o.N0(cookie != null ? cookie : "").toString();
                        if (K3.o.u0(obj2) || !K3.o.k0(obj2, '=')) {
                            Toast.makeText(webLoginActivity, "还没检测到登录 Cookie，请在页面完成登录后再点保存", 1).show();
                            return;
                        }
                        String str = webLoginActivity.f9052J;
                        if (str == null) {
                            C3.l.j("platform");
                            throw null;
                        }
                        int hashCode = str.hashCode();
                        if (hashCode == 3616 ? !(!str.equals("qq") || K3.o.l0(obj2, "skey=") || K3.o.l0(obj2, "qqmusic_key=")) : hashCode == 3303874 ? !(!str.equals("kuwo") || K3.o.l0(obj2, "userid=") || K3.o.l0(obj2, "kwmid=")) : hashCode == 102404835 ? !(!str.equals("kugou") || K3.o.l0(obj2, "KuGoo=") || K3.o.l0(obj2, "kg_mid=")) : hashCode == 1842935563 && str.equals("netease") && !K3.o.l0(obj2, "MUSIC_U=") && !K3.o.l0(obj2, "MUSIC_A=")) {
                            Toast.makeText(webLoginActivity, "未检测到平台登录态，请确认已登录成功；也可以在设置里粘贴浏览器 Cookie", 1).show();
                            return;
                        }
                        AccountRepo a5 = ServiceLocator.a();
                        String str2 = webLoginActivity.f9052J;
                        if (str2 == null) {
                            C3.l.j("platform");
                            throw null;
                        }
                        Iterator<T> it = a5.pool(str2).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = it.next();
                                if (C3.l.a(((CookieAccount) obj).getCookie(), obj2)) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        CookieAccount cookieAccount = (CookieAccount) obj;
                        if (cookieAccount != null) {
                            AccountRepo a6 = ServiceLocator.a();
                            String str3 = webLoginActivity.f9052J;
                            if (str3 == null) {
                                C3.l.j("platform");
                                throw null;
                            }
                            a6.activate(str3, cookieAccount.getId());
                            z0 z0Var3 = webLoginActivity.f9053K;
                            if (z0Var3 == null) {
                                C3.l.j("cfg");
                                throw null;
                            }
                            Toast.makeText(webLoginActivity, "这个 " + z0Var3.f10973a + " 账号已在账号池中，已切换为当前账号", 1).show();
                        } else {
                            AccountRepo a7 = ServiceLocator.a();
                            String str4 = webLoginActivity.f9052J;
                            if (str4 == null) {
                                C3.l.j("platform");
                                throw null;
                            }
                            CookieAccount add = a7.add(str4, obj2, "网页登录");
                            z0 z0Var4 = webLoginActivity.f9053K;
                            if (z0Var4 == null) {
                                C3.l.j("cfg");
                                throw null;
                            }
                            Toast.makeText(webLoginActivity, "已保存到 " + z0Var4.f10973a + " 账号池：" + add.getLabel() + "，可在设置里一键测试", 1).show();
                        }
                        webLoginActivity.finish();
                        return;
                }
            }
        });
        linearLayout2.addView(textView, new LinearLayout.LayoutParams(k(54), k(44)));
        TextView textView2 = new TextView(this);
        z0 z0Var2 = this.f9053K;
        if (z0Var2 == null) {
            C3.l.j("cfg");
            throw null;
        }
        textView2.setText(z0Var2.f10973a + " · 验证码登录");
        textView2.setTextSize(16.0f);
        textView2.setGravity(17);
        textView2.setTextColor(Color.rgb(74, 45, 24));
        linearLayout2.addView(textView2, new LinearLayout.LayoutParams(0, k(44), 1.0f));
        Button button = new Button(this);
        button.setText("保存登录");
        button.setTextSize(12.0f);
        final int i6 = 1;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: k3.y0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ WebLoginActivity f10960b;

            {
                this.f10960b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Object obj;
                WebLoginActivity webLoginActivity = this.f10960b;
                switch (i6) {
                    case 0:
                        int i62 = WebLoginActivity.f9051L;
                        webLoginActivity.finish();
                        return;
                    default:
                        int i7 = WebLoginActivity.f9051L;
                        webLoginActivity.getClass();
                        CookieManager.getInstance().flush();
                        CookieManager cookieManager = CookieManager.getInstance();
                        z0 z0Var22 = webLoginActivity.f9053K;
                        if (z0Var22 == null) {
                            C3.l.j("cfg");
                            throw null;
                        }
                        String cookie = cookieManager.getCookie(z0Var22.f10975c);
                        if (cookie == null) {
                            CookieManager cookieManager2 = CookieManager.getInstance();
                            WebView webView = webLoginActivity.I;
                            if (webView == null) {
                                C3.l.j("web");
                                throw null;
                            }
                            String url = webView.getUrl();
                            if (url == null) {
                                url = "";
                            }
                            cookie = cookieManager2.getCookie(url);
                        }
                        String obj2 = K3.o.N0(cookie != null ? cookie : "").toString();
                        if (K3.o.u0(obj2) || !K3.o.k0(obj2, '=')) {
                            Toast.makeText(webLoginActivity, "还没检测到登录 Cookie，请在页面完成登录后再点保存", 1).show();
                            return;
                        }
                        String str = webLoginActivity.f9052J;
                        if (str == null) {
                            C3.l.j("platform");
                            throw null;
                        }
                        int hashCode = str.hashCode();
                        if (hashCode == 3616 ? !(!str.equals("qq") || K3.o.l0(obj2, "skey=") || K3.o.l0(obj2, "qqmusic_key=")) : hashCode == 3303874 ? !(!str.equals("kuwo") || K3.o.l0(obj2, "userid=") || K3.o.l0(obj2, "kwmid=")) : hashCode == 102404835 ? !(!str.equals("kugou") || K3.o.l0(obj2, "KuGoo=") || K3.o.l0(obj2, "kg_mid=")) : hashCode == 1842935563 && str.equals("netease") && !K3.o.l0(obj2, "MUSIC_U=") && !K3.o.l0(obj2, "MUSIC_A=")) {
                            Toast.makeText(webLoginActivity, "未检测到平台登录态，请确认已登录成功；也可以在设置里粘贴浏览器 Cookie", 1).show();
                            return;
                        }
                        AccountRepo a5 = ServiceLocator.a();
                        String str2 = webLoginActivity.f9052J;
                        if (str2 == null) {
                            C3.l.j("platform");
                            throw null;
                        }
                        Iterator<T> it = a5.pool(str2).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj = it.next();
                                if (C3.l.a(((CookieAccount) obj).getCookie(), obj2)) {
                                }
                            } else {
                                obj = null;
                            }
                        }
                        CookieAccount cookieAccount = (CookieAccount) obj;
                        if (cookieAccount != null) {
                            AccountRepo a6 = ServiceLocator.a();
                            String str3 = webLoginActivity.f9052J;
                            if (str3 == null) {
                                C3.l.j("platform");
                                throw null;
                            }
                            a6.activate(str3, cookieAccount.getId());
                            z0 z0Var3 = webLoginActivity.f9053K;
                            if (z0Var3 == null) {
                                C3.l.j("cfg");
                                throw null;
                            }
                            Toast.makeText(webLoginActivity, "这个 " + z0Var3.f10973a + " 账号已在账号池中，已切换为当前账号", 1).show();
                        } else {
                            AccountRepo a7 = ServiceLocator.a();
                            String str4 = webLoginActivity.f9052J;
                            if (str4 == null) {
                                C3.l.j("platform");
                                throw null;
                            }
                            CookieAccount add = a7.add(str4, obj2, "网页登录");
                            z0 z0Var4 = webLoginActivity.f9053K;
                            if (z0Var4 == null) {
                                C3.l.j("cfg");
                                throw null;
                            }
                            Toast.makeText(webLoginActivity, "已保存到 " + z0Var4.f10973a + " 账号池：" + add.getLabel() + "，可在设置里一键测试", 1).show();
                        }
                        webLoginActivity.finish();
                        return;
                }
            }
        });
        linearLayout2.addView(button, new LinearLayout.LayoutParams(k(88), k(44)));
        linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(-1, k(56)));
        this.I = new WebView(this);
        CookieManager cookieManager = CookieManager.getInstance();
        WebView webView = this.I;
        if (webView == null) {
            C3.l.j("web");
            throw null;
        }
        cookieManager.setAcceptThirdPartyCookies(webView, true);
        WebView webView2 = this.I;
        if (webView2 == null) {
            C3.l.j("web");
            throw null;
        }
        WebSettings settings = webView2.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setMixedContentMode(0);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setUserAgentString(settings.getUserAgentString() + " LiuliMusic/1.0");
        WebView webView3 = this.I;
        if (webView3 == null) {
            C3.l.j("web");
            throw null;
        }
        webView3.setWebViewClient(new WebViewClient());
        WebView webView4 = this.I;
        if (webView4 == null) {
            C3.l.j("web");
            throw null;
        }
        webView4.setWebChromeClient(new WebChromeClient());
        View view = this.I;
        if (view == null) {
            C3.l.j("web");
            throw null;
        }
        linearLayout.addView(view, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        setContentView(linearLayout);
        WebView webView5 = this.I;
        if (webView5 == null) {
            C3.l.j("web");
            throw null;
        }
        z0 z0Var3 = this.f9053K;
        if (z0Var3 != null) {
            webView5.loadUrl(z0Var3.f10974b);
        } else {
            C3.l.j("cfg");
            throw null;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        WebView webView;
        try {
            webView = this.I;
        } catch (Throwable th) {
            d.J(th);
        }
        if (webView == null) {
            C3.l.j("web");
            throw null;
        }
        webView.stopLoading();
        WebView webView2 = this.I;
        if (webView2 == null) {
            C3.l.j("web");
            throw null;
        }
        webView2.loadUrl("about:blank");
        WebView webView3 = this.I;
        if (webView3 == null) {
            C3.l.j("web");
            throw null;
        }
        webView3.destroy();
        super.onDestroy();
    }
}
