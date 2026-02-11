package defpackage;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kww implements Handler.Callback, ServiceConnection {
    public final Handler a;
    private final Context b;
    private final HandlerThread c;
    private final Map d = new HashMap();
    private Set e = new HashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public kww(Context context) {
        this.b = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        this.c = handlerThread;
        handlerThread.start();
        this.a = new Handler(handlerThread.getLooper(), this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void a(kwv kwvVar) {
        if (kwvVar.b) {
            this.b.unbindService(this);
            kwvVar.b = false;
        }
        kwvVar.c = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(kwv kwvVar) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Log.d("NotifManCompat", "Processing component " + kwvVar.a + ", " + kwvVar.d.size() + " queued tasks");
        }
        ArrayDeque arrayDeque = kwvVar.d;
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (!kwvVar.b) {
            Intent intent = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL");
            ComponentName componentName = kwvVar.a;
            Intent component = intent.setComponent(componentName);
            Context context = this.b;
            boolean zBindService = context.bindService(component, this, 33);
            kwvVar.b = zBindService;
            if (zBindService) {
                kwvVar.e = 0;
            } else {
                Objects.toString(componentName);
                Log.w("NotifManCompat", "Unable to bind to listener ".concat(String.valueOf(componentName)));
                context.unbindService(this);
            }
            if (kwvVar.b) {
            }
        } else if (kwvVar.c != null) {
            while (true) {
                kwt kwtVar = (kwt) arrayDeque.peek();
                if (kwtVar == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Log.d("NotifManCompat", a.l(kwtVar, "Sending task "));
                    }
                    INotificationSideChannel iNotificationSideChannel = kwvVar.c;
                    Notification notification = kwtVar.d;
                    iNotificationSideChannel.notify(kwtVar.a, kwtVar.b, kwtVar.c, notification);
                    arrayDeque.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        ComponentName componentName2 = kwvVar.a;
                        Objects.toString(componentName2);
                        Log.d("NotifManCompat", "Remote service has died: ".concat(String.valueOf(componentName2)));
                    }
                } catch (RemoteException e) {
                    ComponentName componentName3 = kwvVar.a;
                    Objects.toString(componentName3);
                    Log.w("NotifManCompat", "RemoteException communicating with ".concat(String.valueOf(componentName3)), e);
                }
            }
            if (kwvVar.d.isEmpty()) {
                return;
            }
            c(kwvVar);
            return;
        }
        c(kwvVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(kwv kwvVar) {
        ComponentName componentName = kwvVar.a;
        Handler handler = this.a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = kwvVar.e;
        int i2 = i + 1;
        kwvVar.e = i2;
        if (i2 <= 6) {
            int i3 = (1 << i) * 1000;
            if (Log.isLoggable("NotifManCompat", 3)) {
                Log.d("NotifManCompat", a.e(i3, "Scheduling retry for ", " ms"));
            }
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), i3);
            return;
        }
        StringBuilder sb = new StringBuilder("Giving up on delivering ");
        ArrayDeque arrayDeque = kwvVar.d;
        sb.append(arrayDeque.size());
        sb.append(" tasks to ");
        sb.append(componentName);
        sb.append(" after ");
        sb.append(kwvVar.e);
        sb.append(" retries");
        Log.w("NotifManCompat", sb.toString());
        arrayDeque.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Set set;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                kwu kwuVar = (kwu) message.obj;
                ComponentName componentName = kwuVar.a;
                IBinder iBinder = kwuVar.b;
                kwv kwvVar = (kwv) this.d.get(componentName);
                if (kwvVar != null) {
                    kwvVar.c = INotificationSideChannel.Stub.asInterface(iBinder);
                    kwvVar.e = 0;
                    b(kwvVar);
                }
                return true;
            }
            if (i == 2) {
                kwv kwvVar2 = (kwv) this.d.get((ComponentName) message.obj);
                if (kwvVar2 != null) {
                    a(kwvVar2);
                }
                return true;
            }
            if (i != 3) {
                return false;
            }
            kwv kwvVar3 = (kwv) this.d.get((ComponentName) message.obj);
            if (kwvVar3 != null) {
                b(kwvVar3);
            }
            return true;
        }
        kwt kwtVar = (kwt) message.obj;
        Context context = this.b;
        Object obj = kwx.a;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (kwx.a) {
            if (string != null) {
                if (!string.equals(kwx.b)) {
                    String[] strArrSplit = string.split(":", -1);
                    HashSet hashSet = new HashSet(strArrSplit.length);
                    for (String str : strArrSplit) {
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                        if (componentNameUnflattenFromString != null) {
                            hashSet.add(componentNameUnflattenFromString.getPackageName());
                        }
                    }
                    kwx.c = hashSet;
                    kwx.b = string;
                }
                set = kwx.c;
            } else {
                set = kwx.c;
            }
        }
        if (!set.equals(this.e)) {
            this.e = set;
            List<ResolveInfo> listQueryIntentServices = this.b.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet2 = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (set.contains(resolveInfo.serviceInfo.packageName)) {
                    ComponentName componentName2 = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        Log.w("NotifManCompat", a.h(componentName2, "Permission present on component ", ", not adding listener record."));
                    } else {
                        hashSet2.add(componentName2);
                    }
                }
            }
            for (ComponentName componentName3 : hashSet2) {
                Map map = this.d;
                if (!map.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName3);
                        Log.d("NotifManCompat", "Adding listener record for ".concat(String.valueOf(componentName3)));
                    }
                    map.put(componentName3, new kwv(componentName3));
                }
            }
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (!hashSet2.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Object key = entry.getKey();
                        Objects.toString(key);
                        Log.d("NotifManCompat", "Removing listener record for ".concat(String.valueOf(key)));
                    }
                    a((kwv) entry.getValue());
                    it.remove();
                }
            }
        }
        for (kwv kwvVar4 : this.d.values()) {
            kwvVar4.d.add(kwtVar);
            b(kwvVar4);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            Log.d("NotifManCompat", "Connected to service ".concat(String.valueOf(componentName)));
        }
        this.a.obtainMessage(1, new kwu(componentName, iBinder)).sendToTarget();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            Log.d("NotifManCompat", "Disconnected from service ".concat(String.valueOf(componentName)));
        }
        this.a.obtainMessage(2, componentName).sendToTarget();
    }
}
