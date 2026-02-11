package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aidc implements ehwh {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/restore/synclet/MessagesRestoreCleanupDailySynclet");
    public final cogw a;
    private final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final ahzu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aidc(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, cogw cogwVar, ahzv ahzvVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        cogwVar.getClass();
        ahzvVar.getClass();
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.a = cogwVar;
        this.g = ahzvVar.a(b, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.c, fcyi.a, fdjz.a, new aidb(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Duration duration, fcxy fcxyVar) throws Throwable {
        aicy aicyVar;
        if (fcxyVar instanceof aicy) {
            aicyVar = (aicy) fcxyVar;
            int i = aicyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aicyVar.c = i - Integer.MIN_VALUE;
            } else {
                aicyVar = new aicy(this, fcxyVar);
            }
        }
        Object objE = aicyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aicyVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            this.g.g("MessagesRestoreDailySynclet deleting restore database and attachments for inactive executions");
            ahtm ahtmVar = (ahtm) this.e.b();
            aicyVar.d = duration;
            aicyVar.c = 1;
            objE = ahtmVar.e(aicyVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            duration = aicyVar.d;
            fctl.b(objE);
        }
        Duration duration2 = duration;
        ekqh it = ((ekgb) objE).iterator();
        it.getClass();
        while (it.hasNext()) {
            ahto ahtoVar = (ahto) it.next();
            ahwi ahwiVar = (ahwi) this.f.b();
            UUID uuid = ahtoVar.a;
            enzp enzpVar = enzp.CLEAN_UP;
            enzf enzfVar = (enzf) enzh.a.createBuilder();
            enzfVar.getClass();
            enms.b(3, enzfVar);
            ahwi.b(ahwiVar, enzpVar, uuid, duration2, enms.a(enzfVar), 248);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Duration duration, fcxy fcxyVar) {
        aicz aiczVar;
        if (fcxyVar instanceof aicz) {
            aiczVar = (aicz) fcxyVar;
            int i = aiczVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aiczVar.c = i - Integer.MIN_VALUE;
            } else {
                aiczVar = new aicz(this, fcxyVar);
            }
        }
        Object objE = aiczVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aiczVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            this.g.g("MessagesRestoreDailySynclet marking restore executions past the restore expiry as closed");
            ahwd ahwdVar = (ahwd) this.d.b();
            Set setD = fcwm.d(aiaf.WAITING_ON_APP_UPDATE, aiaf.WAITING_ON_APP_UPDATE_INITIAL_PROMPT_SHOWN, aiaf.WAITING_FOR_APP_UPDATE_READY_FOR_REPROMPT);
            aiczVar.d = duration;
            aiczVar.c = 1;
            objE = ahwdVar.e(setD, aiczVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            duration = aiczVar.d;
            fctl.b(objE);
        }
        Duration duration2 = duration;
        ekqh it = ((ekgb) objE).iterator();
        it.getClass();
        while (it.hasNext()) {
            ahto ahtoVar = (ahto) it.next();
            ahwi ahwiVar = (ahwi) this.f.b();
            UUID uuid = ahtoVar.a;
            enzp enzpVar = enzp.CLEAN_UP;
            enzf enzfVar = (enzf) enzh.a.createBuilder();
            enzfVar.getClass();
            enms.b(2, enzfVar);
            ahwi.b(ahwiVar, enzpVar, uuid, duration2, enms.a(enzfVar), 248);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        aida aidaVar;
        Instant instant;
        if (fcxyVar instanceof aida) {
            aidaVar = (aida) fcxyVar;
            int i = aidaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aidaVar.c = i - Integer.MIN_VALUE;
            } else {
                aidaVar = new aida(this, fcxyVar);
            }
        }
        Object obj = aidaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aidaVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            this.g.g("MessagesRestoreDailySynclet marking restore executions past the reprompt timeout as ready for reprompt");
            cogw cogwVar = this.a;
            fcsu fcsuVar = this.d;
            Instant instantF = cogwVar.f();
            ahwd ahwdVar = (ahwd) fcsuVar.b();
            aidaVar.d = instantF;
            aidaVar.c = 1;
            Object objP = ahwdVar.p(aidaVar);
            if (objP == fcylVar) {
                return fcylVar;
            }
            instant = instantF;
            obj = objP;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            instant = aidaVar.d;
            fctl.b(obj);
        }
        for (ahto ahtoVar : (List) obj) {
            ahwi ahwiVar = (ahwi) this.f.b();
            UUID uuid = ahtoVar.a;
            cogw cogwVar2 = this.a;
            enzp enzpVar = enzp.WAITING_FOR_APP_UPDATE_READY_FOR_REPROMPT;
            Duration durationBetween = Duration.between(instant, cogwVar2.f());
            durationBetween.getClass();
            ahwi.b(ahwiVar, enzpVar, uuid, durationBetween, null, 504);
        }
        return fctx.a;
    }
}
