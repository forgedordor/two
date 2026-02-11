package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvrt extends fcyz implements fdat {
    int a;
    final /* synthetic */ bvsb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvrt(bvsb bvsbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvsbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvrt) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004b, code lost:
    
        if (defpackage.fctx.a == r0) goto L13;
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
        Object objB = this.b.l.b();
        objB.getClass();
        long jLongValue = ((Number) objB).longValue();
        this.a = 1;
        if (fdkj.c(jLongValue, this) != fcylVar) {
        }
        return fcylVar;
        bvsb bvsbVar = this.b;
        this.a = 2;
        bvsb.a.n().q("Allow user to interact.");
        bvsbVar.h.a(auvw.c(bvsbVar.c, fcyi.a, fdjz.a, new bvrw(bvsbVar, null)), bvqt.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvrt(this.b, fcxyVar);
    }
}
