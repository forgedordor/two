package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdlu {
    public final fcyh a;
    public final ecjh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdlu(fcyh fcyhVar, fdjx fdjxVar, ecjh ecjhVar) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        ecjhVar.getClass();
        this.a = fcyhVar;
        this.b = ecjhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cdln cdlnVar;
        if (fcxyVar instanceof cdln) {
            cdlnVar = (cdln) fcxyVar;
            int i = cdlnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdlnVar.c = i - Integer.MIN_VALUE;
            } else {
                cdlnVar = new cdln(this, fcxyVar);
            }
        }
        Object objA = cdlnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdlnVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.a);
            cdlm cdlmVar = new cdlm(null, this);
            cdlnVar.c = 1;
            objA = fdin.a(fcyhVarA, cdlmVar, cdlnVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(Instant instant, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.a), new cdlq(null, this, instant), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(int i, Instant instant, int i2, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.a), new cdlo(null, this, i, instant, i2), fcxyVar);
    }
}
