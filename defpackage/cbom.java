package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbom extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cbon d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbom(cbon cbonVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cbonVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbom) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0038, code lost:
    
        if (r8 != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
    
        if (r8.b(r1, r2, r7) == r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objAv;
        ekqg ekqgVarListIterator;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        try {
        } catch (cbpc e) {
            if (e.a != cbov.RESTARTING) {
                throw e;
            }
            cbon.a.p("Not setting status to NONE; Heavy Work is restarting");
        }
        if (i == 0) {
            fctl.b(obj);
            cbon.a.p("Ending Heavy Work");
            cmfo cmfoVarA = this.d.c.a();
            this.c = 1;
            obj = cmfoVarA.c(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    fctl.b(obj);
                    cbon.a.p("Ended Heavy Work");
                    return cbcw.i();
                }
                Object obj2 = this.b;
                objAv = this.a;
                fctl.b(obj);
                ekqgVarListIterator = obj2;
                while (true) {
                    if (ekqgVarListIterator.hasNext()) {
                        cbph cbphVar = this.d.d;
                        cbov cbovVar = cbov.STOPPING;
                        cbov cbovVar2 = cbov.NONE;
                        this.a = null;
                        this.b = null;
                        this.c = 3;
                    } else {
                        cbpj cbpjVar = (cbpj) ekqgVarListIterator.next();
                        cqbd cqbdVarC = cbon.a.c();
                        cqbdVarC.I("Unpausing agent");
                        cqbdVarC.A("agent", cbpjVar.a());
                        cqbdVarC.r();
                        this.a = objAv;
                        this.b = ekqgVarListIterator;
                        this.c = 2;
                        if (cbpjVar.c() == fcylVar) {
                            break;
                        }
                    }
                }
                return fcylVar;
            }
            fctl.b(obj);
        }
        evtg evtgVar = ((cbow) obj).d;
        evtgVar.getClass();
        cbon cbonVar = this.d;
        objAv = fcva.av(evtgVar);
        ekqgVarListIterator = ((ekon) cbonVar.b).listIterator();
        while (true) {
            if (ekqgVarListIterator.hasNext()) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cbom(this.d, fcxyVar);
    }
}
