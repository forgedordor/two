package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class ccty extends fcyz implements fdat {
    int a;
    final /* synthetic */ ccud b;
    final /* synthetic */ cfre c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ccty(ccud ccudVar, cfre cfreVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ccudVar;
        this.c = cfreVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ccty) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if (defpackage.fdxs.c(r4, r3) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        eiju eijuVarB = this.b.b.b(this.c.b);
        eijuVarB.getClass();
        this.a = 1;
        obj = fdxs.c(eijuVarB, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        eiju eijuVarM = ((cejg) obj).m(cedo.FORCE_REFRESH);
        eijuVarM.getClass();
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ccty(this.b, this.c, fcxyVar);
    }
}
