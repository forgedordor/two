package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgsj implements cgst {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/penpal/palmode/mapping/BaseGeminiConversationIdMappingService");
    private final cgus b;
    private final fcsu c;
    private final awzf d;
    private final awyu e;
    private final ahlu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgsj(fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, cgus cgusVar, fcsu fcsuVar2, awzf awzfVar, awyu awyuVar, ahlu ahluVar, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        awzfVar.getClass();
        awyuVar.getClass();
        ahluVar.getClass();
        fcsuVar3.getClass();
        this.b = cgusVar;
        this.c = fcsuVar2;
        this.d = awzfVar;
        this.e = awyuVar;
        this.f = ahluVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        cgsh cgshVar;
        if (fcxyVar instanceof cgsh) {
            cgshVar = (cgsh) fcxyVar;
            int i = cgshVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgshVar.c = i - Integer.MIN_VALUE;
            } else {
                cgshVar = new cgsh(this, fcxyVar);
            }
        }
        Object objG = cgshVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgshVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awzf awzfVar = this.d;
            cgshVar.c = 1;
            objG = awzfVar.g(axcmVar, cgshVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        awxn awxnVar = (awxn) objG;
        if (awxnVar.a() == awxl.a) {
            return this.f.a(this.e.a(awxnVar)).b();
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/penpal/palmode/mapping/BaseGeminiConversationIdMappingService", "getMyMessagingIdentity", 93, "BaseGeminiConversationIdMappingService.kt")).q("Expected MyIdentity with address type PHONE_NUMBER");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fb, code lost:
    
        if (r12 != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgst
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(axcm axcmVar, ConversationIdType conversationIdType, fcxy fcxyVar) {
        cgsi cgsiVar;
        Object next;
        ezol ezolVar;
        if (fcxyVar instanceof cgsi) {
            cgsiVar = (cgsi) fcxyVar;
            int i = cgsiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgsiVar.c = i - Integer.MIN_VALUE;
            } else {
                cgsiVar = new cgsi(this, fcxyVar);
            }
        }
        Object objA = cgsiVar.a;
        Object obj = fcyl.a;
        int i2 = cgsiVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cgsiVar.d = conversationIdType;
            cgsiVar.c = 1;
            objA = a(axcmVar, cgsiVar);
            if (objA != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            ezol ezolVar2 = ((eyyo) objA).b;
            if (ezolVar2 == null) {
                ezolVar2 = ezol.a;
            }
            String str = ezolVar2.c;
            str.getClass();
            cgsr cgsrVar = new cgsr(str);
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/penpal/palmode/mapping/BaseGeminiConversationIdMappingService", "getOrCreateGeminiConversationId-0E7RQCE", 69, "BaseGeminiConversationIdMappingService.kt")).t("Received Gemini conversation id: %s", cgsrVar);
            return cgsrVar;
        }
        conversationIdType = cgsiVar.d;
        fctl.b(objA);
        alqm alqmVar = (alqm) objA;
        if (alqmVar == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/penpal/palmode/mapping/BaseGeminiConversationIdMappingService", "getOrCreateGeminiConversationId-0E7RQCE", 58, "BaseGeminiConversationIdMappingService.kt")).q("Failed to get MessagingIdentity for the given MyIdentityToken");
            return fctl.a(new IllegalArgumentException("Failed to get MessagingIdentity for the given MyIdentityToken"));
        }
        ekgb ekgbVarB = ((baqt) this.c.b()).b(conversationIdType);
        ekgbVarB.getClass();
        ekqh it = ekgbVarB.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((alqm) next).equals(alqmVar)) {
                break;
            }
        }
        alqm alqmVar2 = (alqm) next;
        if (alqmVar2 != null) {
            ezok ezokVar = (ezok) ezol.a.createBuilder();
            String strO = alqmVar2.o();
            ezokVar.copyOnWrite();
            ((ezol) ezokVar.instance).c = strO;
            felm felmVar = felm.PHONE_NUMBER;
            ezokVar.copyOnWrite();
            ((ezol) ezokVar.instance).b = felmVar.a();
            ezolVar = (ezol) ezokVar.build();
        } else {
            ezolVar = null;
        }
        if (ezolVar == null) {
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/penpal/palmode/mapping/BaseGeminiConversationIdMappingService", "getOrCreateGeminiConversationId-0E7RQCE", 64, "BaseGeminiConversationIdMappingService.kt")).q("Failed to get counterparty phone number from the given conversation ID.");
            return fctl.a(new IllegalArgumentException("Failed to get counterparty phone number from the given conversation ID."));
        }
        cgus cgusVar = this.b;
        cgsiVar.d = null;
        cgsiVar.c = 2;
        objA = cgusVar.a(ezolVar, cgsiVar);
    }
}
