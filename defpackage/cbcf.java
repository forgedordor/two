package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbcf implements cbbl {
    public static final cczi a = cdag.b("force_scheduler_v2_for_tests", false);
    private static final cqce f = cqce.g("BugleWorkQueue", "WorkQueueMigrationLatchImpl");
    public final fcsu b;
    public final fcsu c;
    public final fdjx d;
    public final fdjx e;
    private final fctc g;
    private final fctc h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbcf(fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar, fdjx fdjxVar2) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fdjxVar;
        this.e = fdjxVar2;
        this.g = fctd.a(new fdae() { // from class: cbbo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ecem.b();
                cmgk cmgkVar = (cmgk) this.a.c.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.PWQ_SCHEDULER_MIGRATION);
                cmggVarC.f(cbcl.a);
                return cmgkVar.a(cmggVarC.a());
            }
        });
        this.h = fctd.a(new fdae() { // from class: cbbp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fduf fdufVarA = fdvf.a(fcvp.a);
                cbcf cbcfVar = this.a;
                auvw.k(cbcfVar.e, null, null, new cbcb(cbcfVar, fdufVarA, null), 3);
                return fdufVarA;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final fdvc i() {
        return (fdvc) this.h.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbbl
    public final cbbk a(String str) {
        str.getClass();
        if (((Boolean) a.e()).booleanValue()) {
            return cbbk.b;
        }
        Map map = (Map) i().c();
        if (map == null) {
            return null;
        }
        return (cbbk) map.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbbl
    public final cbbk b(final String str) {
        if (!((Boolean) a.e()).booleanValue()) {
            fcsu fcsuVarH = (fcsu) ((Map) this.b.b()).get(str);
            if (fcsuVarH == null) {
                fcsuVarH = h(str);
            }
            if (((caxl) ((cazg) fcsuVarH.b()).a()).j) {
                if (!((cbcl) e().l()).b.contains(str)) {
                    if (!cbbr.a(str)) {
                        cqbd cqbdVarC = f.c();
                        cqbdVarC.I("Migrated to Scheduler V2 in transaction");
                        cqbdVarC.A("handlerKey", str);
                        cqbdVarC.r();
                        return cbbk.b;
                    }
                }
            }
            return cbbk.a;
        }
        return cbbk.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbbl
    public final eiju c(cbbk cbbkVar) {
        cbbkVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new cbbt(this, cbbkVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbbl
    public final Object d(String str, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d.hE()), new cbce(null, this, str), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cmfo e() {
        return (cmfo) this.g.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(fcxy fcxyVar) {
        return fdtc.a(new cbbw(i()), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        if (defpackage.fdtc.b(r8, r2, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(final String str, fcxy fcxyVar) throws Throwable {
        cbcc cbccVar;
        if (fcxyVar instanceof cbcc) {
            cbccVar = (cbcc) fcxyVar;
            int i = cbccVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbccVar.c = i - Integer.MIN_VALUE;
            } else {
                cbccVar = new cbcc(this, fcxyVar);
            }
        }
        Object obj = cbccVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbccVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            cmfo cmfoVarE = e();
            fdap fdapVar = new fdap() { // from class: cbbn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    cbcl cbclVar = (cbcl) obj2;
                    cczi ccziVar = cbcf.a;
                    evtg evtgVar = cbclVar.b;
                    String str2 = str;
                    if (evtgVar.contains(str2)) {
                        return cbclVar;
                    }
                    cbclVar.getClass();
                    cbck cbckVar = (cbck) cbclVar.toBuilder();
                    cbckVar.getClass();
                    cbcj.c(cbckVar);
                    cbcj.b(str2, cbckVar);
                    return cbcj.a(cbckVar);
                }
            };
            cbccVar.d = str;
            cbccVar.c = 1;
            if (cmfoVarE.d(fdapVar, cbccVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = cbccVar.d;
            fctl.b(obj);
            cqbd cqbdVarD = f.d();
            cqbdVarD.I("Migration synced");
            cqbdVarD.A("handlerKey", str);
            cqbdVarD.r();
            return fctx.a;
        }
        str = cbccVar.d;
        fctl.b(obj);
        cqbd cqbdVarC = f.c();
        cqbdVarC.I("Migrated to Scheduler V2. Waiting for sync");
        cqbdVarC.A("handlerKey", str);
        cqbdVarC.r();
        fdvc fdvcVarI = i();
        cbcd cbcdVar = new cbcd(str, null);
        cbccVar.d = str;
        cbccVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcsu h(String str) {
        fcsu fcsuVar = (fcsu) ((Map) this.b.b()).get("__UNHANDLED_HANDLER");
        if (fcsuVar != null) {
            return fcsuVar;
        }
        throw new IllegalArgumentException("Invalid handler key and no unhandled handler: ".concat(str));
    }
}
