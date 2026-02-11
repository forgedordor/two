package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aujq extends fcyz implements fdat {
    int a;
    final /* synthetic */ aujs b;
    final /* synthetic */ aujk c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aujq(fcxy fcxyVar, aujs aujsVar, aujk aujkVar) {
        super(2, fcxyVar);
        this.b = aujsVar;
        this.c = aujkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aujq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0058, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                aujk aujkVar = this.c;
                if (!(aujkVar instanceof aujp)) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                aubq aubqVar = ((aujp) aujkVar).a;
                String str = aubqVar.d;
                str.getClass();
                if (str.length() <= 0) {
                    throw new IllegalStateException("Recovering by register refresh but empty chat endpoint is found.");
                }
                eiju eijuVarE = this.b.c.e(aubqVar.d, 5);
                eijuVarE.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarE, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                aujs.a.n().q("Recovering by register refresh succeeds.");
                return aujh.a;
            }
            fctl.b(obj);
            eiju eijuVarM = ((cejg) obj).m(cedo.FORCE_REFRESH);
            eijuVarM.getClass();
            this.a = 2;
        } catch (Throwable th) {
            if (cems.d(th)) {
                ((eksl) ((eksl) aujs.a.j()).g(th)).q("Recovering by register refresh but fails with a transient error.");
                return aujh.c;
            }
            ((eksl) ((eksl) aujs.a.j()).g(th)).q("Recovering by register refresh but fails with a permanent error.");
            return aujh.d;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aujq aujqVar = new aujq(fcxyVar, this.b, this.c);
        aujqVar.d = obj;
        return aujqVar;
    }
}
