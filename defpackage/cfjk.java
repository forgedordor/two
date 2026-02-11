package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfjk implements cfmz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/ditto/CancelGaiaPairingDelegate");
    private final fdjx b;
    private final fdjx c;
    private final fcsu d;
    private final Optional e;
    private final cecr f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfjk(fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, Optional optional, cecr cecrVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        cecrVar.getClass();
        this.b = fdjxVar;
        this.c = fdjxVar2;
        this.d = fcsuVar;
        this.e = optional;
        this.f = cecrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfmx.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ eiju b(cfmy cfmyVar, evuh evuhVar) {
        epna epnaVar = (epna) evuhVar;
        epnaVar.getClass();
        if (((cdio) this.d.b()).a()) {
            return auvw.c(this.c, fcyi.a, fdjz.a, new cfjj(this, epnaVar, null));
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleGDitto");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.S, "CancelGaiaPairingDelegate");
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/CancelGaiaPairingDelegate", "handleRequestInternal", 64, "CancelGaiaPairingDelegate.kt")).q("Gaia Pairing is disabled. Skipping handleRequestInternal in delegate.");
        return auvw.c(this.b, fcyi.a, fdjz.a, new cfji(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ evuh c(evqs evqsVar) {
        if (((cdio) this.d.b()).a()) {
            epna epnaVar = (epna) evsn.parseFrom(epna.a, evqsVar, evrr.a());
            epnaVar.getClass();
            return epnaVar;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleGDitto");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.S, "CancelGaiaPairingDelegate");
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/CancelGaiaPairingDelegate", "parseRequest", 49, "CancelGaiaPairingDelegate.kt")).q("Gaia Pairing is disabled. Skipping parseRequest in delegate.");
        epmz epmzVar = (epmz) epna.a.createBuilder();
        epmzVar.getClass();
        evsn evsnVarBuild = epmzVar.build();
        evsnVarBuild.getClass();
        return (epna) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v9, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(epna epnaVar, fcxy fcxyVar) throws Throwable {
        cfjh cfjhVar;
        if (fcxyVar instanceof cfjh) {
            cfjhVar = (cfjh) fcxyVar;
            int i = cfjhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjhVar.c = i - Integer.MIN_VALUE;
            } else {
                cfjhVar = new cfjh(this, fcxyVar);
            }
        }
        Object obj = cfjhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfjhVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!fdbq.f(epnaVar.b, this.f.a.get())) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ekrd ekrdVar = (ekrd) ekrwVarH;
                ekrdVar.X(cqnc.S, "CancelGaiaPairingDelegate");
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/net/handler/ditto/CancelGaiaPairingDelegate", "getCancelPairingResponse", 82, "CancelGaiaPairingDelegate.kt")).q("Pairing attempt id doesn't match. Ignore cancel pairing request.");
                epnb epnbVar = (epnb) epnc.a.createBuilder();
                epnbVar.getClass();
                epnd.b(false, epnbVar);
                return epnd.a(epnbVar);
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleGDitto");
            ekrd ekrdVar2 = (ekrd) ekrwVarE;
            ekrdVar2.X(cqnc.S, "CancelGaiaPairingDelegate");
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/net/handler/ditto/CancelGaiaPairingDelegate", "getCancelPairingResponse", 85, "CancelGaiaPairingDelegate.kt")).q("Cancel gaia pairing.");
            Optional optional = this.e;
            optional.isPresent();
            eiju eijuVarG = optional.get().g(bvqq.ERROR_USER_CANCELED_VERIFICATION_FROM_DITTO);
            cfjhVar.c = 1;
            if (fdxs.c(eijuVarG, cfjhVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        epnb epnbVar2 = (epnb) epnc.a.createBuilder();
        epnbVar2.getClass();
        epnd.b(true, epnbVar2);
        return epnd.a(epnbVar2);
    }
}
