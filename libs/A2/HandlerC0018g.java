package A2;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.util.Log;
import f1.AbstractC0703a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import z2.B0;

/* renamed from: A2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class HandlerC0018g extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f218a = 0;

    /* renamed from: b, reason: collision with root package name */
    public Object f219b;

    /* renamed from: c, reason: collision with root package name */
    public Object f220c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0018g(B0 b02, Looper looper) {
        super(looper);
        this.f220c = b02;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        switch (this.f218a) {
            case 0:
                WeakReference weakReference = (WeakReference) this.f220c;
                if (weakReference == null) {
                    return;
                }
                Messenger messenger = (Messenger) weakReference.get();
                C0020i c0020i = (C0020i) ((WeakReference) this.f219b).get();
                if (messenger == null || c0020i == null) {
                    return;
                }
                Bundle data = message.getData();
                e0.a(data);
                try {
                    int i5 = message.what;
                    if (i5 == 1) {
                        e0.a(data.getBundle("data_root_hints"));
                        data.getString("data_media_item_id");
                        return;
                    }
                    if (i5 != 2) {
                        if (i5 != 3) {
                            Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                            return;
                        }
                        e0.a(data.getBundle("data_options"));
                        e0.a(data.getBundle("data_notify_children_changed_options"));
                        String string = data.getString("data_media_item_id");
                        ArrayList parcelableArrayList = data.getParcelableArrayList("data_media_item_list");
                        Parcelable.Creator<C0022k> creator = C0022k.CREATOR;
                        if (parcelableArrayList != null) {
                            ArrayList arrayList = new ArrayList();
                            for (int i6 = 0; i6 < parcelableArrayList.size(); i6++) {
                                arrayList.add(android.support.v4.media.session.b.j((Parcelable) parcelableArrayList.get(i6), creator));
                            }
                        }
                        if (c0020i.f231g != messenger) {
                            return;
                        }
                        if (string != null) {
                            AbstractC0703a.p(c0020i.f229e.get(string));
                        }
                        if (C0023l.f240b) {
                            Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + string);
                            return;
                        }
                        return;
                    }
                    return;
                } catch (BadParcelableException unused) {
                    Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                    return;
                }
            default:
                super.handleMessage(message);
                return;
        }
    }

    public HandlerC0018g(C0020i c0020i) {
        this.f219b = new WeakReference(c0020i);
    }
}
