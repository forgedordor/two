package defpackage;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.Intent;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgor implements cgoq {
    private static final eksp a = eksp.c("BugleNotifications");
    private final Context b;
    private final cgkb c;
    private final Optional d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgor(Context context, cgkb cgkbVar, Optional optional, fcsu fcsuVar) {
        this.b = context;
        this.c = cgkbVar;
        this.d = optional;
        this.e = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgoq
    public final NotificationChannel a() {
        return this.c.d(Optional.of(c()), Optional.empty());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    @Override // defpackage.cgoq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent b(String str, String str2, ConversationIdType conversationIdType) {
        NotificationChannel notificationChannelA;
        boolean z = craf.d;
        if (z && !((cqdn) this.d.get()).i(str2)) {
            eksl ekslVar = (eksl) a.j();
            ekslVar.X(cgey.t, str2);
            ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageChannelManagerImpl", "createConversationChannelAndGetSettingIntent", 96, "IncomingMessageChannelManagerImpl.java")).q("Missing shortcut, won't create conversation notification channel");
            return null;
        }
        NotificationChannel notificationChannelA2 = a();
        cgkb cgkbVar = this.c;
        String id = notificationChannelA2.getId();
        if (z) {
            notificationChannelA = cgkbVar.c(id, str2);
            if (notificationChannelA != null) {
                notificationChannelA.setName(str);
                cgkbVar.i(notificationChannelA);
            } else {
                NotificationChannel notificationChannelA3 = cgkbVar.b.a(id);
                if (notificationChannelA3 == null) {
                    notificationChannelA = null;
                } else {
                    notificationChannelA = cgkbVar.a(cgkb.h(id, str2), str, notificationChannelA3, notificationChannelA3.getGroup());
                    notificationChannelA.setConversationId(id, str2);
                    cgkbVar.i(notificationChannelA);
                    ekrw ekrwVarH = cgkb.a.h();
                    ekrwVarH.X(eksq.a, "BugleNotifications");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cgey.k, notificationChannelA.getId());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/notification2o/NotificationChannelManager", "getOrCreateConversationChannelRPlus", 500, "NotificationChannelManager.java")).q("Creating R+ conversation channel");
                }
            }
        } else {
            NotificationChannel notificationChannelB = cgkbVar.b(conversationIdType);
            if (notificationChannelB != null) {
                notificationChannelB.setName(str);
                cgkbVar.i(notificationChannelB);
                notificationChannelA = notificationChannelB;
            } else {
                NotificationChannel notificationChannelA4 = cgkbVar.b.a(id);
                if (notificationChannelA4 != null) {
                    notificationChannelA = cgkbVar.a(conversationIdType.a(), str, notificationChannelA4, cgjs.CONVERSATIONS.c);
                    cgkbVar.i(notificationChannelA);
                    ekrw ekrwVarH2 = cgkb.a.h();
                    ekrwVarH2.X(eksq.a, "BugleNotifications");
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(cgey.k, notificationChannelA.getId());
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/notification2o/NotificationChannelManager", "getOrCreateConversationChannelPreR", 469, "NotificationChannelManager.java")).q("Creating pre-R conversation channel");
                }
            }
        }
        if (notificationChannelA == null) {
            return null;
        }
        Intent intentA = aiiw.d("android.settings.CHANNEL_NOTIFICATION_SETTINGS").a();
        intentA.putExtra("android.provider.extra.CHANNEL_ID", notificationChannelA.getId());
        intentA.putExtra("android.provider.extra.APP_PACKAGE", this.b.getPackageName());
        return intentA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgoq
    public final cgjr c() {
        if (!((arpu) this.e.b()).a()) {
            Context context = this.b;
            cgjq cgjqVarL = cgjr.l(context.getString(R.string.im_notification_default_channel_id), context.getString(R.string.im_notification_default_channel_name), cgjs.DEFAULT_SETTINGS);
            ((cggp) cgjqVarL).d = Optional.of(true);
            return cgjqVarL.a();
        }
        Context context2 = this.b;
        cgjq cgjqVarL2 = cgjr.l(context2.getString(R.string.im_notification_default_channel_id_v2), context2.getString(R.string.im_notification_default_channel_name), cgjs.DEFAULT_SETTINGS);
        cggp cggpVar = (cggp) cgjqVarL2;
        cggpVar.d = Optional.of(true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(context2.getString(R.string.im_notification_default_channel_id));
        cggpVar.j = Optional.of(arrayList);
        return cgjqVarL2.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgoq
    public final void d(ConversationIdType conversationIdType) {
        Optional optional = this.d;
        if (optional.isEmpty()) {
            ((eksl) ((eksl) a.h()).h("com/google/android/apps/messaging/shared/notification2o/incomingmessage/IncomingMessageChannelManagerImpl", "deleteConversationChannel", 74, "IncomingMessageChannelManagerImpl.java")).q("Not deleting conversation channel because shortcutUtil missing");
            return;
        }
        String strE = ((cqdn) optional.get()).e(conversationIdType);
        cgkb cgkbVar = this.c;
        NotificationChannel notificationChannelC = craf.d ? cgkbVar.c(this.b.getString(R.string.im_notification_default_channel_id), strE) : cgkbVar.b(conversationIdType);
        if (notificationChannelC == null) {
            return;
        }
        cgkbVar.j(notificationChannelC.getId());
    }
}
