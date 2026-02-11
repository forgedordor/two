package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class annv implements annp {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/tombstone/ConnectionTypeTombstoneManagerImpl");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final cogw e;
    public final fcsu f;
    public final fcsu g;
    public final dqsn h;
    private final fcyh i;
    private final fdjx j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public annv(fcsu fcsuVar, fcsu fcsuVar2, fcyh fcyhVar, fcsu fcsuVar3, cogw cogwVar, fcsu fcsuVar4, fcsu fcsuVar5, dqsn dqsnVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcyhVar.getClass();
        fcsuVar3.getClass();
        cogwVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        dqsnVar.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.i = fcyhVar;
        this.d = fcsuVar3;
        this.e = cogwVar;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = dqsnVar;
        this.j = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.annp
    public final eiju a(aoff aoffVar, BugleConversationId bugleConversationId, anpj anpjVar) {
        aoffVar.getClass();
        bugleConversationId.getClass();
        anpjVar.getClass();
        return auvw.c(this.j, fcyi.a, fdjz.a, new annu(this, aoffVar, bugleConversationId, anpjVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00da, code lost:
    
        if (defpackage.fdin.a(r9, r0, r6) == r7) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aoff aoffVar, BugleConversationId bugleConversationId, anpj anpjVar, fcxy fcxyVar) throws Throwable {
        annq annqVar;
        BugleConversationId bugleConversationId2;
        aoff aoffVar2;
        if (fcxyVar instanceof annq) {
            annqVar = (annq) fcxyVar;
            int i = annqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                annqVar.c = i - Integer.MIN_VALUE;
            } else {
                annqVar = new annq(this, fcxyVar);
            }
        }
        annq annqVar2 = annqVar;
        Object objC = annqVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = annqVar2.c;
        if (i2 == 0) {
            fctl.b(objC);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/message/tombstone/ConnectionTypeTombstoneManagerImpl", "updateTombstoneStateForConnectionTypeChange", 78, "ConnectionTypeTombstoneManagerImpl.kt")).q("updateTombstoneStateForConnectionTypeChange");
            eiju eijuVarB = anpjVar.b();
            eijuVarB.getClass();
            annqVar2.d = aoffVar;
            annqVar2.e = bugleConversationId;
            annqVar2.c = 1;
            objC = fdxs.c(eijuVarB, annqVar2);
            if (objC != fcylVar) {
                bugleConversationId2 = bugleConversationId;
                aoffVar2 = aoffVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        bugleConversationId2 = annqVar2.e;
        aoffVar2 = annqVar2.d;
        fctl.b(objC);
        ekgb ekgbVar = (ekgb) objC;
        if (ekgbVar.size() == 1) {
            ekgbVar.getClass();
            if (alpd.a(((ResolvedRecipient) fcva.X(ekgbVar)).g().n()) || alpd.b(((ResolvedRecipient) fcva.X(ekgbVar)).g().n())) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleSatellite");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/api/messaging/message/tombstone/ConnectionTypeTombstoneManagerImpl", "updateTombstoneStateForConnectionTypeChange", 86, "ConnectionTypeTombstoneManagerImpl.kt")).q("Ignoring Emergency SOS conversation");
                return fctx.a;
            }
        }
        fcyh fcyhVar = this.i;
        annt anntVar = new annt(bugleConversationId2, this, aoffVar2, ekgbVar, null);
        annqVar2.d = null;
        annqVar2.e = null;
        annqVar2.c = 2;
    }
}
