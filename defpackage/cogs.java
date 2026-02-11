package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cogs implements cogm {
    public final fcsu a;
    private final fctc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cogs(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
        this.b = fctd.a(new fdae() { // from class: cogp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cmgk cmgkVar = (cmgk) this.a.a.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.TELEPHONY_DATABASE_UPDATE_SETTINGS);
                cmggVarC.f(cogk.a);
                return cmgkVar.a(cmggVarC.a());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cmfo e() {
        return (cmfo) this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cogm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cogq cogqVar;
        if (fcxyVar instanceof cogq) {
            cogqVar = (cogq) fcxyVar;
            int i = cogqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cogqVar.c = i - Integer.MIN_VALUE;
            } else {
                cogqVar = new cogq(this, fcxyVar);
            }
        }
        Object objC = cogqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cogqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVarE = e();
            cogqVar.c = 1;
            objC = cmfoVarE.c(cogqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((cogk) objC).c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cogm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cogr cogrVar;
        if (fcxyVar instanceof cogr) {
            cogrVar = (cogr) fcxyVar;
            int i = cogrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cogrVar.c = i - Integer.MIN_VALUE;
            } else {
                cogrVar = new cogr(this, fcxyVar);
            }
        }
        Object objC = cogrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cogrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVarE = e();
            cogrVar.c = 1;
            objC = cmfoVarE.c(cogrVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return Boolean.valueOf(((cogk) objC).d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cogm
    public final Object c(fcxy fcxyVar) {
        Object objD = e().d(new fdap() { // from class: cogn
            /* JADX DEBUG: Class process forced to load method for inline: cogl.a(cogj):cogk */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cogk cogkVar = (cogk) obj;
                cogkVar.getClass();
                cogj cogjVar = (cogj) cogkVar.toBuilder();
                cogjVar.getClass();
                cogjVar.copyOnWrite();
                cogk cogkVar2 = (cogk) cogjVar.instance;
                cogkVar2.b |= 2;
                cogkVar2.d = true;
                return cogl.a(cogjVar);
            }
        }, fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cogm
    public final Object d(fcxy fcxyVar) {
        Object objD = e().d(new fdap() { // from class: cogo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cogk cogkVar = (cogk) obj;
                cogkVar.getClass();
                cogj cogjVar = (cogj) cogkVar.toBuilder();
                cogjVar.getClass();
                cogjVar.copyOnWrite();
                cogk cogkVar2 = (cogk) cogjVar.instance;
                cogkVar2.b |= 1;
                cogkVar2.c = true;
                return cogl.a(cogjVar);
            }
        }, fcxyVar);
        return objD == fcyl.a ? objD : fctx.a;
    }
}
