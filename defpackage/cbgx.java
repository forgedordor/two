package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbgx extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cbdg c;
    final /* synthetic */ cbhl d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbgx(cbdg cbdgVar, cbhl cbhlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cbdgVar;
        this.d = cbhlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbgx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r12 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r12.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bf, code lost:
    
        if (defpackage.feaq.d(r2, r11) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c4, code lost:
    
        return defpackage.qba.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000d, code lost:
    
        if (r1 != 2) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cazg cazgVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            cbhl cbhlVar = this.d;
            cbdg cbdgVar = this.c;
            cazg cazgVarC = cbhlVar.a.c(cbdgVar.r());
            cazgVarC.getClass();
            caze cazeVar = ((caxl) cazgVarC.a()).b;
            this.a = cazgVarC;
            this.b = 1;
            obj = cbhlVar.h(cazgVarC, cbdgVar, cazeVar, this);
            if (obj != fcylVar) {
                cazgVar = cazgVarC;
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
        } else {
            Object obj2 = this.a;
            fctl.b(obj);
            cazgVar = obj2;
        }
        if (((Boolean) obj).booleanValue()) {
            cbhl cbhlVar2 = this.d;
            cbdg cbdgVar2 = this.c;
            fcyi fcyiVar = fcyi.a;
            fdjz fdjzVar = fdjz.a;
            fcyh fcyhVarA = eicg.a(fcyiVar);
            cbgv cbgvVar = new cbgv(null, cbhlVar2, cbdgVar2);
            fdjx fdjxVar = cbhlVar2.d;
            fdkf fdkfVarB = fdin.b(fdjxVar, fcyhVarA, fdjzVar, cbgvVar);
            fdjd fdjdVar = new fdjd();
            fdkf fdkfVarB2 = fdin.b(fdjxVar, eicg.a(fcyiVar), fdjzVar, new cbgw(null, cbhlVar2, cbdgVar2, cazgVar, fdjdVar));
            feaq feaqVar = new feaq(u());
            feaqVar.a(fdkfVarB2.f(), new cbgr(fdkfVarB, null));
            feaqVar.a(fdjdVar.T(), new cbgs(fdkfVarB, null));
            feaqVar.a(fdkfVarB.f(), new cbgt(null));
            this.a = null;
            this.b = 3;
        } else {
            eiju eijuVarB = this.d.b(this.c);
            this.a = null;
            this.b = 2;
            obj = fdxs.c(eijuVarB, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cbgx(this.c, this.d, fcxyVar);
    }
}
