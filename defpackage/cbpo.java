package defpackage;

import androidx.car.app.model.Alert;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbpo extends cayv {
    public static final cqce a = cqce.g("BugleDataModel", "StartHeavyWorkWorkHandler");
    public final Set b;
    public final cbor c;
    public final cbph d;
    public final cbaz e;
    public final cazj f;
    private final fdjx g;
    private final byeq h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbpo(fdjx fdjxVar, Set set, cbor cborVar, cbph cbphVar, cbaz cbazVar, byeq byeqVar, cazj cazjVar) {
        fdjxVar.getClass();
        set.getClass();
        cborVar.getClass();
        cbphVar.getClass();
        cbazVar.getClass();
        byeqVar.getClass();
        cazjVar.getClass();
        this.g = fdjxVar;
        this.b = set;
        this.c = cborVar;
        this.d = cbphVar;
        this.e = cbazVar;
        this.h = byeqVar;
        this.f = cazjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.e(true);
        caxzVarL.c(Alert.DURATION_SHOW_INDEFINITELY);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.a("StartHeavyWorkWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        evuo parserForType = evrl.a.getParserForType();
        parserForType.getClass();
        return parserForType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final String f() {
        return "heavy_work";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv
    public final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        return auvw.c(this.g, fcyi.a, fdjz.a, new cbpm(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005c, code lost:
    
        if (defpackage.fdxs.c((com.google.common.util.concurrent.ListenableFuture) r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        cbpl cbplVar;
        if (fcxyVar instanceof cbpl) {
            cbplVar = (cbpl) fcxyVar;
            int i = cbplVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbplVar.c = i - Integer.MIN_VALUE;
            } else {
                cbplVar = new cbpl(this, fcxyVar);
            }
        }
        Object objC = cbplVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cbplVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarA = this.h.a("StartHeavyWorkWorkHandler#kickOffFirstQueuedHeavyWorkOperation", new ejxr() { // from class: cbpk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Multi-variable search result rejected for r0v8, resolved type: E */
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.ejxr
                public final Object get() {
                    final cbov cbovVar = cbov.RUNNING;
                    cbovVar.getClass();
                    cbpo cbpoVar = this.a;
                    cbph cbphVar = cbpoVar.d;
                    cbphVar.c.i();
                    final fdce fdceVar = new fdce();
                    cmfo cmfoVarA = cbphVar.b.a();
                    final fdap fdapVar = new fdap() { // from class: cboz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj) {
                            cbow cbowVar = (cbow) obj;
                            cbowVar.getClass();
                            cbow cbowVarE = cbph.e(cbowVar, cbovVar);
                            fdceVar.a = !fdbq.f(cbowVarE, cbowVar);
                            return cbowVarE;
                        }
                    };
                    cmfoVarA.m(new ejvr() { // from class: cbpa
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            int i3 = cbph.d;
                            return fdapVar.invoke(obj);
                        }
                    });
                    cbow cbowVar = (cbow) cbpoVar.c.a().l();
                    if (cbowVar.c.size() == 0) {
                        throw new cbpi();
                    }
                    cayp caypVar = ((cbou) cbowVar.c.get(0)).b;
                    if (caypVar == null) {
                        caypVar = cayp.a;
                    }
                    return cbpoVar.f.a(cbcu.e(caypVar, cbpoVar.e)).b();
                }
            });
            eijuVarA.getClass();
            cbplVar.c = 1;
            objC = fdxs.c(eijuVarA, cbplVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        objC.getClass();
        cbplVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:? */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: cbpj */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v4, types: [cbpj, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005e -> B:19:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(fcxy fcxyVar) throws Throwable {
        cbpn cbpnVar;
        ekqg ekqgVarListIterator;
        cbpj cbpjVar;
        if (fcxyVar instanceof cbpn) {
            cbpnVar = (cbpn) fcxyVar;
            int i = cbpnVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cbpnVar.d = i - Integer.MIN_VALUE;
            } else {
                cbpnVar = new cbpn(this, fcxyVar);
            }
        }
        Object obj = cbpnVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cbpnVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ekqgVarListIterator = ((ekon) this.b).listIterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbpjVar = cbpnVar.a;
            ekqgVarListIterator = cbpnVar.e;
            try {
                fctl.b(obj);
            } catch (Exception e) {
                cqbd cqbdVarB = a.b();
                cqbdVarB.I("Could not unpause agent");
                cqbdVarB.A("agent", cbpjVar.a());
                cqbdVarB.s(e);
            }
        }
        while (ekqgVarListIterator.hasNext()) {
            cbpjVar = (cbpj) ekqgVarListIterator.next();
            cbpnVar.e = (ekfx) ekqgVarListIterator;
            cbpnVar.a = cbpjVar;
            cbpnVar.d = 1;
            if (cbpjVar.c() == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }
}
