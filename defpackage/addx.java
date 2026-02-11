package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class addx implements addt {
    public final efwo a;
    public final egbf b;
    public final egej c;
    private final fdjx d;
    private final fcyh e;
    private final fdkf f;
    private final fdkf g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public addx(efwo efwoVar, egbf egbfVar, egej egejVar, fdjx fdjxVar, fcyh fcyhVar) {
        efwoVar.getClass();
        egbfVar.getClass();
        egejVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        this.a = efwoVar;
        this.b = egbfVar;
        this.c = egejVar;
        this.d = fdjxVar;
        this.e = fcyhVar;
        fdjz fdjzVar = fdjz.a;
        this.f = fdin.b(fdjxVar, eicg.a(fcyhVar), fdjzVar, new addv(null, this));
        this.g = fdin.b(fdjxVar, eicg.a(fcyhVar), fdjzVar, new addw(null, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.addt
    public final Object a(fcxy fcxyVar) {
        return this.f.c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.addt
    public final Object b(fcxy fcxyVar) {
        return this.g.c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.addt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        addu adduVar;
        String str;
        if (fcxyVar instanceof addu) {
            adduVar = (addu) fcxyVar;
            int i = adduVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adduVar.c = i - Integer.MIN_VALUE;
            } else {
                adduVar = new addu(this, fcxyVar);
            }
        }
        Object objA = adduVar.a;
        Object obj = fcyl.a;
        int i2 = adduVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            adduVar.c = 1;
            objA = a(adduVar);
            if (objA == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        egbs egbsVar = (egbs) objA;
        return Boolean.valueOf((egbsVar == null || (str = egbsVar.k) == null || fdbq.f(str, "pseudonymous")) ? false : true);
    }
}
