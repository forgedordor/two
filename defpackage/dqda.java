package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqda extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ dqdh c;
    final /* synthetic */ fdau d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqda(dqdh dqdhVar, fdau fdauVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = dqdhVar;
        this.d = fdauVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        dqda dqdaVar = new dqda(this.c, this.d, (fcxy) obj3);
        dqdaVar.b = (Exception) obj2;
        return dqdaVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0032, code lost:
    
        if (r5.a(r2, r1, r4) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            obj2 = this.b;
            dqdh dqdhVar = this.c;
            this.a = 1;
            obj = dqdhVar.d(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        obj2 = this.b;
        fctl.b(obj);
        fdau fdauVar = this.d;
        dqdh dqdhVar2 = this.c;
        this.b = null;
        this.a = 2;
    }
}
