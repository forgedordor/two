package defpackage;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agdz implements afyw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/navigation/targets/NotificationSettingsNavigationHandler");
    public final fcyh b;
    public final fcsu c;
    private final Context d;
    private final fdjx e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agdz(Context context, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.d = context;
        this.b = fcyhVar;
        this.e = fdjxVar;
        this.f = fcsuVar;
        this.c = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004a  */
    @Override // defpackage.afyw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(afzv afzvVar, fcxy fcxyVar) {
        agdw agdwVar = (agdw) afzvVar;
        ConversationId conversationId = agdwVar.a;
        String str = agdwVar.b;
        Recipient recipient = agdwVar.c;
        bvdk bvdkVar = agdwVar.d;
        ConversationIdType conversationIdTypeB = barn.b(conversationId.b());
        fcsu fcsuVar = this.c;
        String strE = ((cqdn) fcsuVar.b()).e(conversationIdTypeB);
        if (craf.d) {
            boolean zF = bvdkVar.f();
            Boolean.valueOf(zF).getClass();
            if (((cqdn) fcsuVar.b()).i(strE) || zF) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/navigation/targets/NotificationSettingsNavigationHandler", "handleNotificationNavigation", 131, "NotificationSettings.kt")).q("Shortcut already exists. Will launch notification settings now.");
                b(str, conversationIdTypeB, strE);
            } else {
                auvw.k(this.e, null, null, new agdy(this, strE, str, conversationIdTypeB, conversationId, recipient, null), 3);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, ConversationIdType conversationIdType, String str2) {
        Intent intentB = ((cgoq) this.f.b()).b(str, str2, conversationIdType);
        if (intentB != null) {
            this.d.startActivity(intentB);
            return;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "Bugle");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.s, conversationIdType);
        ekrdVar.X(cgey.t, str2);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/navigation/targets/NotificationSettingsNavigationHandler", "createAndOpenNotificationChannel", 157, "NotificationSettings.kt")).q("intent is null, unable to open notification channel settings");
    }
}
