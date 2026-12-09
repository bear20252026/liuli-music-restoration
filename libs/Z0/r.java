package Z0;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import b.AbstractBinderC0529b;
import b.InterfaceC0530c;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class r implements Handler.Callback, ServiceConnection {

    /* renamed from: n, reason: collision with root package name */
    public final Context f7991n;

    /* renamed from: o, reason: collision with root package name */
    public final Handler f7992o;

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f7993p = new HashMap();

    /* renamed from: q, reason: collision with root package name */
    public HashSet f7994q = new HashSet();

    public r(Context context) {
        this.f7991n = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f7992o = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(q qVar) {
        boolean z4;
        ArrayDeque arrayDeque;
        boolean isLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = qVar.f7986a;
        if (isLoggable) {
            Log.d("NotifManCompat", "Processing component " + componentName + ", " + qVar.f7989d.size() + " queued tasks");
        }
        if (qVar.f7989d.isEmpty()) {
            return;
        }
        if (qVar.f7987b) {
            z4 = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.f7991n;
            boolean bindService = context.bindService(component, this, 33);
            qVar.f7987b = bindService;
            if (bindService) {
                qVar.f7990e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z4 = qVar.f7987b;
        }
        if (!z4 || qVar.f7988c == null) {
            b(qVar);
            return;
        }
        while (true) {
            arrayDeque = qVar.f7989d;
            o oVar = (o) arrayDeque.peek();
            if (oVar == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Sending task " + oVar);
                }
                oVar.a(qVar.f7988c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Log.d("NotifManCompat", "Remote service has died: " + componentName);
                }
            } catch (RemoteException e5) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e5);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(qVar);
    }

    public final void b(q qVar) {
        Handler handler = this.f7992o;
        ComponentName componentName = qVar.f7986a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i5 = qVar.f7990e;
        int i6 = i5 + 1;
        qVar.f7990e = i6;
        if (i6 <= 6) {
            int i7 = (1 << i5) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", "Scheduling retry for " + i7 + " ms");
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i7);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = qVar.f7989d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(qVar.f7990e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [b.a, java.lang.Object] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i5 = message.what;
        InterfaceC0530c interfaceC0530c = null;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        return false;
                    }
                    q qVar = (q) this.f7993p.get((ComponentName) message.obj);
                    if (qVar != null) {
                        a(qVar);
                    }
                    return true;
                }
                q qVar2 = (q) this.f7993p.get((ComponentName) message.obj);
                if (qVar2 != null) {
                    if (qVar2.f7987b) {
                        this.f7991n.unbindService(this);
                        qVar2.f7987b = false;
                    }
                    qVar2.f7988c = null;
                }
                return true;
            }
            p pVar = (p) message.obj;
            ComponentName componentName = pVar.f7984a;
            IBinder iBinder = pVar.f7985b;
            q qVar3 = (q) this.f7993p.get(componentName);
            if (qVar3 != null) {
                int i6 = AbstractBinderC0529b.f8607c;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC0530c.f8608a);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC0530c)) {
                        ?? obj = new Object();
                        obj.f8606c = iBinder;
                        interfaceC0530c = obj;
                    } else {
                        interfaceC0530c = (InterfaceC0530c) queryLocalInterface;
                    }
                }
                qVar3.f7988c = interfaceC0530c;
                qVar3.f7990e = 0;
                a(qVar3);
            }
            return true;
        }
        o oVar = (o) message.obj;
        String string = Settings.Secure.getString(this.f7991n.getContentResolver(), "enabled_notification_listeners");
        synchronized (s.f7995c) {
            if (string != null) {
                try {
                    if (!string.equals(s.f7996d)) {
                        String[] split = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(split.length);
                        for (String str : split) {
                            ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                            if (unflattenFromString != null) {
                                hashSet2.add(unflattenFromString.getPackageName());
                            }
                        }
                        s.f7997e = hashSet2;
                        s.f7996d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = s.f7997e;
        }
        if (!hashSet.equals(this.f7994q)) {
            this.f7994q = hashSet;
            List<ResolveInfo> queryIntentServices = this.f7991n.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : queryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", "Permission present on component " + componentName2 + ", not adding listener record.");
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            Iterator it = hashSet3.iterator();
            while (it.hasNext()) {
                ComponentName componentName3 = (ComponentName) it.next();
                if (!this.f7993p.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Adding listener record for " + componentName3);
                    }
                    this.f7993p.put(componentName3, new q(componentName3));
                }
            }
            Iterator it2 = this.f7993p.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", "Removing listener record for " + entry.getKey());
                    }
                    q qVar4 = (q) entry.getValue();
                    if (qVar4.f7987b) {
                        this.f7991n.unbindService(this);
                        qVar4.f7987b = false;
                    }
                    qVar4.f7988c = null;
                    it2.remove();
                }
            }
        }
        for (q qVar5 : this.f7993p.values()) {
            qVar5.f7989d.add(oVar);
            a(qVar5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Connected to service " + componentName);
        }
        this.f7992o.obtainMessage(1, new p(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Disconnected from service " + componentName);
        }
        this.f7992o.obtainMessage(2, componentName).sendToTarget();
    }
}
