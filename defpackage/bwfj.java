package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwfj extends fcyz implements fdat {
    int a;
    final /* synthetic */ bwfq b;
    final /* synthetic */ ekot c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bwfj(fcxy fcxyVar, bwfq bwfqVar, ekot ekotVar) {
        super(2, fcxyVar);
        this.b = bwfqVar;
        this.c = ekotVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bwfj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0054, code lost:
    
        if (r6 == r0) goto L19;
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
        bwfq bwfqVar = this.b;
        eiju eijuVarA = ((bwln) bwfqVar.e.b()).a(bwfqVar.l.d);
        eijuVarA.getClass();
        this.a = 1;
        obj = fdxs.c(eijuVarA, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        String str = (String) obj;
        str.getClass();
        if (fdgn.H(str)) {
            throw new IllegalStateException("This device is not registered with Tachyon.");
        }
        bwfq bwfqVar2 = this.b;
        ekot ekotVar = this.c;
        this.a = 2;
        Object objA = fdin.a(eicg.a(bwfqVar2.i), new bwfi(null, bwfqVar2, ekotVar), this);
        if (objA != fcylVar) {
            objA = fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bwfj bwfjVar = new bwfj(fcxyVar, this.b, this.c);
        bwfjVar.d = obj;
        return bwfjVar;
    }
}
