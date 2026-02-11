package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cftg {
    private final cftd a;
    private final ezol b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cftg(cftd cftdVar, ezol ezolVar) {
        this.a = cftdVar;
        this.b = ezolVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: cfsw.a(cfsu):cfsv */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cfte cfteVar;
        if (fcxyVar instanceof cfte) {
            cfteVar = (cfte) fcxyVar;
            int i = cfteVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfteVar.c = i - Integer.MIN_VALUE;
            } else {
                cfteVar = new cfte(this, fcxyVar);
            }
        }
        Object objC = cfteVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfteVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                cftd cftdVar = this.a;
                cfso cfsoVar = (cfso) cfsp.a.createBuilder();
                cfsoVar.getClass();
                cfsu cfsuVar = (cfsu) cfsv.a.createBuilder();
                cfsuVar.getClass();
                cfsw.b(this.b, cfsuVar);
                cfsv cfsvVarA = cfsw.a(cfsuVar);
                cfsoVar.copyOnWrite();
                cfsp cfspVar = (cfsp) cfsoVar.instance;
                cfspVar.c = cfsvVarA;
                cfspVar.b |= 1;
                evsn evsnVarBuild = cfsoVar.build();
                evsnVarBuild.getClass();
                cfteVar.c = 1;
                objC = cftdVar.c((cfsp) evsnVarBuild, new fbrg(), cfteVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
            }
            return (cfsr) objC;
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        cftf cftfVar;
        if (fcxyVar instanceof cftf) {
            cftfVar = (cftf) fcxyVar;
            int i = cftfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cftfVar.c = i - Integer.MIN_VALUE;
            } else {
                cftfVar = new cftf(this, fcxyVar);
            }
        }
        Object objB = cftfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cftfVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objB);
                cftd cftdVar = this.a;
                cfsk cfskVar = (cfsk) cfsl.a.createBuilder();
                cfskVar.getClass();
                cfsu cfsuVar = (cfsu) cfsv.a.createBuilder();
                cfsuVar.getClass();
                cfsw.b(this.b, cfsuVar);
                cfsv cfsvVarA = cfsw.a(cfsuVar);
                cfskVar.copyOnWrite();
                cfsl cfslVar = (cfsl) cfskVar.instance;
                cfslVar.c = cfsvVarA;
                cfslVar.b |= 1;
                evsn evsnVarBuild = cfskVar.build();
                evsnVarBuild.getClass();
                cftfVar.c = 1;
                objB = cftdVar.b((cfsl) evsnVarBuild, new fbrg(), cftfVar);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
            }
            return fctx.a;
        } catch (Throwable th) {
            return fctl.a(th);
        }
    }
}
