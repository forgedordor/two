package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmfa implements chtw {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl");
    public final fcsu b;
    public final fcsu c;
    public final aspz d;
    private final cozg e;
    private final fdjx f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmfa(fcsu fcsuVar, fcsu fcsuVar2, cozg cozgVar, aspz aspzVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        cozgVar.getClass();
        aspzVar.getClass();
        fdjxVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.e = cozgVar;
        this.d = aspzVar;
        this.f = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.chtw
    public final eiju a(alqm alqmVar) {
        alqmVar.getClass();
        String strJ = alqmVar.j();
        String strC = cqcv.c(alqmVar);
        if (strJ == null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "getBotChatEndpoint", 50, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).t("No short code in local destination: %s", strC);
            this.d.l(null, 5);
            eiju eijuVarE = eijx.e(Optional.empty());
            eijuVarE.getClass();
            return eijuVarE;
        }
        enmr enmrVarD = this.e.d();
        if (!enmrVarD.equals(enmr.TRANSPORT_UNKNOWN)) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "getBotChatEndpoint", 63, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).D("Enabled transport %s: %s", enmrVarD, strC);
            this.d.b(strJ);
            return auvw.c(this.f, fcyi.a, fdjz.a, new cmez(this, strJ, null));
        }
        ekrw ekrwVarJ2 = a.j();
        ekrwVarJ2.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/service/RbmBotIdResolverViaBotInfoServiceImpl", "getBotChatEndpoint", 58, "RbmBotIdResolverViaBotInfoServiceImpl.kt")).t("There is no enabled transport, %s", strC);
        this.d.l(strJ, 5);
        eiju eijuVarE2 = eijx.e(Optional.empty());
        eijuVarE2.getClass();
        return eijuVarE2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(asnl asnlVar, String str, fcxy fcxyVar) {
        cmey cmeyVar;
        if (fcxyVar instanceof cmey) {
            cmeyVar = (cmey) fcxyVar;
            int i = cmeyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmeyVar.c = i - Integer.MIN_VALUE;
            } else {
                cmeyVar = new cmey(this, fcxyVar);
            }
        }
        Object objC = cmeyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmeyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarE = asnlVar.e(str, Optional.empty());
            cmeyVar.c = 1;
            objC = fdxs.c(eijuVarE, cmeyVar);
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
