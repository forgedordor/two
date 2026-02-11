package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chna {
    private final cmfo a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chna(fcsu fcsuVar) {
        fcsuVar.getClass();
        cmgk cmgkVar = (cmgk) fcsuVar.b();
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.PROFILE_SETTINGS);
        cmggVarC.f(chmw.a);
        this.a = cmgkVar.a(cmggVarC.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        chmy chmyVar;
        if (fcxyVar instanceof chmy) {
            chmyVar = (chmy) fcxyVar;
            int i = chmyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chmyVar.c = i - Integer.MIN_VALUE;
            } else {
                chmyVar = new chmy(this, fcxyVar);
            }
        }
        Object objC = chmyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chmyVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVar = this.a;
            chmyVar.c = 1;
            objC = cmfoVar.c(chmyVar);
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
    public final Object b(final chnc chncVar, fcxy fcxyVar) throws Throwable {
        chmz chmzVar;
        if (fcxyVar instanceof chmz) {
            chmzVar = (chmz) fcxyVar;
            int i = chmzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chmzVar.c = i - Integer.MIN_VALUE;
            } else {
                chmzVar = new chmz(this, fcxyVar);
            }
        }
        Object objD = chmzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chmzVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVar = this.a;
            fdap fdapVar = new fdap() { // from class: chmx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    chmv chmvVar = (chmv) ((chmw) obj).toBuilder();
                    chmvVar.copyOnWrite();
                    chmw chmwVar = (chmw) chmvVar.instance;
                    chmwVar.c = chncVar.e;
                    chmwVar.b |= 1;
                    return (chmw) chmvVar.build();
                }
            };
            chmzVar.c = 1;
            objD = cmfoVar.d(fdapVar, chmzVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        return fctx.a;
    }
}
