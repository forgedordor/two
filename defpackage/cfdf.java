package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfdf {
    private static final cqce b = cqce.g("BugleGaia", "DittoUnpairHandler");
    public final fcsu a;
    private final fdjx c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfdf(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.c = fdjxVar;
        this.a = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(bvks bvksVar, String str) {
        str.getClass();
        cfef cfefVarA = ((cfeh) this.d.b()).a(bvksVar, epby.GET_UPDATES);
        cfefVarA.c = str;
        eozc eozcVar = (eozc) eoze.a.createBuilder();
        epfn epfnVar = (epfn) ((epfm) epfn.a.createBuilder()).build();
        eozcVar.copyOnWrite();
        eoze eozeVar = (eoze) eozcVar.instance;
        epfnVar.getClass();
        eozeVar.c = epfnVar;
        eozeVar.b = 14;
        cfefVarA.b(eozcVar.build());
        cfefVarA.f = true;
        eiju eijuVarB = ((cfya) this.e.b()).b(cfefVarA.a());
        eijuVarB.getClass();
        return eijuVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju b(bvks bvksVar) {
        bvksVar.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new cfdd(bvksVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(bvks bvksVar, fcxy fcxyVar) throws Throwable {
        cfdc cfdcVar;
        if (fcxyVar instanceof cfdc) {
            cfdcVar = (cfdc) fcxyVar;
            int i = cfdcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfdcVar.c = i - Integer.MIN_VALUE;
            } else {
                cfdcVar = new cfdc(this, fcxyVar);
            }
        }
        Object obj = cfdcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfdcVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eiju eijuVarA = ((cema) this.g.b()).a(((cfga) this.f.b()).a(bvksVar.d));
                cfdcVar.c = 1;
                if (fdxs.c(eijuVarA, cfdcVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (fbtf unused) {
            b.n("RevokeRelayPairingRpcHandlerFactory failed with StatusRuntimeException");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(bvix bvixVar, fcxy fcxyVar) throws Throwable {
        cfde cfdeVar;
        if (fcxyVar instanceof cfde) {
            cfdeVar = (cfde) fcxyVar;
            int i = cfdeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfdeVar.c = i - Integer.MIN_VALUE;
            } else {
                cfdeVar = new cfde(this, fcxyVar);
            }
        }
        Object obj = cfdeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfdeVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                bvkr bvkrVar = (bvkr) this.a.b();
                bvks bvksVar = ((bviv) bvixVar).b;
                if (!bvkrVar.s(bvksVar)) {
                    b.r("Desktop not found when attempting to unpair gaia desktop");
                }
                eiju eijuVarA = a(bvksVar, ((bviv) bvixVar).a);
                cfdeVar.c = 1;
                if (fdxs.c(eijuVarA, cfdeVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (fbtf unused) {
            b.n("sendUnpairGaiaRpc failed with StatusRuntimeException");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(ezol ezolVar) {
        fcsu fcsuVar = this.h;
        if (!((bviy) fcsuVar.b()).b(ezolVar)) {
            b.p("No need to clear Ditto active desktop ids");
        } else {
            ((bviy) fcsuVar.b()).a();
            b.p("Ditto active desktop ids have been cleared");
        }
    }
}
