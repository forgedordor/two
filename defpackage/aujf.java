package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aujf implements auji {
    private final awhr a;
    private final fdjx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aujf(awhr awhrVar, fdjx fdjxVar) {
        fdjxVar.getClass();
        this.a = awhrVar;
        this.b = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.auji
    public final eiju a(aujk aujkVar) {
        aujkVar.getClass();
        return auvw.c(this.b, fcyi.a, fdjz.a, new auje(this, aujkVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(aujk aujkVar, fcxy fcxyVar) {
        aujd aujdVar;
        if (fcxyVar instanceof aujd) {
            aujdVar = (aujd) fcxyVar;
            int i = aujdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aujdVar.c = i - Integer.MIN_VALUE;
            } else {
                aujdVar = new aujd(this, fcxyVar);
            }
        }
        Object objC = aujdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aujdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            aujkVar.getClass();
            eiju eijuVarD = this.a.d(((aujc) aujkVar).a);
            aujdVar.c = 1;
            objC = fdxs.c(eijuVarD, aujdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return aujh.b;
    }
}
