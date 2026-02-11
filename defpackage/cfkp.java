package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfkp implements cfkj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/DittoConversationLeaverImpl");
    public final fcyh b;
    public final fcsu c;
    private final fdjx d;
    private final fcsu e;
    private final fcsu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfkp(fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.d = fdjxVar;
        this.b = fcyhVar;
        this.e = fcsuVar;
        this.c = fcsuVar2;
        this.f = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfkj
    public final eiju a(eozq eozqVar) {
        eozqVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new cfkn(this, eozqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        cfkk cfkkVar;
        if (fcxyVar instanceof cfkk) {
            cfkkVar = (cfkk) fcxyVar;
            int i2 = cfkkVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cfkkVar.d = i2 - Integer.MIN_VALUE;
            } else {
                cfkkVar = new cfkk(this, fcxyVar);
            }
        }
        Object objC = cfkkVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = cfkkVar.d;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarF = ((chtk) this.f.b()).f(i);
            cfkkVar.e = conversationIdType;
            cfkkVar.a = i;
            cfkkVar.d = 1;
            objC = fdxs.c(eijuVarF, cfkkVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cfkkVar.a;
            conversationIdType = cfkkVar.e;
            fctl.b(objC);
        }
        aubq aubqVar = (aubq) objC;
        if (aubqVar == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleDitto");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.s, conversationIdType);
            ekrdVar.X(cqnc.w, new Integer(i));
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/DittoConversationLeaverImpl", "getChatEndpointForSubId", 111, "DittoConversationLeaverImpl.kt")).q("No self identity found for subId, aborting RCS group leave.");
        }
        return aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ConversationIdType conversationIdType, fcxy fcxyVar) throws Throwable {
        cfkm cfkmVar;
        if (fcxyVar instanceof cfkm) {
            cfkmVar = (cfkm) fcxyVar;
            int i = cfkmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfkmVar.c = i - Integer.MIN_VALUE;
            } else {
                cfkmVar = new cfkm(this, fcxyVar);
            }
        }
        Object objC = cfkmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfkmVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarE = ((chtk) this.f.b()).e(conversationIdType);
            cfkmVar.d = conversationIdType;
            cfkmVar.c = 1;
            objC = fdxs.c(eijuVarE, cfkmVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            conversationIdType = cfkmVar.d;
            fctl.b(objC);
        }
        objC.getClass();
        aubq aubqVar = (aubq) fdct.b((Optional) objC);
        if (aubqVar == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleDitto");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(cqnc.s, conversationIdType);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/DittoConversationLeaverImpl", "getSelfIdentityForConversationId", 127, "DittoConversationLeaverImpl.kt")).q("No self identity found for ditto conversation, aborting RCS group leave.");
        }
        return aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (r7 == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ciju cijuVar, fcxy fcxyVar) throws Throwable {
        cfko cfkoVar;
        if (fcxyVar instanceof cfko) {
            cfkoVar = (cfko) fcxyVar;
            int i = cfkoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfkoVar.c = i - Integer.MIN_VALUE;
            } else {
                cfkoVar = new cfko(this, fcxyVar);
            }
        }
        Object objC = cfkoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfkoVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = ((cijw) this.e.b()).a(cijuVar);
            cfkoVar.c = 1;
            objC = fdxs.c(eijuVarA, cfkoVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            boolean zE = ((cbcw) objC).e();
            eozr eozrVar = (eozr) eozs.a.createBuilder();
            eozrVar.getClass();
            eozt.b(zE, eozrVar);
            return eozt.a(eozrVar);
        }
        fctl.b(objC);
        eiju eijuVarA2 = ((cazi) objC).a();
        eijuVarA2.getClass();
        cfkoVar.c = 2;
        objC = fdxs.c(eijuVarA2, cfkoVar);
    }
}
