package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dawo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(String str) {
        ekrw ekrwVarH = dawu.b.h();
        ekrwVarH.X(eksq.a, "BugleWelcome");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/consent/VerificationWorker$Companion", "logInfo", 174, "VerificationWorker.kt")).D("%s %s", "VerificationWorker:", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(String str, Throwable th) {
        ekrw ekrwVarI = dawu.b.i();
        ekrwVarI.X(eksq.a, "BugleWelcome");
        ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/welcome/v1/consent/VerificationWorker$Companion", "logSevere", 179, "VerificationWorker.kt")).D("%s %s", "VerificationWorker:", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(String str) {
        ekrw ekrwVarJ = dawu.b.j();
        ekrwVarJ.X(eksq.a, "BugleWelcome");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/welcome/v1/consent/VerificationWorker$Companion", "logWarning", 176, "VerificationWorker.kt")).D("%s %s", "VerificationWorker:", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(egsh egshVar, long j, fcxy fcxyVar) throws Throwable {
        dawn dawnVar;
        if (fcxyVar instanceof dawn) {
            dawnVar = (dawn) fcxyVar;
            int i = dawnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawnVar.c = i - Integer.MIN_VALUE;
            } else {
                dawnVar = new dawn(this, fcxyVar);
            }
        }
        Object objC = dawnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dawnVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            egsj egsjVarN = egsn.n(dawu.class);
            pzh pzhVar = new pzh();
            pzhVar.c(2);
            egsjVarN.d(pzhVar.a());
            egrx egrxVar = (egrx) egsjVarN;
            egrxVar.c = new egsa(j, TimeUnit.MINUTES);
            egsjVarN.g(new egsb("CONSENT_VERIFICATION_WORKER", pzy.d));
            egrxVar.c = new egsa(j, TimeUnit.MINUTES);
            ListenableFuture listenableFutureC = egshVar.c(egsjVarN.h());
            dawnVar.c = 1;
            objC = fdxs.c(listenableFutureC, dawnVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
