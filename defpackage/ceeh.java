package defpackage;

import android.text.TextUtils;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ceeh {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/DittoRcsConversationIdConverter");
    private final fcsu b;
    private final fcsu c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ceeh(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(epqd epqdVar) {
        epqdVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new ceeg(this, epqdVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(epqd epqdVar, fcxy fcxyVar) {
        ceef ceefVar;
        ConversationIdType conversationIdTypeA;
        ConversationIdType conversationIdType;
        if (fcxyVar instanceof ceef) {
            ceefVar = (ceef) fcxyVar;
            int i = ceefVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ceefVar.c = i - Integer.MIN_VALUE;
            } else {
                ceefVar = new ceef(this, fcxyVar);
            }
        }
        Object obj = ceefVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ceefVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            conversationIdTypeA = barn.a;
            String str = epqdVar.c;
            str.getClass();
            if (!TextUtils.isEmpty(str)) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleNetwork");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/net/DittoRcsConversationIdConverter", "getConversationIdFromV2", 51, "DittoRcsConversationIdConverter.kt")).t("Matching Bugle conversation id found: %s", conversationIdTypeA);
                return barn.b(str);
            }
            epqf epqfVar = epqdVar.d;
            if (epqfVar == null) {
                epqfVar = epqf.a;
            }
            String str2 = epqfVar.b;
            str2.getClass();
            if (!TextUtils.isEmpty(str2)) {
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleNetwork");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/net/DittoRcsConversationIdConverter", "getConversationIdFromV2", 56, "DittoRcsConversationIdConverter.kt")).q("Finding conversationId for rcs group conversation");
                cicq cicqVarW = cicr.w();
                cicqVarW.q(true);
                cicqVarW.u(str2);
                cicqVarW.p(false);
                cicqVarW.j(false);
                cicqVarW.w(emaf.DITTO_GET_GROUP_CONVERSATION_ID);
                conversationIdTypeA = ((awco) this.c.b()).a(cicqVarW.D());
            } else if (!TextUtils.isEmpty(epqdVar.e)) {
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "BugleNetwork");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/net/DittoRcsConversationIdConverter", "getConversationIdFromV2", 67, "DittoRcsConversationIdConverter.kt")).q("Finding conversationId for one to one conversation");
                eiju eijuVarF = ((avpc) this.b.b()).f(epqdVar.e);
                eijuVarF.getClass();
                ceefVar.d = conversationIdTypeA;
                ceefVar.c = 1;
                Object objC = fdxs.c(eijuVarF, ceefVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                obj = objC;
                conversationIdType = conversationIdTypeA;
            }
            if (conversationIdTypeA.b()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleNetwork");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/DittoRcsConversationIdConverter", "getConversationIdFromV2", 78, "DittoRcsConversationIdConverter.kt")).t("Found matching conversationId: %s", conversationIdTypeA);
            } else {
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleNetwork");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/net/DittoRcsConversationIdConverter", "getConversationIdFromV2", 76, "DittoRcsConversationIdConverter.kt")).q("No matching conversationId was found");
            }
            conversationIdTypeA.getClass();
            return conversationIdTypeA;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        conversationIdType = ceefVar.d;
        fctl.b(obj);
        Optional optional = (Optional) obj;
        conversationIdTypeA = optional.isPresent() ? ((bojh) optional.get()).C() : conversationIdType;
        if (conversationIdTypeA.b()) {
        }
        conversationIdTypeA.getClass();
        return conversationIdTypeA;
    }
}
