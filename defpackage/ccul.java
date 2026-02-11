package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccul implements cfix {
    private static final ekrg a;
    private final fdjx b;
    private final ccud c;
    private final ahmf d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String.valueOf(ccin.a(3));
        a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsCapabilitiesDecorator");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccul(fdjx fdjxVar, ahmf ahmfVar, ccpm ccpmVar, ccud ccudVar, apwn apwnVar) {
        fdjxVar.getClass();
        ahmfVar.getClass();
        ccpmVar.getClass();
        apwnVar.getClass();
        this.b = fdjxVar;
        this.d = ahmfVar;
        this.c = ccudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfix
    public final eiju a(ezny eznyVar, aubq aubqVar) {
        eznyVar.getClass();
        aubqVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new ccuj(this, eznyVar, aubqVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v13, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ezny eznyVar, fcxy fcxyVar) {
        ccuk ccukVar;
        ccpl ccplVar;
        if (fcxyVar instanceof ccuk) {
            ccukVar = (ccuk) fcxyVar;
            int i = ccukVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccukVar.d = i - Integer.MIN_VALUE;
            } else {
                ccukVar = new ccuk(this, fcxyVar);
            }
        }
        Object objF = ccukVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccukVar.d;
        if (i2 == 0) {
            fctl.b(objF);
            return eznyVar;
        }
        if (i2 == 1) {
            fctl.b(objF);
            ccpl ccplVar2 = (ccpl) objF;
            ccil ccilVarA = this.d.a(ccplVar2.b(), 4);
            ccukVar.a = ccplVar2;
            ccukVar.d = 2;
            objF = ccilVarA.f(ccukVar);
            ccplVar = ccplVar2;
            if (objF != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return null;
        }
        Object obj = ccukVar.a;
        fctl.b(objF);
        ccplVar = obj;
        if (!((Boolean) objF).booleanValue()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsCapabilitiesDecorator", "decorateInternal", 63, "MlsCapabilitiesDecorator.kt")).q("Key packages not uploaded yet. Not decorating the capabilities.");
            ccud ccudVar = this.c;
            ccukVar.a = null;
            ccukVar.d = 3;
            if (ccudVar.d(ccplVar, ccukVar) == fcylVar) {
                return fcylVar;
            }
            return null;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/provision/MlsCapabilitiesDecorator", "decorateInternal", 68, "MlsCapabilitiesDecorator.kt")).q("Decorating MLS capabilities");
        eznt ezntVar = (eznt) eznv.a.createBuilder();
        ezntVar.getClass();
        eznx eznxVar = eznx.a;
        eznw eznwVar = (eznw) eznxVar.createBuilder();
        eznwVar.getClass();
        eykf.b("+g.gsma.rcs.mls.mls-version", eznwVar);
        eyke.b(eykf.a(eznwVar), ezntVar);
        eznw eznwVar2 = (eznw) eznxVar.createBuilder();
        eznwVar2.getClass();
        eykf.b("v1", eznwVar2);
        eyke.c(eykf.a(eznwVar2), ezntVar);
        eyke.d(3, ezntVar);
        eyke.a(ezntVar);
        throw null;
    }
}
