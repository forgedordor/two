package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdjg extends cayv {
    public final Optional b;
    public final fcsu c;
    public final apqc d;
    private final fdjx f;
    private final egbf g;
    private final egyt h;
    private final cdku i;
    private final fcsu j;
    private static final cczi e = cdag.e(cdag.b, "gaia_auth_check_result_max_retry", 3);
    public static final cqce a = cqce.g("BugleGaia", "GaiaAuthCheckResultHandler");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdjg(fdjx fdjxVar, Optional optional, egbf egbfVar, egyt egytVar, cdku cdkuVar, fcsu fcsuVar, fcsu fcsuVar2, apqc apqcVar) {
        fdjxVar.getClass();
        optional.getClass();
        egbfVar.getClass();
        egytVar.getClass();
        cdkuVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        apqcVar.getClass();
        this.f = fdjxVar;
        this.b = optional;
        this.g = egbfVar;
        this.h = egytVar;
        this.i = cdkuVar;
        this.j = fcsuVar;
        this.c = fcsuVar2;
        this.d = apqcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        Object objE = e.e();
        objE.getClass();
        caxzVarL.c(((Number) objE).intValue());
        caxzVarL.b(caze.WORKMANAGER_ONLY);
        caxzVarL.f(pza.b);
        pzh pzhVar = new pzh();
        pzhVar.c(2);
        ((caxk) caxzVarL).a = pzhVar.a();
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("GaiaAuthCheckResultHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = bzzx.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        bzzx bzzxVar = (bzzx) evuhVar;
        bzzxVar.getClass();
        return auvw.c(this.f, fcyi.a, fdjz.a, new cdjf(this, bzzxVar, cayyVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        if (r9 != r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(int i, cayy cayyVar, fcxy fcxyVar) {
        cdjc cdjcVar;
        cayy cayyVar2;
        Object next;
        cbcw cbcwVarK;
        if (fcxyVar instanceof cdjc) {
            cdjcVar = (cdjc) fcxyVar;
            int i2 = cdjcVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cdjcVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cdjcVar = new cdjc(this, fcxyVar);
            }
        }
        Object objC = cdjcVar.c;
        Object obj = fcyl.a;
        int i3 = cdjcVar.e;
        if (i3 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.h.a(this.g.b(), egzr.DONT_CARE);
            listenableFutureA.getClass();
            cdjcVar.b = cayyVar;
            cdjcVar.a = i;
            cdjcVar.e = 1;
            objC = fdxs.c(listenableFutureA, cdjcVar);
            cayyVar2 = cayyVar;
            if (objC != obj) {
            }
            return obj;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cdjcVar.a;
            fctl.b(objC);
            cbcwVarK = (cbcw) objC;
            if (cbcwVarK != null) {
                return cbcwVarK;
            }
            a.r(a.e(i, "Get GaiaAuthCheckResult failed because unable to find account for Id ", "."));
            return cbcw.k();
        }
        i = cdjcVar.a;
        Object obj2 = cdjcVar.b;
        fctl.b(objC);
        cayyVar2 = obj2;
        List list = (List) objC;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((efwq) ((egbe) next).a()).a == i) {
                    break;
                }
            }
            egbe egbeVar = (egbe) next;
            if (egbeVar != null) {
                if (fdbq.f(egbeVar.b().k, "pseudonymous")) {
                    a.r("Gaia authentication not performed because account is pseudonymous");
                    cbcwVarK = cbcw.k();
                    if (cbcwVarK != null) {
                    }
                } else {
                    efwo efwoVarA = egbeVar.a();
                    cdjcVar.b = null;
                    cdjcVar.a = i;
                    cdjcVar.e = 2;
                    objC = l(efwoVarA, cayyVar2, cdjcVar);
                }
            }
        }
        a.r(a.e(i, "Get GaiaAuthCheckResult failed because unable to find account for Id ", "."));
        return cbcw.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:0x0020 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(efwo efwoVar, cayy cayyVar, fcxy fcxyVar) throws Throwable {
        cdjd cdjdVar;
        if (fcxyVar instanceof cdjd) {
            cdjdVar = (cdjd) fcxyVar;
            int i = cdjdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdjdVar.d = i - Integer.MIN_VALUE;
            } else {
                cdjdVar = new cdjd(this, fcxyVar);
            }
        }
        Object objC = cdjdVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cdjdVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarA = ((cdiq) this.b.orElseThrow()).a(efwoVar);
                cdjdVar.e = (efwq) efwoVar;
                cdjdVar.a = cayyVar;
                cdjdVar.d = 1;
                objC = fdxs.c(eijuVarA, cdjdVar);
                cayyVar = cayyVar;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj = cdjdVar.a;
                efwoVar = cdjdVar.e;
                fctl.b(objC);
                cayyVar = obj;
            }
            cdjb cdjbVar = (cdjb) objC;
            cdku cdkuVar = this.i;
            ((cdji) cdkuVar.f.b()).c.set(Optional.of(cdjbVar));
            if (cdjbVar instanceof cdja) {
                cdkuVar.e.a(eijx.e(null), cdku.a);
            }
            if (cdjbVar instanceof cdiz) {
                cdji cdjiVar = (cdji) this.j.b();
                efwoVar.getClass();
                cdjiVar.b.add(Integer.valueOf(((efwq) efwoVar).a));
            }
            return cbcw.i();
        } catch (Exception e2) {
            if (cayyVar.c()) {
                a.s("Getting gaia auth check result failed, will retry", e2);
            } else {
                auvw.k(this.f, null, null, new cdje(this, e2, null), 3);
                a.s("Getting gaia auth check result failed, no retries left", e2);
            }
            return cbcw.m();
        }
    }
}
