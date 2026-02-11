package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzgr extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ bzgt c;
    final /* synthetic */ bnar d;
    final /* synthetic */ bzbz e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzgr(bzgt bzgtVar, bnar bnarVar, bzbz bzbzVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.c = bzgtVar;
        this.d = bnarVar;
        this.e = bzbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        bzgr bzgrVar = new bzgr(this.c, this.d, this.e, (fcxy) obj3);
        bzgrVar.b = (String) obj;
        return bzgrVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        if (r8 != r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            Object obj2 = this.b;
            bzgt bzgtVar = this.c;
            fcyh fcyhVarA = eicg.a(bzgtVar.b);
            bzgq bzgqVar = new bzgq(null, bzgtVar, (String) obj2);
            this.a = 1;
            obj = fdin.a(fcyhVarA, bzgqVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i != 2) {
                objC = ((fctk) obj).a;
            }
            fctl.b(objC);
            return objC;
        }
        bzgt bzgtVar2 = this.c;
        bzbz bzbzVar = this.e;
        this.a = 3;
        objC = bzgtVar2.g.c(obj, bzbzVar, bzcf.a(), this);
        bzgt bzgtVar3 = this.c;
        bnar bnarVar = this.d;
        this.a = 2;
        obj = bzgtVar3.f.b(obj, bnarVar, false, bzbd.a, this);
        if (obj != fcylVar) {
            bzgt bzgtVar22 = this.c;
            bzbz bzbzVar2 = this.e;
            this.a = 3;
            objC = bzgtVar22.g.c(obj, bzbzVar2, bzcf.a(), this);
        }
        return fcylVar;
    }
}
