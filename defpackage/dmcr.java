package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmcr extends fcyz implements fdat {
    int a;
    final /* synthetic */ dmdo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmcr(dmdo dmdoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dmdoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmcr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (r6.e(r5) == r0) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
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
                dmdo dmdoVar = this.b;
                this.a = 2;
            }
            return fctx.a;
        }
        dmdo dmdoVar2 = this.b;
        dmdoVar2.g.f(dmch.a);
        if (dmdoVar2.e.a != null) {
            dpzv dpzvVar = dmdoVar2.h;
            dpzvVar.b();
            fdrw fdrwVar = new fdrw(dpzvVar.d, new dmcp(dmdoVar2, null));
            dmcq dmcqVar = new dmcq(dmdoVar2);
            this.a = 1;
            if (fdrwVar.a(dmcqVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmcr(this.b, fcxyVar);
    }
}
