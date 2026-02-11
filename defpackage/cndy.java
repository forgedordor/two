package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cndy extends fcyz implements fdat {
    int a;
    final /* synthetic */ ezol b;
    final /* synthetic */ cnef c;
    final /* synthetic */ eqdo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cndy(ezol ezolVar, cnef cnefVar, eqdo eqdoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ezolVar;
        this.c = cnefVar;
        this.d = eqdoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cndy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        if (r5.c.i((defpackage.audc) r6, "handleGroupFeaturesUpdate", r5) != r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ezol ezolVar = this.b;
            String str = ezolVar.c;
            str.getClass();
            eiju eijuVarC = ((cnck) this.c.d.b()).c(str, ezolVar.e);
            eijuVarC.getClass();
            this.a = 1;
            if (fdxs.c(eijuVarC, this) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        this.a = 3;
        cnef cnefVar = this.c;
        ezol ezolVar2 = this.b;
        String str2 = ezolVar2.c;
        str2.getClass();
        eqdo eqdoVar = this.d;
        evqs evqsVar = ezolVar2.e;
        evqsVar.getClass();
        this.a = 2;
        obj = cnefVar.b(str2, eqdoVar, evqsVar, this);
        if (obj != fcylVar) {
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cndy(this.b, this.c, this.d, fcxyVar);
    }
}
