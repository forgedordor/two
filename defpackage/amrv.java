package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class amrv extends fcyz implements fdat {
    int a;
    final /* synthetic */ amsc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public amrv(amsc amscVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = amscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((amrv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003e, code lost:
    
        if (r6 == r0) goto L13;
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
            this.b.g = null;
            return fctx.a;
        }
        long jA = this.b.a();
        this.a = 1;
        if (fdkj.d(jA, this) != fcylVar) {
        }
        return fcylVar;
        eksl ekslVar = (eksl) amsc.a.h();
        amsc amscVar = this.b;
        ekslVar.t("Sending stop typing indicator after the user has been idle for %s", new fdhi(amscVar.a()));
        eiju eijuVarD = amscVar.d();
        this.a = 2;
        obj = fdxs.c(eijuVarD, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new amrv(this.b, fcxyVar);
    }
}
