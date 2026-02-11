package defpackage;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cghk extends cayl {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/notification2o/CancelNotificationHandler");
    public final Map b;
    private final eosc c;
    private final fcsu d;
    private final cglm e;
    private final cgkb f;
    private final cgio g;
    private final kwx h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cghk(Context context, eosc eoscVar, fcsu fcsuVar, Map map, cglm cglmVar, cgkb cgkbVar, cgio cgioVar) {
        this.h = new kwx(context);
        this.c = eoscVar;
        this.d = fcsuVar;
        this.b = map;
        this.e = cglmVar;
        this.f = cgkbVar;
        this.g = cgioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(final cglf cglfVar, final List list) {
        if (!list.isEmpty()) {
            eika.l(eijx.h(new eooy() { // from class: cghi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.eooy
                public final ListenableFuture a() {
                    cglf cglfVar2;
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (true) {
                        cglfVar2 = cglfVar;
                        if (!it.hasNext()) {
                            break;
                        }
                        StatusBarNotification statusBarNotification = (StatusBarNotification) it.next();
                        arrayList.add(new cggs(cglfVar2, Optional.ofNullable(statusBarNotification.getTag()), statusBarNotification.getNotification().extras, kwq.b(statusBarNotification.getNotification())));
                    }
                    Map map = this.a.b;
                    cgjn cgjnVar = (cgjn) map.get(cglf.NT_DIRECTOR);
                    cgjnVar.getClass();
                    eiju eijuVarA = cgjnVar.a(arrayList);
                    eiju eijuVarE = eijx.e(null);
                    if (map.containsKey(cglfVar2)) {
                        cgjn cgjnVar2 = (cgjn) map.get(cglfVar2);
                        cgjnVar2.getClass();
                        eijuVarE = cgjnVar2.a(arrayList);
                    }
                    return eijx.m(eijuVarA, eijuVarE).a(new Callable() { // from class: cghh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return null;
                        }
                    }, eoqg.a);
                }
            }, this.c), new cghj(), eoqg.a);
            return;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleNotifications");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrdVar.X(cgey.n, cglfVar);
        ekrdVar.X(cgey.d, null);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/notification2o/CancelNotificationHandler", "runCancelCallbacks", 147, "CancelNotificationHandler.java")).q("No notifications given, not running cancel callbacks");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    @Override // defpackage.cayl, defpackage.cazg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final caya a() {
        caxz caxzVarL = caya.l();
        Long l = (Long) this.d.b();
        l.getClass();
        caxzVarL.d(l.intValue());
        if (this.h.i()) {
            cgkb cgkbVar = this.f;
            if (cgkbVar.k(cgkbVar.f())) {
                caxzVarL.b(caze.WAKELOCK);
            } else {
                caxzVarL.b(caze.FOREGROUND_SERVICE);
                ((caxk) caxzVarL).b = this.g.a();
            }
        }
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("CancelNotificationHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cgjp.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayl, defpackage.cazg
    public final String f() {
        return "shared_notification_queue_name";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cayl
    public final eiju j(cayy cayyVar, ekgb ekgbVar) {
        for (int i = 0; i < ((ekoe) ekgbVar).c; i++) {
            cgjp cgjpVar = (cgjp) ekgbVar.get(i);
            if ((cgjpVar.b & 2) != 0) {
                cglf cglfVarB = cglf.b(cgjpVar.c);
                if (cglfVarB == null) {
                    cglfVarB = cglf.NT_UNKNOWN;
                }
                String str = cgjpVar.d;
                cglm cglmVar = this.e;
                StatusBarNotification statusBarNotificationA = cglmVar.a(cglfVarB, str);
                if (cglm.f(statusBarNotificationA)) {
                    cglmVar.d(statusBarNotificationA);
                    statusBarNotificationA.getClass();
                    k(cglfVarB, Arrays.asList(statusBarNotificationA));
                } else {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleNotifications");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cgey.n, cglfVarB);
                    ekrdVar.X(cgey.d, str);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/notification2o/CancelNotificationHandler", "cancelNotification", 130, "CancelNotificationHandler.java")).q("No active notification to cancel");
                }
            } else {
                cglf cglfVarB2 = cglf.b(cgjpVar.c);
                if (cglfVarB2 == null) {
                    cglfVarB2 = cglf.NT_UNKNOWN;
                }
                cglm cglmVar2 = this.e;
                List listC = cglmVar2.c(cglfVarB2);
                if (listC.isEmpty()) {
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleNotifications");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(cgey.n, cglfVarB2);
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/notification2o/CancelNotificationHandler", "cancelNotificationsOfType", 108, "CancelNotificationHandler.java")).q("No active status bar notification of this type exists, cancelNotificationsOfType does nothing");
                } else {
                    Iterator it = listC.iterator();
                    while (it.hasNext()) {
                        cglmVar2.d((StatusBarNotification) it.next());
                    }
                    k(cglfVarB2, listC);
                    ekrw ekrwVarH3 = a.h();
                    ekrwVarH3.X(eksq.a, "BugleNotifications");
                    ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                    ekrdVar3.X(cgey.n, cglfVarB2);
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/notification2o/CancelNotificationHandler", "cancelNotificationsOfType", 119, "CancelNotificationHandler.java")).q("Cancelled the active status bar notifications that match the type");
                }
            }
        }
        return eijx.e(cbcw.i());
    }
}
