package defpackage;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import androidx.car.app.model.Alert;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.DesugarArrays;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgij extends cayl {
    public static final eksp a = eksp.c("BugleNotifications");
    public final kwx b;
    public final eosc c;
    public final eosc d;
    public final cgjf e;
    public final cglm f;
    public final cgkb g;
    public final Map h;
    public final Optional i;
    public final Optional j;
    public final fcsu k;
    public final dzuc l;
    public final cogw m;
    public final crnp n;
    private final Map o;
    private final cgio p;
    private final fcsu q;
    private final fcsu r;
    private final arpv s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgij(Map map, Context context, eosc eoscVar, eosc eoscVar2, cgjf cgjfVar, cglm cglmVar, cgkb cgkbVar, Map map2, Optional optional, Optional optional2, cgio cgioVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, arpv arpvVar, dzuc dzucVar, cogw cogwVar, crnp crnpVar) {
        this.b = new kwx(context);
        this.o = map;
        this.c = eoscVar;
        this.d = eoscVar2;
        this.e = cgjfVar;
        this.f = cglmVar;
        this.g = cgkbVar;
        this.h = map2;
        this.i = optional;
        this.j = optional2;
        this.p = cgioVar;
        this.q = fcsuVar;
        this.r = fcsuVar2;
        this.k = fcsuVar3;
        this.l = dzucVar;
        this.m = cogwVar;
        this.n = crnpVar;
        this.s = arpvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static cbcw k(List list) {
        cbcw cbcwVarI = cbcw.i();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cbcw cbcwVar = (cbcw) it.next();
            if (cbcwVar == cbcw.m()) {
                return cbcw.m();
            }
            if (cbcwVar == cbcw.k()) {
                cbcwVarI = cbcw.k();
            }
        }
        return cbcwVarI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0062  */
    @Override // defpackage.cayl, defpackage.cazg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final caya a() {
        caxz caxzVarL = caya.l();
        Long l = (Long) this.q.b();
        l.getClass();
        caxzVarL.c(l.intValue());
        Long l2 = (Long) this.r.b();
        l2.getClass();
        caxzVarL.d(l2.intValue());
        if (((eoth) ((arpp) this.s).a.b()).a("bugle.use_wakelock_for_pwq") || !this.b.i()) {
            caxzVarL.b(caze.WAKELOCK);
        } else {
            cgkb cgkbVar = this.g;
            if (!cgkbVar.k(cgkbVar.f())) {
                caxzVarL.b(caze.FOREGROUND_SERVICE);
                ((caxk) caxzVarL).b = this.p.a();
            }
        }
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("CreateNotificationHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return cgkl.a.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayl, defpackage.cazg
    public final String f() {
        return "shared_notification_queue_name";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v18, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cayl
    public final eiju j(cayy cayyVar, ekgb ekgbVar) {
        EnumMap enumMap = new EnumMap(cglf.class);
        for (int i = 0; i < ((ekoe) ekgbVar).c; i++) {
            cgkl cgklVar = (cgkl) ekgbVar.get(i);
            cglf cglfVarB = cglf.b(cgklVar.e);
            if (cglfVarB == null) {
                cglfVarB = cglf.NT_UNKNOWN;
            }
            List arrayList = (List) enumMap.get(cglfVarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(cgklVar);
            enumMap.put((EnumMap) cglfVarB, (cglf) arrayList);
        }
        ekfw ekfwVar = new ekfw();
        for (Map.Entry entry : enumMap.entrySet()) {
            final cglf cglfVar = (cglf) entry.getKey();
            Map map = this.o;
            if (map.containsKey(cglfVar)) {
                List list = (List) entry.getValue();
                if (list.isEmpty()) {
                    eksl ekslVar = (eksl) a.j();
                    ekslVar.X(cgey.n, cglfVar);
                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createAllNotifications", 219, "CreateNotificationHandler.java")).q("Missing inputs for notification type, not creating notification");
                } else {
                    final cgiw cgiwVar = (cgiw) map.get(cglfVar);
                    cgiwVar.getClass();
                    ekgb ekgbVarB = cgiwVar.c().b(ekgb.n(list));
                    this.l.e(dzfh.c("CreateNotificationLatency_", cglfVar));
                    eiju eijuVarE = eijx.e(cbcw.i());
                    final ArrayList arrayList2 = new ArrayList();
                    int size = ekgbVarB.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        final cgkl cgklVar2 = (cgkl) ekgbVarB.get(i2);
                        eijuVarE = eijuVarE.i(new eooz() { // from class: cghq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.eooz
                            public final ListenableFuture a(Object obj) {
                                arrayList2.add((cbcw) obj);
                                final cgij cgijVar = this.a;
                                final cglf cglfVar2 = cglfVar;
                                final cgiw cgiwVar2 = cgiwVar;
                                final cgkl cgklVar3 = cgklVar2;
                                eiju eijuVarL = cgijVar.l(cgiwVar2);
                                eooz eoozVar = new eooz() { // from class: cgho
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.eooz
                                    public final ListenableFuture a(Object obj2) {
                                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                                        cglf cglfVar3 = cglfVar2;
                                        if (!zBooleanValue) {
                                            eksl ekslVar2 = (eksl) cgij.a.h();
                                            ekslVar2.X(cgey.n, cglfVar3);
                                            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createNotificationFromInputData", 299, "CreateNotificationHandler.java")).q("shouldShow=false, so not creating notification");
                                            return eijx.e(cbcw.k());
                                        }
                                        cgkl cgklVar4 = cgklVar3;
                                        final cgiw cgiwVar3 = cgiwVar2;
                                        final cgij cgijVar2 = cgijVar;
                                        eiju eijuVarA = cgiwVar3.a((List) Collection.EL.stream((List) Collection.EL.stream(cgijVar2.f.c(cglfVar3)).filter(new cgig()).collect(Collectors.toCollection(new cgif()))).map(new Function() { // from class: cghv
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            /* renamed from: andThen */
                                            public final /* synthetic */ Function mo536andThen(Function function) {
                                                return Function$CC.$default$andThen(this, function);
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // java.util.function.Function
                                            public final Object apply(Object obj3) {
                                                eksp ekspVar = cgij.a;
                                                return ((StatusBarNotification) obj3).getNotification().extras;
                                            }

                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            public final /* synthetic */ Function compose(Function function) {
                                                return Function$CC.$default$compose(this, function);
                                            }
                                        }).collect(Collectors.toCollection(new cgif())), cgiwVar3.c().c(cgklVar4));
                                        final boolean z = cgklVar4.f;
                                        return eijuVarA.i(new eooz() { // from class: cgid
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            /* JADX DEBUG: Multi-variable search result rejected for r3v14, resolved type: E */
                                            /* JADX DEBUG: Multi-variable search result rejected for r6v3, resolved type: E */
                                            /* JADX WARN: Multi-variable type inference failed */
                                            /* JADX WARN: Removed duplicated region for block: B:17:0x00fc  */
                                            /* JADX WARN: Removed duplicated region for block: B:18:0x0132  */
                                            /* JADX WARN: Removed duplicated region for block: B:50:0x02af  */
                                            @Override // defpackage.eooz
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                            */
                                            public final ListenableFuture a(Object obj3) {
                                                final cgij cgijVar3;
                                                Optional optional;
                                                cgiw cgiwVar4;
                                                String id;
                                                cgij cgijVar4;
                                                final cgjf cgjfVar;
                                                final cgjh cgjhVar;
                                                eiju eijuVarI;
                                                String str;
                                                cgid cgidVar = this;
                                                cgkc cgkcVar = (cgkc) obj3;
                                                final ArrayList arrayList3 = new ArrayList();
                                                final cgiw cgiwVar5 = cgiwVar3;
                                                String str2 = "createNotificationFromCreationPackage";
                                                if (cgkcVar == null) {
                                                    eksl ekslVar3 = (eksl) cgij.a.h();
                                                    ekslVar3.X(cgey.n, cgiwVar5.d());
                                                    ((eksl) ekslVar3.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createNotificationFromCreationPackage", 344, "CreateNotificationHandler.java")).q("Notification creation package is null, not creating notification");
                                                    return eijx.e(cbcw.m());
                                                }
                                                ekgb ekgbVarA = cgkcVar.a();
                                                Optional optionalF = cgiwVar5.f();
                                                final Optional optionalB = cgkcVar.b();
                                                int i3 = 0;
                                                long epochMilli = -2147483648L;
                                                while (true) {
                                                    cgijVar3 = cgijVar2;
                                                    if (i3 >= ekgbVarA.size()) {
                                                        break;
                                                    }
                                                    final cgjh cgjhVar2 = (cgjh) ekgbVarA.get(i3);
                                                    cgkb cgkbVar = cgijVar3.g;
                                                    NotificationChannel notificationChannelD = cgkbVar.d(optionalF, Optional.empty());
                                                    int i4 = i3;
                                                    if (cgkbVar.k(notificationChannelD)) {
                                                        String id2 = notificationChannelD.getId();
                                                        eksl ekslVar4 = (eksl) cgij.a.h();
                                                        optional = optionalB;
                                                        ekslVar4.X(cgey.n, cgiwVar5.d());
                                                        cgiwVar4 = cgiwVar5;
                                                        ekslVar4.X(cgey.d, (String) cgjhVar2.g().orElse(null));
                                                        ekslVar4.X(cgey.k, id2);
                                                        ((eksl) ekslVar4.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createNotificationChannel", 492, "CreateNotificationHandler.java")).q("user has disabled parent channel, not showing notification");
                                                    } else {
                                                        optional = optionalB;
                                                        cgiwVar4 = cgiwVar5;
                                                        NotificationChannel notificationChannelD2 = cgkbVar.d(optionalF, cgjhVar2.c());
                                                        id = notificationChannelD2.getId();
                                                        if (cgkbVar.k(notificationChannelD2)) {
                                                            eksl ekslVar5 = (eksl) cgij.a.h();
                                                            ekslVar5.X(cgey.n, cgiwVar4.d());
                                                            ekslVar5.X(cgey.d, (String) cgjhVar2.g().orElse(null));
                                                            ekslVar5.X(cgey.k, id);
                                                            ((eksl) ekslVar5.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createNotificationChannel", 509, "CreateNotificationHandler.java")).q("user has disabled channel, not showing notification");
                                                        }
                                                        if (id != null) {
                                                            eksl ekslVar6 = (eksl) cgij.a.j();
                                                            ekslVar6.X(cgey.n, cgiwVar4.d());
                                                            ekslVar6.X(cgey.d, (String) cgjhVar2.g().orElse(null));
                                                            ((eksl) ekslVar6.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", str2, 365, "CreateNotificationHandler.java")).q("Missing notification channel id, not creating notification");
                                                            str = str2;
                                                            optionalB = optional;
                                                            cgiwVar5 = cgiwVar4;
                                                        } else {
                                                            if (cgjhVar2.d().isPresent()) {
                                                                epochMilli = Math.max(epochMilli, ((Long) cgjhVar2.d().get()).longValue());
                                                            }
                                                            final cgjf cgjfVar2 = cgijVar3.e;
                                                            final kvq kvqVar = new kvq(cgjfVar2.b, id);
                                                            kvqVar.D = 0;
                                                            kvqVar.g(true);
                                                            kvqVar.A = cgiwVar4.g();
                                                            kvqVar.l();
                                                            Object bundle = new Bundle();
                                                            if (cgjhVar2.f().isPresent()) {
                                                                bundle = cgjhVar2.f().get();
                                                            }
                                                            kvqVar.B = (Bundle) bundle;
                                                            kvqVar.y(cgjfVar2.h.f().toEpochMilli());
                                                            if (cgjhVar2.d().isPresent()) {
                                                                kvqVar.y(((Long) cgjhVar2.d().get()).longValue());
                                                            }
                                                            final cglf cglfVarD = cgiwVar4.d();
                                                            final Bundle bundleB = kvqVar.b();
                                                            if (cgjhVar2.c().isEmpty()) {
                                                                eijuVarI = eijx.e(kvqVar);
                                                                cgijVar4 = cgijVar3;
                                                                cgjfVar = cgjfVar2;
                                                                cgjhVar = cgjhVar2;
                                                            } else {
                                                                final cghn cghnVar = (cghn) cgjhVar2.c().get();
                                                                eiju eijuVarF = eijx.f(new Runnable() { // from class: cgje
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    @Override // java.lang.Runnable
                                                                    public final void run() {
                                                                        cghn cghnVar2 = cghnVar;
                                                                        String strJ = cghnVar2.j();
                                                                        if (craf.d) {
                                                                            if (!TextUtils.isEmpty(strJ)) {
                                                                                cgjf cgjfVar3 = cgjfVar2;
                                                                                Optional optional2 = cgjfVar3.i;
                                                                                if (!optional2.isEmpty()) {
                                                                                    ((Boolean) cghnVar2.g().map(new Function() { // from class: cgiz
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // java.util.function.Function
                                                                                        /* renamed from: andThen */
                                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                            return Function$CC.$default$andThen(this, function);
                                                                                        }

                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // java.util.function.Function
                                                                                        public final Object apply(Object obj4) {
                                                                                            return Boolean.valueOf(((alqm) obj4).A());
                                                                                        }

                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                                            return Function$CC.$default$compose(this, function);
                                                                                        }
                                                                                    }).orElse(false)).booleanValue();
                                                                                    cqdn cqdnVar = (cqdn) optional2.get();
                                                                                    Context context = cgjfVar3.b;
                                                                                    ShortcutInfo shortcutInfoK = cqdnVar.k(context, cghnVar2.c(), cghnVar2.i(), (alqm) cghnVar2.g().orElse(null), cghnVar2.b(), strJ, cghnVar2.a());
                                                                                    if (shortcutInfoK == null) {
                                                                                        ((eksl) ((eksl) cgjf.a.h()).h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "pushShortcutForConversation", 442, "NotificationBuilder.java")).q("Shortcut is null, not pushing shortcut");
                                                                                        return;
                                                                                    } else {
                                                                                        kyg$$ExternalSyntheticApiModelOutline0.m578m(context.getSystemService(kyg$$ExternalSyntheticApiModelOutline0.m())).pushDynamicShortcut(shortcutInfoK);
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                            ((eksl) ((eksl) cgjf.a.h()).h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "pushShortcutForConversation", 417, "NotificationBuilder.java")).q("Shortcut id is empty or util not present, not pushing shortcut");
                                                                        }
                                                                    }
                                                                }, cgjfVar2.k);
                                                                eooz eoozVar2 = new eooz() { // from class: cgja
                                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, java.util.List] */
                                                                    @Override // defpackage.eooz
                                                                    public final ListenableFuture a(Object obj4) {
                                                                        Optional optionalEmpty;
                                                                        final ArrayList arrayList4 = new ArrayList();
                                                                        cghn cghnVar2 = cghnVar;
                                                                        boolean zIsPresent = cghnVar2.h().isPresent();
                                                                        cgjf cgjfVar3 = cgjfVar2;
                                                                        if (zIsPresent) {
                                                                            ?? r3 = cghnVar2.h().get();
                                                                            int i5 = ((ekoe) r3).c;
                                                                            for (int i6 = 0; i6 < i5; i6++) {
                                                                                cglt cgltVar = (cglt) r3.get(i6);
                                                                                arrayList4.add(cgjfVar3.c.a(cgltVar.c(), cgltVar.a(), !cghnVar2.k() ? (Uri) cgltVar.b().orElse(null) : null));
                                                                            }
                                                                        }
                                                                        final cgjh cgjhVar3 = cgjhVar2;
                                                                        final cglf cglfVar4 = cglfVarD;
                                                                        if (!craf.d) {
                                                                            optionalEmpty = Optional.empty();
                                                                        } else if (cghnVar2.e().isEmpty() || cghnVar2.b() == null) {
                                                                            eksl ekslVar7 = (eksl) cgjf.a.h();
                                                                            ekslVar7.X(cgey.d, (String) cgjhVar3.g().orElse(null));
                                                                            ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "createBubbleMetadata", 364, "NotificationBuilder.java")).q("Bubble intent missing or icon not present, not creating bubble metadata");
                                                                            optionalEmpty = Optional.empty();
                                                                        } else {
                                                                            Bundle bundle2 = bundleB;
                                                                            cgjl cgjlVar = cgjfVar3.f;
                                                                            PendingIntent pendingIntentA = cgjlVar.a(cgjm.NOTIFICATION_BUBBLE_CLICKED, cglfVar4, cgjhVar3.g(), (cgkm) cghnVar2.e().get(), false, true, bundle2);
                                                                            if (pendingIntentA == null) {
                                                                                eksl ekslVar8 = (eksl) cgjf.a.j();
                                                                                ekslVar8.X(cgey.d, (String) cgjhVar3.g().orElse(null));
                                                                                ((eksl) ekslVar8.h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "createBubbleMetadata", 382, "NotificationBuilder.java")).q("Error creating bubble intent, not creating bubble metadata");
                                                                                optionalEmpty = Optional.empty();
                                                                            } else {
                                                                                IconCompat iconCompatB = cghnVar2.b();
                                                                                iconCompatB.getClass();
                                                                                kvm kvmVar = new kvm(pendingIntentA, iconCompatB);
                                                                                kvmVar.c(Alert.DURATION_SHOW_INDEFINITELY);
                                                                                cgkn cgknVarC = cgkn.c(Optional.empty(), Optional.empty());
                                                                                cghnVar2.f().isPresent();
                                                                                kvmVar.a = cgjlVar.b(cgjm.NOTIFICATION_BUBBLE_SWIPED, cglfVar4, cgjhVar3.g(), cgknVarC, true, bundle2);
                                                                                optionalEmpty = Optional.of(kvmVar.a());
                                                                            }
                                                                        }
                                                                        final kvq kvqVar2 = kvqVar;
                                                                        optionalEmpty.ifPresent(new Consumer() { // from class: cgix
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.function.Consumer
                                                                            /* renamed from: accept */
                                                                            public final void z(Object obj5) {
                                                                                kvqVar2.M = (kvn) obj5;
                                                                            }

                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                                return Consumer$CC.$default$andThen(this, consumer);
                                                                            }
                                                                        });
                                                                        kvqVar2.H = cghnVar2.j();
                                                                        return eijx.l(arrayList4).a(new Callable() { // from class: cgiy
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // java.util.concurrent.Callable
                                                                            public final Object call() {
                                                                                eksl ekslVar9 = (eksl) cgjf.a.h();
                                                                                ekslVar9.X(cgey.n, cglfVar4);
                                                                                ekslVar9.X(cgey.d, (String) cgjhVar3.g().orElse(null));
                                                                                ((eksl) ekslVar9.h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "setConversationSpecificInfoForBuilder", 338, "NotificationBuilder.java")).q("Conversation specific info added to notification builder");
                                                                                Iterator it = arrayList4.iterator();
                                                                                while (true) {
                                                                                    kvq kvqVar3 = kvqVar2;
                                                                                    if (!it.hasNext()) {
                                                                                        return kvqVar3;
                                                                                    }
                                                                                    kvqVar3.f((kxa) eork.q((eiju) it.next()));
                                                                                }
                                                                            }
                                                                        }, cgjfVar3.j);
                                                                    }
                                                                };
                                                                cgijVar4 = cgijVar3;
                                                                cgjfVar = cgjfVar2;
                                                                cgjhVar = cgjhVar2;
                                                                eijuVarI = eijuVarF.i(eoozVar2, cgjfVar.j);
                                                            }
                                                            final boolean z2 = z;
                                                            eooz eoozVar3 = new eooz() { // from class: cgjb
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                /* JADX DEBUG: Multi-variable search result rejected for r0v49, resolved type: kvj */
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                /* JADX WARN: Type inference failed for: r4v34, types: [java.lang.CharSequence, java.lang.Object] */
                                                                @Override // defpackage.eooz
                                                                public final ListenableFuture a(Object obj4) {
                                                                    final kvq kvqVar2;
                                                                    cglb cglbVar;
                                                                    eiju eijuVarE2;
                                                                    eiju eijuVarG;
                                                                    kvq kvqVar3 = (kvq) obj4;
                                                                    cgjh cgjhVar3 = cgjhVar;
                                                                    final cgkt cgktVarB = cgjhVar3.b();
                                                                    final Optional optionalC = cgjhVar3.c();
                                                                    int iOrdinal = cgktVarB.c().ordinal();
                                                                    final cglb cglbVar2 = cgjfVar.c;
                                                                    if (iOrdinal == 1) {
                                                                        kvqVar2 = kvqVar3;
                                                                        cglbVar = cglbVar2;
                                                                        eijuVarE2 = eijx.e(null);
                                                                    } else if (iOrdinal != 2) {
                                                                        if (iOrdinal == 3) {
                                                                            cgktVarB.n().isPresent();
                                                                            ejwl.l(false);
                                                                            kvy kvyVar = new kvy();
                                                                            int iIntValue = ((Integer) cglb.a.e()).intValue();
                                                                            List list2 = (List) cgktVarB.n().get();
                                                                            for (int i5 = 0; i5 < list2.size(); i5++) {
                                                                                if (i5 < iIntValue) {
                                                                                    kvyVar.g((CharSequence) list2.get(i5));
                                                                                }
                                                                            }
                                                                            if (list2.size() > iIntValue) {
                                                                                kvyVar.i = kvq.c(cglbVar2.c.getString(R.string.notification2o_inbox_style_summary_text, Integer.valueOf(list2.size() - iIntValue)));
                                                                                kvyVar.j = true;
                                                                            }
                                                                            eijuVarE2 = eijx.e(kvyVar);
                                                                        } else if (iOrdinal == 4) {
                                                                            ejwl.l(cgktVarB.r().isPresent());
                                                                            ejwl.l(cgktVarB.o().isPresent());
                                                                            ejwl.l(cgktVarB.h().isPresent());
                                                                            ejwl.l(cgktVarB.l().isPresent());
                                                                            eijuVarE2 = cglbVar2.a(((cghb) cgktVarB.r().get()).a, ((cghb) cgktVarB.r().get()).b, null).i(new eooz() { // from class: cgkv
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.CharSequence, java.lang.Object] */
                                                                                /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object, java.util.List] */
                                                                                @Override // defpackage.eooz
                                                                                public final ListenableFuture a(Object obj5) {
                                                                                    final kwf kwfVar = new kwf((kxa) obj5);
                                                                                    cgkt cgktVar = cgktVarB;
                                                                                    Optional optional2 = optionalC;
                                                                                    if (optional2.isPresent()) {
                                                                                        kwfVar.h(((cghn) optional2.get()).k());
                                                                                        if (((cghn) optional2.get()).k()) {
                                                                                            kwfVar.a = ((cghn) optional2.get()).i();
                                                                                        }
                                                                                    } else {
                                                                                        kwfVar.h(((Boolean) cgktVar.l().get()).booleanValue());
                                                                                        if (((Boolean) cgktVar.l().get()).booleanValue()) {
                                                                                            kwfVar.a = cgktVar.h().get();
                                                                                        }
                                                                                    }
                                                                                    final ArrayList arrayList4 = new ArrayList();
                                                                                    Iterator it = cgktVar.o().get().iterator();
                                                                                    while (true) {
                                                                                        cglb cglbVar3 = cglbVar2;
                                                                                        if (!it.hasNext()) {
                                                                                            return eijx.l(arrayList4).a(new Callable() { // from class: cgku
                                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                                @Override // java.util.concurrent.Callable
                                                                                                public final Object call() {
                                                                                                    cczv cczvVar = cglb.a;
                                                                                                    Iterator it2 = arrayList4.iterator();
                                                                                                    while (true) {
                                                                                                        kwf kwfVar2 = kwfVar;
                                                                                                        if (!it2.hasNext()) {
                                                                                                            return kwfVar2;
                                                                                                        }
                                                                                                        kwfVar2.g((kwe) eork.q((eiju) it2.next()));
                                                                                                    }
                                                                                                }
                                                                                            }, cglbVar3.e);
                                                                                        }
                                                                                        final cgkp cgkpVar = (cgkp) it.next();
                                                                                        eiju eijuVarE3 = eijx.e(null);
                                                                                        if (cgkpVar.d().isPresent()) {
                                                                                            cghb cghbVar = (cghb) cgkpVar.d().get();
                                                                                            eijuVarE3 = cglbVar3.a(cghbVar.a, cghbVar.b, (Uri) cghbVar.c.orElse(null));
                                                                                        }
                                                                                        arrayList4.add(eijuVarE3.h(new ejvr() { // from class: cgky
                                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                            @Override // defpackage.ejvr
                                                                                            public final Object apply(Object obj6) {
                                                                                                cczv cczvVar = cglb.a;
                                                                                                cgkp cgkpVar2 = cgkpVar;
                                                                                                kwe kweVar = new kwe(cgkpVar2.e(), cgkpVar2.a(), (kxa) obj6);
                                                                                                if (!cgkpVar2.c().isPresent() && !cgkpVar2.b().isPresent()) {
                                                                                                    return kweVar;
                                                                                                }
                                                                                                Uri uri = null;
                                                                                                String str3 = (String) cgkpVar2.b().orElse(null);
                                                                                                Optional optionalC2 = cgkpVar2.c();
                                                                                                Optional optionalC3 = cgkpVar2.c();
                                                                                                if (le.f((String) cgkpVar2.b().orElse("")) && optionalC3.isEmpty()) {
                                                                                                    uri = Uri.EMPTY;
                                                                                                }
                                                                                                kweVar.d(str3, (Uri) optionalC2.orElse(uri));
                                                                                                return kweVar;
                                                                                            }
                                                                                        }, cglbVar3.e));
                                                                                    }
                                                                                }
                                                                            }, cglbVar2.e);
                                                                        } else if (iOrdinal != 5) {
                                                                            eksl ekslVar7 = (eksl) cglb.b.j();
                                                                            ekslVar7.X(cgey.q, cgktVarB.c());
                                                                            ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/NotificationStyler", "createNotificationStyle", 224, "NotificationStyler.java")).q("Unknown notification style, no style applied");
                                                                            eijuVarE2 = eijx.e(null);
                                                                        } else {
                                                                            ejwl.l(cgktVarB.i().isPresent());
                                                                            kvj kvjVar = new kvj();
                                                                            kvjVar.e(cgktVarB.i().get());
                                                                            cgktVarB.k().isPresent();
                                                                            eijuVarE2 = eijx.e(kvjVar);
                                                                        }
                                                                        kvqVar2 = kvqVar3;
                                                                        cglbVar = cglbVar2;
                                                                    } else {
                                                                        ejwl.l(cgktVarB.e().isPresent());
                                                                        ejwl.l(cgktVarB.d().isPresent());
                                                                        final Resources resources = cglbVar2.c.getResources();
                                                                        final int dimension = (int) resources.getDimension(android.R.dimen.notification_large_icon_height);
                                                                        final int dimension2 = (int) resources.getDimension(android.R.dimen.notification_large_icon_width);
                                                                        eiju eijuVarE3 = eijx.e(null);
                                                                        if (cgktVarB.j().isPresent()) {
                                                                            eijuVarE3 = eiju.g(rdo.a(((rbr) cglbVar2.d.a().A()).q(new rtj().Q(dimension2, dimension)).i((Uri) cgktVarB.j().get())));
                                                                        }
                                                                        eiju eijuVar = eijuVarE3;
                                                                        kvqVar2 = kvqVar3;
                                                                        ejvr ejvrVar = new ejvr() { // from class: cgkz
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            /* JADX WARN: Type inference failed for: r6v19, types: [java.lang.CharSequence, java.lang.Object] */
                                                                            @Override // defpackage.ejvr
                                                                            public final Object apply(Object obj5) throws Resources.NotFoundException {
                                                                                bxgk bxgkVarD;
                                                                                cgkt cgktVar = cgktVarB;
                                                                                Bitmap bitmap = (Bitmap) obj5;
                                                                                String str3 = (String) cgktVar.d().get();
                                                                                boolean z3 = le.z(str3);
                                                                                cglb cglbVar3 = cglbVar2;
                                                                                Context context = cglbVar3.c;
                                                                                int i6 = true != craf.f(context) ? R.dimen.notification2o_big_picture_max_height : R.dimen.notification2o_big_picture_max_height_low_ram;
                                                                                Resources resources2 = resources;
                                                                                int dimension3 = (int) resources2.getDimension(i6);
                                                                                int dimension4 = (int) resources2.getDimension(true != craf.f(context) ? R.dimen.notification2o_big_picture_max_width : R.dimen.notification2o_big_picture_max_width_low_ram);
                                                                                Object obj6 = cgktVar.e().get();
                                                                                ejwl.l(!ecem.g());
                                                                                Bitmap bitmap2 = null;
                                                                                if (le.m(str3) || le.z(str3)) {
                                                                                    cgiv cgivVar = cglbVar3.g;
                                                                                    if (le.z(str3)) {
                                                                                        Context context2 = cgivVar.a;
                                                                                        int dimension5 = (int) context2.getResources().getDimension(R.dimen.min_touch_target_size);
                                                                                        bxgkVarD = new bxew((Uri) obj6, dimension5, dimension5).d(context2, 1);
                                                                                    } else {
                                                                                        bxgkVarD = new bxhb((Uri) obj6, dimension4, dimension3, true, false, 0).d(cgivVar.a, 1);
                                                                                    }
                                                                                    bxgh bxghVar = (bxgh) ((bxgr) cgivVar.b.b()).b(bxgkVarD);
                                                                                    if (bxghVar != null) {
                                                                                        try {
                                                                                            Bitmap bitmapE = bxghVar.e();
                                                                                            bitmapE.getClass();
                                                                                            if (bitmapE.getConfig() == null) {
                                                                                                bitmapE = bitmapE.copy(Bitmap.Config.ARGB_8888, true);
                                                                                            }
                                                                                            bitmap2 = bitmapE;
                                                                                        } finally {
                                                                                            bxghVar.q();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (bitmap2 == null) {
                                                                                    ((eksl) ((eksl) cglb.b.j()).h("com/google/android/apps/messaging/shared/notification2o/NotificationStyler", "createBigPictureStyle", 283, "NotificationStyler.java")).q("Big picture bitmap is null, might not render notification with picture");
                                                                                }
                                                                                kvi kviVar = new kvi();
                                                                                kviVar.f(bitmap2);
                                                                                if (cgktVar.i().isPresent()) {
                                                                                    kviVar.i = kvq.c(cgktVar.i().get());
                                                                                    kviVar.j = true;
                                                                                }
                                                                                if (cgktVar.m().isEmpty() && bitmap2 != null) {
                                                                                    int i7 = dimension;
                                                                                    int i8 = dimension2;
                                                                                    cgiv cgivVar2 = cglbVar3.g;
                                                                                    ejwl.l(!ecem.g());
                                                                                    Bitmap bitmapE2 = cqsu.e(bitmap2, i8, i7);
                                                                                    if (z3) {
                                                                                        Context context3 = cgivVar2.a;
                                                                                        Drawable drawable = context3.getDrawable(R.drawable.quantum_gm_ic_play_circle_filled_white_36);
                                                                                        if (!bitmapE2.isMutable()) {
                                                                                            Bitmap bitmapCopy = bitmapE2.copy(bitmapE2.getConfig(), true);
                                                                                            bitmapE2.recycle();
                                                                                            bitmapE2 = bitmapCopy;
                                                                                        }
                                                                                        if (drawable != null) {
                                                                                            Canvas canvas = new Canvas(bitmapE2);
                                                                                            int dimension6 = (int) context3.getResources().getDimension(R.dimen.notification2o_video_icon_margin_horizontal);
                                                                                            int dimension7 = (int) context3.getResources().getDimension(R.dimen.notification2o_video_icon_margin_vertical);
                                                                                            drawable.setBounds(dimension6, dimension7, i8 - dimension6, i7 - dimension7);
                                                                                            drawable.draw(canvas);
                                                                                        }
                                                                                    }
                                                                                    kvqVar2.m(bitmapE2);
                                                                                }
                                                                                kviVar.e(bitmap);
                                                                                return kviVar;
                                                                            }
                                                                        };
                                                                        cglbVar = cglbVar2;
                                                                        eijuVarE2 = eijuVar.h(ejvrVar, cglbVar.f);
                                                                    }
                                                                    final eiju eijuVar2 = eijuVarE2;
                                                                    if (cgktVarB.m().isEmpty()) {
                                                                        eijuVarG = eijx.e(null);
                                                                    } else if (cgktVarB.c() == cgks.MESSAGING_STYLE && craf.b) {
                                                                        eijuVarG = eijx.e(null);
                                                                    } else {
                                                                        Resources resources2 = cglbVar.c.getResources();
                                                                        eijuVarG = eiju.g(rdo.a(((rbr) cglbVar.d.a().A()).q(new rtj().Q((int) resources2.getDimension(android.R.dimen.notification_large_icon_width), (int) resources2.getDimension(android.R.dimen.notification_large_icon_height))).i((Uri) cgktVarB.m().get())));
                                                                    }
                                                                    final kvq kvqVar4 = kvqVar2;
                                                                    final eiju eijuVar3 = eijuVarG;
                                                                    return eijx.m(eijuVar2, eijuVarG).a(new Callable() { // from class: cgkw
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: kvq */
                                                                        /* JADX WARN: Multi-variable type inference failed */
                                                                        /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.CharSequence, java.lang.Object] */
                                                                        /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.CharSequence, java.lang.Object] */
                                                                        @Override // java.util.concurrent.Callable
                                                                        public final Object call() throws Resources.NotFoundException {
                                                                            cczv cczvVar = cglb.a;
                                                                            kvq kvqVar5 = kvqVar4;
                                                                            cgkt cgktVar = cgktVarB;
                                                                            kvqVar5.s(cgktVar.b());
                                                                            kvqVar5.C = cgktVar.a();
                                                                            kvqVar5.i(cgktVar.s());
                                                                            if (cgktVar.f().isPresent()) {
                                                                                kvqVar5.h((CharSequence) cgktVar.f().get());
                                                                            }
                                                                            if (cgktVar.q().isPresent()) {
                                                                                kvqVar5.w(cgktVar.q().get());
                                                                            }
                                                                            if (cgktVar.p().isPresent()) {
                                                                                kvqVar5.v(cgktVar.p().get());
                                                                            }
                                                                            kwk kwkVar = (kwk) eork.q(eijuVar2);
                                                                            if (kwkVar != null) {
                                                                                kvqVar5.u(kwkVar);
                                                                            }
                                                                            Bitmap bitmap = (Bitmap) eork.q(eijuVar3);
                                                                            if (bitmap != null) {
                                                                                kvqVar5.m(bitmap);
                                                                            }
                                                                            Optional optional2 = optionalC;
                                                                            eksl ekslVar8 = (eksl) cglb.b.h();
                                                                            ekslVar8.X(cqnc.r, (String) optional2.map(new Function() { // from class: cgla
                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Function
                                                                                /* renamed from: andThen */
                                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                    return Function$CC.$default$andThen(this, function);
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                @Override // java.util.function.Function
                                                                                public final Object apply(Object obj5) {
                                                                                    cczv cczvVar2 = cglb.a;
                                                                                    return ((cghn) obj5).d().a();
                                                                                }

                                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                public final /* synthetic */ Function compose(Function function) {
                                                                                    return Function$CC.$default$compose(this, function);
                                                                                }
                                                                            }).orElse(null));
                                                                            ((eksl) ekslVar8.h("com/google/android/apps/messaging/shared/notification2o/NotificationStyler", "styleNotificationBuilder", 124, "NotificationStyler.java")).q("Style info set on notification builder");
                                                                            return kvqVar5;
                                                                        }
                                                                    }, cglbVar.e);
                                                                }
                                                            };
                                                            eosd eosdVar = cgjfVar.j;
                                                            final cgjh cgjhVar3 = cgjhVar;
                                                            str = str2;
                                                            cgiwVar5 = cgiwVar4;
                                                            optionalB = optional;
                                                            arrayList3.add(eijuVarI.i(eoozVar3, eosdVar).h(new ejvr() { // from class: cgjc
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                /* JADX WARN: Removed duplicated region for block: B:68:0x01ec  */
                                                                /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object, java.util.List] */
                                                                @Override // defpackage.ejvr
                                                                /*
                                                                    Code decompiled incorrectly, please refer to instructions dump.
                                                                */
                                                                public final Object apply(Object obj4) {
                                                                    boolean z3;
                                                                    boolean z4;
                                                                    boolean z5;
                                                                    final kvq kvqVar2 = (kvq) obj4;
                                                                    optionalB.ifPresent(new Consumer() { // from class: cgjd
                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        @Override // java.util.function.Consumer
                                                                        /* renamed from: accept */
                                                                        public final void z(Object obj5) {
                                                                            eksp ekspVar = cgjf.a;
                                                                            kvqVar2.u = ((cglc) obj5).a();
                                                                        }

                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                                                            return Consumer$CC.$default$andThen(this, consumer);
                                                                        }
                                                                    });
                                                                    cgjh cgjhVar4 = cgjhVar3;
                                                                    kvqVar2.x = !cgjhVar4.m();
                                                                    kvqVar2.L = cgjhVar4.k();
                                                                    if (cgjhVar4.h().isPresent()) {
                                                                        kvqVar2.k = ((Integer) cgjhVar4.h().get()).intValue();
                                                                    }
                                                                    cgiw cgiwVar6 = cgiwVar5;
                                                                    cgjf cgjfVar3 = cgjfVar;
                                                                    cgjfVar3.b(kvqVar2, cgiwVar6.d(), kvqVar2.b(), cgjhVar4.g(), false, cgjhVar4.a(), cgjhVar4.i());
                                                                    Bundle bundleB2 = kvqVar2.b();
                                                                    if (!cgjhVar4.e().isEmpty()) {
                                                                        Iterator it = cgjhVar4.e().get().iterator();
                                                                        while (it.hasNext()) {
                                                                            kvqVar2.e(cgjfVar3.a(cgiwVar6, cgjhVar4, (cgis) it.next(), bundleB2));
                                                                        }
                                                                    }
                                                                    Optional optionalJ = cgjhVar4.j();
                                                                    Bundle bundleB3 = kvqVar2.b();
                                                                    if (optionalJ.isEmpty()) {
                                                                        z3 = true;
                                                                        z4 = false;
                                                                    } else {
                                                                        kwp kwpVar = new kwp();
                                                                        Iterator it2 = ((List) ((cghc) optionalJ.get()).a.orElse(new ArrayList())).iterator();
                                                                        while (it2.hasNext()) {
                                                                            kwpVar.a.add(cgjfVar3.a(cgiwVar6, cgjhVar4, (cgis) it2.next(), bundleB3));
                                                                        }
                                                                        Bundle bundle2 = new Bundle();
                                                                        if (!kwpVar.a.isEmpty()) {
                                                                            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(kwpVar.a.size());
                                                                            ArrayList arrayList5 = kwpVar.a;
                                                                            int size2 = arrayList5.size();
                                                                            for (int i5 = 0; i5 < size2; i5++) {
                                                                                kvf kvfVar = (kvf) arrayList5.get(i5);
                                                                                IconCompat iconCompatA = kvfVar.a();
                                                                                Notification.Action.Builder builderA = kwm.a(iconCompatA == null ? null : iconCompatA.c(), kvfVar.h, kvfVar.i);
                                                                                Bundle bundle3 = new Bundle(kvfVar.a);
                                                                                boolean z6 = kvfVar.c;
                                                                                bundle3.putBoolean("android.support.allowGeneratedReplies", z6);
                                                                                kwn.a(builderA, z6);
                                                                                if (Build.VERSION.SDK_INT >= 31) {
                                                                                    kwo.a(builderA, kvfVar.j);
                                                                                }
                                                                                kwl.a(builderA, bundle3);
                                                                                kxb[] kxbVarArr = kvfVar.b;
                                                                                if (kxbVarArr != null) {
                                                                                    for (RemoteInput remoteInput : kxb.a(kxbVarArr)) {
                                                                                        kwl.b(builderA, remoteInput);
                                                                                    }
                                                                                }
                                                                                arrayList4.add(kwl.c(builderA));
                                                                            }
                                                                            bundle2.putParcelableArrayList("actions", arrayList4);
                                                                        }
                                                                        z3 = true;
                                                                        if (kwpVar.b != 1) {
                                                                            bundle2.putInt("flags", 0);
                                                                        }
                                                                        if (!kwpVar.c.isEmpty()) {
                                                                            ArrayList arrayList6 = kwpVar.c;
                                                                            bundle2.putParcelableArray("pages", (Parcelable[]) arrayList6.toArray(new Notification[arrayList6.size()]));
                                                                        }
                                                                        int i6 = kwpVar.d;
                                                                        if (i6 != 8388613) {
                                                                            bundle2.putInt("contentIconGravity", i6);
                                                                        }
                                                                        if (kwpVar.e != -1) {
                                                                            z4 = false;
                                                                            bundle2.putInt("contentActionIndex", 0);
                                                                        } else {
                                                                            z4 = false;
                                                                        }
                                                                        int i7 = kwpVar.f;
                                                                        if (i7 != 80) {
                                                                            bundle2.putInt("gravity", i7);
                                                                        }
                                                                        kvqVar2.b().putBundle("android.wearable.EXTENSIONS", bundle2);
                                                                    }
                                                                    boolean z7 = z2;
                                                                    eksp ekspVar = cgjf.a;
                                                                    ((eksl) ((eksl) ekspVar.h()).h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "createNotificationBuilder", 187, "NotificationBuilder.java")).q("Actions and callbacks set on notification builder");
                                                                    boolean z8 = (z7 || !cgjhVar4.l()) ? z3 : z4;
                                                                    if (craf.d) {
                                                                        StatusBarNotification statusBarNotificationA = cgjfVar3.d.a(cgiwVar6.d(), (String) cgjhVar4.g().orElse(""));
                                                                        if (cglm.f(statusBarNotificationA) || cglm.e(statusBarNotificationA)) {
                                                                            z5 = z4;
                                                                            z4 = z8;
                                                                        } else {
                                                                            z5 = z8;
                                                                        }
                                                                    }
                                                                    if (!craf.a && !z8) {
                                                                        eygg eyggVar = cgjfVar3.e;
                                                                        if (((cgke) eyggVar.b()).b()) {
                                                                            ((cgke) eyggVar.b()).a();
                                                                        } else {
                                                                            z5 = z3;
                                                                        }
                                                                    }
                                                                    kvqVar2.p(z4);
                                                                    kvqVar2.O = z5;
                                                                    eksl ekslVar7 = (eksl) ekspVar.h();
                                                                    ekslVar7.X(cgey.n, cgiwVar6.d());
                                                                    ekslVar7.X(cgey.d, (String) cgjhVar4.g().orElse(null));
                                                                    ekslVar7.X(cgey.h, Boolean.valueOf(z5));
                                                                    ekslVar7.X(cgey.u, Boolean.valueOf(z4));
                                                                    ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/NotificationBuilder", "createNotificationBuilder", 231, "NotificationBuilder.java")).q("Converted builderInfo to notification builder");
                                                                    return kvqVar2;
                                                                }
                                                            }, eosdVar).h(new ejvr() { // from class: cghw
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // defpackage.ejvr
                                                                public final Object apply(Object obj4) {
                                                                    eksp ekspVar = cgij.a;
                                                                    return new cgha((kvq) obj4, cgiwVar5.d(), false, cgjhVar3.g());
                                                                }
                                                            }, cgijVar4.c));
                                                        }
                                                        i3 = i4 + 1;
                                                        cgidVar = this;
                                                        str2 = str;
                                                    }
                                                    id = null;
                                                    if (id != null) {
                                                    }
                                                    i3 = i4 + 1;
                                                    cgidVar = this;
                                                    str2 = str;
                                                }
                                                if (epochMilli == -2147483648L) {
                                                    epochMilli = cgijVar3.m.f().toEpochMilli();
                                                }
                                                if (!optionalB.isEmpty() && !ekgbVarA.isEmpty()) {
                                                    if (ekgbVarA.size() > 1) {
                                                        cgjf cgjfVar3 = cgijVar3.e;
                                                        Object obj4 = optionalB.get();
                                                        String id3 = cgjfVar3.g.d(optionalF, Optional.empty()).getId();
                                                        Context context = cgjfVar3.b;
                                                        kvq kvqVar2 = new kvq(context, id3);
                                                        kvqVar2.D = 0;
                                                        kvqVar2.g(true);
                                                        kvqVar2.A = cgiwVar5.g();
                                                        kvqVar2.v = true;
                                                        kvqVar2.p(true);
                                                        cglc cglcVar = (cglc) obj4;
                                                        kvqVar2.u = cglcVar.a();
                                                        kvqVar2.l();
                                                        Bundle bundle2 = new Bundle();
                                                        kvqVar2.B = bundle2;
                                                        kvqVar2.y(epochMilli);
                                                        if (optionalF.isPresent()) {
                                                            int i5 = -1;
                                                            int i6 = ((cggq) optionalF.get()).c - 1;
                                                            if (i6 == 0) {
                                                                i5 = -2;
                                                            } else if (i6 != 1) {
                                                                i5 = 2;
                                                                if (i6 == 2) {
                                                                    i5 = 0;
                                                                } else if (i6 == 3) {
                                                                    i5 = 1;
                                                                }
                                                            }
                                                            kvqVar2.l = i5;
                                                        }
                                                        Intent intentE = ((avmp) cgjfVar3.l.b()).e(context);
                                                        intentE.putExtra("via_notification", true);
                                                        cgjfVar3.b(kvqVar2, cglf.NT_SUMMARY, bundle2, Optional.of(cglcVar.a()), true, cgkm.e(intentE, true, Optional.empty(), Optional.empty()), Optional.empty());
                                                        kvqVar2.s(IconCompat.h(context, R.drawable.notification_icon));
                                                        kvqVar2.C = context.getColor(R.color.primary_brand_icon_color);
                                                        arrayList3.add(eijx.e(kvqVar2).h(new ejvr() { // from class: cghx
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.ejvr
                                                            public final Object apply(Object obj5) {
                                                                eksp ekspVar = cgij.a;
                                                                return new cgha((kvq) obj5, cglf.NT_SUMMARY, true, Optional.of(((cglc) optionalB.get()).a()));
                                                            }
                                                        }, cgijVar3.c));
                                                    } else {
                                                        Optional optionalG = ((cgjh) ekgbVarA.get(0)).g();
                                                        if (!optionalG.isEmpty()) {
                                                            Set set = (Set) Collection.EL.stream(cgijVar3.f.b(((cglc) optionalB.get()).a())).filter(new cgig()).map(new Function() { // from class: cgih
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                /* renamed from: andThen */
                                                                public final /* synthetic */ Function mo536andThen(Function function) {
                                                                    return Function$CC.$default$andThen(this, function);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Function
                                                                public final Object apply(Object obj5) {
                                                                    return ((StatusBarNotification) obj5).getTag();
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Function compose(Function function) {
                                                                    return Function$CC.$default$compose(this, function);
                                                                }
                                                            }).filter(new Predicate() { // from class: cgii
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Predicate and(Predicate predicate) {
                                                                    return Predicate$CC.$default$and(this, predicate);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Predicate
                                                                /* renamed from: negate */
                                                                public final /* synthetic */ Predicate mo538negate() {
                                                                    return Predicate$CC.$default$negate(this);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                public final /* synthetic */ Predicate or(Predicate predicate) {
                                                                    return Predicate$CC.$default$or(this, predicate);
                                                                }

                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Predicate
                                                                public final boolean test(Object obj5) {
                                                                    return Objects.nonNull((String) obj5);
                                                                }
                                                            }).collect(Collectors.toCollection(new Supplier() { // from class: cghp
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.function.Supplier
                                                                public final Object get() {
                                                                    return new HashSet();
                                                                }
                                                            }));
                                                            if (!set.isEmpty() && !set.contains(optionalG.get())) {
                                                            }
                                                        }
                                                    }
                                                }
                                                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                                                eiju eijuVarL2 = cgijVar3.l(cgiwVar5);
                                                eooz eoozVar4 = new eooz() { // from class: cght
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj5) {
                                                        if (!Boolean.FALSE.equals((Boolean) obj5)) {
                                                            final List list2 = arrayList3;
                                                            final cgij cgijVar5 = cgijVar3;
                                                            final ArrayList arrayList4 = new ArrayList();
                                                            return eijx.l(list2).a(new Callable() { // from class: cghy
                                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                @Override // java.util.concurrent.Callable
                                                                public final Object call() {
                                                                    Iterator it = list2.iterator();
                                                                    while (true) {
                                                                        List list3 = arrayList4;
                                                                        if (!it.hasNext()) {
                                                                            return list3;
                                                                        }
                                                                        cgls cglsVar = (cgls) eork.q((eiju) it.next());
                                                                        try {
                                                                            Notification notificationA = cglsVar.a().a();
                                                                            boolean zIsPresent = cglsVar.c().isPresent();
                                                                            cgij cgijVar6 = cgijVar5;
                                                                            if (zIsPresent) {
                                                                                cgijVar6.b.h((String) cglsVar.c().get(), cglsVar.b().j, notificationA);
                                                                            } else {
                                                                                cgijVar6.b.g(cglsVar.b().j, notificationA);
                                                                            }
                                                                            try {
                                                                                NotificationChannel notificationChannelA = cgijVar6.b.a(notificationA.getChannelId());
                                                                                notificationChannelA.getClass();
                                                                                String strJoin = "";
                                                                                if (notificationA.actions != null && notificationA.actions.length > 0) {
                                                                                    strJoin = TextUtils.join(",", (Iterable) DesugarArrays.stream(notificationA.actions).map(new Function() { // from class: cgie
                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // java.util.function.Function
                                                                                        /* renamed from: andThen */
                                                                                        public final /* synthetic */ Function mo536andThen(Function function) {
                                                                                            return Function$CC.$default$andThen(this, function);
                                                                                        }

                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        @Override // java.util.function.Function
                                                                                        public final Object apply(Object obj6) {
                                                                                            eksp ekspVar = cgij.a;
                                                                                            cgit cgitVarB = cgit.b(((Notification.Action) obj6).getExtras().getInt("extra_notification_action_type", cgit.NAT_UNKNOWN.p));
                                                                                            cgitVarB.getClass();
                                                                                            return cgitVarB.name();
                                                                                        }

                                                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                                        public final /* synthetic */ Function compose(Function function) {
                                                                                            return Function$CC.$default$compose(this, function);
                                                                                        }
                                                                                    }).collect(Collectors.toCollection(new cgif())));
                                                                                }
                                                                                eksl ekslVar7 = (eksl) cgij.a.h();
                                                                                ekslVar7.X(cgey.n, cglsVar.b());
                                                                                ekslVar7.X(cgey.d, (String) cglsVar.c().orElse(null));
                                                                                ekslVar7.X(cgey.t, notificationA.getShortcutId());
                                                                                ekslVar7.X(cgey.k, notificationA.getChannelId());
                                                                                ekslVar7.X(cgey.c, Integer.valueOf(notificationChannelA.getImportance()));
                                                                                ekslVar7.X(cgey.s, strJoin);
                                                                                ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "logNotifyWithImportance", 644, "CreateNotificationHandler.java")).q("Notifying");
                                                                            } catch (RuntimeException e) {
                                                                                ((eksl) ((eksl) ((eksl) cgij.a.j()).g(e)).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "logNotifyWithImportance", (char) 646, "CreateNotificationHandler.java")).q("Error getting the notification channel importance for debug logs");
                                                                            }
                                                                            list3.add(new cggs(cglsVar.b(), cglsVar.c(), cglsVar.a().b(), cglsVar.d()));
                                                                        } catch (RuntimeException e2) {
                                                                            StackTraceElement[] stackTrace = e2.getStackTrace();
                                                                            if (stackTrace.length > 0 && TextUtils.equals(stackTrace[0].getClassName(), "android.os.Parcel") && TextUtils.equals(stackTrace[0].getMethodName(), "readIntArray")) {
                                                                                ((eksl) ((eksl) cgij.a.h()).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "notify", 603, "CreateNotificationHandler.java")).q("Caught known notification bug: Parcel#readIntArray");
                                                                            }
                                                                            throw e2;
                                                                        }
                                                                    }
                                                                }
                                                            }, cgijVar5.c);
                                                        }
                                                        cgiw cgiwVar6 = cgiwVar5;
                                                        eksl ekslVar7 = (eksl) cgij.a.h();
                                                        ekslVar7.X(cgey.n, cgiwVar6.d());
                                                        ((eksl) ekslVar7.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "notify", 528, "CreateNotificationHandler.java")).q("showShow=false, not creating notification");
                                                        return eijx.e(new ArrayList());
                                                    }
                                                };
                                                eosc eoscVar = cgijVar3.c;
                                                return eijuVarL2.i(eoozVar4, eoscVar).i(new eooz() { // from class: cghu
                                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                    @Override // defpackage.eooz
                                                    public final ListenableFuture a(Object obj5) {
                                                        Map map2 = cgijVar3.h;
                                                        List list2 = (List) obj5;
                                                        cglf cglfVarD2 = cgiwVar5.d();
                                                        cgjn cgjnVar = (cgjn) map2.get(cglf.NT_DIRECTOR);
                                                        cgjnVar.getClass();
                                                        eiju eijuVarB = cgjnVar.b(list2);
                                                        eiju eijuVarE2 = eijx.e(null);
                                                        if (map2.containsKey(cglfVarD2)) {
                                                            cgjn cgjnVar2 = (cgjn) map2.get(cglfVarD2);
                                                            cgjnVar2.getClass();
                                                            eijuVarE2 = cgjnVar2.b(list2);
                                                        }
                                                        final AtomicBoolean atomicBoolean2 = atomicBoolean;
                                                        return eijx.m(eijuVarB, eijuVarE2).a(new Callable() { // from class: cgia
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // java.util.concurrent.Callable
                                                            public final Object call() {
                                                                eksp ekspVar = cgij.a;
                                                                if (!atomicBoolean2.get()) {
                                                                    return cbcw.i();
                                                                }
                                                                ((eksl) ((eksl) cgij.a.h()).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "notify", 573, "CreateNotificationHandler.java")).q("Notification cancelled while processing, refreshing notifications");
                                                                return cbcw.m();
                                                            }
                                                        }, eoqg.a);
                                                    }
                                                }, eoscVar);
                                            }
                                        }, cgijVar2.d);
                                    }
                                };
                                eosc eoscVar = cgijVar.c;
                                return eijuVarL.i(eoozVar, eoscVar).e(Exception.class, new ejvr() { // from class: cghz
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejvr
                                    public final Object apply(Object obj2) {
                                        ((eksl) ((eksl) ((eksl) cgij.a.j()).g((Exception) obj2)).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createNotificationFromInputData", 323, "CreateNotificationHandler.java")).q("createNotification call failed finished");
                                        cglv cglvVar = (cglv) cgijVar.k.b();
                                        cglf cglfVarD = cgiwVar2.d();
                                        cglfVarD.getClass();
                                        ((ains) cglvVar.a.b()).e("Bugle.Notifications2o.FailedToPost.Count", cglfVarD.j);
                                        return cbcw.m();
                                    }
                                }, eoscVar);
                            }
                        }, this.c);
                    }
                    ekfwVar.h(eijuVarE.h(new ejvr() { // from class: cghr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            List list2 = arrayList2;
                            list2.add((cbcw) obj);
                            dzuc dzucVar = this.a.l;
                            cglf cglfVar2 = cglfVar;
                            cbcw cbcwVarK = cgij.k(list2);
                            dzucVar.g(dzfh.c("CreateNotificationLatency_", cglfVar2), null, null, dzua.SUCCESS);
                            return cbcwVarK;
                        }
                    }, this.c));
                }
            } else {
                eksl ekslVar2 = (eksl) a.j();
                ekslVar2.X(cgey.n, cglfVar);
                ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "createAllNotifications", 210, "CreateNotificationHandler.java")).q("No blueprint for notification type, not creating notification");
            }
        }
        final ekgb ekgbVarG = ekfwVar.g();
        return eijx.l(ekgbVarG).a(new Callable() { // from class: cghs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                eksp ekspVar = cgij.a;
                ArrayList arrayList3 = new ArrayList();
                int i3 = 0;
                while (true) {
                    ekgb ekgbVar2 = ekgbVarG;
                    if (i3 >= ((ekoe) ekgbVar2).c) {
                        return cgij.k(arrayList3);
                    }
                    arrayList3.add((cbcw) eork.q((eiju) ekgbVar2.get(i3)));
                    i3++;
                }
            }
        }, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju l(final cgiw cgiwVar) {
        return eijx.g(new Callable() { // from class: cgib
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                cgij cgijVar = this.a;
                Optional optional = cgijVar.i;
                if (optional.isPresent() && ((ctcf) ((fcsu) optional.get()).b()).a() == 1) {
                    ((eksl) ((eksl) cgij.a.h()).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "shouldShowNotification", 664, "CreateNotificationHandler.java")).q("Notification disabled for TMO Digits-enabled wear device");
                    return false;
                }
                Optional optional2 = cgijVar.j;
                if (optional2.isPresent() && !((ctbt) ((fcsu) optional2.get()).b()).a()) {
                    ((eksl) ((eksl) cgij.a.h()).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "shouldShowNotification", 674, "CreateNotificationHandler.java")).q("Notification disabled for wear device");
                    return false;
                }
                if (cgijVar.n.d()) {
                    return Boolean.valueOf(cgijVar.b.i());
                }
                ((eksl) ((eksl) cgij.a.h()).h("com/google/android/apps/messaging/shared/notification2o/CreateNotificationHandler", "shouldShowNotification", 680, "CreateNotificationHandler.java")).q("Notification disabled as it's not default sms app");
                return false;
            }
        }, this.d).i(new eooz() { // from class: cgic
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                eksp ekspVar = cgij.a;
                return !((Boolean) obj).booleanValue() ? eijx.e(false) : cgiwVar.e();
            }
        }, eoqg.a);
    }
}
