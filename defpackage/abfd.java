package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abfd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/dittosatellite/backgroundhandler/SatelliteGaiaTachyonTickleHandlerOverride");
    public final abfq b;
    public final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abfd(fcsu fcsuVar, abfq abfqVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        fcsuVar.getClass();
        abfqVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        this.d = fcsuVar;
        this.b = abfqVar;
        this.e = fcsuVar2;
        this.c = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        abfb abfbVar;
        if (fcxyVar instanceof abfb) {
            abfbVar = (abfb) fcxyVar;
            int i = abfbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                abfbVar.c = i - Integer.MIN_VALUE;
            } else {
                abfbVar = new abfb(this, fcxyVar);
            }
        }
        Object objC = abfbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = abfbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fcsu fcsuVar = this.d;
            if (((abjz) fcsuVar.b()).b()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "DittoSatellite");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/dittosatellite/backgroundhandler/SatelliteGaiaTachyonTickleHandlerOverride", "shouldHandleTickle", 36, "SatelliteGaiaTachyonTickleHandlerOverride.kt")).q("Is wifi-only device, should handle GAIA FCM tickle");
                return true;
            }
            if (!((abjz) fcsuVar.b()).a()) {
                return false;
            }
            eiju eijuVarB = ((abgm) this.e.b()).b();
            eijuVarB.getClass();
            abfbVar.c = 1;
            objC = fdxs.c(eijuVarB, abfbVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        if (((abgx) objC) != abgx.REMOTE) {
            return false;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "DittoSatellite");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/dittosatellite/backgroundhandler/SatelliteGaiaTachyonTickleHandlerOverride", "shouldHandleTickle", 43, "SatelliteGaiaTachyonTickleHandlerOverride.kt")).q("Satellite is in Remote Mode, should handle GAIA FCM tickle");
        return true;
    }
}
