package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agzc extends cayv {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler");
    public final anty b;
    public final alrj c;
    public final fcsu d;
    private final fdjx e;
    private final ajln f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agzc(fdjx fdjxVar, anty antyVar, ajln ajlnVar, alrj alrjVar, fcsu fcsuVar) {
        fdjxVar.getClass();
        antyVar.getClass();
        ajlnVar.getClass();
        alrjVar.getClass();
        this.e = fdjxVar;
        this.b = antyVar;
        this.f = ajlnVar;
        this.c = alrjVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        pzh pzhVar = new pzh();
        pzhVar.b = true;
        ((caxk) caxzVarL).a = pzhVar.a();
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("PenpalBotRecipientRestoreHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = agze.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ((agze) evuhVar).getClass();
        if (((Optional) this.d.b()).isEmpty() || !((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
            eiju eijuVarE = eijx.e(cbcw.i());
            eijuVarE.getClass();
            return eijuVarE;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler", "processPendingWorkItemAsync", 77, "PenpalBotRecipientRestoreHandler.kt")).q("Start to process penpal bot recipient restore request.");
        return auvw.c(this.e, fcyi.a, fdjz.a, new agyy(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(ResolvedRecipient resolvedRecipient, fcxy fcxyVar) throws Throwable {
        agyz agyzVar;
        if (fcxyVar instanceof agyz) {
            agyzVar = (agyz) fcxyVar;
            int i = agyzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyzVar.c = i - Integer.MIN_VALUE;
            } else {
                agyzVar = new agyz(this, fcxyVar);
            }
        }
        Object objC = agyzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agyzVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            anty antyVar = this.b;
            anue anueVarF = resolvedRecipient.F();
            fcsu fcsuVar = this.d;
            String strS = ((cgsa) ((Optional) fcsuVar.b()).get()).s();
            chpq chpqVar = chpq.PROFILE_UNSPECIFIED_SOURCE;
            eiju eijuVarE = antyVar.E(anueVarF, new chpb(null, null, strS, chpqVar, false, 19), new chpc(((cgsa) ((Optional) fcsuVar.b()).get()).c(), chpqVar, false, 4));
            eijuVarE.getClass();
            agyzVar.c = 1;
            objC = fdxs.c(eijuVarE, agyzVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler", "restoreGeminiNameAndAvatar", 135, "PenpalBotRecipientRestoreHandler.kt")).t("Restore Gemini name and avatar result: %s", (Boolean) objC);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a7, code lost:
    
        if (r1 != r3) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Recipient recipient, fcxy fcxyVar) throws Throwable {
        agza agzaVar;
        if (fcxyVar instanceof agza) {
            agzaVar = (agza) fcxyVar;
            int i = agzaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agzaVar.c = i - Integer.MIN_VALUE;
            } else {
                agzaVar = new agza(this, fcxyVar);
            }
        }
        Object objC = agzaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agzaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ajln ajlnVar = this.f;
            ekgb ekgbVarR = ekgb.r(recipient);
            ekgbVarR.getClass();
            eiju eijuVarH = ajlnVar.h(new akzk(ekgbVarR, null, null, 3, false, null, false, false, 246));
            eijuVarH.getClass();
            agzaVar.c = 1;
            objC = fdxs.c(eijuVarH, agzaVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleGemini");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler", "restorePenpalBotConversation", 174, "PenpalBotRecipientRestoreHandler.kt")).t("Restore Gemini conversation info result: %s", (Boolean) objC);
            return fctx.a;
        }
        fctl.b(objC);
        ekgb ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        if (!ekgbVar.isEmpty()) {
            ajln ajlnVar2 = this.f;
            ConversationId conversationId = (ConversationId) ekgbVar.get(0);
            fcsu fcsuVar = this.d;
            eiju eijuVarZ = ajlnVar2.z(conversationId, ((cgsa) ((Optional) fcsuVar.b()).get()).s(), ((cgsa) ((Optional) fcsuVar.b()).get()).c());
            eijuVarZ.getClass();
            agzaVar.c = 2;
            objC = fdxs.c(eijuVarZ, agzaVar);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(final ResolvedRecipient resolvedRecipient, fcxy fcxyVar) throws Throwable {
        agzb agzbVar;
        if (fcxyVar instanceof agzb) {
            agzbVar = (agzb) fcxyVar;
            int i = agzbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agzbVar.c = i - Integer.MIN_VALUE;
            } else {
                agzbVar = new agzb(this, fcxyVar);
            }
        }
        Object objC = agzbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = agzbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            bsbs bsbsVarF = ParticipantsTable.f();
            bsbsVarF.ap("restorePenpalBotParticipantType");
            bsbsVarF.U(new Function() { // from class: agyx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    bsbx bsbxVar = (bsbx) obj;
                    bsbxVar.k(resolvedRecipient.F().a);
                    return bsbxVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            bsbsVarF.I(3);
            eiju eijuVarI = bsbsVarF.b().i();
            agzbVar.c = 1;
            objC = fdxs.c(eijuVarI, agzbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        int iIntValue = ((Number) objC).intValue();
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleGemini");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/penpal/worker/PenpalBotRecipientRestoreHandler", "restorePenpalBotParticipantType", 151, "PenpalBotRecipientRestoreHandler.kt")).t("Restore Gemini participant type result: %s", Boolean.valueOf(iIntValue > 0));
        return fctx.a;
    }
}
