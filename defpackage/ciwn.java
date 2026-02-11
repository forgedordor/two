package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ciwn implements ciwj {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/rcs/incoming/util/IncomingRcsGroupMessageRecipientResolverImpl");
    public final fcsu a;
    private final fcsu c;
    private final fcyh d;
    private final fdjx e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ciwn(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        this.c = fcsuVar;
        this.a = fcsuVar2;
        this.d = fcyhVar;
        this.e = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ciwj
    public final eiju a(ConversationIdType conversationIdType, aubq aubqVar) {
        aubqVar.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new ciwm(this, conversationIdType, aubqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConversationIdType conversationIdType, aubq aubqVar, fcxy fcxyVar) {
        ciwl ciwlVar;
        ConversationIdType conversationIdType2;
        aubq aubqVar2;
        if (fcxyVar instanceof ciwl) {
            ciwlVar = (ciwl) fcxyVar;
            int i = ciwlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ciwlVar.c = i - Integer.MIN_VALUE;
            } else {
                ciwlVar = new ciwl(this, fcxyVar);
            }
        }
        Object objJ = ciwlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ciwlVar.c;
        if (i2 == 0) {
            fctl.b(objJ);
            chtk chtkVar = (chtk) this.c.b();
            ciwlVar.d = conversationIdType;
            ciwlVar.e = aubqVar;
            ciwlVar.c = 1;
            objJ = chtkVar.j(conversationIdType, ciwlVar);
            if (objJ != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aubqVar2 = ciwlVar.f;
            aubqVar = ciwlVar.e;
            conversationIdType2 = ciwlVar.d;
            fctl.b(objJ);
            if (!((Boolean) objJ).booleanValue()) {
                return aubqVar2;
            }
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.s, conversationIdType2);
            ekrdVar.X(cqnc.I, aubqVar2.d);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/rcs/incoming/util/IncomingRcsGroupMessageRecipientResolverImpl", "resolveRecipientFromRcsGroupConversation", 67, "IncomingRcsGroupMessageRecipientResolverImpl.kt")).q("The current active self of the conversation is not part of the conversation.");
            return aubqVar;
        }
        aubqVar = ciwlVar.e;
        conversationIdType = ciwlVar.d;
        fctl.b(objJ);
        aubq aubqVar3 = (aubq) objJ;
        if (aubqVar3 == null) {
            ekrw ekrwVarJ2 = b.j();
            ekrwVarJ2.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
            ekrdVar2.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/rcs/incoming/util/IncomingRcsGroupMessageRecipientResolverImpl", "resolveRecipientFromRcsGroupConversation", 49, "IncomingRcsGroupMessageRecipientResolverImpl.kt")).q("The current active self cannot be retrieved for the conversation id.");
            return aubqVar;
        }
        fcyh fcyhVarA = eicg.a(this.d);
        ciwk ciwkVar = new ciwk(null, this, conversationIdType, aubqVar3);
        ciwlVar.d = conversationIdType;
        ciwlVar.e = aubqVar;
        ciwlVar.f = aubqVar3;
        ciwlVar.c = 2;
        Object objA = fdin.a(fcyhVarA, ciwkVar, ciwlVar);
        if (objA != fcylVar) {
            conversationIdType2 = conversationIdType;
            aubqVar2 = aubqVar3;
            objJ = objA;
            if (!((Boolean) objJ).booleanValue()) {
            }
        }
        return fcylVar;
    }
}
