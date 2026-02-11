package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dauv {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/welcome/v1/account/AccountDataSharingChecker");
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dauv(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(egbe egbeVar, fcxy fcxyVar) throws Throwable {
        dauu dauuVar;
        boolean z;
        if (fcxyVar instanceof dauu) {
            dauuVar = (dauu) fcxyVar;
            int i = dauuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dauuVar.c = i - Integer.MIN_VALUE;
            } else {
                dauuVar = new dauu(this, fcxyVar);
            }
        }
        Object objC = dauuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dauuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((abzv) this.b.b()).b(egbeVar, etft.a.a);
            dauuVar.c = 1;
            objC = fdxs.c(eijuVarB, dauuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        abzu abzuVar = (abzu) objC;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleWelcome");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/account/AccountDataSharingChecker", "canShareAccountData", 30, "AccountDataSharingChecker.kt")).t("canShareAccountData result: %s", abzuVar);
        if (abzuVar != null) {
            int iOrdinal = abzuVar.ordinal();
            if (iOrdinal != 0) {
                z = (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) ? false : true;
            }
            return Boolean.valueOf(z);
        }
        throw new fctg();
    }
}
