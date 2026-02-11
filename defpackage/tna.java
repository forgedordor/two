package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tna implements tnq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CancelPairingDelegate");
    private final fdjx b;
    private final fcsu c;
    private final cecr d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tna(fdjx fdjxVar, fcsu fcsuVar, cecr cecrVar) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        cecrVar.getClass();
        this.b = fdjxVar;
        this.c = fcsuVar;
        this.d = cecrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tnq
    public final eiju a(String str, long j, evqs evqsVar, epms epmsVar) {
        return auvw.c(this.b, fcyi.a, fdjz.a, new tmz(epmsVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(epna epnaVar, fcxy fcxyVar) throws Throwable {
        tmy tmyVar;
        if (fcxyVar instanceof tmy) {
            tmyVar = (tmy) fcxyVar;
            int i = tmyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tmyVar.c = i - Integer.MIN_VALUE;
            } else {
                tmyVar = new tmy(this, fcxyVar);
            }
        }
        Object obj = tmyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tmyVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!fdbq.f(epnaVar.b, this.d.a.get())) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleAlphaverse");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CancelPairingDelegate", "getCancelPairingResponse", 67, "CancelPairingDelegate.kt")).q("Pairing attempt id doesn't match. Ignore cancel pairing request.");
                epmq epmqVar = (epmq) epms.a.createBuilder();
                epmqVar.getClass();
                epnb epnbVar = (epnb) epnc.a.createBuilder();
                epnbVar.getClass();
                epnd.b(false, epnbVar);
                epmt.b(epnd.a(epnbVar), epmqVar);
                return epmt.a(epmqVar);
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleAlphaverse");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CancelPairingDelegate", "getCancelPairingResponse", 72, "CancelPairingDelegate.kt")).q("Cancel gaia pairing.");
            eiju eijuVarG = ((bvqv) this.c.b()).g(bvqq.ERROR_USER_CANCELED_VERIFICATION_FROM_DITTO);
            tmyVar.c = 1;
            if (fdxs.c(eijuVarG, tmyVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        epmq epmqVar2 = (epmq) epms.a.createBuilder();
        epmqVar2.getClass();
        epnb epnbVar2 = (epnb) epnc.a.createBuilder();
        epnbVar2.getClass();
        epnd.b(true, epnbVar2);
        epmt.b(epnd.a(epnbVar2), epmqVar2);
        return epmt.a(epmqVar2);
    }
}
