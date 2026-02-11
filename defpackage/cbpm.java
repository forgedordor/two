package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbpm extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cbpo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbpm(cbpo cbpoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cbpoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbpm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0051, code lost:
    
        if (r11 != r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a6, code lost:
    
        if (r11.k(r10) == r0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ce, code lost:
    
        if (r10.c.l(r10) != r0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00fc, code lost:
    
        if (r11.c(r1, r10) == r0) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c A[SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekqg ekqgVarListIterator;
        Object obj2 = fcyl.a;
        int i = this.b;
        try {
        } catch (cbpc e) {
            cqbd cqbdVarB = cbpo.a.b();
            cqbdVarB.I("Could not transition to HeavyWork.RUNNING. Unpausing pausables.");
            cqbdVarB.s(e);
            this.a = null;
            this.b = 6;
        } catch (cbpi e2) {
            cqbd cqbdVarB2 = cbpo.a.b();
            cqbdVarB2.I("Could not kick off HeavyWork. Unpausing pausables.");
            cqbdVarB2.s(e2);
            this.a = null;
            this.b = 4;
            if (this.c.l(this) != obj2) {
            }
            return obj2;
        }
        if (i == 0) {
            fctl.b(obj);
            cbpo.a.p("Starting Heavy Work");
            cbpo cbpoVar = this.c;
            this.b = 1;
            obj = cbpoVar.d.a(this);
        } else if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                Object obj3 = this.a;
                fctl.b(obj);
                ekqgVarListIterator = obj3;
                while (true) {
                    if (ekqgVarListIterator.hasNext()) {
                        cbpo cbpoVar2 = this.c;
                        this.a = null;
                        this.b = 3;
                    } else {
                        cbpj cbpjVar = (cbpj) ekqgVarListIterator.next();
                        cqbd cqbdVarC = cbpo.a.c();
                        cqbdVarC.I("Pausing agent");
                        cqbdVarC.A("agent", cbpjVar.a());
                        cqbdVarC.r();
                        this.a = ekqgVarListIterator;
                        this.b = 2;
                        if (cbpjVar.b() == obj2) {
                            break;
                        }
                    }
                }
                obj2 = "Started Heavy Work";
                cbpo.a.p("Started Heavy Work");
                return cbcw.i();
            }
            try {
            } catch (cbpc e3) {
                cqbd cqbdVarB3 = cbpo.a.b();
                cqbdVarB3.I("Could not transition to HeavyWork.NONE");
                cqbdVarB3.s(e3);
            }
            if (i == 3) {
                fctl.b(obj);
                obj2 = "Started Heavy Work";
                cbpo.a.p("Started Heavy Work");
                return cbcw.i();
            }
            if (i != 4) {
                if (i != 5) {
                    fctl.b(obj);
                    return cbcw.k();
                }
                fctl.b(obj);
                return cbcw.k();
            }
            fctl.b(obj);
            cbph cbphVar = this.c.d;
            cbov cbovVar = cbov.NONE;
            this.b = 5;
        }
        if (obj == cbov.RUNNING) {
            cbpo.a.n("Cannot start heavy work; it is already running");
            return cbcw.k();
        }
        ekqgVarListIterator = ((ekon) this.c.b).listIterator();
        while (true) {
            if (ekqgVarListIterator.hasNext()) {
            }
        }
        obj2 = "Started Heavy Work";
        cbpo.a.p("Started Heavy Work");
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cbpm(this.c, fcxyVar);
    }
}
