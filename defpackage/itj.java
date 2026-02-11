package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class itj extends fcyz implements fdat {
    int a;
    final /* synthetic */ long b;
    final /* synthetic */ itl c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public itj(long j, itl itlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = j;
        this.c = itlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((itj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (defpackage.fdkj.c(8, r5) == r0) goto L16;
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
            long j = this.b;
            this.a = 1;
            if (fdkj.c(j - 8, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
        }
        fdis fdisVar = this.c.a;
        if (fdisVar != null) {
            fdisVar.w(fctl.a(new irv(this.b)));
        }
        return fctx.a;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new itj(this.b, this.c, fcxyVar);
    }
}
