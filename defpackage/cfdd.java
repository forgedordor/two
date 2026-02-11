package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cfdd extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ bvks d;
    final /* synthetic */ cfdf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cfdd(bvks bvksVar, cfdf cfdfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = bvksVar;
        this.e = cfdfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cfdd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r1.c(r7, r6) == r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                fctl.b(obj);
                this.e.e(this.d.d);
                return true;
            }
            obj2 = this.b;
            Object obj4 = this.a;
            fctl.b(obj);
            obj3 = obj4;
            ((cfdf) obj3).e(((bvks) obj2).d);
            return true;
        }
        fctl.b(obj);
        bvks bvksVar = this.d;
        if (fdbq.f(bvksVar.a.d, "GDitto")) {
            cfdf cfdfVar = this.e;
            bvix bvixVarF = ((bvkr) cfdfVar.a.b()).f(bvksVar.b);
            if (bvixVarF == null) {
                return false;
            }
            this.a = cfdfVar;
            this.b = bvksVar;
            this.c = 1;
            if (cfdfVar.d(bvixVarF, this) != fcylVar) {
                obj2 = bvksVar;
                obj3 = cfdfVar;
                ((cfdf) obj3).e(((bvks) obj2).d);
                return true;
            }
        } else {
            cfdf cfdfVar2 = this.e;
            this.c = 2;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cfdd(this.d, this.e, fcxyVar);
    }
}
