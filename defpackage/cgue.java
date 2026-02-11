package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgue extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ cgum c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgue(boolean z, cgum cgumVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = cgumVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cgue) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0033, code lost:
    
        if (r1.r(r6) != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003f, code lost:
    
        if (r1.t(r6) != r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        r0 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0054, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eiju eijuVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0) {
            eijuVar = (eiju) (i != 1 ? this.d : this.d);
            fctl.b(obj);
        } else {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.d;
            cgum cgumVar = this.c;
            boolean z = this.b;
            eiju eijuVarC = auvw.c(fdjxVar, fcyi.a, fdjz.a, new cgud(cgumVar, z, null));
            if (z) {
                this.d = eijuVarC;
                this.a = 2;
            } else {
                this.d = eijuVarC;
                this.a = 1;
            }
        }
        ((egzh) this.c.e.b()).a(eijuVar, cgum.b);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cgue cgueVar = new cgue(this.b, this.c, fcxyVar);
        cgueVar.d = obj;
        return cgueVar;
    }
}
