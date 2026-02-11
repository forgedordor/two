package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xbj {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/TransportSendValidator");
    private final fduj b;
    private final wmp c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xbj(fduj fdujVar, wmp wmpVar) {
        fdujVar.getClass();
        this.b = fdujVar;
        this.c = wmpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        xbi xbiVar;
        if (fcxyVar instanceof xbi) {
            xbiVar = (xbi) fcxyVar;
            int i = xbiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xbiVar.c = i - Integer.MIN_VALUE;
            } else {
                xbiVar = new xbi(this, fcxyVar);
            }
        }
        Object objA = xbiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xbiVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fduj fdujVar = this.b;
            xbiVar.c = 1;
            objA = fdtc.a(fdujVar, xbiVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        wac wacVar = (wac) objA;
        if (!(wacVar instanceof vzw)) {
            if (wacVar instanceof vwv) {
                return wacVar;
            }
            throw new IllegalStateException("Check failed.");
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/send/handler/TransportSendValidator", "validateSendingEnabledTransport", 38, "TransportSendValidator.kt")).t("Sending not accepted: compose disabled %s", ((vzw) wacVar).a);
        this.c.j();
        return null;
    }
}
