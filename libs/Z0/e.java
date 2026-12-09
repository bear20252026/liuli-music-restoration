package Z0;

import B2.C;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.liuli.music.R;
import d1.AbstractC0640a;
import f1.AbstractC0703a;
import java.util.ArrayList;
import java.util.Iterator;
import m.C1001f;
import x1.y;
import z2.C1916u0;
import z2.j1;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f7961a;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f7965e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f7966f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f7967g;

    /* renamed from: h, reason: collision with root package name */
    public IconCompat f7968h;

    /* renamed from: j, reason: collision with root package name */
    public boolean f7970j;

    /* renamed from: k, reason: collision with root package name */
    public C f7971k;

    /* renamed from: l, reason: collision with root package name */
    public String f7972l;

    /* renamed from: m, reason: collision with root package name */
    public Bundle f7973m;

    /* renamed from: o, reason: collision with root package name */
    public final String f7975o;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f7977q;

    /* renamed from: r, reason: collision with root package name */
    public final Notification f7978r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList f7979s;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f7962b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f7963c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f7964d = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public boolean f7969i = true;

    /* renamed from: n, reason: collision with root package name */
    public int f7974n = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f7976p = 0;

    public e(Context context) {
        Notification notification = new Notification();
        this.f7978r = notification;
        this.f7961a = context;
        this.f7975o = "default_channel_id";
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f7979s = new ArrayList();
        this.f7977q = true;
    }

    public final void a(d dVar) {
        this.f7962b.add(dVar);
    }

    public final Notification b() {
        int i5;
        RemoteViews remoteViews;
        int i6;
        ArrayList arrayList;
        int i7;
        ArrayList arrayList2;
        new ArrayList();
        Bundle bundle = new Bundle();
        Context context = this.f7961a;
        String str = this.f7975o;
        Notification.Builder a5 = j.a(context, str);
        Notification notification = this.f7978r;
        a5.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(this.f7965e).setContentText(this.f7966f).setContentInfo(null).setContentIntent(this.f7967g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        IconCompat iconCompat = this.f7968h;
        h.b(a5, iconCompat == null ? null : AbstractC0640a.c(iconCompat, context));
        a5.setSubText(null).setUsesChronometer(this.f7970j).setPriority(0);
        Iterator it = this.f7962b.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            IconCompat a6 = dVar.a();
            Notification.Action.Builder a7 = h.a(a6 != null ? AbstractC0640a.c(a6, null) : null, dVar.f7959f, dVar.f7960g);
            Bundle bundle2 = dVar.f7954a;
            Bundle bundle3 = bundle2 != null ? new Bundle(bundle2) : new Bundle();
            boolean z4 = dVar.f7956c;
            bundle3.putBoolean("android.support.allowGeneratedReplies", z4);
            int i8 = Build.VERSION.SDK_INT;
            i.a(a7, z4);
            bundle3.putInt("android.support.action.semanticAction", 0);
            if (i8 >= 28) {
                k.b(a7, 0);
            }
            if (i8 >= 29) {
                l.c(a7, false);
            }
            if (i8 >= 31) {
                m.a(a7, false);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", dVar.f7957d);
            f.b(a7, bundle3);
            f.a(a5, f.d(a7));
        }
        Bundle bundle4 = this.f7973m;
        if (bundle4 != null) {
            bundle.putAll(bundle4);
        }
        int i9 = Build.VERSION.SDK_INT;
        a5.setShowWhen(this.f7969i);
        f.i(a5, false);
        f.g(a5, this.f7972l);
        f.j(a5, null);
        f.h(a5, false);
        g.b(a5, null);
        g.c(a5, 0);
        g.f(a5, this.f7974n);
        g.d(a5, null);
        g.e(a5, notification.sound, notification.audioAttributes);
        ArrayList arrayList3 = this.f7979s;
        ArrayList arrayList4 = this.f7963c;
        if (i9 < 28) {
            if (arrayList4 == null) {
                arrayList2 = null;
            } else {
                arrayList2 = new ArrayList(arrayList4.size());
                Iterator it2 = arrayList4.iterator();
                if (it2.hasNext()) {
                    AbstractC0703a.p(it2.next());
                    throw null;
                }
            }
            if (arrayList2 != null) {
                if (arrayList3 == null) {
                    arrayList3 = arrayList2;
                } else {
                    C1001f c1001f = new C1001f(arrayList3.size() + arrayList2.size());
                    c1001f.addAll(arrayList2);
                    c1001f.addAll(arrayList3);
                    arrayList3 = new ArrayList(c1001f);
                }
            }
        }
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                g.a(a5, (String) it3.next());
            }
        }
        ArrayList arrayList5 = this.f7964d;
        if (arrayList5.size() > 0) {
            if (this.f7973m == null) {
                this.f7973m = new Bundle();
            }
            Bundle bundle5 = this.f7973m.getBundle("android.car.EXTENSIONS");
            if (bundle5 == null) {
                bundle5 = new Bundle();
            }
            Bundle bundle6 = new Bundle(bundle5);
            Bundle bundle7 = new Bundle();
            int i10 = 0;
            while (i10 < arrayList5.size()) {
                String num = Integer.toString(i10);
                d dVar2 = (d) arrayList5.get(i10);
                Bundle bundle8 = new Bundle();
                IconCompat a8 = dVar2.a();
                if (a8 != null) {
                    arrayList = arrayList5;
                    i7 = a8.c();
                } else {
                    arrayList = arrayList5;
                    i7 = 0;
                }
                bundle8.putInt("icon", i7);
                bundle8.putCharSequence("title", dVar2.f7959f);
                bundle8.putParcelable("actionIntent", dVar2.f7960g);
                Bundle bundle9 = dVar2.f7954a;
                Bundle bundle10 = bundle9 != null ? new Bundle(bundle9) : new Bundle();
                bundle10.putBoolean("android.support.allowGeneratedReplies", dVar2.f7956c);
                bundle8.putBundle("extras", bundle10);
                bundle8.putParcelableArray("remoteInputs", null);
                bundle8.putBoolean("showsUserInterface", dVar2.f7957d);
                bundle8.putInt("semanticAction", 0);
                bundle7.putBundle(num, bundle8);
                i10++;
                arrayList5 = arrayList;
            }
            bundle5.putBundle("invisible_actions", bundle7);
            bundle6.putBundle("invisible_actions", bundle7);
            if (this.f7973m == null) {
                this.f7973m = new Bundle();
            }
            this.f7973m.putBundle("android.car.EXTENSIONS", bundle5);
            bundle.putBundle("android.car.EXTENSIONS", bundle6);
        }
        int i11 = Build.VERSION.SDK_INT;
        a5.setExtras(this.f7973m);
        RemoteViews remoteViews2 = null;
        i.e(a5, null);
        j.b(a5, 0);
        j.e(a5, null);
        j.f(a5, null);
        j.g(a5, 0L);
        j.d(a5, 0);
        if (!TextUtils.isEmpty(str)) {
            a5.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
        }
        if (i11 >= 28) {
            Iterator it4 = arrayList4.iterator();
            if (it4.hasNext()) {
                AbstractC0703a.p(it4.next());
                throw null;
            }
        }
        if (i11 >= 29) {
            l.a(a5, this.f7977q);
            l.b(a5, null);
        }
        if (i11 >= 31 && (i6 = this.f7976p) != 0) {
            m.b(a5, i6);
        }
        C c5 = this.f7971k;
        if (c5 != null && y.f16720a >= 21) {
            Notification.MediaStyle a9 = j1.a();
            int[] iArr = (int[]) c5.f452q;
            C1916u0 c1916u0 = (C1916u0) c5.f451p;
            j1.c(a5, j1.b(a9, iArr, c1916u0));
            Bundle bundle11 = new Bundle();
            bundle11.putBundle("androidx.media3.session", c1916u0.f18260a.f17750j.b());
            a5.addExtras(bundle11);
        }
        if (c5 == null) {
            i5 = 0;
            remoteViews = null;
        } else if (y.f16720a >= 21) {
            remoteViews = null;
            i5 = 0;
        } else {
            remoteViews = c5.A(R.layout.media3_notification_template_media);
            int size = ((e) c5.f450o).f7962b.size();
            int[] iArr2 = (int[]) c5.f452q;
            if (iArr2 != null) {
                int min = Math.min(iArr2.length, 3);
                remoteViews.removeAllViews(R.id.media_actions);
                if (min > 0) {
                    for (int i12 = 0; i12 < min; i12++) {
                        if (i12 >= size) {
                            throw new IllegalArgumentException(String.format("setShowActionsInCompactView: action %d out of bounds (max %d)", Integer.valueOf(i12), Integer.valueOf(size - 1)));
                        }
                        remoteViews.addView(R.id.media_actions, c5.G((d) ((e) c5.f450o).f7962b.get(iArr2[i12])));
                    }
                }
            }
            i5 = 0;
            remoteViews.setViewVisibility(R.id.end_padder, 0);
            remoteViews.setViewVisibility(R.id.cancel_action, 8);
        }
        Notification build = a5.build();
        if (remoteViews != null) {
            build.contentView = remoteViews;
        }
        if (c5 != null) {
            if (y.f16720a < 21) {
                int min2 = Math.min(((e) c5.f450o).f7962b.size(), 5);
                remoteViews2 = c5.A(min2 <= 3 ? R.layout.media3_notification_template_big_media_narrow : R.layout.media3_notification_template_big_media);
                remoteViews2.removeAllViews(R.id.media_actions);
                if (min2 > 0) {
                    for (int i13 = i5; i13 < min2; i13++) {
                        remoteViews2.addView(R.id.media_actions, c5.G((d) ((e) c5.f450o).f7962b.get(i13)));
                    }
                }
                remoteViews2.setViewVisibility(R.id.cancel_action, 8);
            }
            if (remoteViews2 != null) {
                build.bigContentView = remoteViews2;
            }
        }
        if (c5 != null) {
            this.f7971k.getClass();
        }
        if (c5 != null) {
            Bundle bundle12 = build.extras;
        }
        return build;
    }

    public final void c(PendingIntent pendingIntent) {
        this.f7967g = pendingIntent;
    }

    public final void d(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 5120) {
            charSequence = charSequence.subSequence(0, 5120);
        }
        this.f7966f = charSequence;
    }

    public final void e(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 5120) {
            charSequence = charSequence.subSequence(0, 5120);
        }
        this.f7965e = charSequence;
    }

    public final void f(PendingIntent pendingIntent) {
        this.f7978r.deleteIntent = pendingIntent;
    }

    public final void g() {
        this.f7972l = "media3_group_key";
    }

    public final void h(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f7961a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f8505k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f8507b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f7968h = iconCompat;
    }

    public final void i() {
        this.f7978r.flags &= -3;
    }

    public final void j() {
        this.f7978r.flags |= 8;
    }

    public final void k(boolean z4) {
        this.f7969i = z4;
    }

    public final void l(int i5) {
        this.f7978r.icon = i5;
    }

    public final void m(C c5) {
        if (this.f7971k != c5) {
            this.f7971k = c5;
            if (((e) c5.f450o) != this) {
                c5.f450o = this;
                m(c5);
            }
        }
    }

    public final void n(boolean z4) {
        this.f7970j = z4;
    }

    public final void o() {
        this.f7974n = 1;
    }

    public final void p(long j5) {
        this.f7978r.when = j5;
    }
}
