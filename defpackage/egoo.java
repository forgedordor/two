package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egoo {
    public static final ekrg a = ekrg.c("com/google/apps/tiktok/concurrent/ForegroundServiceTracker");
    public final egog e;
    public Service h;
    public int i;
    public egol j;
    private final Context k;
    private final Executor l;
    private final NotificationManager m;
    private final egoh n;
    private final Class o;
    private final Runnable p;
    public final Object b = new Object();
    public final IdentityHashMap c = new IdentityHashMap(10);
    public final ekfe d = new ekfe();
    public final ekni f = new ekfg();
    public egon g = egon.STOPPED;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egoo(Context context, egog egogVar, final eosd eosdVar, NotificationManager notificationManager, egoh egohVar, Class cls) {
        this.k = context;
        this.e = egogVar;
        this.l = new eoss(eosdVar);
        this.n = egohVar;
        this.m = notificationManager;
        this.o = cls;
        this.p = new Runnable() { // from class: egoi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                final egoo egooVar = this.a;
                eosdVar.execute(new Runnable() { // from class: egok
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        egoo egooVar2 = egooVar;
                        Object obj = egooVar2.b;
                        boolean zB = egooVar2.e.b();
                        synchronized (obj) {
                            boolean z = false;
                            if (!zB) {
                                try {
                                    if (!egooVar2.c.isEmpty()) {
                                        z = true;
                                    }
                                } finally {
                                }
                            }
                            int iOrdinal = egooVar2.g.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal == 2 && !z) {
                                    egooVar2.d();
                                }
                            } else if (z) {
                                egooVar2.b(egooVar2.a(null).a);
                            }
                        }
                    }
                });
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int g() {
        ekni ekniVar = this.f;
        if (ekniVar.isEmpty()) {
            return this.n.a();
        }
        Iterator it = ekniVar.i().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= ((Integer) it.next()).intValue();
        }
        return iIntValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final egol a(egol egolVar) {
        IdentityHashMap identityHashMap = this.c;
        ejwl.m(!identityHashMap.isEmpty(), "Can't select a best notification if thare are none");
        egol egolVar2 = null;
        for (egol egolVar3 : identityHashMap.values()) {
            if (egolVar2 != null) {
                int i = egolVar3.b;
                int i2 = egolVar2.b;
                if (i2 < i || (egolVar == egolVar3 && i2 == egolVar.b)) {
                }
            }
            egolVar2 = egolVar3;
        }
        return egolVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Notification notification) throws Throwable {
        ComponentName componentNameStartForegroundService;
        eihr eihrVarT;
        ejwl.l(this.g == egon.STOPPED);
        Context context = this.k;
        Intent intent = new Intent(context, (Class<?>) this.o);
        intent.putExtra("fallback_notification", notification);
        this.g = egon.STARTING;
        long j = eiid.a;
        context.getClass();
        Intent intent2 = new Intent(intent);
        eihr eihrVar = null;
        try {
            eihrVarT = eiid.t(intent2);
            try {
                componentNameStartForegroundService = context.startForegroundService(intent2);
                try {
                    fczl.a(eihrVarT, null);
                    if (componentNameStartForegroundService == null || !fdbq.f(context.getPackageName(), componentNameStartForegroundService.getPackageName())) {
                        eihrVarT.a();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (componentNameStartForegroundService != null) {
                        if (eihrVarT != null) {
                        }
                        eihrVar.a();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        fczl.a(eihrVarT, th2);
                        throw th3;
                    } catch (Throwable th4) {
                        th = th4;
                        componentNameStartForegroundService = null;
                        if (componentNameStartForegroundService != null || !fdbq.f(context.getPackageName(), componentNameStartForegroundService.getPackageName())) {
                            if (eihrVarT != null) {
                                fdbq.c("early");
                            } else {
                                eihrVar = eihrVarT;
                            }
                            eihrVar.a();
                        }
                        throw th;
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            componentNameStartForegroundService = null;
            eihrVarT = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Service service, Notification notification) {
        if (Build.VERSION.SDK_INT < 29) {
            service.startForeground(174344743, notification);
            return;
        }
        int iG = g();
        if (iG == 0) {
            ((ekrd) ((ekrd) a.h()).h("com/google/apps/tiktok/concurrent/ForegroundServiceTracker", "startShortService", 371, "ForegroundServiceTracker.java")).q("starting foregroundService with type=none");
            iG = 0;
        }
        service.startForeground(174344743, notification, iG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        egon egonVar = this.g;
        ejwl.p(egonVar == egon.STARTED, "Destroyed in wrong state %s", egonVar);
        this.g = egon.STOPPED;
        this.h.stopForeground(true);
        this.j = null;
        this.h.stopSelf(this.i);
        this.h = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(egol egolVar) {
        Service service;
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && (service = this.h) != null && service.getForegroundServiceType() != g()) {
            z = true;
        }
        egol egolVar2 = this.j;
        egol egolVarA = a(egolVar);
        this.j = egolVarA;
        if (z || egolVar2 != egolVarA) {
            c(this.h, egolVarA.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(final ListenableFuture listenableFuture, Notification notification, final int i) {
        if (listenableFuture.isDone()) {
            return;
        }
        NotificationManager notificationManager = this.m;
        if (!notificationManager.areNotificationsEnabled()) {
            ((ekrd) ((ekrd) a.j()).h("com/google/apps/tiktok/concurrent/ForegroundServiceTracker", "attachForegroundService", 183, "ForegroundServiceTracker.java")).q("User disabled notifications for app");
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel(notification.getChannelId());
        int importance = notificationChannel.getImportance();
        if (notificationChannel.getImportance() < 2) {
            ((ekrd) ((ekrd) a.j()).h("com/google/apps/tiktok/concurrent/ForegroundServiceTracker", "attachForegroundService", 191, "ForegroundServiceTracker.java")).q("User blocked notification channel");
        }
        notification.category = "service";
        notification.flags |= 256;
        notification.flags |= 34;
        egol egolVar = new egol(notification, importance, eiiy.d());
        synchronized (this.b) {
            this.f.add(Integer.valueOf(i));
            this.d.t(listenableFuture, eiik.b());
            IdentityHashMap identityHashMap = this.c;
            egol egolVar2 = (egol) identityHashMap.get(listenableFuture);
            if (egolVar2 == null) {
                listenableFuture.b(new Runnable() { // from class: egoj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.lang.Runnable
                    public final void run() {
                        ListenableFuture listenableFuture2 = listenableFuture;
                        int i2 = i;
                        egoo egooVar = this.a;
                        synchronized (egooVar.b) {
                            IdentityHashMap identityHashMap2 = egooVar.c;
                            egol egolVar3 = (egol) identityHashMap2.remove(listenableFuture2);
                            egooVar.d.d(listenableFuture2);
                            if (egooVar.g.ordinal() == 2 && egolVar3 == egooVar.j) {
                                if (identityHashMap2.isEmpty()) {
                                    egooVar.d();
                                } else {
                                    egooVar.f.remove(Integer.valueOf(i2));
                                    egooVar.e(null);
                                }
                            }
                        }
                    }
                }, this.l);
                identityHashMap.put(listenableFuture, egolVar);
            } else if (egolVar2.b <= egolVar.b) {
                identityHashMap.put(listenableFuture, egolVar);
            }
            egog egogVar = this.e;
            Runnable runnable = this.p;
            synchronized (egogVar.a) {
                egogVar.b.add(runnable);
            }
            if (!this.e.b()) {
                int iOrdinal = this.g.ordinal();
                if (iOrdinal == 0) {
                    b(egolVar.a);
                } else if (iOrdinal == 2) {
                    e(this.j);
                }
            }
        }
    }
}
