package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dawh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void c(String str) {
        ekrw ekrwVarH = dawk.b.h();
        ekrwVarH.X(eksq.a, "BugleWelcome");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/consent/ProfilesConsentWorker$Companion", "logInfo", 155, "ProfilesConsentWorker.kt")).D("%s %s", "ProfilesConsentWorker:", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void d(String str, Throwable th) {
        ekrw ekrwVarI = dawk.b.i();
        ekrwVarI.X(eksq.a, "BugleWelcome");
        ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/welcome/v1/consent/ProfilesConsentWorker$Companion", "logSevere", 158, "ProfilesConsentWorker.kt")).D("%s %s", "ProfilesConsentWorker:", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(efwo efwoVar, egrv egrvVar, fcxy fcxyVar) throws Throwable {
        dawf dawfVar;
        if (fcxyVar instanceof dawf) {
            dawfVar = (dawf) fcxyVar;
            int i = dawfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawfVar.c = i - Integer.MIN_VALUE;
            } else {
                dawfVar = new dawf(this, fcxyVar);
            }
        }
        Object objC = dawfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dawfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            egsj egsjVarN = egsn.n(dawk.class);
            egsjVarN.g(new egsb("PROFILES_CONSENT_WORKER", pzy.d));
            pzh pzhVar = new pzh();
            pzhVar.c(2);
            egsjVarN.d(pzhVar.a());
            ListenableFuture listenableFutureB = egrvVar.b(efwoVar, egsjVarN.h());
            dawfVar.c = 1;
            objC = fdxs.c(listenableFutureB, dawfVar);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ctcm ctcmVar, fcxy fcxyVar) throws Throwable {
        dawg dawgVar;
        if (fcxyVar instanceof dawg) {
            dawgVar = (dawg) fcxyVar;
            int i = dawgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dawgVar.c = i - Integer.MIN_VALUE;
            } else {
                dawgVar = new dawg(this, fcxyVar);
            }
        }
        Object objG = dawgVar.a;
        Object obj = fcyl.a;
        int i2 = dawgVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            dawgVar.c = 1;
            objG = ctcmVar.g(dawgVar);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        int iOrdinal = ((ctcj) objG).ordinal();
        if (iOrdinal == 0) {
            return null;
        }
        if (iOrdinal == 1) {
            return davo.a;
        }
        if (iOrdinal == 2) {
            return davo.b;
        }
        if (iOrdinal == 3) {
            return davo.c;
        }
        if (iOrdinal == 4) {
            return davo.d;
        }
        if (iOrdinal == 5) {
            return null;
        }
        throw new fctg();
    }
}
