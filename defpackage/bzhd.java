package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzhd extends fcyz implements fdat {
    int a;
    final /* synthetic */ Throwable b;
    final /* synthetic */ bzhe c;
    final /* synthetic */ bzbz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzhd(Throwable th, bzhe bzheVar, bzbz bzbzVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = th;
        this.c = bzheVar;
        this.d = bzbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzhd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (defpackage.fdxs.c(r8, r7) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        if (defpackage.fdxs.c(r8, r7) == r0) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            Throwable th = this.b;
            if (th instanceof cpza) {
                bzbz bzbzVar = this.d;
                int iA = ((cpza) th).a() - 1;
                if (iA == 1 ? bzbzVar.b.c == 0 : iA == 2) {
                    bzhe bzheVar = this.c;
                    if (bzheVar.d.a()) {
                        cpri.c("Error in CmsUpdaterOutcomeHandler", th);
                    } else {
                        eiju eijuVarB = bzheVar.c.b(th);
                        this.a = 2;
                    }
                }
            } else {
                eksp ekspVar = bzhe.a;
                if (!(th instanceof fbtf)) {
                    RuntimeException illegalStateException = th instanceof RuntimeException ? (RuntimeException) th : null;
                    if (illegalStateException == null) {
                        illegalStateException = new IllegalStateException(th);
                    }
                    bzhe bzheVar2 = this.c;
                    bzdi bzdiVar = new bzdi(bzheVar2.e, this.d, illegalStateException);
                    if (bzheVar2.d.a()) {
                        cpri.c("Error in CmsUpdaterOutcomeHandler", bzdiVar);
                    } else {
                        eiju eijuVarB2 = bzheVar2.c.b(bzdiVar);
                        this.a = 1;
                    }
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bzhd(this.b, this.c, this.d, fcxyVar);
    }
}
