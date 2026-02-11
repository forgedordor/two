package com.google.android.apps.messaging.shared.receiver;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.service.notification.StatusBarNotification;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.action.NoConfirmationMessageSendAction;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import com.google.android.apps.messaging.shared.receiver.NotificationReceiver;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.aiiw;
import defpackage.ains;
import defpackage.ajfo;
import defpackage.ajhd;
import defpackage.aypn;
import defpackage.barn;
import defpackage.cazj;
import defpackage.cbcu;
import defpackage.cgbe;
import defpackage.cgbg;
import defpackage.cgdh;
import defpackage.cgfi;
import defpackage.cgfj;
import defpackage.cgfk;
import defpackage.cgfn;
import defpackage.cgfq;
import defpackage.cgfr;
import defpackage.ckzv;
import defpackage.cmxm;
import defpackage.cmxn;
import defpackage.cqbd;
import defpackage.cqbf;
import defpackage.cqce;
import defpackage.craf;
import defpackage.dzfh;
import defpackage.dzub;
import defpackage.ecem;
import defpackage.eieh;
import defpackage.eigp;
import defpackage.ejvr;
import defpackage.ekcv;
import defpackage.ekgb;
import defpackage.eksl;
import defpackage.eksp;
import defpackage.elqb;
import defpackage.evpz;
import defpackage.evsn;
import defpackage.evtg;
import defpackage.fcsu;
import defpackage.kvq;
import defpackage.kwx;
import j$.util.Collection;
import j$.util.function.Function$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes8.dex */
public class NotificationReceiver extends ckzv {
    public fcsu c;
    public fcsu d;
    public fcsu e;
    public fcsu f;
    public fcsu g;
    public fcsu h;
    public fcsu i;
    public fcsu j;
    public fcsu k;
    public fcsu l;
    public fcsu m;
    private static final cqce n = cqce.g("Bugle", "NotificationReceiver");
    public static final eksp a = eksp.c("BugleNotifications");
    public static final dzfh b = new dzfh("SwipeNotificationTimer");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        return ((eigp) this.g.b()).c("NotificationReceiver Receive broadcast", "com/google/android/apps/messaging/shared/receiver/NotificationReceiver", "beginRootTrace", 88);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return "Bugle.Broadcast.Notification.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    public final String f() {
        return "Bugle.Broadcast.ForegroundService.Notification.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0052  */
    /* JADX WARN: Type inference failed for: r10v18, types: [cmfo, java.lang.Object] */
    @Override // defpackage.clca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Context context, Intent intent) {
        char c;
        cqce cqceVar = n;
        cqbd cqbdVarC = cqceVar.c();
        cqbdVarC.I("onReceive.");
        cqbdVarC.A("intent", intent);
        cqbdVarC.r();
        String action = intent.getAction();
        if (action == null) {
            cqceVar.n("Missing action in intent");
            return;
        }
        switch (action.hashCode()) {
            case -759508139:
                if (!action.equals("com.google.android.apps.messaging.notification_reply")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case 881519446:
                if (action.equals("com.google.android.apps.messaging.reset_failed_message_notification")) {
                    c = 2;
                    break;
                }
                break;
            case 1514506865:
                if (action.equals("com.google.android.apps.messaging.clear_bubble_metadata")) {
                    c = 3;
                    break;
                }
                break;
            case 1928082713:
                if (action.equals("com.google.android.apps.messaging.reset_notifications")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c == 0) {
            dzub dzubVarA = ((ajfo) this.k.b()).a();
            ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/receiver/NotificationReceiver", "resetNotifications", 170, "NotificationReceiver.java")).q("User swiped/cleared notification");
            String stringExtra = intent.getStringExtra("conversation_id_set");
            if (stringExtra == null) {
                cqceVar.p("marking all messages as notified.");
                cgfk cgfkVar = (cgfk) this.c.b();
                cgfi cgfiVar = (cgfi) cgfj.a.createBuilder();
                cgfiVar.copyOnWrite();
                cgfj.b((cgfj) cgfiVar.instance);
                cgfkVar.a((cgfj) cgfiVar.build());
            } else {
                cqbf cqbfVar = new cqbf(barn.d(Arrays.asList(stringExtra.split("\\|"))));
                cgfk cgfkVar2 = (cgfk) this.c.b();
                cgfi cgfiVar2 = (cgfi) cgfj.a.createBuilder();
                Iterable iterable = (Iterable) Collection.EL.stream(cqbfVar).map(new Function() { // from class: clao
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        eksp ekspVar = NotificationReceiver.a;
                        return ((ConversationIdType) obj).a();
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toCollection(new Supplier() { // from class: clap
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                }));
                cgfiVar2.copyOnWrite();
                cgfj cgfjVar = (cgfj) cgfiVar2.instance;
                cgfjVar.a();
                evpz.addAll(iterable, cgfjVar.b);
                cgfiVar2.copyOnWrite();
                cgfj.b((cgfj) cgfiVar2.instance);
                cgfkVar2.a((cgfj) cgfiVar2.build());
                ((ains) this.e.b()).c("Bugle.Notification.SwipeHorizontallyAway.Count");
                ((ajhd) this.h.b()).aj(elqb.INCOMING_MSG_NOTIFICATION, 3, (List) Collection.EL.stream(cqbfVar).collect(Collectors.toCollection(new Supplier() { // from class: clap
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
            }
            cgdh cgdhVar = (cgdh) this.j.b();
            if (ecem.g()) {
                ((eksl) cgdh.a.n().h("com/google/android/apps/messaging/shared/notification/NotificationMetricsEventLogger", "incrementSwipeToDismissCounterOnDisk", 318, "NotificationMetricsEventLogger.java")).q("Unable to increment swipe to dismiss count because main thread");
            } else {
                cgdhVar.c.get().m(new ejvr() { // from class: cgde
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        envp envpVar = (envp) obj;
                        eksp ekspVar = cgdh.a;
                        envo envoVar = (envo) envpVar.toBuilder();
                        int i = envpVar.c + 1;
                        envoVar.copyOnWrite();
                        envp envpVar2 = (envp) envoVar.instance;
                        envpVar2.b |= 4;
                        envpVar2.c = i;
                        return (envp) envoVar.build();
                    }
                });
            }
            if (dzubVarA != null) {
                ((ajfo) this.k.b()).g(dzubVarA, b);
                return;
            }
            return;
        }
        if (c == 1) {
            ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/receiver/NotificationReceiver", "replyViaNotification", 229, "NotificationReceiver.java")).q("Reply via notification start");
            ((cmxn) this.l.b()).i(cmxm.NOTIFICATION);
            Intent intentA = aiiw.c(context, NoConfirmationMessageSendAction.class, "android.intent.action.RESPOND_VIA_MESSAGE").a();
            intentA.putExtras(intent);
            intentA.setClipData(intent.getClipData());
            ((aypn) this.f.b()).b(this, intentA);
            return;
        }
        if (c == 2) {
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("failed_messages");
            if (parcelableArrayListExtra == null) {
                cqceVar.r("No failed message info provided");
                return;
            }
            cgfr cgfrVar = (cgfr) this.d.b();
            cgfn cgfnVar = (cgfn) cgfq.a.createBuilder();
            Stream map = Collection.EL.stream(parcelableArrayListExtra).map(new Function() { // from class: claq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    ContentValues contentValues = (ContentValues) obj;
                    ((eksl) ((eksl) NotificationReceiver.a.h()).h("com/google/android/apps/messaging/shared/receiver/NotificationReceiver", "createFailedMessageInfo", 252, "NotificationReceiver.java")).q("Create failed message info");
                    ConversationIdType conversationIdTypeB = barn.b(contentValues.getAsString("conv_id"));
                    MessageIdType messageIdTypeB = bary.b(contentValues.getAsString("message_id"));
                    cgfo cgfoVar = (cgfo) cgfp.a.createBuilder();
                    if (!conversationIdTypeB.b()) {
                        String strA = conversationIdTypeB.a();
                        cgfoVar.copyOnWrite();
                        cgfp cgfpVar = (cgfp) cgfoVar.instance;
                        strA.getClass();
                        cgfpVar.b |= 1;
                        cgfpVar.c = strA;
                    }
                    if (!messageIdTypeB.c()) {
                        String strB = messageIdTypeB.b();
                        cgfoVar.copyOnWrite();
                        cgfp cgfpVar2 = (cgfp) cgfoVar.instance;
                        strB.getClass();
                        cgfpVar2.b |= 2;
                        cgfpVar2.d = strB;
                    }
                    return (cgfp) cgfoVar.build();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i = ekgb.d;
            Iterable iterable2 = (Iterable) map.collect(ekcv.a);
            cgfnVar.copyOnWrite();
            cgfq cgfqVar = (cgfq) cgfnVar.instance;
            evtg evtgVar = cgfqVar.b;
            if (!evtgVar.c()) {
                cgfqVar.b = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(iterable2, cgfqVar.b);
            ((cazj) cgfrVar.a.b()).g(cbcu.f("mark_failures_as_notified", (cgfq) cgfnVar.build()));
            return;
        }
        if (c != 3) {
            cqbd cqbdVarE = cqceVar.e();
            cqbdVarE.I("Unexpected action");
            cqbdVarE.A(GroupManagementRequest.ACTION_TAG, action);
            cqbdVarE.r();
            return;
        }
        if (craf.d) {
            String stringExtra2 = intent.getStringExtra("notification_tag");
            cgbg cgbgVar = (cgbg) this.i.b();
            int i2 = cgbe.INCOMING_MESSAGE.G;
            StatusBarNotification statusBarNotificationA = cgbgVar.a(stringExtra2, i2);
            if (statusBarNotificationA != null) {
                kvq kvqVar = new kvq((Context) this.m.b(), statusBarNotificationA.getNotification());
                kvqVar.M = null;
                new kwx((Context) this.m.b()).h(stringExtra2, i2, kvqVar.a());
                ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/receiver/NotificationReceiver", "clearBubbleMetadata", 165, "NotificationReceiver.java")).t("Clearing bubble metadata for tag: %s", stringExtra2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    public final boolean i(Intent intent) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    protected final String k(Context context, Intent intent) {
        return context.getString(R.string.updating_notifications_foreground_notification_text);
    }
}
