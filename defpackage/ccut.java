package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccut {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/synclet/GroupMaintenanceOperations");
    private final cbqj b;
    private final ccaq c;
    private final fcsu d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccut(cbqj cbqjVar, ccaq ccaqVar, fcsu fcsuVar) {
        cbqjVar.getClass();
        fcsuVar.getClass();
        this.b = cbqjVar;
        this.c = ccaqVar;
        this.d = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ccpl ccplVar, cbum cbumVar, cbqx cbqxVar, fcxy fcxyVar) throws Throwable {
        ccur ccurVar;
        if (fcxyVar instanceof ccur) {
            ccurVar = (ccur) fcxyVar;
            int i = ccurVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccurVar.c = i - Integer.MIN_VALUE;
            } else {
                ccurVar = new ccur(this, fcxyVar);
            }
        }
        Object objL = ccurVar.a;
        Object obj = fcyl.a;
        int i2 = ccurVar.c;
        if (i2 == 0) {
            fctl.b(objL);
            String str = cbqxVar.a;
            str.getClass();
            ccep ccepVar = new ccep(str);
            epth epthVar = (epth) epti.a.createBuilder();
            epthVar.getClass();
            epti eptiVarA = eptj.a(epthVar);
            enba enbaVar = enba.MAINTENANCE_SYNCLET;
            ccurVar.d = (ccpn) ccplVar;
            ccurVar.c = 1;
            objL = cbumVar.l(ccepVar, eptiVarA, enbaVar, ccurVar);
            if (objL != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objL);
            return objL;
        }
        ccplVar = ccurVar.d;
        fctl.b(objL);
        epuq epuqVar = (epuq) objL;
        if (epuqVar.b.size() != 1) {
            if (epuqVar.b.size() > 1) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/GroupMaintenanceOperations", "maybeRefresh", 70, "GroupMaintenanceOperations.kt")).r("MaybeRefresh unexpectedly returned multiple commits: %s", epuqVar.b.size());
            }
            return null;
        }
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/GroupMaintenanceOperations", "maybeRefresh", 57, "GroupMaintenanceOperations.kt")).q("Applying commit from maybeRefresh");
        ccaq ccaqVar = this.c;
        cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
        cbwcVar.getClass();
        cbwf.e("maybe_refresh", cbwcVar);
        ccps ccpsVarA = ccplVar.a();
        cbwcVar.copyOnWrite();
        cbwd cbwdVar = (cbwd) cbwcVar.instance;
        cbwdVar.d = ccpsVarA;
        cbwdVar.c = 3;
        cbwd cbwdVarA = cbwf.a(cbwcVar);
        evtg evtgVar = epuqVar.b;
        evtgVar.getClass();
        Object objN = fcva.N(evtgVar);
        objN.getClass();
        ccurVar.d = null;
        ccurVar.c = 2;
        Object objA = ccaqVar.a(ccplVar, cbwdVarA, (epun) objN, ccurVar);
        return objA == obj ? obj : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0073 -> B:22:0x0076). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ccpl ccplVar, fcxy fcxyVar) throws Throwable {
        ccus ccusVar;
        ccpl ccplVar2;
        Iterator it;
        cbum cbumVar;
        if (fcxyVar instanceof ccus) {
            ccusVar = (ccus) fcxyVar;
            int i = ccusVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccusVar.e = i - Integer.MIN_VALUE;
            } else {
                ccusVar = new ccus(this, fcxyVar);
            }
        }
        Object obj = ccusVar.c;
        Object obj2 = fcyl.a;
        int i2 = ccusVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            cbum cbumVarA = cbun.a((cbun) this.d.b(), ccplVar, false, 6);
            ccplVar2 = ccplVar;
            it = this.b.e(ccplVar).iterator();
            cbumVar = cbumVarA;
            while (it.hasNext()) {
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = ccusVar.b;
        Object obj4 = ccusVar.a;
        ccpl ccplVar3 = ccusVar.f;
        fctl.b(obj);
        cbum cbumVar2 = obj4;
        Iterator it2 = obj3;
        ccplVar2 = ccplVar3;
        cbumVar = cbumVar2;
        it = it2;
        while (it.hasNext()) {
            cbqx cbqxVar = (cbqx) it.next();
            if (cbqxVar != null) {
                ccusVar.f = (ccpn) ccplVar2;
                ccusVar.a = cbumVar;
                ccusVar.b = it;
                ccusVar.e = 1;
                Object objA = a(ccplVar2, cbumVar, cbqxVar, ccusVar);
                if (objA == obj2) {
                    return obj2;
                }
                ccplVar3 = ccplVar2;
                obj = objA;
                cbumVar2 = cbumVar;
                it2 = it;
                ccplVar2 = ccplVar3;
                cbumVar = cbumVar2;
                it = it2;
                while (it.hasNext()) {
                }
            }
        }
        return fctx.a;
    }
}
