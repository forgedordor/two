package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class atjl implements athk {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/WaitingStep");
    public final athe b;
    public final athh c;
    public fdis d;
    private final fdjx e;
    private final fcsu f;
    private final fdkf g;
    private final atjr h = atjr.b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public atjl(fdjx fdjxVar, athe atheVar, fcsu fcsuVar, athh athhVar) {
        this.e = fdjxVar;
        this.b = atheVar;
        this.f = fcsuVar;
        this.c = athhVar;
        this.g = fdil.c(fdjxVar, null, new atjf(this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final atjr a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object b(fcxy fcxyVar) {
        fdis fdisVar = this.d;
        if (fdbq.f(fdisVar != null ? Boolean.valueOf(fdisVar.h(new CancellationException("Waiting step was cancelled."))) : null, true)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.X(coie.j, this.c);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/WaitingStep", "cancel", 117, "WaitingStep.kt")).q("Waiting step was cancelled.");
        } else {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ;
            ekrdVar2.X(coie.j, this.c);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/WaitingStep", "cancel", 122, "WaitingStep.kt")).q("Failed to cancel waiting step!");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) {
        atjg atjgVar;
        if (fcxyVar instanceof atjg) {
            atjgVar = (atjg) fcxyVar;
            int i = atjgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atjgVar.c = i - Integer.MIN_VALUE;
            } else {
                atjgVar = new atjg(this, fcxyVar);
            }
        }
        Object objA = atjgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atjgVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                Object objB = this.f.b();
                objB.getClass();
                long millis = evxd.c((evrj) objB).toMillis();
                atjj atjjVar = new atjj(this, null);
                atjgVar.c = 1;
                objA = fdna.a(millis, atjjVar, atjgVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
            }
            Boolean bool = (Boolean) objA;
            bool.booleanValue();
            return bool;
        } catch (fdmx e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(coie.j, this.c);
            ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/WaitingStep", "awaitCallback", 84, "WaitingStep.kt")).q("Timeout waiting for file transfer to process.");
            throw e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final Object g(fcxy fcxyVar) {
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.athk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(atha athaVar, atii atiiVar, fcxy fcxyVar) throws Throwable {
        atjk atjkVar;
        if (fcxyVar instanceof atjk) {
            atjkVar = (atjk) fcxyVar;
            int i = atjkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                atjkVar.c = i - Integer.MIN_VALUE;
            } else {
                atjkVar = new atjk(this, fcxyVar);
            }
        }
        Object objC = atjkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = atjkVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                fdkf fdkfVar = this.g;
                atjkVar.d = atiiVar;
                atjkVar.c = 1;
                objC = fdkfVar.c(atjkVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                atiiVar = atjkVar.d;
                fctl.b(objC);
            }
            ((Boolean) objC).booleanValue();
            return atiiVar;
        } catch (CancellationException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar = (ekrd) ekrwVarJ;
            ekrdVar.X(coie.j, this.c);
            ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/chatapi/filetransfer/processing/WaitingStep", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 100, "WaitingStep.kt")).q("Waiting for the MessageCoreData creation was cancelled.");
            return atij.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean j() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final boolean k() {
        fdis fdisVar = this.d;
        if (fdisVar != null) {
            return fdisVar.j();
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.athk
    public final /* synthetic */ boolean l() {
        return false;
    }
}
