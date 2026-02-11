package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class csmu extends fcyz implements fdat {
    int a;
    final /* synthetic */ csmx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public csmu(csmx csmxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = csmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((csmu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        if (r4 == r0) goto L17;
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
            return new Integer(((csmo) obj).c);
        }
        fdpl fdplVarB = ((lkb) this.b.a.b()).b();
        this.a = 1;
        obj = fdtc.a(fdplVarB, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if ((((csmo) obj).b & 1) == 0) {
            return null;
        }
        fdpl fdplVarB2 = ((lkb) this.b.a.b()).b();
        this.a = 2;
        obj = fdtc.a(fdplVarB2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new csmu(this.b, fcxyVar);
    }
}
